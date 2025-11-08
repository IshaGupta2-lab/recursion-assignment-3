//4. 4. Permutations II (LeetCode 47) 
//Link: https://leetcode.com/problems/permutations-ii/description/ 

import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;

public class Q4 {
    class Solution {
    public List<List<Integer>> permuteUnique(int[] nums) {
        List<List<Integer>> res = new ArrayList<>();
        Arrays.sort(nums); 
        boolean[] used = new boolean[nums.length];
        backtrack(nums, new ArrayList<>(), res, used);
        return res;
    }

    private void backtrack(int[] nums, List<Integer> temp, List<List<Integer>> res, boolean[] used) {
        if (temp.size() == nums.length) {
            res.add(new ArrayList<>(temp));
            return;
        }

        for (int i = 0; i < nums.length; i++) {
            if (used[i]) continue;

            if (i > 0 && nums[i] == nums[i - 1] && !used[i - 1]) continue;

            used[i] = true;
            temp.add(nums[i]);
            backtrack(nums, temp, res, used);
            used[i] = false;
            temp.remove(temp.size() - 1);
        }
    }
}

}
