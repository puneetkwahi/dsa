package recursion;

public class BasicRecursion {
    //print n to 1
    static void recurse(int n) {
        if (n == 1) {
            System.out.println(n);
            return;
        }
        System.out.println(n);
        recurse(n - 1);

    }

    public static void main(String[] args) {
        recurse(5);
    }
}
