package ui;

import dao.PhanCongDAO;
import dao.SinhVienDAO;
import dao.BaiTapNhomDAO;
import model.SinhVien;
import model.BaiTapNhom;
import model.PhanCong;

import javax.swing.*;
import javax.swing.table.DefaultTableModel;
import java.awt.BorderLayout;
import java.awt.GridLayout;
import java.time.LocalDate;
import java.util.List;

public class PhanCongPanel extends JPanel {

    private DefaultTableModel model = new DefaultTableModel(
            new String[] { "ID", "Họ tên", "Bài tập", "Ngày tham gia", "Vị trí" }, 0) {
        @Override
        public boolean isCellEditable(int r, int c) {
            return false;
        }
    };
    private JTable table = new JTable(model);

    private JComboBox<SinhVien> cbSV = new JComboBox<>();
    private JComboBox<BaiTapNhom> cbBT = new JComboBox<>();
    private JTextField txtNgay = new JTextField("2025-11-15");
    private JTextField txtViTri = new JTextField();

    private JTextField txtSearchName = new JTextField();
    private JTextField txtSearchDate = new JTextField();

    private JComboBox<BaiTapNhom> cbFilterBT = new JComboBox<>();
    private JComboBox<SinhVien> cbFilterSV = new JComboBox<>();

    public PhanCongPanel() {
        setLayout(new BorderLayout(8, 8));
        add(new JScrollPane(table), BorderLayout.CENTER);

        // ==== nhập phân công ====
        JPanel form = new JPanel(new GridLayout(2, 5, 6, 6));
        form.setBorder(BorderFactory.createTitledBorder("Nhập Phân công"));
        form.add(new JLabel("Sinh viên"));
        form.add(cbSV);
        form.add(new JLabel("Bài tập"));
        form.add(cbBT);
        form.add(new JLabel("Ngày (YYYY-MM-DD)"));
        form.add(txtNgay);
        form.add(new JLabel("Vị trí"));
        form.add(txtViTri);
        JButton btnAdd = new JButton("Thêm phân công");
        form.add(btnAdd);
        add(form, BorderLayout.SOUTH);

        // ==== tìm kiếm + lọc ====
        JPanel north = new JPanel(new GridLayout(2, 1, 6, 6));

        JPanel row1 = new JPanel(new GridLayout(1, 5, 6, 6));
        row1.setBorder(BorderFactory.createTitledBorder("Tìm theo họ tên hoặc ngày tham gia"));
        row1.add(new JLabel("Họ tên chứa"));
        row1.add(txtSearchName);
        row1.add(new JLabel("Ngày ="));
        row1.add(txtSearchDate);
        JButton btnSearch = new JButton("Tìm");
        row1.add(btnSearch);

        JPanel row2 = new JPanel(new GridLayout(1, 5, 6, 6));
        row2.setBorder(BorderFactory.createTitledBorder("Lọc theo Tên bài tập & Họ tên (JComboBox)"));
        row2.add(new JLabel("Bài tập"));
        row2.add(cbFilterBT);
        row2.add(new JLabel("Sinh viên"));
        row2.add(cbFilterSV);
        JButton btnFilter = new JButton("Lọc");
        row2.add(btnFilter);

        north.add(row1);
        north.add(row2);
        add(north, BorderLayout.NORTH);

        // ==== action ====
        btnAdd.addActionListener(e -> {
            try {
                SinhVien sv = (SinhVien) cbSV.getSelectedItem();
                BaiTapNhom bt = (BaiTapNhom) cbBT.getSelectedItem();
                LocalDate d = LocalDate.parse(txtNgay.getText().trim());
                PhanCongDAO.insert(new PhanCong(
                        0,
                        sv.getMaSV(),
                        bt.getMaBT(),
                        d,
                        txtViTri.getText().trim()));
                loadAll();
            } catch (Exception ex) {
                JOptionPane.showMessageDialog(this, "Lỗi: " + ex.getMessage());
            }
        });

        btnSearch.addActionListener(e -> {
            LocalDate d = null;
            try {
                if (!txtSearchDate.getText().isBlank()) {
                    d = LocalDate.parse(txtSearchDate.getText().trim());
                }
            } catch (Exception ignored) {
            }
            fill(PhanCongDAO.searchByNameOrDate(txtSearchName.getText(), d));
        });

        btnFilter.addActionListener(e -> {
            Integer maBT = null, maSV = null;
            BaiTapNhom bt = (BaiTapNhom) cbFilterBT.getSelectedItem();
            if (bt != null)
                maBT = bt.getMaBT();
            SinhVien sv = (SinhVien) cbFilterSV.getSelectedItem();
            if (sv != null)
                maSV = sv.getMaSV();
            fill(PhanCongDAO.filterByTaskAndStudent(maBT, maSV));
        });

        loadCombos();
        loadAll();
    }

    private void loadCombos() {
        cbSV.removeAllItems();
        cbFilterSV.removeAllItems();
        for (SinhVien sv : SinhVienDAO.findAll()) {
            cbSV.addItem(sv);
            cbFilterSV.addItem(sv);
        }
        cbBT.removeAllItems();
        cbFilterBT.removeAllItems();
        for (BaiTapNhom bt : BaiTapNhomDAO.findAll()) {
            cbBT.addItem(bt);
            cbFilterBT.addItem(bt);
        }
    }

    private void loadAll() {
        fill(PhanCongDAO.findAllJoined());
    }

    private void fill(List<String[]> rows) {
        model.setRowCount(0);
        for (String[] r : rows) {
            model.addRow(r);
        }
    }
}
