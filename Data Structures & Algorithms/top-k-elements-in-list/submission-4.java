class Solution {
    public int[] topKFrequent(int[] nums, int k) {
        //number, freq
        Map<Integer, Integer> map = new HashMap<>();
        List<Integer>[] arr = new ArrayList[nums.length + 1];
        
        for(int num : nums) {
            map.put(num, map.getOrDefault(num, 0) + 1);
        }

        for (Map.Entry<Integer, Integer> entry : map.entrySet()) {
            Integer number = entry.getKey();
            Integer frequency = entry.getValue();

            if(arr[frequency] == null) {
                arr[frequency] = new ArrayList<>();
            }

            arr[frequency].add(number);
        }

        //k: 2
        //indexes to fill: 0, 1
        //values to fill: 3, 2 or 2, 3
        // arr [null, [1], [2], [3], null, null, null]

        int[] result = new int[k];
        int index = 0;
        
        for(int i = arr.length - 1; i > 0 && index < k; i--) {
            if(arr[i] != null) {
                for (int num : arr[i]) {
                    result[index++] = num;

                    if (index == k) {
                        break;
                    }
                }
            }
        }

        return result;
    }
}
