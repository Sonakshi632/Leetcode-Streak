class Solution {
    public List<List<Integer>> findDifference(int[] nums1, int[] nums2) {
        HashSet<Integer> s1 = new HashSet<>();  // nums1 ke unique nu add honge
        HashSet<Integer> s2 = new HashSet<>();  // nums 2 ke unique nu add honge
        for(int x : nums1) s1.add(x);  //nums1 ke elements s1 me add
        for(int x : nums2) s2.add(x);  // nums2 ke elements s1 me add 

        List<Integer> only1 = new ArrayList<>();
        List<Integer> only2 = new ArrayList<>();

        for(int x : s1){
            if(!s2.contains(x)) only1.add(x);
        }
        for(int x : s2){
            if(!s1.contains(x)) only2.add(x);
        }
        return List.of(only1,only2);
    }
}