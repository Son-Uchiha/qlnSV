package ui;

import dao.BaiTapNhomDAO;
import model.BaiTapNhom;
import javax.swing.*;
import javax.swing.table.*;
import java.awt.*;
import java.util.*;

public class BaiTapNhomPanel extends JPanel {
    private DefaultTableModel model = new DefaultTableModel(new String[] { "Mã BT", "Tên bài tập", "Kiểu", "Tổng TG" },
            0) {
        public boolean isCellEditable(int r, int c) {
            return false;
        }
    };
    private JTable table = new JTable(model);
    private JTextField txtTen = new JTextField();
    private JComboBox<String> cbKieu = new JComboBox<>(new String[] { "BT nhỏ", "BT lớn", "BT chuyên đề" });
    private JSpinner spTG = new JSpinner(new SpinnerNumberModel(0, 0, 10000, 1));

    public BaiTapNhomPanel() {
        setLayout(new BorderLayout(8, 8));
        add(new JScrollPane(table), BorderLayout.CENTER);

        JPanel form = new JPanel(new GridLayout(2, 4, 6, 6));
        form.setBorder(BorderFactory.createTitledBorder("Nhập / Xoá Bài tập nhóm"));
        form.add(new JLabel("Tên BT"));
        form.add(txtTen);
        form.add(new JLabel("Kiểu BT"));
        form.add(cbKieu);
        form.add(new JLabel("Tổng thời gian"));
        form.add(spTG);
        JButton btnAdd = new JButton("Thêm");
        JButton btnDel = new JButton("Xoá theo dòng đã chọn");
        form.add(btnAdd);
        form.add(btnDel);
        add(form, BorderLayout.SOUTH);

        btnAdd.addActionListener(e -> {
            BaiTapNhom bt = new BaiTapNhom(0, txtTen.getText(), cbKieu.getSelectedItem().toString(),
                    (int) spTG.getValue());
            BaiTapNhomDAO.insert(bt);
            load();
        });
        btnDel.addActionListener(e -> {
            int r = table.getSelectedRow();
            if (r < 0) {
                JOptionPane.showMessageDialog(this, "Chọn 1 dòng để xoá");
                return;
            }
            int id = (int) model.getValueAt(r, 0);
            if (JOptionPane.showConfirmDialog(this, "Xoá bài tập " + id + "?", "Xác nhận",
                    JOptionPane.YES_NO_OPTION) == JOptionPane.YES_OPTION) {
                BaiTapNhomDAO.delete(id);
                load();
            }
        });

        load();
    }

    private void load() {
        model.setRowCount(0);
        for (BaiTapNhom bt : BaiTapNhomDAO.findAll())
            model.addRow(new Object[] { bt.getMaBT(), bt.getTenBT(), bt.getKieuBT(), bt.getTongThoiGian() });
    }
}