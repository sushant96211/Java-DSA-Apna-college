
public class queueusingArray {

    public static class queueA {

        int arr[] = new int[100];
        int r = 0;
        int f = 0;

        void add(int x) {
            if (r == 100) {
                return;
            }
            arr[r] = x;
            r++;
        }

        int remove() {
            if (f == 100) {
                return -1;
            }
            int a = f;
            f++;
            return arr[a];
        }

        int peek() {
            if (f == 100) {
                return -1;
            }
            return arr[f];
        }

        int size() {
            return r - f;
        }

        boolean isEmpty() {
            if (size() == 0) {
                return true;
            }
            return false;
        }

        void dis() {
            for (int i = f; i < r; i++) {
                System.out.println(arr[i]);

            }
        }
    }

    public static void main(String[] args) {
        queueA q = new queueA();
        q.add(5);
        q.add(10);
        q.add(15);
        System.out.println(q.size());
        q.dis();
        q.remove();
        System.out.println();
        q.dis();
        System.out.println(q.size());
    }

}
