class Solution(object):
    def insertIntoBST(self, root, val):
        
        curr = root
        res = TreeNode(val)

        while curr :

            if curr.val > val :

                if curr.left is None:
                    curr.left = res
                    return root

                else :
                    curr = curr.left
            
            else :

                if curr.right is None :
                    curr.right = res
                    return root
                   
                else :
                    curr = curr.right
        
        return res
