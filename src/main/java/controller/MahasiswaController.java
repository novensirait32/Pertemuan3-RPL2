package controller;

import java.util.List;
import javax.swing.JOptionPane;
import model.ModelMahasiswa;
import service.MahasiswaService;
import view.MahasiswaView;

public class MahasiswaController {

    private MahasiswaView view;
    private MahasiswaService service;
    private List<ModelMahasiswa> daftarMahasiswa;

    // Variabel penampung ID primary key database untuk proses Update
    private int selectedId = -1;

    public MahasiswaController(MahasiswaView view) {
        this.view = view;
        this.service = new MahasiswaService();
        initController();
        muatData(); // Mengambil data awal dari database MySQL
    }

    private void initController() {
        // Daftarkan aksi 3 tombol (Simpan, Ubah, Hapus)
        view.btnSimpan.addActionListener(e -> simpanMahasiswa());
        view.btnUbah.addActionListener(e -> ubahMahasiswa());
        view.btnHapus.addActionListener(e -> hapusMahasiswa());

        // Event saat baris di tabel diklik: ambil data dan simpan ID databasenya
        view.tblMahasiswa.getSelectionModel().addListSelectionListener(e -> {
            if (!e.getValueIsAdjusting()) {
                int selectedRow = view.tblMahasiswa.getSelectedRow();
                if (selectedRow != -1 && selectedRow < daftarMahasiswa.size()) {
                    ModelMahasiswa mhs = daftarMahasiswa.get(selectedRow);
                    selectedId = mhs.getId(); // Simpan ID database

                    view.txtNpm.setText(mhs.getNpm());
                    view.txtNama.setText(mhs.getNama());
                    view.txtKelas.setText(mhs.getKelas());
                }
            }
        });
    }

    // READ: Ambil dari MySQL via Hibernate
    private void muatData() {
        daftarMahasiswa = service.getAll();
        tampilkanData();
    }

    // CREATE: Simpan record baru ke MySQL
    private void simpanMahasiswa() {
        String npm = view.txtNpm.getText().trim();
        String nama = view.txtNama.getText().trim();
        String kelas = view.txtKelas.getText().trim();

        if (npm.isEmpty() || nama.isEmpty() || kelas.isEmpty()) {
            JOptionPane.showMessageDialog(view, "Semua data harus diisi!");
            return;
        }

        ModelMahasiswa mahasiswa = new ModelMahasiswa(npm, nama, kelas);
        service.simpan(mahasiswa);

        muatData();
        bersihkanForm();
        JOptionPane.showMessageDialog(view, "Data berhasil disimpan ke Database!");
    }

    // UPDATE: Perbarui data di MySQL berdasarkan selectedId
    private void ubahMahasiswa() {
        if (selectedId == -1) {
            JOptionPane.showMessageDialog(view, "Pilih baris pada tabel terlebih dahulu yang ingin diubah!");
            return;
        }

        String npm = view.txtNpm.getText().trim();
        String nama = view.txtNama.getText().trim();
        String kelas = view.txtKelas.getText().trim();

        if (npm.isEmpty() || nama.isEmpty() || kelas.isEmpty()) {
            JOptionPane.showMessageDialog(view, "Semua data harus diisi!");
            return;
        }

        ModelMahasiswa mahasiswa = new ModelMahasiswa(npm, nama, kelas);
        mahasiswa.setId(selectedId); // Pasang ID lama agar Hibernate mengenali barisnya

        service.update(mahasiswa);

        muatData();
        bersihkanForm();
        JOptionPane.showMessageDialog(view, "Data berhasil diperbarui di Database!");
    }

    // DELETE: Hapus dari MySQL berdasarkan ID
    private void hapusMahasiswa() {
        int selectedRow = view.tblMahasiswa.getSelectedRow();

        if (selectedRow == -1) {
            JOptionPane.showMessageDialog(view, "Pilih baris pada tabel yang ingin dihapus!");
            return;
        }

        ModelMahasiswa mhsDipilih = daftarMahasiswa.get(selectedRow);
        service.hapus(mhsDipilih.getId());

        muatData();
        bersihkanForm();
        JOptionPane.showMessageDialog(view, "Data berhasil dihapus dari Database!");
    }

    private void tampilkanData() {
        view.tableModel.setRowCount(0);
        for (ModelMahasiswa mhs : daftarMahasiswa) {
            view.tableModel.addRow(new Object[]{
                mhs.getNpm(),
                mhs.getNama(),
                mhs.getKelas()
            });
        }
    }

    private void bersihkanForm() {
        selectedId = -1;
        view.txtNpm.setText("");
        view.txtNama.setText("");
        view.txtKelas.setText("");
        view.tblMahasiswa.clearSelection();
    }
}
