class Solution {
public:
    string toHex(int num) {
        if(num==0)return "0";
        unsigned int rep = num;
        string hex="";
        while(rep>0){
            int r=rep%16;
            if(r<10){
                hex.push_back('0'+r);
            }
            else{
                hex.push_back('a'+(r-10));
            }
            rep /= 16;
        }
        reverse(hex.begin(),hex.end());
        return hex;
    }
};