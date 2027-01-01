class Solution {
    public int majorityElement(int[] nums) {
        int threshold = nums.length/2;
        int n = nums.length;
        
        HashMap<Integer, Integer> frequencies = new HashMap<>();
        for(int i =0;i<n;i++){
            int value = nums[i];
            int updatedfrequency = frequencies.getOrDefault(value,0)+1;
            frequencies.put(value, updatedfrequency);
            if(updatedfrequency>threshold){
            return value;
        }
        }
        
    return -1;

        
    }
}