class Solution {
    public String kthDistinct(String[] arr, int k) {

        LinkedHashMap<String, Integer> hm = new LinkedHashMap<>();

        for (String str : arr) {
            hm.put(str, hm.getOrDefault(str, 0) + 1);
        }

        ArrayList<String> al = new ArrayList<>();

        for (String s1 : hm.keySet()) {
            if (hm.get(s1) == 1) {
                al.add(s1);
            }
        }

        if (al.size() < k) {
            return "";
        }

        return al.get(k - 1);
    }
}