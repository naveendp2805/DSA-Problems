class Solution {
    public List<Integer> toggleLightBulbs(List<Integer> bulbs) {
        TreeSet<Integer> set = new TreeSet<>();

        for(Integer bulb : bulbs) {
            if(!set.remove(bulb)) {
                set.add(bulb);
            }
        }

        return new ArrayList<>(set);
    }
}