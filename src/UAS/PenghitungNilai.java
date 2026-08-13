/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package UAS;

/**
 *
 * @author Lenovo
 */
public class PenghitungNilai {
    private Ujian ujian;

    public PenghitungNilai(Ujian ujian) {
        this.ujian = ujian;
    }

    public Ujian getUjian() {
        return ujian;
    }

    public void setUjian(Ujian ujian) {
        this.ujian = ujian;
    }

    public double hitungRataRataNilai() {
        double totalNilai = ujian.getNilaiMatematika() + ujian.getNilaibahasaIndonesia() + ujian.getNilaisains();
        double rataRataNilai = totalNilai / 3;
        return rataRataNilai;
    }

    public String getHasilKelulusan() {
        double rataRataNilai = hitungRataRataNilai();
        if (rataRataNilai >= 75) {
            return "Selamat Anda Lulus";
        } else {
            return "Maaf Anda Tidak Lulus";
        }
    }
}
