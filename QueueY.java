import java.util.*;

public class QueueY {
    static class Queue {
        static Stack<Integer> s1 = new Stack<>();
        static Stack<Integer> s2 = new Stack<>();
        
        public static boolean isEmpty() {
            return s1.isEmpty();
        }

        public static void add(int data) {
            s1.push(data);
        }

        public static int remove() {
            if(isEmpty()) {
                System.out.println("Queue is Empty");
                return -1;
            }
            while(!isEmpty()) {
                s2.push(s1.pop());
            }    
            int top = s2.pop();
            while(!s2.isEmpty()) {
                s1.push(s2.pop());
            }
            return top;
        }

        public static int peek() {
            if(isEmpty()) {
                System.out.println("Queue is Empty");
                return -1;
            }
            while(!isEmpty()) {
                s2.push(s1.pop());
            }    
            int top = s2.peek();
            while(!s2.isEmpty()) {
                s1.push(s2.pop());
            }
            return top;
        }
    }
    public static void main(String argsp[]) {
        Queue n = new Queue();
        n.add(3);
        n.add(2);
        n.add(6);

        while(!n.isEmpty()) {
            System.out.print(n.remove()+"  ");
        }
    }
}
