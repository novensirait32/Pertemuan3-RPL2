/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package app;

/**
 *
 * @author isi Noven_51423121
 */
import controller.MahasiswaController;
import view.MahasiswaView;

public class Main {
    public static void main(String[] args) {
        // Inisialisasi View
        MahasiswaView view = new MahasiswaView();
        
        // Inisialisasi Controller (menghubungkan View dengan Controller)
        MahasiswaController controller = new MahasiswaController(view);
        
        // Tampilkan Form GUI
        view.tampilkan();
    }
}
