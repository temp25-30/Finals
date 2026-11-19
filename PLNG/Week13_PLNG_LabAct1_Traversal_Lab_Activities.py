class Node():
    def __init__(self,value,left=None,right=None):
        self.value = value
        self.left = left
        self.right = right

class printOrders():
    def __init__(self, root=None):
        self.root = root

    def preorder(self, root):
        if root is None:
            return []
        return [root.value] + self.preorder(root.left) + self.preorder(root.right)
    #return array with root inside
    #recursion call with left side and right side
    #preorder(root.left) and preorder(root.right) returns an array that is combined in with the initial array with root inside
    #example sim
        #preorder(root.left) --> returns [5] + preorder(root.left.left) + preorder(root.left.right) --> [5, 2, 7]
        #preorder(root.right) --> returns [15] + preorder(root.right.left) + preorder(root.right.right) --> [15, 12, 20]

    def inOrder(self, root):
        if root is None:
            return []
        return self.inOrder(root.left) + [root.value] + self.inOrder(root.right)

    def postOrder(self, root):
        if root is None:
            return []
        return self.postOrder(root.left) + self.postOrder(root.right) + [root.value]

    def __str__(self):
        return (f"Preorder: {self.preorder(self.root)}\nInorder: {self.inOrder(self.root)}\nPostorder: {self.postOrder(self.root)}")

def insertNode(root, value):
        if root is None:
            return Node(value)
        
        if value < root.value:
            root.left = insertNode(root.left, value)
        elif value > root.value:
            root.right = insertNode(root.right, value)

        return root

def program1():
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
        insertNode(root, valueArray[i])

    orderPrinter = printOrders(root)
    print(orderPrinter)

def program2():
    valueArray = [50, 30, 70, 20, 40, 60, 80, 30]

    def buildBst(values):
        root = None
        for val in values:
            root = insertNode(root, val)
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
    
    orderPrinter = printOrders(root)
    print(f"Insertion list: {valueArray}\n{orderPrinter}")

def program3():
    def readValues():
        while True:
            raw = input("Enter integers separated by spaces: ").strip()

            if not raw:
                return []
            tokens = raw.split()

            #limit to 100 values
            if len(tokens) > 100:
                print("Error: Maximum 100 values allowed. Please try again.")
                continue

            try:
                values = [int(token) for token in tokens]
                return values
            except ValueError:
                print("Invalid input. Please enter space-separated integers only.")

    def countNodes(root):
        if root is None:
            return 0
        return 1 + countNodes(root.left) + countNodes(root.right)

    def countLeaves(root):
        if root is None:
            return 0
        if root.left is None and root.right is None:
            return 1
        return countLeaves(root.left) + countLeaves(root.right)

    def height(root):
        if root is None:
            return 0
        return 1 + max(height(root.left), height(root.right))

    values = readValues()
    root = None
    for v in values:
        root = insertNode(root, v)

    orderPrinter = printOrders(root)
    print(f"{orderPrinter}")
    print(f"Unique nodes: {countNodes(root)}")
    print(f"Leaf nodes: {countLeaves(root)}")
    print(f"Height: {height(root)}")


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
        case 3:
            program3()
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
