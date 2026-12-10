/**
 * Definition for a binary tree node.
 * struct TreeNode {
 *     int val;
 *     TreeNode *left;
 *     TreeNode *right;
 *     TreeNode() : val(0), left(nullptr), right(nullptr) {}
 *     TreeNode(int x) : val(x), left(nullptr), right(nullptr) {}
 *     TreeNode(int x, TreeNode *left, TreeNode *right) : val(x), left(left), right(right) {}
 * };
 */
class Solution {
public:
    bool isSubBST(TreeNode* node,long long l,long long r){
        if(!node)return true;
        if(node->val <r && node->val >l){
            return isSubBST(node->left,l,node->val) && isSubBST(node->right,node->val,r);
        }
        return false;
    }
    bool isValidBST(TreeNode* root) {
        return isSubBST(root,-1ll+INT_MIN,1ll+INT_MAX);
    }
};