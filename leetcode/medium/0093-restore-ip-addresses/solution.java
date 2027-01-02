class Solution {
    public List<String> restoreIpAddresses(String s) {
        List<String> parts = new ArrayList<>(), res = new ArrayList<>();

        restore(s, 0, s.length(), parts, res);

        return res;
    }

    private void restore(String s, int idx, int n, List<String> parts, List<String> res) {

        if(parts.size() == 4) {

            if(idx == n) {
                
                String ipAdd = "";

                for(int i=0; i<4; i++) {

                    ipAdd += parts.get(i);
                    if(i != 3) {
                        ipAdd += ".";
                    }
                }

                res.add(ipAdd);
            }

            return;
        }

        for(int len=1; len<=3; len++) {

            if(len + idx > n) {
                break;
            }

            String part = s.substring(idx, len + idx);

            if(part.length() > 1 && part.charAt(0) == '0') {
                continue;
            }

            if(Integer.parseInt(part) > 255) {
                continue;
            }

            parts.add(part);

            restore(s, idx + len, n, parts, res);

            parts.remove(parts.size() - 1);
        }
    }
}