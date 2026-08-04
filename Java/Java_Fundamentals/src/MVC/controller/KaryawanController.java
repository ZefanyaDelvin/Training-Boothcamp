package MVC.controller;

import MVC.model.Karyawan;

import java.util.ArrayList;
import java.util.List;
import java.util.Objects;

public class KaryawanController {

    private List<Karyawan> karyawanList = new ArrayList<>();

    public List<Karyawan> getAllKaryawan() {
        return karyawanList;
    }

    public void addKaryawan(Karyawan karyawan) {
        karyawanList.add(karyawan);
    }

    public Karyawan searchKaryawanById(String nip) {
        for (Karyawan k : karyawanList) {
            if (Objects.equals(k.getNip(), nip)) {
                return k;
            }
        }
        return null;
    }

    public boolean updateKaryawan(String nip, String newName) {
        Karyawan karyawan = searchKaryawanById(nip);

        if (karyawan != null) {
            karyawan.setName(newName);
            return true;
        }

        return false;
    }

    public boolean deleteKaryawan(String nip) {
        Karyawan karyawan = searchKaryawanById(nip);

        if (karyawan != null) {
            karyawanList.remove(karyawan);
            return true;
        }

        return false;
    }
}