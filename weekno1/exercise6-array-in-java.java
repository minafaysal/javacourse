public class CodingExercise6_Arrays {
    public static void main(String[] args) {
        int[] numbers = {45, 22, 89, 16, 90, 33};
        int smallest = numbers[0];
        int largest = numbers[0];

        for (int number : numbers) {
            if (number < smallest) {
                smallest = number;
            }
            if (number > largest) {
                largest = number;
            }
        }

        System.out.println("Smallest: " + smallest);
        System.out.println("Largest: " + largest);
    }
}