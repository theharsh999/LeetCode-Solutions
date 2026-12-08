class LRUCache {

    public class Node {
        int key, val;
        Node prev;
        Node next;

        public Node(int k, int v) {
            key = k;
            val = v;
            prev = next = null;
        }
    }

    Node head = new Node(-1, -1);
    Node tail = new Node(-1, -1);
    HashMap<Integer, Node> map = new HashMap<>();
    int capacity;

    public LRUCache(int capacity) {
        this.capacity = capacity;
        head.next = tail;
        tail.prev = head;
    }

    public int get(int key) {
        if (!map.containsKey(key)) {
            return -1;
        }
        Node node = map.get(key);
        int ans = node.val;
        map.remove(key);
        deleteNode(node);
        addNode(node);
        map.put(key, node);
        return ans;
    }

    public void put(int key, int value) {
        if (map.containsKey(key)) {
            Node oldNode = map.get(key);
            deleteNode(oldNode);
            map.remove(key);
        }
        if (map.size() == capacity) {
            map.remove(tail.prev.key);
            deleteNode(tail.prev);
        }
        Node newNode = new Node(key, value);
        addNode(newNode);
        map.put(key, newNode);
    }

    public void addNode(Node newNode) {
        Node oldNext = head.next;
        head.next = newNode;
        oldNext.prev = newNode;
        newNode.prev = head;
        newNode.next = oldNext;
    }

    public void deleteNode(Node oldNode) {
        Node oldPrev = oldNode.prev;
        Node oldNext = oldNode.next;

        oldPrev.next = oldNext;
        oldNext.prev = oldPrev;
    }

}

/**
 * Your LRUCache object will be instantiated and called as such:
 * LRUCache obj = new LRUCache(capacity);
 * int param_1 = obj.get(key);
 * obj.put(key,value);
 */