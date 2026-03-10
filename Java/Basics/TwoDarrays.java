import java.util.Scanner;

public class TwoDarrays {
    public static void main(String[] args){
        Scanner in = new Scanner(System.in);
        System.out.println("Enter the Elements: ");
        int matrix[][] = new int[3][3];
        int i,j;
        for(i = 0; i < matrix.length; i++){
            for(j = 0; j < matrix[i].length; j++){
                matrix[i][j] = in.nextInt();
            }
        }
        System.out.println("The Matrix is");
         for(i = 0; i < matrix.length; i++){
            for(j = 0; j < matrix[i].length; j++){
                System.out.print(matrix[i][j] + " ");
            }
            System.out.println();
        }
    }
}