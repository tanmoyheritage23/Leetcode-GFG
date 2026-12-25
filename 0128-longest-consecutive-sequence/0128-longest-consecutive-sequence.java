class Solution {
    public int longestConsecutive(int[] nums) {
        Set<Integer> numPresent = Arrays.stream(nums).boxed().collect(Collectors.toSet());
        int longest = 0;
        
        for(int num: numPresent) {
            if(!(numPresent.contains(num - 1))) {
                
                int count = 1;
                while(numPresent.contains(num + 1)) {
                    count++;
                    num = num + 1;
                }
                longest = Math.max(longest, count);
            }
        }
        return longest;
    }
}