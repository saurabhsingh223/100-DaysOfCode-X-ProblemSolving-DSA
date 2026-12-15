class Solution {
    public List<Integer> majorityElement(int[] nums) {
        List<Integer> ls = new ArrayList<>();
        int n = nums.length;
        Map<Integer, Integer> map = new HashMap<>();
        for (int num : nums) {
            if (ls.size() == 0 || ls.get(0) != num) {
                map.put(num, map.getOrDefault(num, 0) + 1);
                if (map.get(num) > n / 3) {
                    ls.add(num);
                }
                if(ls.size() == 2) break;
            }
        }
        return ls;
    }
}