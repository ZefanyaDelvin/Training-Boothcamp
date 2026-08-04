package MVC.view;

import MVC.controller.KaryawanController;
import MVC.model.Karyawan;

import java.util.List;
import java.util.Scanner;

public class KaryawanView {

    private KaryawanController controller;
    private Scanner scan = new Scanner(System.in);

    public KaryawanView(KaryawanController controller) {
        this.controller = controller;
    }

    public void showAllKaryawanList() {

        List<Karyawan> karyawanList = controller.getAllKaryawan();

        System.out.println("\n===== Daftar Karyawan =====");

        if (karyawanList.isEmpty()) {
            System.out.println("No Karyawan Available");
        } else {
            for (Karyawan k : karyawanList) {
                System.out.println("NIP  : " + k.getNip());
                System.out.println("Nama : " + k.getName());
                System.out.println("-------------------------");
            }
        }
    }

    public void addKaryawan() {

        System.out.println("\n===== Add Karyawan =====");

        System.out.print("Nama : ");
        String name = scan.nextLine();

        System.out.print("NIP  : ");
        String nip = scan.nextLine();

        controller.addKaryawan(new Karyawan(name, nip));

        System.out.println("Berhasil menambah karyawan.");
    }

    public void updateKaryawan() {

        System.out.println("\n===== Update Karyawan =====");

        System.out.print("Masukkan NIP : ");
        String nip = scan.nextLine();

        Karyawan karyawan = controller.searchKaryawanById(nip);

        if (karyawan == null) {
            System.out.println("Karyawan tidak ditemukan.");
            return;
        }

        System.out.print("Nama baru : ");
        String newName = scan.nextLine();

        controller.updateKaryawan(nip, newName);

        System.out.println("Data berhasil diupdate.");
    }

    public void deleteKaryawan() {

        System.out.println("\n===== Delete karyawan =====");

        System.out.print("Masukkan NIP : ");
        String nip = scan.nextLine();

        if (controller.deleteKaryawan(nip)) {
            System.out.println("Data berhasil dihapus.");
        } else {
            System.out.println("Karyawan tidak ditemukan.");
        }
    }
}