import java.util.Arrays;

/*
შემოგდით დიდი ციფრი ინტეჯერების მასივის სახით. მასივი არ იწყება 0 ით.
დაუმატე ამ რიცხვს 1 და დააბრუნე ისევ მასივის სახით
მაგ: number=[1,2,3] result = [1,2,4]. 123+1 =124
 */

public class PlusOne {
    public int[] plusOne(int[] digits) {
        int n = digits.length;

        for (int i = n - 1; i >= 0; i--) {

            if (digits[i] < 9) {

                digits[i]++;
                return digits;
            } else {
                digits[i] = 0;
            }
        }

        int[] newDigits = new int[n + 1];

        newDigits[0] = 1;

        return newDigits;
    }

    public static void main(String[] args) {
        PlusOne solver = new PlusOne();

        int[] num1 = {1, 2, 3};
        System.out.println(Arrays.toString(solver.plusOne(num1)));

        int[] num2 = {4, 3, 2, 9};
        System.out.println(Arrays.toString(solver.plusOne(num2)));

        int[] num3 = {9, 9, 9};
        System.out.println(Arrays.toString(solver.plusOne(num3)));
    }
}
