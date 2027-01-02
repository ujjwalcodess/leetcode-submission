class Solution {
    public List<List<Integer>> findDifference(int[] nums1, int[] nums2) {
        List<List<Integer>> answer = new ArrayList<>();
        List<Integer> l1 = new ArrayList<>();
        List<Integer> l2 = new ArrayList<>();
        Set<Integer> m = new HashSet<>();
        Set<Integer> m2 = new HashSet<>();

        for(int i = 0; i < nums1.length; i++) {
            m.add(nums1[i]);
        }

        for(int i = 0; i < nums2.length; i++) {
            m2.add(nums2[i]);
        }

        for(int i = 0; i < nums2.length; i++) {
            if(!m.contains(nums2[i]) && !l2.contains(nums2[i])) {
                l2.add(nums2[i]);
            }
        }

        for(int i = 0; i < nums1.length; i++) {
            if(!m2.contains(nums1[i]) && !l1.contains(nums1[i])) {
                l1.add(nums1[i]);
            }
        }

        answer.add(l1);
        answer.add(l2);
        return answer;
    }
}