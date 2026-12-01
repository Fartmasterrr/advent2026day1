import java.io.File;                  // Import the File class
import java.io.FileNotFoundException; // Import this class to handle errors
import java.util.Scanner;             // Import the Scanner class to read text files

class main {
    public static void main(String[] args)
    {
        File myObj = new File("input.txt");
        try(Scanner scanner = new Scanner(myObj)) {
            int[] ids = new int[1000];

            while(scanner.hasNext()) {
                int input = Integer.valueOf(scanner.nextLine());

                //System.out.println(input);

                ids[input]++;
            }

            int[] bestIDs = {0,0,0};
            int[] bestIDFrequency = {0,0,0};

            for(int i = 0; i < ids.length; i++) {
                //System.out.println(i);
                if(ids[i] > bestIDFrequency[0]) {
                    bestIDs[2] = bestIDs[1];
                    bestIDFrequency[2] = bestIDFrequency[1];

                    bestIDs[1] = bestIDs[0];
                    bestIDFrequency[1] = bestIDFrequency[0];

                    bestIDs[0] = i;
                    bestIDFrequency[0] = ids[i];
                } else if(ids[i] > bestIDFrequency[1]) {
                    bestIDs[2] = bestIDs[1];
                    bestIDFrequency[2] = bestIDFrequency[1];

                    bestIDs[1] = i;
                    bestIDFrequency[1] = ids[i];

                } else if(ids[i] > bestIDFrequency[2]) {
                    bestIDs[2] = i;
                    bestIDFrequency[2] = ids[i];
                } 

                System.out.print("Best IDs: ");
                for(int id : bestIDs) {
                    System.out.print(id + ", ");
                }
                System.out.print("\n");

                System.out.print("Best ID Frequencies: ");
                for(int id : bestIDFrequency) {
                    System.out.print(id + ", ");
                }
                System.out.print("\n");
            }

            System.out.print("Best IDs: ");
            for(int id : bestIDs) {
                System.out.print(id + ", ");
            }
            System.out.print("\n");

            System.out.print("Best ID Frequencies: ");
            for(int id : bestIDFrequency) {
                System.out.print(id + ", ");
            }
            System.out.print("\n");

            System.out.println("IDs multiplied together: " + (bestIDs[0] * bestIDs[1] * bestIDs[2]));
        } catch (Exception e) {
            System.out.println("DIDNT WORK" + e);
        }
    }
}