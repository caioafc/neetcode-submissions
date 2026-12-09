class Solution {
    public int longestConsecutive(int[] nums) {
        Set<Integer> set = new HashSet<>();
        int result = 0;

        for(int num : nums) {
            set.add(num);
        }

        for(int num : set) {
            if(!set.contains(num - 1)) {
                int counter = 1;
                while(set.contains(num + counter)) {
                    counter++;
                }

                result = Math.max(result, counter);
            }
        }

        return result;
    }
}
