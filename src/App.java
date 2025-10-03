import java.util.Random;

public class App {
    public static void main(String[] args) {
        try {
            System.out.println(3317 % 5);
            System.out.println(3317 % 7);
            System.out.println(3317 % 11);

            Random rand = new Random();

            int n = 3; // розмірність матриці

            if (n <= 0) {
                throw new IllegalArgumentException("Розмірність матриці має бути більшою за 0");
            }

            float[][] A = new float[n][n];
            float[][] B = new float[n][n];
            float[][] C = new float[n][n];

            System.out.println("\nМатриця A");
            for (float[] A1 : A) {
                for (int k = 0; k < A1.length; k++) {
                    A1[k] = rand.nextFloat(100);
                    System.out.print(A1[k] + " ");
                }
                System.out.println("");
            }

            System.out.println("\nМатриця B");
            for (float[] B1 : B) {
                for (int k = 0; k < B1.length; k++) {
                    B1[k] = rand.nextFloat(100);
                    System.out.print(B1[k] + " ");
                }
                System.out.println("");
            }

            // Додавання матриць
            System.out.println("\nМатриця C");
            for (int i = 0; i < C.length; i++) {
                for (int k = 0; k < C[i].length; k++) {
                    C[i][k] = A[i][k] + B[i][k];
                    System.out.print(C[i][k] + " ");
                }
                System.out.println("");
            }

            // Завдання
            float Sum = 0, max, min;
            System.out.print("\nSum - ");

            for (int j = 0; j < C[0].length; j++) {
                max = C[0][j];
                min = C[0][j];
                for (int i = 1; i < C.length; i++) {
                    if (C[i][j] > max) {
                        max = C[i][j];
                    }
                    if (C[i][j] < min) {
                        min = C[i][j];
                    }
                }
                if ((j + 1) % 2 == 0) {
                    Sum += max;
                } else {
                    Sum += min;
                }
            }

            System.out.print(Sum);

        } catch (NegativeArraySizeException e) {
            System.out.println("Помилка: розмірність матриці не може бути від'ємною!");
        } catch (ArrayIndexOutOfBoundsException e) {
            System.out.println("Помилка: вихід за межі масиву (можливо, n=0 або матриця неправильна).");
        } catch (IllegalArgumentException e) {
            System.out.println("Помилка: " + e.getMessage());
        } catch (Exception e) {
            System.out.println("Непередбачена помилка: " + e);
        }
    }
}
