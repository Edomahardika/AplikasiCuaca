/**
 *
 * @author Muhammad Maulana 2310010375
 */

import java.util.ArrayList;
import javax.swing.JOptionPane;
import javax.swing.table.DefaultTableModel;
import org.json.JSONObject;
import org.json.JSONArray;

public class FormCuaca extends javax.swing.JFrame {
    
    private DefaultTableModel model;
    private ArrayList<String> daftarFavorit = new ArrayList<>();

    /**
     * Creates new form FormCuaca
     */
    public FormCuaca() {
        initComponents();
     javax.swing.ImageIcon bg = new javax.swing.ImageIcon(getClass().getResource("/gambar/default.png"));
    java.awt.Image scaled = bg.getImage().getScaledInstance(
    lblBackground.getWidth(), lblBackground.getHeight(),
    java.awt.Image.SCALE_SMOOTH
);
lblBackground.setIcon(new javax.swing.ImageIcon(scaled));


        // Inisialisasi tabel
        model = new DefaultTableModel();
        model.addColumn("Kota");
        model.addColumn("Kondisi");
        model.addColumn("Suhu (°C)");
        tblDataCuaca.setModel(model);
    }
    // 🔹 Method untuk ubah background gambar di pnlBackground
private void ubahBackground(String path) {
    try {
        javax.swing.ImageIcon icon = new javax.swing.ImageIcon(getClass().getResource(path));

        // ⚠️ Jangan di-scale untuk GIF supaya animasinya jalan
        lblBackground.setIcon(icon);
        lblBackground.setText(""); // pastikan teks label tidak tampil di atas GIF
        lblBackground.repaint();

    } catch (Exception e) {
        e.printStackTrace();
        javax.swing.JOptionPane.showMessageDialog(this, "Gagal memuat background: " + path);
    }
}
    
    // Simpan daftar favorit ke file
private void simpanFavoritKeFile() {
    try (java.io.FileWriter writer = new java.io.FileWriter("favorit.txt")) {
        for (String kota : daftarFavorit) {
            writer.write(kota + "\n");
        }
    } catch (Exception e) {
        e.printStackTrace();
    }
}

// Muat daftar favorit dari file
private void muatFavoritDariFile() {
    try (java.io.BufferedReader reader = new java.io.BufferedReader(new java.io.FileReader("favorit.txt"))) {
        String kota;
        daftarFavorit.clear();
        cmbFavorit.removeAllItems();
        while ((kota = reader.readLine()) != null) {
            daftarFavorit.add(kota);
            cmbFavorit.addItem(kota);
        }
    } catch (Exception e) {
        // abaikan jika file belum ada
    }
}

    

    @SuppressWarnings("unchecked")
    // <editor-fold defaultstate="collapsed" desc="Generated Code">//GEN-BEGIN:initComponents
    private void initComponents() {

        jPanel1 = new javax.swing.JPanel();
        lblTitle = new javax.swing.JLabel();
        pnlBackground = new javax.swing.JPanel();
        txtKota = new javax.swing.JTextField();
        cmbFavorit = new javax.swing.JComboBox<>();
        btnCek = new javax.swing.JButton();
        btnSimpanFavorit = new javax.swing.JButton();
        lblGambar = new javax.swing.JLabel();
        lblHasil = new javax.swing.JLabel();
        btnMuatData = new javax.swing.JButton();
        btnSimpanCSV = new javax.swing.JButton();
        jScrollPane1 = new javax.swing.JScrollPane();
        tblDataCuaca = new javax.swing.JTable();
        lblBackground = new javax.swing.JLabel();

        setDefaultCloseOperation(javax.swing.WindowConstants.EXIT_ON_CLOSE);

        jPanel1.setBackground(new java.awt.Color(51, 255, 51));

        lblTitle.setFont(new java.awt.Font("Tahoma", 1, 18)); // NOI18N
        lblTitle.setText("Aplikasi Cek Cuaca");
        jPanel1.add(lblTitle);

        getContentPane().add(jPanel1, java.awt.BorderLayout.PAGE_START);

        pnlBackground.setBackground(new java.awt.Color(204, 255, 204));

        cmbFavorit.addItemListener(new java.awt.event.ItemListener() {
            public void itemStateChanged(java.awt.event.ItemEvent evt) {
                cmbFavoritItemStateChanged(evt);
            }
        });

        btnCek.setText("Cek Cuaca");
        btnCek.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                btnCekActionPerformed(evt);
            }
        });

        btnSimpanFavorit.setText("Tambah ke Favorit");
        btnSimpanFavorit.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                btnSimpanFavoritActionPerformed(evt);
            }
        });

        lblGambar.setFont(new java.awt.Font("Segoe UI", 0, 36)); // NOI18N

        lblHasil.setFont(new java.awt.Font("Tahoma", 0, 12)); // NOI18N
        lblHasil.setCursor(new java.awt.Cursor(java.awt.Cursor.DEFAULT_CURSOR));

        btnMuatData.setText("Muat Data");
        btnMuatData.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                btnMuatDataActionPerformed(evt);
            }
        });

        btnSimpanCSV.setText("Simpan ke CSV");
        btnSimpanCSV.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                btnSimpanCSVActionPerformed(evt);
            }
        });

        tblDataCuaca.setModel(new javax.swing.table.DefaultTableModel(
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
        jScrollPane1.setViewportView(tblDataCuaca);

        javax.swing.GroupLayout pnlBackgroundLayout = new javax.swing.GroupLayout(pnlBackground);
        pnlBackground.setLayout(pnlBackgroundLayout);
        pnlBackgroundLayout.setHorizontalGroup(
            pnlBackgroundLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(pnlBackgroundLayout.createSequentialGroup()
                .addGap(35, 35, 35)
                .addComponent(cmbFavorit, javax.swing.GroupLayout.PREFERRED_SIZE, 150, javax.swing.GroupLayout.PREFERRED_SIZE))
            .addGroup(pnlBackgroundLayout.createSequentialGroup()
                .addGap(43, 43, 43)
                .addComponent(lblHasil, javax.swing.GroupLayout.PREFERRED_SIZE, 329, javax.swing.GroupLayout.PREFERRED_SIZE))
            .addGroup(pnlBackgroundLayout.createSequentialGroup()
                .addGap(35, 35, 35)
                .addComponent(txtKota, javax.swing.GroupLayout.PREFERRED_SIZE, 150, javax.swing.GroupLayout.PREFERRED_SIZE))
            .addGroup(pnlBackgroundLayout.createSequentialGroup()
                .addGap(263, 263, 263)
                .addComponent(btnSimpanCSV))
            .addGroup(pnlBackgroundLayout.createSequentialGroup()
                .addGap(21, 21, 21)
                .addComponent(jScrollPane1, javax.swing.GroupLayout.PREFERRED_SIZE, 378, javax.swing.GroupLayout.PREFERRED_SIZE))
            .addGroup(pnlBackgroundLayout.createSequentialGroup()
                .addGap(111, 111, 111)
                .addComponent(lblGambar, javax.swing.GroupLayout.PREFERRED_SIZE, 194, javax.swing.GroupLayout.PREFERRED_SIZE))
            .addGroup(pnlBackgroundLayout.createSequentialGroup()
                .addGap(244, 244, 244)
                .addComponent(btnSimpanFavorit))
            .addGroup(pnlBackgroundLayout.createSequentialGroup()
                .addGap(35, 35, 35)
                .addComponent(btnMuatData, javax.swing.GroupLayout.PREFERRED_SIZE, 113, javax.swing.GroupLayout.PREFERRED_SIZE))
            .addGroup(pnlBackgroundLayout.createSequentialGroup()
                .addGap(244, 244, 244)
                .addComponent(btnCek, javax.swing.GroupLayout.PREFERRED_SIZE, 124, javax.swing.GroupLayout.PREFERRED_SIZE))
            .addComponent(lblBackground, javax.swing.GroupLayout.PREFERRED_SIZE, 440, javax.swing.GroupLayout.PREFERRED_SIZE)
        );
        pnlBackgroundLayout.setVerticalGroup(
            pnlBackgroundLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(pnlBackgroundLayout.createSequentialGroup()
                .addGap(76, 76, 76)
                .addComponent(cmbFavorit, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addGap(135, 135, 135)
                .addComponent(lblHasil, javax.swing.GroupLayout.PREFERRED_SIZE, 27, javax.swing.GroupLayout.PREFERRED_SIZE))
            .addGroup(pnlBackgroundLayout.createSequentialGroup()
                .addGap(37, 37, 37)
                .addComponent(txtKota, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE))
            .addGroup(pnlBackgroundLayout.createSequentialGroup()
                .addGap(288, 288, 288)
                .addComponent(btnSimpanCSV))
            .addGroup(pnlBackgroundLayout.createSequentialGroup()
                .addGap(327, 327, 327)
                .addComponent(jScrollPane1, javax.swing.GroupLayout.PREFERRED_SIZE, 202, javax.swing.GroupLayout.PREFERRED_SIZE))
            .addGroup(pnlBackgroundLayout.createSequentialGroup()
                .addGap(109, 109, 109)
                .addComponent(lblGambar, javax.swing.GroupLayout.PREFERRED_SIZE, 122, javax.swing.GroupLayout.PREFERRED_SIZE))
            .addGroup(pnlBackgroundLayout.createSequentialGroup()
                .addGap(76, 76, 76)
                .addComponent(btnSimpanFavorit))
            .addGroup(pnlBackgroundLayout.createSequentialGroup()
                .addGap(288, 288, 288)
                .addComponent(btnMuatData))
            .addGroup(pnlBackgroundLayout.createSequentialGroup()
                .addGap(37, 37, 37)
                .addComponent(btnCek))
            .addComponent(lblBackground, javax.swing.GroupLayout.PREFERRED_SIZE, 570, javax.swing.GroupLayout.PREFERRED_SIZE)
        );

        getContentPane().add(pnlBackground, java.awt.BorderLayout.CENTER);

        pack();
    }// </editor-fold>//GEN-END:initComponents
    
    private void cmbFavoritItemStateChanged(java.awt.event.ItemEvent evt) {//GEN-FIRST:event_cmbFavoritItemStateChanged
        // TODO add your handling code here:
        if (evt.getStateChange() == java.awt.event.ItemEvent.SELECTED) {
            txtKota.setText((String) cmbFavorit.getSelectedItem());
        }
    }//GEN-LAST:event_cmbFavoritItemStateChanged

    private void btnCekActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnCekActionPerformed
        // TODO add your handling code here:
                                             
    try {
        String apiKey = "7d08727fdfdeadc02bc53d8f9c607437";
        String kota = txtKota.getText().trim();

        if (kota.isEmpty()) {
            javax.swing.JOptionPane.showMessageDialog(this, "Masukkan nama kota terlebih dahulu!");
            return;
        }

        String urlStr = "https://api.openweathermap.org/data/2.5/weather?q="
                + kota + "&appid=" + apiKey + "&units=metric";

        java.net.URL url = new java.net.URL(urlStr);
        java.net.HttpURLConnection conn = (java.net.HttpURLConnection) url.openConnection();
        conn.setRequestMethod("GET");

        java.io.BufferedReader in = new java.io.BufferedReader(
                new java.io.InputStreamReader(conn.getInputStream()));
        String inputLine;
        StringBuilder content = new StringBuilder();
        while ((inputLine = in.readLine()) != null) {
            content.append(inputLine);
        }
        in.close();
        conn.disconnect();

        org.json.JSONObject json = new org.json.JSONObject(content.toString());
        org.json.JSONObject main = json.getJSONObject("main");
        org.json.JSONArray weatherArray = json.getJSONArray("weather");
        org.json.JSONObject weather = weatherArray.getJSONObject(0);

        int kode = weather.getInt("id");
        String deskripsi = weather.getString("description");
        double suhu = main.getDouble("temp");

        String kondisi;
        String ikon = "/gambar/default.png";

        if (kode >= 200 && kode <= 232) {
            kondisi = "Badai Petir";
            ikon = "/gambar/petir.png";           
        } else if (kode >= 300 && kode <= 321) {
            kondisi = "Gerimis";
            ikon = "/gambar/gerimis.png";
        } else if (kode >= 500 && kode <= 531) {
            kondisi = "Hujan";
            ikon = "/gambar/hujan.png";
        } else if (kode >= 600 && kode <= 622) {
            kondisi = "Salju";
            ikon = "/gambar/salju.png";
        } else if (kode >= 701 && kode <= 781) {
            kondisi = "Kabut/Angin";
            ikon = "/gambar/kabut.png";
        } else if (kode == 800) {
            kondisi = "Cerah";
            ikon = "/gambar/cerah.png";
        } else if (kode >= 801 && kode <= 804) {
            kondisi = "Berawan";
            ikon = "/gambar/berawan.png";
        } else if (kode == 781) {
            kondisi = "Tornado";
            ikon = "/gambar/tornado.png";
        } else {
            kondisi = "Tidak diketahui";
        }
        // 🔹 Ubah background sesuai kondisi
switch (kondisi) {
    case "Cerah":
        ubahBackground("/background/cerah.png");
        break;
    case "Hujan":
        ubahBackground("/background/hujan.gif");
        break;
    case "Badai Petir":
        ubahBackground("/background/petir.gif");
        break;
    case "Berawan":
        ubahBackground("/background/berawan.gif");
        break;
    case "Kabut/Angin":
        ubahBackground("/background/berangin.png");
        break;
    case "Salju":
        ubahBackground("/background/salju.gif");
        break;
    default:
        ubahBackground("/background/default.gif");
        break;
}


        lblHasil.setText("Cuaca di " + kota + " : " 
                + kondisi + " - " + deskripsi + " (" + suhu + "°C)");
        lblGambar.setIcon(new javax.swing.ImageIcon(getClass().getResource(ikon)));

        // Tambahkan ke tabel
        model.addRow(new Object[]{kota, kondisi, suhu});

    } catch (Exception e) {
        e.printStackTrace();
        javax.swing.JOptionPane.showMessageDialog(this, "Gagal mengambil data cuaca. Pastikan koneksi internet aktif!");
    }
    }//GEN-LAST:event_btnCekActionPerformed

    private void btnSimpanFavoritActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnSimpanFavoritActionPerformed
        // TODO add your handling code here:
          String kota = txtKota.getText().trim();
    if (!kota.isEmpty() && !daftarFavorit.contains(kota)) {
        daftarFavorit.add(kota);
        cmbFavorit.addItem(kota);
        simpanFavoritKeFile(); // ✅ simpan ke file juga
        JOptionPane.showMessageDialog(this, "Kota " + kota + " ditambahkan ke favorit!");
    } else {
        JOptionPane.showMessageDialog(this, "Kota kosong atau sudah ada di favorit.");
    }
    }//GEN-LAST:event_btnSimpanFavoritActionPerformed

    private void btnMuatDataActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnMuatDataActionPerformed
        // TODO add your handling code here:
        try {
            java.io.BufferedReader reader = new java.io.BufferedReader(
                    new java.io.FileReader("data_cuaca.csv"));
            String line;
            model.setRowCount(0);
            while ((line = reader.readLine()) != null) {
                String[] data = line.split(",");
                if (data.length >= 3)
                    model.addRow(new Object[]{data[0], data[1], Double.parseDouble(data[2])});
            }
            reader.close();
            JOptionPane.showMessageDialog(this, "Data berhasil dimuat!");
        } catch (Exception e) {
            JOptionPane.showMessageDialog(this, "Gagal memuat data!");
        }
        muatFavoritDariFile(); // ✅ tampilkan favorit juga setelah memuat data

    }//GEN-LAST:event_btnMuatDataActionPerformed

    private void btnSimpanCSVActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnSimpanCSVActionPerformed
        // TODO add your handling code here:
        try {
            java.io.FileWriter writer = new java.io.FileWriter("data_cuaca.csv");
            for (int i = 0; i < model.getRowCount(); i++) {
                for (int j = 0; j < model.getColumnCount(); j++) {
                    writer.write(model.getValueAt(i, j).toString());
                    if (j < model.getColumnCount() - 1) writer.write(",");
                }
                writer.write("\n");
            }
            writer.close();
            JOptionPane.showMessageDialog(this, "Data berhasil disimpan ke data_cuaca.csv");
        } catch (Exception e) {
            JOptionPane.showMessageDialog(this, "Gagal menyimpan CSV!");
        }
    }//GEN-LAST:event_btnSimpanCSVActionPerformed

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
            java.util.logging.Logger.getLogger(FormCuaca.class.getName()).log(java.util.logging.Level.SEVERE, null, ex);
        } catch (InstantiationException ex) {
            java.util.logging.Logger.getLogger(FormCuaca.class.getName()).log(java.util.logging.Level.SEVERE, null, ex);
        } catch (IllegalAccessException ex) {
            java.util.logging.Logger.getLogger(FormCuaca.class.getName()).log(java.util.logging.Level.SEVERE, null, ex);
        } catch (javax.swing.UnsupportedLookAndFeelException ex) {
            java.util.logging.Logger.getLogger(FormCuaca.class.getName()).log(java.util.logging.Level.SEVERE, null, ex);
        }
        //</editor-fold>

        /* Create and display the form */
        java.awt.EventQueue.invokeLater(new Runnable() {
            public void run() {
                new FormCuaca().setVisible(true);
            }
        });
    }

    // Variables declaration - do not modify//GEN-BEGIN:variables
    private javax.swing.JButton btnCek;
    private javax.swing.JButton btnMuatData;
    private javax.swing.JButton btnSimpanCSV;
    private javax.swing.JButton btnSimpanFavorit;
    private javax.swing.JComboBox<String> cmbFavorit;
    private javax.swing.JPanel jPanel1;
    private javax.swing.JScrollPane jScrollPane1;
    private javax.swing.JLabel lblBackground;
    private javax.swing.JLabel lblGambar;
    private javax.swing.JLabel lblHasil;
    private javax.swing.JLabel lblTitle;
    private javax.swing.JPanel pnlBackground;
    private javax.swing.JTable tblDataCuaca;
    private javax.swing.JTextField txtKota;
    // End of variables declaration//GEN-END:variables
}
