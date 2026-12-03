package service;

import dao.MahasiswaDAO;
import model.ModelMahasiswa;
import java.util.List;

public class MahasiswaService {

    private MahasiswaDAO mahasiswaDAO;

    public MahasiswaService() {
        this.mahasiswaDAO = new MahasiswaDAO();
    }

    public void simpan(ModelMahasiswa mahasiswa) {
        mahasiswaDAO.simpan(mahasiswa);
    }

    public List<ModelMahasiswa> getAll() {
        return mahasiswaDAO.getAll();
    }

    // --- TAMBAHAN DI DOKUMENTASI P4 ---
    public void update(ModelMahasiswa mahasiswa) {
        mahasiswaDAO.update(mahasiswa);
    }

    public void hapus(int id) {
        mahasiswaDAO.hapus(id);
    }
}
