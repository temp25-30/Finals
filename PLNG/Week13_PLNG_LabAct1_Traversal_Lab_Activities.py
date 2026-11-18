class Node():
    def __init__(self,value,left=None,right=None):
        self.value = value
        self.left = left
        self.right = right

def insert_node(current_node, value):
        if value > current_node.value:
            if current_node.right is None:
                current_node.right = Node(value)
            else:
                insert_node(current_node.right, value)
        else:
            if current_node.left is None:
                current_node.left = Node(value)
            else:
                insert_node(current_node.left, value)
def program1():
    def insert_node(current_node, value):
        if value > current_node.value:
            if current_node.right is None:
                current_node.right = Node(value)
            else:
                insert_node(current_node.right, value)
        else:
            if current_node.left is None:
                current_node.left = Node(value)
            else:
                insert_node(current_node.left, value)

    nNodes = int(input("Input number of nodes: "))
    if nNodes <= 0:
        print("Tree is empty.")
        return

    valueArray = []
    for i in range(nNodes):
        val = int(input(f"Node value[{i}]: "))
        valueArray.append(val)

    root = Node(valueArray[0])
    for i in range(1, nNodes):
        insert_node(root, valueArray[i])

    def preorder(root):
        if root is None:
            return []
        return [root.value] + preorder(root.left) + preorder(root.right)
    #return array with root inside
    #recursion call with left side and right side
    #preorder(root.left) and preorder(root.right) returns an array that is combined in with the initial array with root inside
    #example sim
        #preorder(root.left) --> returns [5] + preorder(root.left.left) + preorder(root.left.right) --> [5, 2, 7]
        #preorder(root.right) --> returns [15] + preorder(root.right.left) + preorder(root.right.right) --> [15, 12, 20]

    def inOrder(root):
        if root is None:
            return []
        return inOrder(root.left) + [root.value] + inOrder(root.right)

    def postOrder(root):
        if root is None:
            return []
        return inOrder(root.left) + inOrder(root.right) + [root.value]

    print("Preorder:", preorder(root))
    print("Inorder:", inOrder(root))
    print("Postorder:", postOrder(root))

def program2():
    valueArray = [50, 30, 70, 20, 40, 60, 80, 30]
    def insert(root, value):
            if root is None:
                return Node(value)

            if value < root.value:
                root.left = insert(root.left, value)
            elif value > root.value:
                root.right = insert(root.right, value)
                
            return root

    def buildBst(values):
        root = None
        for val in values:
            root = insert(root, val)
        return root
    root = buildBst(valueArray)
    def preorder(root):
        if root is None:
            return []
        return [root.value] + preorder(root.left) + preorder(root.right)

    def inOrder(root):
        if root is None:
            return []
        return inOrder(root.left) + [root.value] + inOrder(root.right)

    def postOrder(root):
        if root is None:
            return []
        return inOrder(root.left) + inOrder(root.right) + [root.value]
    
    print("Insertion list:", valueArray)
    print("Preorder:", preorder(root))
    print("Inorder:", inOrder(root))
    print("Postorder:", postOrder(root))

"""
root = Node(10)

root.left = Node(5)     #level 1L
root.right = Node(15)   #level 1R

root.left.left = Node(2)    #level 2L
root.left.right = Node(7)   #level 2L

root.right.left = Node(12)  #level 2R
root.right.right = Node(20) #level 2R
"""

def main():
    progChoice = int(input("Input program number you want to run: "))
    match progChoice:
        case 1:
            program1()
        case 2:
            program2()
        case _:
            print("Invalid program number try again.")
            main()
    restartInq = input("Input 'yes' if you would like to try another program: ")
    if restartInq.lower() == "yes":
        main()
    else:
        print("Ending program.....")

if __name__ == "__main__":
    main()
