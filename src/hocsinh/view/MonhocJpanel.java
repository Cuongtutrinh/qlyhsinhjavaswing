/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/GUIForms/JPanel.java to edit this template
 */
package hocsinh.view;

import hocsinh.dao.qlymonhoc;
import java.sql.Connection;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.sql.Statement;
import java.text.ParseException;
import java.text.SimpleDateFormat;
import java.util.Date;
import javax.swing.JFrame;
import javax.swing.JOptionPane;
import javax.swing.SwingUtilities;
import javax.swing.table.DefaultTableColumnModel;
import javax.swing.table.DefaultTableModel;
import hocsinh.model.Monhoc;
import hocsinh.dao.DBConnect;
import hocsinh.model.Lophoc;
import java.util.ArrayList;
import java.util.List;
/**
 *
 * @author cuong
 */

public class MonhocJpanel extends javax.swing.JPanel {
     qlymonhoc qlmh = new qlymonhoc();
    /**
     * Creates new form MonhocJpanel
     */
    
    public MonhocJpanel() {
        initComponents();
        if (!testing) { // Chỉ gọi loadDataIntoTable nếu không phải kiểm thử
            loadDataIntoTable();
        }
         text_ma.setName("text_ma");
         text_ten.setName("text_ten");
         text_giaovien.setName("text_giaovien");
         btn_them.setName("btnThem");
         table_monhoc.setName("table_monhoc");
    }

    @SuppressWarnings("unchecked")
    // <editor-fold defaultstate="collapsed" desc="Generated Code">//GEN-BEGIN:initComponents
    private void initComponents() {

        jToolBar1 = new javax.swing.JToolBar();
        jPanel1 = new javax.swing.JPanel();
        btn_them = new javax.swing.JButton();
        jLabel1 = new javax.swing.JLabel();
        btn_sua = new javax.swing.JButton();
        jLabel2 = new javax.swing.JLabel();
        jLabel3 = new javax.swing.JLabel();
        text_ma = new javax.swing.JTextField();
        text_giaovien = new javax.swing.JTextField();
        text_ten = new javax.swing.JTextField();
        jLabel4 = new javax.swing.JLabel();
        btn_xoa = new javax.swing.JButton();
        btn_luu = new javax.swing.JButton();
        jScrollPane1 = new javax.swing.JScrollPane();
        table_monhoc = new javax.swing.JTable();
        btn_capnhat = new javax.swing.JButton();
        jLabel5 = new javax.swing.JLabel();
        txt_timkiem = new javax.swing.JTextField();
        jButton1 = new javax.swing.JButton();
        jButton2 = new javax.swing.JButton();

        jToolBar1.setRollover(true);

        btn_them.setFont(new java.awt.Font("Segoe UI", 1, 14)); // NOI18N
        btn_them.setText("Thêm");
        btn_them.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                btn_themActionPerformed(evt);
            }
        });

        jLabel1.setFont(new java.awt.Font("Segoe UI", 1, 14)); // NOI18N
        jLabel1.setText("Mã môn :");

        btn_sua.setFont(new java.awt.Font("Segoe UI", 1, 14)); // NOI18N
        btn_sua.setText("Sửa");
        btn_sua.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                btn_suaActionPerformed(evt);
            }
        });

        jLabel2.setFont(new java.awt.Font("Segoe UI", 1, 14)); // NOI18N
        jLabel2.setText("Tên môn :");

        jLabel3.setFont(new java.awt.Font("Segoe UI", 1, 14)); // NOI18N
        jLabel3.setText("Giáo viên :");

        text_ma.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                text_maActionPerformed(evt);
            }
        });

        jLabel4.setFont(new java.awt.Font("Segoe UI", 1, 24)); // NOI18N
        jLabel4.setText("Môn học");

        btn_xoa.setFont(new java.awt.Font("Segoe UI", 1, 14)); // NOI18N
        btn_xoa.setText("Xóa");
        btn_xoa.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                btn_xoaActionPerformed(evt);
            }
        });

        btn_luu.setFont(new java.awt.Font("Segoe UI", 1, 14)); // NOI18N
        btn_luu.setText("Lưu");
        btn_luu.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                btn_luuActionPerformed(evt);
            }
        });

        table_monhoc.setModel(new javax.swing.table.DefaultTableModel(
            new Object [][] {

            },
            new String [] {
                "MÃ MÔN", "TÊN MÔN HỌC", "GIÁO VIÊN"
            }
        ) {
            Class[] types = new Class [] {
                java.lang.String.class, java.lang.String.class, java.lang.String.class
            };

            public Class getColumnClass(int columnIndex) {
                return types [columnIndex];
            }

            @Override
            public boolean isCellEditable(int row, int column){
                return false;
            }
        });
        jScrollPane1.setViewportView(table_monhoc);

        btn_capnhat.setFont(new java.awt.Font("Segoe UI", 1, 14)); // NOI18N
        btn_capnhat.setText("Cập nhật");
        btn_capnhat.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                btn_capnhatActionPerformed(evt);
            }
        });

        jLabel5.setFont(new java.awt.Font("Segoe UI", 1, 14)); // NOI18N
        jLabel5.setText("Tìm kiếm");

        txt_timkiem.setFont(new java.awt.Font("Segoe UI", 1, 14)); // NOI18N
        txt_timkiem.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                txt_timkiemActionPerformed(evt);
            }
        });

        jButton1.setFont(new java.awt.Font("Segoe UI", 1, 14)); // NOI18N
        jButton1.setText("Hủy");
        jButton1.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                jButton1ActionPerformed(evt);
            }
        });

        jButton2.setFont(new java.awt.Font("Segoe UI", 1, 14)); // NOI18N
        jButton2.setText("Quay lại");
        jButton2.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                jButton2ActionPerformed(evt);
            }
        });

        javax.swing.GroupLayout jPanel1Layout = new javax.swing.GroupLayout(jPanel1);
        jPanel1.setLayout(jPanel1Layout);
        jPanel1Layout.setHorizontalGroup(
            jPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addComponent(jScrollPane1)
            .addGroup(javax.swing.GroupLayout.Alignment.TRAILING, jPanel1Layout.createSequentialGroup()
                .addGap(10, 10, 10)
                .addGroup(jPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addComponent(jLabel5)
                    .addComponent(jLabel1)
                    .addComponent(jLabel2))
                .addGroup(jPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addGroup(jPanel1Layout.createSequentialGroup()
                        .addGap(6, 6, 6)
                        .addGroup(jPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                            .addGroup(jPanel1Layout.createSequentialGroup()
                                .addComponent(txt_timkiem, javax.swing.GroupLayout.PREFERRED_SIZE, 202, javax.swing.GroupLayout.PREFERRED_SIZE)
                                .addGap(18, 18, 18)
                                .addGroup(jPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                                    .addGroup(jPanel1Layout.createSequentialGroup()
                                        .addComponent(jButton1)
                                        .addGap(82, 82, 82)
                                        .addComponent(jButton2))
                                    .addGroup(jPanel1Layout.createSequentialGroup()
                                        .addComponent(btn_luu)
                                        .addGap(32, 32, 32)
                                        .addComponent(btn_sua)
                                        .addGap(36, 36, 36)
                                        .addComponent(btn_capnhat)))
                                .addGap(0, 0, Short.MAX_VALUE))
                            .addGroup(jPanel1Layout.createSequentialGroup()
                                .addGroup(jPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                                    .addGroup(jPanel1Layout.createSequentialGroup()
                                        .addComponent(btn_them)
                                        .addGap(39, 39, 39)
                                        .addComponent(btn_xoa))
                                    .addGroup(jPanel1Layout.createSequentialGroup()
                                        .addGap(3, 3, 3)
                                        .addComponent(text_ma, javax.swing.GroupLayout.PREFERRED_SIZE, 212, javax.swing.GroupLayout.PREFERRED_SIZE)
                                        .addGap(100, 100, 100)
                                        .addComponent(jLabel3)))
                                .addGap(28, 28, 28)
                                .addComponent(text_giaovien, javax.swing.GroupLayout.PREFERRED_SIZE, 180, javax.swing.GroupLayout.PREFERRED_SIZE)
                                .addContainerGap(javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE))))
                    .addGroup(jPanel1Layout.createSequentialGroup()
                        .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                        .addComponent(text_ten, javax.swing.GroupLayout.PREFERRED_SIZE, 212, javax.swing.GroupLayout.PREFERRED_SIZE)
                        .addGap(0, 0, Short.MAX_VALUE))))
            .addGroup(jPanel1Layout.createSequentialGroup()
                .addGap(270, 270, 270)
                .addComponent(jLabel4)
                .addGap(270, 270, 270))
        );
        jPanel1Layout.setVerticalGroup(
            jPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(jPanel1Layout.createSequentialGroup()
                .addGap(20, 20, 20)
                .addComponent(jLabel4)
                .addGroup(jPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addGroup(jPanel1Layout.createSequentialGroup()
                        .addGap(18, 18, 18)
                        .addGroup(jPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                            .addComponent(jLabel1)
                            .addComponent(text_giaovien, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                            .addComponent(jLabel3)
                            .addComponent(text_ma, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)))
                    .addGroup(jPanel1Layout.createSequentialGroup()
                        .addGap(70, 70, 70)
                        .addGroup(jPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                            .addComponent(jLabel2)
                            .addComponent(text_ten, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE))))
                .addGap(37, 37, 37)
                .addGroup(jPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                    .addComponent(btn_them)
                    .addComponent(btn_xoa)
                    .addComponent(btn_luu)
                    .addComponent(btn_sua)
                    .addComponent(btn_capnhat))
                .addGap(18, 18, 18)
                .addGroup(jPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                    .addComponent(txt_timkiem, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addComponent(jLabel5)
                    .addComponent(jButton1, javax.swing.GroupLayout.PREFERRED_SIZE, 17, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addComponent(jButton2, javax.swing.GroupLayout.PREFERRED_SIZE, 19, javax.swing.GroupLayout.PREFERRED_SIZE))
                .addGap(18, 18, 18)
                .addComponent(jScrollPane1, javax.swing.GroupLayout.DEFAULT_SIZE, 262, Short.MAX_VALUE))
        );

        javax.swing.GroupLayout layout = new javax.swing.GroupLayout(this);
        this.setLayout(layout);
        layout.setHorizontalGroup(
            layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addComponent(jPanel1, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
        );
        layout.setVerticalGroup(
            layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addComponent(jPanel1, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
        );
    }// </editor-fold>//GEN-END:initComponents

    private void btn_suaActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btn_suaActionPerformed
     int selectedRow = table_monhoc.getSelectedRow();
    
    // Kiểm tra xem người dùng đã chọn hàng chưa
    if (selectedRow == -1) {
        // JOptionPane.showMessageDialog(this, "Vui lòng chọn môn học muốn sửa!");
        System.out.println("Vui lòng chọn môn học muốn sửa!");
        return;
    }
    
    // Lấy mã từ hàng đã chọn
    String mamon = (String) table_monhoc.getValueAt(selectedRow, 0);
    
    // Điền thông tin từ bảng vào các trường nhập liệu
    text_ma.setText(mamon);
    text_ten.setText((String) table_monhoc.getValueAt(selectedRow, 1));
    text_giaovien.setText(String.valueOf(table_monhoc.getValueAt(selectedRow, 2)));
          
    }//GEN-LAST:event_btn_suaActionPerformed
public void reset(){
    text_ma.setText("");
    text_ten.setText("");
    text_giaovien.setText("");
}
public Monhoc them(){
    Monhoc mh=new Monhoc();
      // Lấy giá trị từ các trường nhập
    String mamon = text_ma.getText().trim();
    String tenmon = text_ten.getText().trim();
    String giaovien = text_giaovien.getText().trim();

    // Kiểm tra giáo viên có phải là chữ hay không
    if (!giaovien.matches("[\\p{L} ]+")) { // \\p{L} để kiểm tra các ký tự chữ
        // JOptionPane.showMessageDialog(null, "Tên giáo viên chỉ được chứa chữ cái.");
        System.out.println("Tên giáo viên chỉ được chứa chữ cái.");
        return null;
    }
    // Gán các giá trị vào đối tượng Monhoc
    mh.setMamon(mamon);
    mh.setTen_mon_hoc(tenmon);
    mh.setGiao_vien(giaovien);

    return mh;
}
    private void btn_themActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btn_themActionPerformed
        // TODO add your handling code here:
      Monhoc mh = them();
    if (mh == null) {
        // Nếu dữ liệu không hợp lệ, dừng và không thực hiện thêm vào bảng
        return;
    }
      if (qlmh.isMonExists(mh.getMamon())) {
           JOptionPane.showMessageDialog(null, "Mã môn học đã tồn tại. Vui lòng chỉnh sửa lại.", "Cảnh báo", JOptionPane.OK_OPTION);
            return ; // Hoặc có thể yêu cầu người dùng nhập lại thông tin
        }
    // Lấy model của bảng để thêm một dòng mới
    DefaultTableModel model = (DefaultTableModel) table_monhoc.getModel();
    // Thêm dữ liệu vào bảng
    model.addRow(new Object[]{
        mh.getMamon(),
        mh.getTen_mon_hoc(),
        mh.getGiao_vien()
    });
    
    // Reset các trường đầu vào
    reset();
    }//GEN-LAST:event_btn_themActionPerformed

    private void btn_luuActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btn_luuActionPerformed
        // TODO add your handling code here:
        DefaultTableModel model = (DefaultTableModel) table_monhoc.getModel();
    int rowCount = model.getRowCount();
    

    // Lưu từng hàng vào cơ sở dữ liệu
    for (int i = 0; i < rowCount; i++) {
        String mamon = (String) model.getValueAt(i, 0);
        String ten_mon_hoc = (String) model.getValueAt(i, 1);
        String giao_vien = (String) model.getValueAt(i, 2);

        // Tạo đối tượng Hocsinh
        Monhoc mh=new  Monhoc();
        mh.setMamon(mamon);
        mh.setTen_mon_hoc(ten_mon_hoc);
        mh.setGiao_vien(giao_vien); // Chuyển đổi số điện thoại về kiểu int

        // Kiểm tra sinh viên có tồn tại không
        if (qlmh.isMonExists(mamon)) {
            qlmh.up(mh); // Cập nhật thông tin sinh viên
        } else {
            qlmh.add(mh); // Thêm mới sinh viên
        }
    }

     JOptionPane.showMessageDialog(this, "Đã lưu thông tin môn học!");
    }//GEN-LAST:event_btn_luuActionPerformed

    private void btn_xoaActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btn_xoaActionPerformed
        // TODO add your handling code here:
        int selectedRow = table_monhoc.getSelectedRow();
    
    // Kiểm tra xem người dùng đã chọn hàng chưa
    if (selectedRow == -1) {
        // JOptionPane.showMessageDialog(this, "Vui lòng chọn môn học muốn xóa!");
        System.out.println("Vui lòng chọn môn học muốn xóa!");
        return;
    }
    
    // Lấy mã học sinh từ hàng đã chọn
    String mamon = (String) table_monhoc.getValueAt(selectedRow, 0);
    
     //Xác nhận xóa
    int confirm = JOptionPane.showConfirmDialog(this, "Bạn có chắc chắn muốn xóa môn học này?", "Xác nhận xóa", JOptionPane.YES_NO_OPTION);
    if (confirm != JOptionPane.YES_OPTION) {
        return; // Hủy thao tác nếu chọn "No"
    }
    
    // Gọi hàm xóa trong lớp qlyhsinh
    if (qlmh.xoa(mamon)>0) {
        // Xóa thành công
        JOptionPane.showMessageDialog(this, "Đã xóa môn học thành công!");
       
        // Xóa hàng khỏi bảng
        DefaultTableModel model = (DefaultTableModel) table_monhoc.getModel();
        model.removeRow(selectedRow);
    } else {
        // Nếu không thành công
         JOptionPane.showMessageDialog(this, "Không thể xóa môn học này!");
    }
    }//GEN-LAST:event_btn_xoaActionPerformed

    private void btn_capnhatActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btn_capnhatActionPerformed
        // TODO add your handling code here:
              // Lấy chỉ số của hàng được chọn trong bảng
    int selectedRow = table_monhoc.getSelectedRow();
    
    // Kiểm tra xem người dùng đã chọn hàng chưa
    if (selectedRow == -1) {
        JOptionPane.showMessageDialog(this, "Vui lòng chọn mon học muốn cập nhật!");
        return;
    }
    
    // Lấy thông tin từ các trường nhập liệu
    String mamon = text_ma.getText().trim();
    String ten_mon_hoc = text_ten.getText().trim();
    String giao_vien = text_giaovien.getText().trim();
    
    
    // Tạo đối tượng Lophoc với thông tin mới
    Monhoc lh = new Monhoc();
    lh.setMamon(mamon);
    lh.setTen_mon_hoc(ten_mon_hoc);

    lh.setGiao_vien(giao_vien);
    
    // Cập nhật thông tin lớp học trong cơ sở dữ liệu
    if (qlmh.updateClass(lh)){ 
        // Cập nhật thông tin trên bảng
        table_monhoc.setValueAt(mamon, selectedRow, 0);
        table_monhoc.setValueAt(ten_mon_hoc, selectedRow, 1);
        table_monhoc.setValueAt(giao_vien, selectedRow, 2);
        
        JOptionPane.showMessageDialog(this, "Cập nhật lớp học thành công!");
        
        // Reset các trường đầu vào
        reset();
    } else {
         JOptionPane.showMessageDialog(this, "Không thể cập nhật lớp học này!");
    }
    }//GEN-LAST:event_btn_capnhatActionPerformed

    private void jButton2ActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_jButton2ActionPerformed
        // TODO add your handling code here:
            MainJFrame mainJFrame = new MainJFrame();
         // Lấy JFrame chứa JPanel hiện tại
        JFrame mainframe = (JFrame) SwingUtilities.getWindowAncestor(this);
        // Đặt nội dung của JFrame thành MainJFrame
        mainframe.setContentPane(mainJFrame.getContentPane());

        // Cập nhật lại giao diện
        mainframe.revalidate();
        mainframe.repaint();
    }//GEN-LAST:event_jButton2ActionPerformed

    private void txt_timkiemActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_txt_timkiemActionPerformed
        // TODO add your handling code here:
             String searchQuery = txt_timkiem.getText().trim().toLowerCase(); // Lấy giá trị tìm kiếm và chuyển thành chữ thường
    DefaultTableModel model = (DefaultTableModel) table_monhoc.getModel();
    
    // Làm mới bảng
    model.setRowCount(0); 

    try {
        Connection conn = DBConnect.getDBConnect();
        String query = "SELECT * FROM Monhoc"; // Câu lệnh SQL để lấy tất cả dữ liệu
        Statement stmt = conn.createStatement();
        ResultSet rs = stmt.executeQuery(query);
        
        // Duyệt qua các dòng dữ liệu và kiểm tra khớp với giá trị tìm kiếm
        while (rs.next()) {
            String mamon = rs.getString("mamon");
            String ten_mon_hoc = rs.getString("ten_mon_hoc");
        //    String phong = rs.getString("phong");
            String giao_vien = rs.getString("giao_vien");
            
            // Kiểm tra nếu tên lớp hoặc mã lớp có chứa giá trị tìm kiếm
            if (ten_mon_hoc.toLowerCase().contains(searchQuery) || mamon.toLowerCase().contains(searchQuery)
                    ||giao_vien.toLowerCase().contains(searchQuery)) {
                model.addRow(new Object[]{mamon, ten_mon_hoc, giao_vien});
            }
        }
        
        rs.close();
        stmt.close();
        conn.close();
        
        if (model.getRowCount() == 0) {
          // JOptionPane.showMessageDialog(this, "Không tìm thấy kết quả nào!");
          System.out.println("Không tìm thấy kết quả nào!");
        }
    } catch (SQLException e) {
        e.printStackTrace();
    }
    }//GEN-LAST:event_txt_timkiemActionPerformed

    private void jButton1ActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_jButton1ActionPerformed
        // TODO add your handling code here:
              txt_timkiem.setText("");
    
    // Nạp lại toàn bộ dữ liệu vào bảng
        loadDataIntoTable();
    }//GEN-LAST:event_jButton1ActionPerformed

    private void text_maActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_text_maActionPerformed
        // TODO add your handling code here:
    }//GEN-LAST:event_text_maActionPerformed
private void loadDataIntoTable() {
 DefaultTableModel model = (DefaultTableModel) table_monhoc.getModel();
        model.setRowCount(0);

        try {
            Connection conn = DBConnect.getDBConnect();
            String query = "SELECT * FROM Monhoc";
            Statement stmt = conn.createStatement();
            ResultSet rs = stmt.executeQuery(query);

            while (rs.next()) {
                String col1 = rs.getString("mamon");
                String col2 = rs.getString("ten_mon_hoc");
                String col3 = rs.getString("giao_vien");

                model.addRow(new Object[]{col1, col2, col3,});
            }

            rs.close();
            stmt.close();
            conn.close();
        } catch (SQLException e) {
            e.printStackTrace();
        }
}

public String getTextMa() {
    return text_ma.getText();
}

public void setTextMa(String text) {
    text_ma.setText(text);
}

public String getTextTen() {
    return text_ten.getText();
}

public void setTextTen(String text) {
    text_ten.setText(text);
}

public String getTextgiaovien() {
    return text_giaovien.getText();
}

public void setTextgiaovien(String text) {
    text_giaovien.setText(text);
}
private boolean testing = false;

public void setTesting(boolean testing) {
    this.testing = testing;
}
public void clearTable() {
    DefaultTableModel model = (DefaultTableModel) table_monhoc.getModel();
    model.setRowCount(0);
}
    // Getter cho bảng hoặc table model
public DefaultTableModel getTableModel() {
        return (DefaultTableModel) table_monhoc.getModel();
}

    // Variables declaration - do not modify//GEN-BEGIN:variables
    private javax.swing.JButton btn_capnhat;
    private javax.swing.JButton btn_luu;
    private javax.swing.JButton btn_sua;
    private javax.swing.JButton btn_them;
    private javax.swing.JButton btn_xoa;
    private javax.swing.JButton jButton1;
    private javax.swing.JButton jButton2;
    private javax.swing.JLabel jLabel1;
    private javax.swing.JLabel jLabel2;
    private javax.swing.JLabel jLabel3;
    private javax.swing.JLabel jLabel4;
    private javax.swing.JLabel jLabel5;
    private javax.swing.JPanel jPanel1;
    private javax.swing.JScrollPane jScrollPane1;
    private javax.swing.JToolBar jToolBar1;
    private javax.swing.JTable table_monhoc;
    private javax.swing.JTextField text_giaovien;
    private javax.swing.JTextField text_ma;
    private javax.swing.JTextField text_ten;
    private javax.swing.JTextField txt_timkiem;
    // End of variables declaration//GEN-END:variables
}
