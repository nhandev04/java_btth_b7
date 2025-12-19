package gui;

import entity.PhongBan;
import service.PhongBanService;
import service.impl.PhongBanServiceImpl;

import javax.swing.*;
import javax.swing.table.DefaultTableModel;
import java.awt.*;
import java.util.List;

public class PhongBanGUI extends JFrame {
    private JTextField txtMaPb, txtTenPb;
    private JButton btnThem, btnSua, btnXoa, btnLamMoi;
    private JTable table;
    private DefaultTableModel tableModel;
    private PhongBanService phongBanService;

    public PhongBanGUI() {
        phongBanService = new PhongBanServiceImpl();
        initComponents();
        loadData();
    }

    private void initComponents() {
        setTitle("Quản lý Phòng Ban");
        setSize(700, 500);
        setDefaultCloseOperation(JFrame.DISPOSE_ON_CLOSE);
        setLocationRelativeTo(null);

        // Panel nhập liệu
        JPanel inputPanel = new JPanel(new GridLayout(2, 2, 10, 10));
        inputPanel.setBorder(BorderFactory.createTitledBorder("Thông tin Phòng Ban"));

        inputPanel.add(new JLabel("Mã PB:"));
        txtMaPb = new JTextField();
        inputPanel.add(txtMaPb);

        inputPanel.add(new JLabel("Tên PB:"));
        txtTenPb = new JTextField();
        inputPanel.add(txtTenPb);

        // Panel nút chức năng
        JPanel buttonPanel = new JPanel(new FlowLayout());
        btnThem = new JButton("Thêm");
        btnSua = new JButton("Sửa");
        btnXoa = new JButton("Xóa");
        btnLamMoi = new JButton("Làm mới");

        buttonPanel.add(btnThem);
        buttonPanel.add(btnSua);
        buttonPanel.add(btnXoa);
        buttonPanel.add(btnLamMoi);

        // Bảng hiển thị
        String[] columns = { "Mã PB", "Tên Phòng Ban" };
        tableModel = new DefaultTableModel(columns, 0);
        table = new JTable(tableModel);
        JScrollPane scrollPane = new JScrollPane(table);

        // Layout chính
        JPanel topPanel = new JPanel(new BorderLayout(10, 10));
        topPanel.setBorder(BorderFactory.createEmptyBorder(10, 10, 10, 10));
        topPanel.add(inputPanel, BorderLayout.CENTER);
        topPanel.add(buttonPanel, BorderLayout.SOUTH);

        add(topPanel, BorderLayout.NORTH);
        add(scrollPane, BorderLayout.CENTER);

        // Xử lý sự kiện
        btnThem.addActionListener(e -> themPhongBan());
        btnSua.addActionListener(e -> suaPhongBan());
        btnXoa.addActionListener(e -> xoaPhongBan());
        btnLamMoi.addActionListener(e -> lamMoi());

        table.getSelectionModel().addListSelectionListener(e -> {
            if (!e.getValueIsAdjusting()) {
                hienThiThongTin();
            }
        });
    }

    private void loadData() {
        tableModel.setRowCount(0);
        List<PhongBan> list = phongBanService.getAll();

        for (PhongBan pb : list) {
            tableModel.addRow(new Object[] {
                    pb.getMaPb(),
                    pb.getTenPb()
            });
        }
    }

    private void themPhongBan() {
        String maPb = txtMaPb.getText().trim();
        String tenPb = txtTenPb.getText().trim();

        if (maPb.isEmpty() || tenPb.isEmpty()) {
            JOptionPane.showMessageDialog(this,
                    "Vui lòng nhập đầy đủ thông tin!",
                    "Cảnh báo", JOptionPane.WARNING_MESSAGE);
            return;
        }

        PhongBan pb = new PhongBan(maPb, tenPb);
        if (phongBanService.them(pb)) {
            JOptionPane.showMessageDialog(this,
                    "Thêm phòng ban thành công!",
                    "Thông báo", JOptionPane.INFORMATION_MESSAGE);
            loadData();
            lamMoi();
        } else {
            JOptionPane.showMessageDialog(this,
                    "Lỗi khi thêm phòng ban!",
                    "Lỗi", JOptionPane.ERROR_MESSAGE);
        }
    }

    private void suaPhongBan() {
        int selectedRow = table.getSelectedRow();
        if (selectedRow == -1) {
            JOptionPane.showMessageDialog(this,
                    "Vui lòng chọn phòng ban cần sửa!",
                    "Cảnh báo", JOptionPane.WARNING_MESSAGE);
            return;
        }

        String maPb = txtMaPb.getText().trim();
        String tenPb = txtTenPb.getText().trim();

        if (maPb.isEmpty() || tenPb.isEmpty()) {
            JOptionPane.showMessageDialog(this,
                    "Vui lòng nhập đầy đủ thông tin!",
                    "Cảnh báo", JOptionPane.WARNING_MESSAGE);
            return;
        }

        PhongBan pb = new PhongBan(maPb, tenPb);
        if (phongBanService.sua(pb)) {
            JOptionPane.showMessageDialog(this,
                    "Cập nhật phòng ban thành công!",
                    "Thông báo", JOptionPane.INFORMATION_MESSAGE);
            loadData();
            lamMoi();
        } else {
            JOptionPane.showMessageDialog(this,
                    "Lỗi khi cập nhật phòng ban!",
                    "Lỗi", JOptionPane.ERROR_MESSAGE);
        }
    }

    private void xoaPhongBan() {
        int selectedRow = table.getSelectedRow();
        if (selectedRow == -1) {
            JOptionPane.showMessageDialog(this,
                    "Vui lòng chọn phòng ban cần xóa!",
                    "Cảnh báo", JOptionPane.WARNING_MESSAGE);
            return;
        }

        String maPb = txtMaPb.getText().trim();

        int confirm = JOptionPane.showConfirmDialog(this,
                "Bạn có chắc muốn xóa phòng ban " + maPb + "?",
                "Xác nhận", JOptionPane.YES_NO_OPTION);

        if (confirm == JOptionPane.YES_OPTION) {
            if (phongBanService.xoa(maPb)) {
                JOptionPane.showMessageDialog(this,
                        "Xóa phòng ban thành công!",
                        "Thông báo", JOptionPane.INFORMATION_MESSAGE);
                loadData();
                lamMoi();
            } else {
                JOptionPane.showMessageDialog(this,
                        "Lỗi khi xóa phòng ban!",
                        "Lỗi", JOptionPane.ERROR_MESSAGE);
            }
        }
    }

    private void hienThiThongTin() {
        int selectedRow = table.getSelectedRow();
        if (selectedRow != -1) {
            txtMaPb.setText(tableModel.getValueAt(selectedRow, 0).toString());
            txtTenPb.setText(tableModel.getValueAt(selectedRow, 1).toString());
        }
    }

    private void lamMoi() {
        txtMaPb.setText("");
        txtTenPb.setText("");
        table.clearSelection();
        txtMaPb.requestFocus();
    }
}
