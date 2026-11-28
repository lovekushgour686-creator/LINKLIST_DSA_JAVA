import java.util.*;

/*Given a head of an unsorted linked list. Remove duplicate elements from this unsorted Linked List. When a value appears in multiple nodes, the node which appeared first should be kept, all other duplicates are to be removed.

Examples:

Input: head = 5 -> 2 -> 2 -> 4
Output: 5 -> 2 -> 4

Input: head = 2 -> 2 -> 2 -> 2 -> 2
Output: 2
*/
class Node13 {
    int data;
    Node13 next;

    Node13(int val) {
        data = val;
        next = null;
    }
}

public class program13 {
    public static void main(String[] args) {
        Scanner cin = new Scanner(System.in);

        System.out.println("Enter how many nodes :: ");
        int node = cin.nextInt();
        Node13 head = null;
        Node13 tail = null;
        for (int i = 0; i < node; i++) {
            int num = cin.nextInt();
            Node13 store = new Node13(num);

            if (head == null) {
                head = store;
                tail = store;
            } else {
                tail.next = store;
                tail = store;
            }

        }

        LinkedHashMap<Integer, Integer> map = new LinkedHashMap<>();
        Node13 claim = head;
        while (claim != null) {

            map.put(claim.data, 1);
            claim = claim.next;
        }

        Node13 claims = head;
        Node13 h13 = null;
        Node13 t13 = null;

        for (Map.Entry<Integer, Integer> e : map.entrySet()) {
            if (map.containsKey(claims.data)) {
                Node13 st = new Node13(e.getKey());
                if (h13 == null) {
                    h13 = st;
                    t13 = st;
                } else {
                    t13.next = st;
                    t13 = st;
                }
                claims = claims.next;
            }
        }

        System.out.println("Remove Duplicates :::::::------------> ");
        while (h13 != null) {
            System.out.print(h13.data + " ");
            h13 = h13.next;
        }
        cin.close();

    }
}
