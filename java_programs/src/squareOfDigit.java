import java.util.HashSet;

public class squareOfDigit {
    public static int squareOfDigit(int num) {
        int sum = 0;
        while(num != 0) {
            int lastDigit = num % 10;
            sum += lastDigit * lastDigit;
            num /= 10;
        }
        return  sum;
    }
    public static int check(int n) {
        HashSet<Integer> set = new HashSet<>();
        int count = 1;
        int square = squareOfDigit(n);
        while (square != n) {
            if(set.contains(square)) {
                return -1;
            }
            set.add(square);
            square = squareOfDigit(square);
            count++;
        }

        return count;
    }
    public static void main (String[] args) {
        int n = 14;

        System.out.println(check(n));
    }
}
