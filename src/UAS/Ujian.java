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
public class Ujian {
    private String namaUjianKemas;
    private double nilaiMatematikaKemas;
    private double nilaiBahasaIndonesiaKemas;
    private double nilaiSainsKemas;

    public Ujian(String namaUjianKemas, double nilaiMatematikaKemas, double nilaiBahasaIndonesiaKemas, double nilaiSainsKemas) {
        this.namaUjianKemas = namaUjianKemas;
        this.nilaiMatematikaKemas = nilaiMatematikaKemas;
        this.nilaiBahasaIndonesiaKemas = nilaiBahasaIndonesiaKemas;
        this.nilaiSainsKemas = nilaiSainsKemas;
    }

    public String getNamaUjian() {
        return namaUjianKemas;
    }

    public void setNamaUjian(String namaUjianKemas) {
        this.namaUjianKemas = namaUjianKemas;
    }

    public double getNilaiMatematika() {
        return nilaiMatematikaKemas;
    }

    public void setNilaiMatematika(double nilaiMatematikaKemas) {
        this.nilaiMatematikaKemas = nilaiMatematikaKemas;
    }

    public double getNilaibahasaIndonesia() {
        return nilaiBahasaIndonesiaKemas;
    }

    public void setNilaibahasaIndonesia(double nilaiBahasaIndonesiaKemas) {
        this.nilaiBahasaIndonesiaKemas = nilaiBahasaIndonesiaKemas;
    }

    public double getNilaisains() {
        return nilaiSainsKemas;
    }

    public void setNilaisains(double nilaiSainsKemas) {
        this.nilaiSainsKemas = nilaiSainsKemas;
    }
}
