/*
Rancang Class bernama StopWatch. Class berisi:
1) Atribut private startTime dan endTime dengan get method (Konsep
Encapsulation).
2) Konstruktor tanpa argumen (kosong) yang menginisialisasi startTime dengan waktu
saat ini.
3) Sebuah metode bernama start() yang me-reset startTime ke waktu saat ini.
4) Metode bernama stop() yang menyetel endTime ke waktu saat ini.
5) Metode bernama getElapsedTime() yang mengembalikan waktu yang telah berlalu
untuk stopwatch dalam milidetik.
Tulis program uji yang mengukur waktu eksekusi pengurutan 100.000 angka menggunakan
selection sort.
 */

public class Main {
    public static void main(String[] args) {
        int[] numbers = new int[100000];
        for (int i = 0; i < numbers.length; i++) {
            numbers[i] = (int) (Math.random() * 100000);
        }

        StopWatch stopWatch = new StopWatch();
        stopWatch.start();
        selectionSort(numbers);
        stopWatch.stop();

        System.out.println("Waktu eksekusi pengurutan: " + stopWatch.getElapsedTime() + " milidetik");
    }

    public static void selectionSort(int[] arr) {
        for (int i = 0; i < arr.length - 1; i++) {
            int minIndex = i;
            for (int j = i + 1; j < arr.length; j++) {
                if (arr[j] < arr[minIndex]) {
                    minIndex = j;
                }
            }
           
            int temp = arr[i];
            arr[i] = arr[minIndex];
            arr[minIndex] = temp;
        }
    }
}
