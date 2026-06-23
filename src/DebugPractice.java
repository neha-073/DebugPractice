public class DebugPractice {

        public static int findAverage(int[] arr, int size) {
            int sum = 0;

            for (int i = 0; i < size; i++) { // Bug 1
                sum += arr[i];
            }

            return sum / size; // Bug 2
        }

        public static void main(String[] args) {

            int[] numbers = {10, 20, 30, 40, 50};

            int average = findAverage(numbers, numbers.length);

            System.out.println("Average = " + average);

            int x = 10;
            int y = 0;

            int result = x / y; // Bug 3

            System.out.println("Result = " + result);

            int total= 0;

            for (int i = 1; i <= 5; i++) {
                total += i; // Bug 4
            }

            System.out.println("Total = " + total);

            String name = null;

            System.out.println(name.length()); // Bug 5
        }
    }

