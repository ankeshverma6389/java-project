import java.util.Scanner;

class binary {

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int i, left = 0, right, ans = -1, num;
        int[] arr = new int[10];
        System.out.println("enter the number you want to search");
        num = sc.nextInt();
        System.out.println("enter the element of array in sorted :");
        for (i = 0; i < 10; i++) {
            arr[i] = sc.nextInt();
        }
        right = arr.length - 1;
        while (left <= right) {
            int mid = (left + right) / 2;
            if (arr[mid] == num) {
                ans = mid;
                break;
            } else if (arr[mid] < num) {
                left = mid + 1;
            } else {
                right = mid - 1;
            }
        }
        if(ans!=-1){
            System.out.println("element is found at position"+ ans);
        }else{
            System.out.println("element is not present");
        }

    }
}
