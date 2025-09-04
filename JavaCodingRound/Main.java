import com.sun.source.tree.Tree;

import java.util.*;

//TIP To <b>Run</b> code, press <shortcut actionId="Run"/> or
// click the <icon src="AllIcons.Actions.Execute"/> icon in the gutter.
public class Main {
    public class TreeNode {
        int val;
        TreeNode left;
        TreeNode right;
    }

    public static List<List<Integer>> getCoordinates(TreeNode root, int target) {
        List<List<Integer>> result = new ArrayList<>();

        if(root == null) return result;


//            1
//        null     3
//                null

        Queue<TreeNode> q = new LinkedList<>();

        q.add(root);
        q.add(null);

        int level = 1;
        int rightIndex = 0;

        List<Integer> temp = new ArrayList<>();

        while(!q.isEmpty()) {
            rightIndex++;
            TreeNode node = q.poll();

            if(node == null) {
                for(Integer rightCoord : temp) {
                    result.add(List.of(level, rightIndex - rightCoord));
                }
                temp.clear();
                level++;
                rightIndex = 0;

                if(!q.isEmpty()) q.add(null);

            } else {
                if(node.val == target) {
                    temp.add(rightIndex);
                }

                if(node.left != null) q.add(node.left);
                if(node.right != null) q.add(node.right);
            }
        }

        return result;
    }

    public static void main(String[] args) {
        return;
    }
}