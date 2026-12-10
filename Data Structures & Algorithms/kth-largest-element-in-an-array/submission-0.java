class Solution {
    public int findKthLargest(int[] nums, int k) {
        // PriorityQueue<Integer> pq = new PriorityQueue<>(collections.reverse());

        // for(int i=0;i<nums.length;i++){
        //     pq.add(nums[i]);
        // }
        Arrays.sort(nums);

        return nums[nums.length - k];
        
        
    }
}
