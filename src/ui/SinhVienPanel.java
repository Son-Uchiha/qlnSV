package ui;

import dao.SinhVienDAO;
import model.SinhVien;

import javax.swing.*;
import javax.swing.table.DefaultTableModel;
import java.awt.BorderLayout;
import java.awt.GridLayout;
import java.util.List; // ✅ dùng rõ java.util.List

public class SinhVienPanel extends JPanel {
    private DefaultTableModel model = new DefaultTableModel(new String[] { "Mã SV", "Họ tên", "Điện thoại", "Lớp" },
            0) {
        public boolean isCellEditable(int r, int c) {
            return false;
        }
    };
    private JTable table = new JTable(model);
    private JTextField txtHoTen = new JTextField();
    private JTextField txtDT = new JTextField();
    private JTextField txtLop = new JTextField();
    private JTextField txtSearch = new JTextField();

    public SinhVienPanel() {
        setLayout(new BorderLayout(8, 8));
        add(new JScrollPane(table), BorderLayout.CENTER);

        JPanel form = new JPanel(new GridLayout(2, 4, 6, 6));
        form.setBorder(BorderFactory.createTitledBorder("Nhập / Sửa Sinh viên"));
        form.add(new JLabel("Họ tên"));
        form.add(txtHoTen);
        form.add(new JLabel("Điện thoại"));
        form.add(txtDT);
        form.add(new JLabel("Lớp"));
        form.add(txtLop);
        JButton btnAdd = new JButton("Thêm");
        JButton btnUpdate = new JButton("Sửa theo dòng đã chọn");
        form.add(btnAdd);
        form.add(btnUpdate);
        add(form, BorderLayout.SOUTH);

        JPanel north = new JPanel(new BorderLayout());
        JPanel search = new JPanel(new BorderLayout(6, 6));
        search.add(new JLabel("Tìm theo tên:"), BorderLayout.WEST);
        search.add(txtSearch, BorderLayout.CENTER);
        JButton btnFind = new JButton("Tìm");
        search.add(btnFind, BorderLayout.EAST);
        north.add(search, BorderLayout.EAST);
        add(north, BorderLayout.NORTH);

        btnAdd.addActionListener(e -> {
            SinhVien sv = new SinhVien(0, txtHoTen.getText(), txtDT.getText(), txtLop.getText());
            SinhVienDAO.insert(sv);
            load();
        });
        btnUpdate.addActionListener(e -> {
            int r = table.getSelectedRow();
            if (r < 0) {
                JOptionPane.showMessageDialog(this, "Chọn 1 dòng để sửa");
                return;
            }
            int id = (int) model.getValueAt(r, 0);
            SinhVien sv = new SinhVien(id, txtHoTen.getText(), txtDT.getText(), txtLop.getText());
            SinhVienDAO.update(sv);
            load();
        });
        btnFind.addActionListener(e -> {
            fill(SinhVienDAO.searchByName(txtSearch.getText()));
        });
        table.getSelectionModel().addListSelectionListener(e -> {
            int r = table.getSelectedRow();
            if (r >= 0) {
                txtHoTen.setText(model.getValueAt(r, 1).toString());
                txtDT.setText(model.getValueAt(r, 2).toString());
                txtLop.setText(model.getValueAt(r, 3).toString());
            }
        });

        load();
    }

    private void load() {
        fill(SinhVienDAO.findAll());
    }

    private void fill(List<SinhVien> list) {
        model.setRowCount(0);
        for (SinhVien sv : list)
            model.addRow(new Object[] { sv.getMaSV(), sv.getHoTen(), sv.getDienThoai(), sv.getLop() });
    }
}