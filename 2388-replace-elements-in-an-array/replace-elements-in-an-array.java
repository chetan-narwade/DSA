class Solution {
    public int[] arrayChange(int[] nums, int[][] operations) {
        HashMap<Integer, Integer> map = new  HashMap<>();

        for(int i=0; i<nums.length; i++){
            map.put(nums[i],i);
        }

        for(int arr[] : operations){
            int val = arr[0];
            int num = arr[1];

            int idx = map.get(val);

            nums[idx] = num;

            map.remove(val);
            map.put(num,idx);
        }

        return nums;
    }
}