import java.util.*;

class Main {

    public static void sortAr(int [] numbers){
        for (int i = 0; i < numbers.length; i++) {
            for (int j = i+1; j < numbers.length; j++) {
                if (numbers[i]>numbers[j]) {
                    int tempNum = numbers[i];
                    numbers[i]=numbers[j];
                    numbers[j] = tempNum;
                }
            }
        }
    }
    public static int[] extendAR(int[] numbers, int num) {
        int[] tempAr = new int[numbers.length + 1];
        for (int i = 0; i < numbers.length; i++) {
            tempAr[i] = numbers[i];
            // System.out.println(numbers);
        }
        tempAr[tempAr.length - 1] = num;
        return tempAr;
    }

    public static void main(String[] args) {
        int[] numbers = new int[0];
        // System.out.println("Hello, World!");
        Scanner input = new Scanner(System.in);
        while (true) {
            System.out.print("Input a positive integer (press -1 to terminate) : ");
            int num = input.nextInt();
            // System.out.println(num);
            if (num == -1) {
                break;
            } else if (num <= 0) {
                System.out.println("Invalid Input enter Correct one....");
            }else{
                boolean duplicate = false;
                for (int i : numbers) {
                    if (i == num) {
                        duplicate = true;
                        break;
                    }
                }
                if (duplicate) {
                    System.out.println("Duplicate Number!");
                }else{
                    numbers = extendAR(numbers, num);
                }
            }
        }
        sortAr(numbers);
        System.out.println("--------------------------------------------------------------------------------");
        System.out.println("                         Print Sorted Results");
        System.out.println("--------------------------------------------------------------------------------");
        for (int digit = 2; digit <= 6; digit++) {
            System.out.print(digit + " digits - ");
            for (int num : numbers) {
                if (String.valueOf(num).length() == digit) {
                    System.out.print(num + " ");
                }
            }
            System.out.println();
        }
        System.out.println("--------------------------------------------------------------------------------");
    }
}
