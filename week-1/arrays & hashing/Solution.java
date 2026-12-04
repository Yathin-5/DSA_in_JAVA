import java.util.HashMap;

class Solution {
    public static void main(String[] args) {
        // complete the main function 
        Solution s = new Solution();
        int[] nums = {1, 2, 3};
        System.out.println(s.containsDuplicate(nums));

    }
    public boolean containsDuplicate(int[] nums) {
    HashMap<Integer,Integer> map = new HashMap<>() ;

    for (int i =0; i < nums.length; i++){

        if (map.containsKey(nums[i])){
            return true;
        }
        else{
            map.put(nums[i],i);
        }
    }
    return false;

    }
}