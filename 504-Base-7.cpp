class Solution {
public:
    string convertToBase7(int num) {
        if(num ==0)return "0";
        bool neg=(num<0);
        num = abs(num);
        vector<char> rem;
        while(num!=0){
            rem.push_back('0'+num%7);
            num /=7;
        }
        string s(rem.rbegin(),rem.rend());
        if(neg)return "-"+s;
        return s;
    }
};