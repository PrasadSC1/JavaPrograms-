package listCollection;

class Node2 {
	int num;
	Node2 right;
	Node2 left;
}

class MyClass2 {
	Node2 root;

	public void addMyNode(int num) {
		Node2 newObj = new Node2();
		newObj.num = num;
		if (root == null) {
			root = newObj;
		} else {
			Node2 node = root;
			while (true) {
				if (num < node.num) {
					if (node.left == null) {
						node.left = newObj;
						break;
					} else {
						node = node.left;
					}
				} else if (num == node.num)
					break;
				else {
					if (node.right == null) {
						node.right = newObj;
						break;
					} else {
						node = node.right;
					}
				}
			}
		}
	}
	public void print1() {
		if (root != null)
			printMyNode(root);
	}
	private void printMyNode(Node2 node) {
		// right
		if (node.left != null)
			printMyNode(node.left);
		// self
		System.out.println((node.num));
		// left
		if (node.right != null)
			printMyNode(node.right);
	}
}
public class MyTreeSet {
	public static void main(String[] args) {
		MyClass2 tree = new MyClass2();
		tree.addMyNode(50);
		tree.addMyNode(70);
		tree.addMyNode(30);
		tree.addMyNode(10);
		tree.addMyNode(100);

		tree.print1();
	}
}