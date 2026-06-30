package kelas;
import java.sql.Connection;
import java.sql.PreparedStatement;
import java.text.SimpleDateFormat;
import javax.swing.JOptionPane;
import koneksi.koneksi; // Memanggil class koneksi yang baru dibuat
import java.sql.Statement;
import java.sql.ResultSet;
import javax.swing.table.DefaultTableModel;
import javax.swing.event.TableModelEvent;
import javax.swing.event.TableModelListener;
/**
 *
 * @author icaag
 */
public class tambah_kelas extends javax.swing.JFrame {

    // Deklarasi model tabel secara global agar bisa dimanipulasi oleh fungsi CRUD
    private DefaultTableModel modelTabel;
    private boolean isUpdating = false;

    /**
     * Creates new form tambah_kelas
     */
    public tambah_kelas() {
        initComponents();
        
        // Mengatur kolom tabel sesuai data Kelas
        String[] judulKolom = {"Nama Kelas", "Jadwal", "Pengajar"};
        modelTabel = new DefaultTableModel(judulKolom, 0) {
            // Memastikan sel tabel dapat diedit dengan klik ganda (Double Click)
            @Override
            public boolean isCellEditable(int row, int column) {
                return true; 
            }
        };
        jTable1.setModel(modelTabel);
        
        // Memuat data dari database ke tabel saat aplikasi pertama kali dibuka
        tampilDataKeTabel();
        
        // Listener untuk mendeteksi perubahan data saat user mengedit langsung di tabel
        modelTabel.addTableModelListener(new TableModelListener() {
            @Override
            public void tableChanged(TableModelEvent e) {
                // Hanya memproses jika ada perubahan data pada baris (UPDATE)
                if (e.getType() == TableModelEvent.UPDATE && !isUpdating) {
                    int baris = e.getFirstRow();
                    int kolom = e.getColumn();
                    
                    if (baris != -1 && kolom != -1) {
                        String nilaiBaru = modelTabel.getValueAt(baris, kolom).toString().trim();
                        
                        // Validasi: Jika user mengosongkan teks saat mengedit tabel
                        if (nilaiBaru.isEmpty()) {
                            isUpdating = true; // Set flag aktif
                            JOptionPane.showMessageDialog(null, 
                                "Proses Edit Gagal!\nData di dalam tabel tidak boleh diubah menjadi kosong.", 
                                "Kesalahan Validasi", 
                                JOptionPane.ERROR_MESSAGE);
                            
                            // Kembalikan ke teks strip atau nilai default sementara agar tidak kosong
                            modelTabel.setValueAt("-", baris, kolom);
                            isUpdating = false; // Reset flag
                        } else {
                            // UPDATE KE DATABASE
                            try {
                                // Mengambil data nama_kelas pada kolom pertama sebagai identifier (kunci pencarian)
                                String namaKelasKey = modelTabel.getValueAt(baris, 0).toString();
                                String kolomDb = "";
                                
                                // Menentukan kolom database berdasarkan kolom tabel yang diedit
                                if (kolom == 0) kolomDb = "nama_kelas";
                                else if (kolom == 1) kolomDb = "jadwal";
                                else if (kolom == 2) kolomDb = "pengajar";
                                
                                Connection conn = koneksi.koneksi();
                                String sql = "UPDATE kelas SET " + kolomDb + " = ? WHERE nama_kelas = ?";
                                PreparedStatement pst = conn.prepareStatement(sql);
                                pst.setString(1, nilaiBaru);
                                pst.setString(2, namaKelasKey);
                                
                                pst.executeUpdate();
                                
                                JOptionPane.showMessageDialog(null, 
                                    "Data pada baris ke-" + (baris + 1) + " berhasil diperbarui di database!", 
                                    "Informasi Sukses", 
                                    JOptionPane.INFORMATION_MESSAGE);
                                    
                            } catch (Exception ex) {
                                JOptionPane.showMessageDialog(null, "Gagal memperbarui ke database: " + ex.getMessage(), "Error", JOptionPane.ERROR_MESSAGE);
                                // Refresh tabel untuk mengembalikan data asli jika gagal ke DB
                                tampilDataKeTabel();
                            }
                        }
                    }
                }
            }
        });
        
        // Membersihkan text field bawaan saat aplikasi pertama kali dibuka
        jTextField1.setText("");
        jTextField2.setText("");
    }

    // Fungsi tambahan untuk mengambil data dari database MySQL dan menampilkannya di JTable
    private void tampilDataKeTabel() {
        // Mengaktifkan flag agar listener tidak bentrok saat proses clear/load data
        isUpdating = true; 
        modelTabel.setRowCount(0); // Bersihkan isi tabel lama
        try {
            Connection conn = koneksi.koneksi();
            Statement st = conn.createStatement();
            String sql = "SELECT * FROM kelas";
            ResultSet rs = st.executeQuery(sql);
            
            while(rs.next()) {
                Object[] data = {
                    rs.getString("nama_kelas"),
                    rs.getString("jadwal"),
                    rs.getString("pengajar")
                };
                modelTabel.addRow(data);
            }
        } catch (Exception e) {
            JOptionPane.showMessageDialog(this, "Gagal memuat data dari database: " + e.getMessage(), "Error", JOptionPane.ERROR_MESSAGE);
        }
        isUpdating = false; // Matikan kembali flag
    }
    /**
     * This method is called from within the constructor to initialize the form.
     * WARNING: Do NOT modify this code. The content of this method is always
     * regenerated by the Form Editor.
     */
    @SuppressWarnings("unchecked")
    // <editor-fold defaultstate="collapsed" desc="Generated Code">//GEN-BEGIN:initComponents
    private void initComponents() {

        jLabel1 = new javax.swing.JLabel();
        jLabel2 = new javax.swing.JLabel();
        jLabel3 = new javax.swing.JLabel();
        jLabel4 = new javax.swing.JLabel();
        jTextField1 = new javax.swing.JTextField();
        jComboBox1 = new javax.swing.JComboBox<>();
        jTextField2 = new javax.swing.JTextField();
        Hapus = new javax.swing.JButton();
        Simpan = new javax.swing.JButton();
        jScrollPane1 = new javax.swing.JScrollPane();
        jTable1 = new javax.swing.JTable();

        setDefaultCloseOperation(javax.swing.WindowConstants.EXIT_ON_CLOSE);

        jLabel1.setFont(new java.awt.Font("Segoe UI", 1, 14)); // NOI18N
        jLabel1.setText("Kelas");

        jLabel2.setText("Nama Kelas");

        jLabel3.setText("Jadwal");

        jLabel4.setText("Pengajar");

        jTextField1.setText("jTextField1");
        jTextField1.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                jTextField1ActionPerformed(evt);
            }
        });

        jComboBox1.setModel(new javax.swing.DefaultComboBoxModel<>(new String[] { "07.00 - 08.30", "08.30 - 10.00", "10.00 - 11.30", "12.30 - 14.00", "14.00 - 15.30" }));
        jComboBox1.setSelectedIndex(-1);
        jComboBox1.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                jComboBox1ActionPerformed(evt);
            }
        });

        jTextField2.setText("jTextField2");
        jTextField2.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                jTextField2ActionPerformed(evt);
            }
        });

        Hapus.setText("Hapus");
        Hapus.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                HapusActionPerformed(evt);
            }
        });

        Simpan.setText("Simpan");
        Simpan.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                SimpanActionPerformed(evt);
            }
        });

        jTable1.setModel(new javax.swing.table.DefaultTableModel(
            new Object [][] {
                {null, null, null, null},
                {null, null, null, null},
                {null, null, null, null},
                {null, null, null, null}
            },
            new String [] {
                "Title 1", "Title 2", "Title 3", "Title 4"
            }
        ));
        jTable1.addMouseListener(new java.awt.event.MouseAdapter() {
            public void mouseClicked(java.awt.event.MouseEvent evt) {
                jTable1MouseClicked(evt);
            }
        });
        jScrollPane1.setViewportView(jTable1);

        javax.swing.GroupLayout layout = new javax.swing.GroupLayout(getContentPane());
        getContentPane().setLayout(layout);
        layout.setHorizontalGroup(
            layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(javax.swing.GroupLayout.Alignment.TRAILING, layout.createSequentialGroup()
                .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.TRAILING)
                    .addGroup(javax.swing.GroupLayout.Alignment.LEADING, layout.createSequentialGroup()
                        .addGap(171, 171, 171)
                        .addComponent(jLabel1)
                        .addGap(0, 0, Short.MAX_VALUE))
                    .addGroup(javax.swing.GroupLayout.Alignment.LEADING, layout.createSequentialGroup()
                        .addGap(24, 24, 24)
                        .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                            .addComponent(jLabel2)
                            .addComponent(jLabel3)
                            .addComponent(jLabel4))
                        .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                        .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING, false)
                            .addComponent(jTextField1)
                            .addComponent(jComboBox1, 0, 231, Short.MAX_VALUE)
                            .addComponent(jTextField2)))
                    .addGroup(layout.createSequentialGroup()
                        .addGap(0, 19, Short.MAX_VALUE)
                        .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.TRAILING)
                            .addComponent(jScrollPane1, javax.swing.GroupLayout.PREFERRED_SIZE, 346, javax.swing.GroupLayout.PREFERRED_SIZE)
                            .addGroup(layout.createSequentialGroup()
                                .addComponent(Simpan)
                                .addGap(18, 18, 18)
                                .addComponent(Hapus)))))
                .addGap(35, 35, 35))
        );
        layout.setVerticalGroup(
            layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(layout.createSequentialGroup()
                .addContainerGap()
                .addComponent(jLabel1)
                .addGap(18, 18, 18)
                .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                    .addComponent(jLabel2)
                    .addComponent(jTextField1, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE))
                .addGap(18, 18, 18)
                .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                    .addComponent(jLabel3)
                    .addComponent(jComboBox1, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE))
                .addGap(18, 18, 18)
                .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                    .addComponent(jLabel4)
                    .addComponent(jTextField2, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE))
                .addGap(31, 31, 31)
                .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                    .addComponent(Hapus)
                    .addComponent(Simpan))
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                .addComponent(jScrollPane1, javax.swing.GroupLayout.PREFERRED_SIZE, 199, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addGap(26, 26, 26))
        );

        pack();
    }// </editor-fold>//GEN-END:initComponents

    private void jTable1MouseClicked(java.awt.event.MouseEvent evt) {//GEN-FIRST:event_jTable1MouseClicked
        // TODO add your handling code here:
        int barisTerpilih = jTable1.getSelectedRow();
        if (barisTerpilih != -1) {
            jTextField1.setText(modelTabel.getValueAt(barisTerpilih, 0).toString());
            jComboBox1.setSelectedItem(modelTabel.getValueAt(barisTerpilih, 1).toString());
            jTextField2.setText(modelTabel.getValueAt(barisTerpilih, 2).toString());
        }
    }//GEN-LAST:event_jTable1MouseClicked

    private void jTextField2ActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_jTextField2ActionPerformed
        // TODO add your handling code here:
    }//GEN-LAST:event_jTextField2ActionPerformed

    private void jComboBox1ActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_jComboBox1ActionPerformed
        // TODO add your handling code here:
    }//GEN-LAST:event_jComboBox1ActionPerformed

    private void jTextField1ActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_jTextField1ActionPerformed
        // TODO add your handling code here:
    }//GEN-LAST:event_jTextField1ActionPerformed

    private void SimpanActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_SimpanActionPerformed
        // TODO add your handling code here:
            String namaKelas = jTextField1.getText().trim();
            String jadwal = (jComboBox1.getSelectedItem() != null) ? jComboBox1.getSelectedItem().toString() : "";
            String pengajar = jTextField2.getText().trim();

            // Validasi input kosong
            if (namaKelas.isEmpty() || jadwal.isEmpty() || pengajar.isEmpty()) {
                JOptionPane.showMessageDialog(this, 
                    "Proses Penyimpanan Gagal!\nPastikan kolom Nama Kelas, Jadwal, dan Pengajar tidak kosong.", 
                    "Kesalahan Validasi", 
                    JOptionPane.ERROR_MESSAGE);
            } else {
                try {
                    // 1. Simpan ke database terlebih dahulu
                    Connection conn = koneksi.koneksi();
                    String sql = "INSERT INTO kelas (nama_kelas, jadwal, pengajar) VALUES (?, ?, ?)";
                    PreparedStatement pst = conn.prepareStatement(sql);
                    pst.setString(1, namaKelas);
                    pst.setString(2, jadwal);
                    pst.setString(3, pengajar);
                    pst.executeUpdate();

                    // 2. Refresh tabel dari database agar data terbaru muncul seketika
                    tampilDataKeTabel();

                    JOptionPane.showMessageDialog(this, 
                        "Proses Penyimpanan Berhasil!\nData kelas baru telah disimpan ke database.", 
                        "Informasi Sukses", 
                        JOptionPane.INFORMATION_MESSAGE);

                    bersihkanForm();
                } catch (Exception e) {
                    JOptionPane.showMessageDialog(this, 
                        "Proses Penyimpanan Gagal!\nKesalahan sistem: " + e.getMessage(), 
                        "Kesalahan Sistem", 
                        JOptionPane.ERROR_MESSAGE);
                }
        }
    }//GEN-LAST:event_SimpanActionPerformed

    private void HapusActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_HapusActionPerformed
        // TODO add your handling code here:
        int barisTerpilih = jTable1.getSelectedRow();
        
        if (barisTerpilih == -1) {
            JOptionPane.showMessageDialog(this, 
                "Pilih baris pada tabel terlebih dahulu untuk menghapus data!", 
                "Peringatan", 
                JOptionPane.WARNING_MESSAGE);
        } else {
            String namaKelasKey = modelTabel.getValueAt(barisTerpilih, 0).toString();
            
            int konfirmasi = JOptionPane.showConfirmDialog(this, 
                "Apakah Anda yakin ingin menghapus kelas '" + namaKelasKey + "'?", 
                "Konfirmasi Hapus", 
                JOptionPane.YES_NO_OPTION);
            
            if (konfirmasi == JOptionPane.YES_OPTION) {
                try {
                    // 1. Hapus data dari database
                    Connection conn = koneksi.koneksi();
                    String sql = "DELETE FROM kelas WHERE nama_kelas = ?";
                    PreparedStatement pst = conn.prepareStatement(sql);
                    pst.setString(1, namaKelasKey);
                    pst.executeUpdate();
                    
                    // 2. Refresh tampilan tabel setelah dihapus
                    tampilDataKeTabel();
                    
                    JOptionPane.showMessageDialog(this, 
                        "Data berhasil dihapus dari database dan tabel.", 
                        "Informasi", 
                        JOptionPane.INFORMATION_MESSAGE);
                    
                    bersihkanForm();
                } catch (Exception e) {
                    JOptionPane.showMessageDialog(this, "Gagal menghapus data: " + e.getMessage(), "Error", JOptionPane.ERROR_MESSAGE);
                }
            }
        }
    }//GEN-LAST:event_HapusActionPerformed

    private void bersihkanForm() {
        jTextField1.setText("");
        jComboBox1.setSelectedIndex(-1);
        jTextField2.setText("");
        jTextField1.requestFocus();
    }
    /**
     * @param args the command line arguments
     */
    public static void main(String args[]) {
        /* Set the Nimbus look and feel */
        //<editor-fold defaultstate="collapsed" desc=" Look and feel setting code (optional) ">
        /* If Nimbus (introduced in Java SE 6) is not available, stay with the default look and feel.
         * For details see http://download.oracle.com/javase/tutorial/uiswing/lookandfeel/plaf.html 
         */
        try {
            for (javax.swing.UIManager.LookAndFeelInfo info : javax.swing.UIManager.getInstalledLookAndFeels()) {
                if ("Nimbus".equals(info.getName())) {
                    javax.swing.UIManager.setLookAndFeel(info.getClassName());
                    break;
                }
            }
        } catch (ClassNotFoundException ex) {
            java.util.logging.Logger.getLogger(tambah_kelas.class.getName()).log(java.util.logging.Level.SEVERE, null, ex);
        } catch (InstantiationException ex) {
            java.util.logging.Logger.getLogger(tambah_kelas.class.getName()).log(java.util.logging.Level.SEVERE, null, ex);
        } catch (IllegalAccessException ex) {
            java.util.logging.Logger.getLogger(tambah_kelas.class.getName()).log(java.util.logging.Level.SEVERE, null, ex);
        } catch (javax.swing.UnsupportedLookAndFeelException ex) {
            java.util.logging.Logger.getLogger(tambah_kelas.class.getName()).log(java.util.logging.Level.SEVERE, null, ex);
        }
        //</editor-fold>

        /* Create and display the form */
        java.awt.EventQueue.invokeLater(new Runnable() {
            public void run() {
                new tambah_kelas().setVisible(true);
            }
        });
    }

    // Variables declaration - do not modify//GEN-BEGIN:variables
    private javax.swing.JButton Hapus;
    private javax.swing.JButton Simpan;
    private javax.swing.JComboBox<String> jComboBox1;
    private javax.swing.JLabel jLabel1;
    private javax.swing.JLabel jLabel2;
    private javax.swing.JLabel jLabel3;
    private javax.swing.JLabel jLabel4;
    private javax.swing.JScrollPane jScrollPane1;
    private javax.swing.JTable jTable1;
    private javax.swing.JTextField jTextField1;
    private javax.swing.JTextField jTextField2;
    // End of variables declaration//GEN-END:variables
}
