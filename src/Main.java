import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);

        System.out.print("Nhap so luong phan tu cua mang: ");
        int size = Integer.parseInt(input.nextLine());
        int[] array = new int[size];

        for (int i = 0; i < size; i++) {
            System.out.printf("Phan tu thu %d: ", i);
            array[i] = Integer.parseInt(input.nextLine());
        }

        boolean swap;
        for (int i = 0; i < size - 1; i++) {
            swap = false;
            for (int j = 0; j < size - 1 - i; j++) {
                if (array[j] < array[j + 1]) {
                    int temp = array[j];
                    array[j] = array[j + 1];
                    array[j + 1] = temp;
                    swap = true;
                }
            }
            if (!swap) {break;}
        }

        System.out.println("Mang sau khi sap xep giam dan: ");
        for (int element : array) {
            System.out.print(element + " ");
        }
    }
}
