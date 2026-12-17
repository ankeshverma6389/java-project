import java.util.Scanner;

public class transpose {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int i, j;
        int[][] arr1 = new int[2][2];
        int[][] arr2 = new int[2][2];
        for (i = 0; i < 2; i++) {
            for (j = 0; j < 2; j++) {
                arr1[i][j] = sc.nextInt();
            }
        }
        for (i = 0; i < 2; i++) {
            for (j = 0; j < 2; j++) {
                arr2[i][j] = arr1[j][i];
            }
        }
        for (i = 0; i < 2; i++) {
            for (j = 0; j < 2; j++) {
               System.out.print(arr2[i][j]+" ");
            }
            System.out.println();
        }
    }
}
