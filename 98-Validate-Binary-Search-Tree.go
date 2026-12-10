/**
 * Definition for a binary tree node.
 * type TreeNode struct {
 *     Val int
 *     Left *TreeNode
 *     Right *TreeNode
 * }
 */
func isSubBST (node *TreeNode,l int64,r int64) bool{
    if(node==nil){
        return true
    }
    if(int64(node.Val) <r && int64(node.Val) >l){
        return isSubBST(node.Left,l,int64(node.Val)) && isSubBST(node.Right,int64(node.Val),r)
    }
    return false
}
func isValidBST(root *TreeNode) bool {
    return isSubBST(root, int64(math.MinInt32)-1, int64(math.MaxInt32)+1);
}
