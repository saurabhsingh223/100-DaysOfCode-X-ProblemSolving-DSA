class Solution {
    public List<Integer> majorityElement(int[] nums) {
        List<Integer> ls = new ArrayList<>();
        int n = nums.length;
        for (int i = 0; i < n; i++) {
            if (ls.size() == 0 || ls.get(0) != nums[i]) {
                int cnt = 0;
                for (int j = i; j < n; j++) {
                    if (nums[i] == nums[j]) {
                        cnt++;
                    }
                    if (cnt > (n / 3)) {
                        ls.add(nums[i]);
                        break;
                    }
                }
                if (ls.size() == 2)
                    break;
            }
        }
        return ls;
    }
}