# Definition for a binary tree node.
# class TreeNode(object):
#     def __init__(self, val=0, left=None, right=None):
#         self.val = val
#         self.left = left
#         self.right = right
class Solution(object):
    def isSubBST(self,node,l,r):
        if(node==None):
            return True
        if(node.val <r and node.val >l):
            return self.isSubBST(node.left,l,node.val) and self.isSubBST(node.right,node.val,r)
        return False
    def isValidBST(self, root):
        return self.isSubBST(root,float('-inf'),float('inf'))