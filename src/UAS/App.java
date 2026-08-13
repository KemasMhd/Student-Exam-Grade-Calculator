/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package UAS;
import java.util.Scanner;
/**
 *
 * @author Lenovo
 */
public class App {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        System.out.print("Masukkan nama ujian: ");
        String namaUjianKemas = scanner.nextLine();

        System.out.print("Masukkan nilai Matematika: ");
        double nilaiNilaimatematikaKemas = scanner.nextDouble();

        System.out.print("Masukkan nilai Bahasa Indonesia: ");
        double nilaiNilaibahasaIndonesiaKemas = scanner.nextDouble();

        System.out.print("Masukkan nilai Sains: ");
        double nilaiNilaisainsKemas = scanner.nextDouble();
        
        Ujian ujian = new Ujian(namaUjianKemas, nilaiNilaimatematikaKemas, nilaiNilaibahasaIndonesiaKemas, nilaiNilaisainsKemas);
        PenghitungNilai penghitungNilaiKemas = new PenghitungNilai(ujian);
        
        System.out.println("==========================================");
        System.out.println("Nama Ujian: " + ujian.getNamaUjian());
        System.out.println("Nilai Matematika: " + ujian.getNilaiMatematika());
        System.out.println("Nilai Bahasa Indonesia: " + ujian.getNilaibahasaIndonesia());
        System.out.println("Nilai Sains: " + ujian.getNilaisains());
        System.out.println("Rata-Rata Nilai: " + penghitungNilaiKemas.hitungRataRataNilai());
        System.out.println("Hasil Kelulusan: " + penghitungNilaiKemas.getHasilKelulusan());
        scanner.close();
    }
}
