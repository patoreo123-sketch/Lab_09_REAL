import java.util.Random;
import java.util.Scanner;

public class Main {

    public static void main(String[] args){
        Random rnd = new Random();
        Scanner in = new Scanner(System.in);
        int[] dataPoints = new int[100];
        int val1 = rnd.nextInt(100) + 1;
        int sum = 0;
        double average = 0;
        int count = 0;
        boolean valid = false;
        int min = dataPoints[0];
        int max = dataPoints[0];

        for(int i = 0; i < dataPoints.length; i++ ){
            dataPoints[i] = rnd.nextInt(100)+1;
        }
        for (int dataPoint : dataPoints) {
            System.out.print(dataPoint + " | ");
        }
        for (int dataPoint : dataPoints) {
            sum = sum + dataPoint;
        }
        average = ((double) sum / 100);

        System.out.println("\nThe sum of all the numbers combined is: " + sum);
        System.out.println("The average of all the numbers is: " + average);

        int search = SafeInput.getRangedInt(in, "Input a number between 1 - 100: ", 1, 100);

        for (int dataPoint : dataPoints) {
            if (dataPoint == search) {
                count++;
            }
        }
        System.out.println("Your number " + search + " appears " + count + " times");

        int search2 = SafeInput.getRangedInt(in, "Input a number between 1 - 100: ", 1, 100);

        for (int i = 0; i < dataPoints.length; i++) {
            if (dataPoints[i] == search2) {
                System.out.println("The number " + search2 + " was found in the array at index " + i);
                valid = true;
                break;
            }
        }
        if(!valid){
            System.out.println("The number that you choose was not in the array");
        }

        for (int i = 1; i < dataPoints.length; i++) {
            if (dataPoints[i] < min) {
                min = dataPoints[i];
            }
            if (dataPoints[i] > max) {
                max = dataPoints[i];
            }
        }
        System.out.println("Minimum value: " + min);
        System.out.println("Maximum value: " + max);

        double getAverage = SafeInput.getDouble(dataPoints);
        System.out.println("Average of dataPoints is: " + SafeInput.getDouble(dataPoints));
    }
}