class Solution {
    public String toHex(int num) {
        if(num == 0) return "0";
        long rep = num & 0xffffffffL;
        StringBuilder hex = new StringBuilder();
        while(rep > 0) {
            int r = (int)(rep % 16);

            if(r < 10) {
                hex.append((char)('0' + r));
            }
            else {
                hex.append((char)('a' + (r - 10)));
            }

            rep /= 16;
        }

        return hex.reverse().toString();
    }
}