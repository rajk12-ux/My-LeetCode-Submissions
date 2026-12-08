class Solution {
    public String convertToBase7(int num) {
        if(num == 0) return "0";
        boolean neg = (num < 0);
        num = Math.abs(num);
        ArrayList<Character> rem = new ArrayList<>();
        while(num != 0) {
            rem.add((char)('0' + num % 7));
            num /= 7;
        }
        Collections.reverse(rem);
        StringBuilder s = new StringBuilder();
        for(char c : rem) {
            s.append(c);
        }
        if(neg) return "-" + s;
        return s.toString();
    }
}