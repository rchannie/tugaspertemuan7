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

public class StopWatch {
    private long startTime;
    private long endTime;

    public StopWatch() {
        this.startTime = System.currentTimeMillis();
    }

    public void start() {
        this.startTime = System.currentTimeMillis();
    }

    public void stop() {
        this.endTime = System.currentTimeMillis();
    }

    public long getElapsedTime() {
        return endTime - startTime;
    }
}