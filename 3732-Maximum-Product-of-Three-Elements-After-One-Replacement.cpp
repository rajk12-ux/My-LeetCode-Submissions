class Solution {
public:
    long long maxProduct(vector<int>& nums) {
        priority_queue<int, vector<int>, greater<int>> pq;
        for(int x : nums) {
            pq.push(abs(x));

            if(pq.size() > 2) {
                pq.pop();
            }
        }
        int maxx=pq.top(); pq.pop();
        int sec_maxx=pq.top();
        return 1ll*maxx*sec_maxx*100000;
    }
};