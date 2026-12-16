
public class circularQueue {

    public static class queueC {

        int front = -1;
        int rear = -1;
        int size = 0;
        int arr[] = new int[15];

        void add(int val) {
            if (size == arr.length) {
                return;
            }
            if (size == 0) {
                front = rear = 0;
                arr[0] = val;
            } else if (rear < arr.length - 1) {
                arr[++rear] = val;
            } else if (rear == arr.length - 1) {
                rear = 0;
                arr[0] = val;
            }
            size++;
        }

        int remove() {
            if (size == 0) {
                return -1;
            }
            int x = arr[front];
            if (front == arr.length - 1) {
                front = 0;
            } else {
                front++;
            }
            size--;
            return x;
        }

        int peek() {
            if (size == 0) {
                return -1;
            }
            return arr[front];
        }

        boolean isEmpty() {
            if (size == 0) {
                return true;
            }
            return false;

        }

        void dis() {
            if (size == 0) {
                return;
            } else if (front <= rear) {
                for (int i = front; i <= rear; i++) {
                    System.out.print(arr[i] + " ");
                }
            } else {
                for (int i = front; i < arr.length; i++) {
                    System.out.print(arr[i] + " ");
                }
                for (int i = 0; i <= rear; i++) {
                    System.out.print(arr[i] + " ");
                }
            }
        }

        int Size() {
            return size;
        }
    }

    public static void main(String[] args) {
        queueC q = new queueC();
        q.add(5);
        q.add(10);
        q.add(15);
        System.out.println(q.Size());
        q.dis();
        q.remove();
        System.out.println();
        q.dis();
        System.out.println(q.Size());
    }

}
