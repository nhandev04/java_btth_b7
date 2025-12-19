package gui;

import entity.NhanVien;
import service.NhanVienService;
import service.impl.NhanVienServiceImpl;

import javax.swing.*;
import javax.swing.table.DefaultTableModel;
import java.awt.*;
import java.util.List;

public class NhanVienGUI extends JFrame {
    private JTextField txtMaNv, txtHoTen, txtChucVu;
    private JButton btnThem, btnSua, btnXoa, btnLamMoi;
    private JTable table;
    private DefaultTableModel tableModel;
    private NhanVienService nhanVienService;

    public NhanVienGUI() {
        nhanVienService = new NhanVienServiceImpl();
        initComponents();
        loadData();
    }

    private void initComponents() {
        setTitle("Quản lý Nhân Viên");
        setSize(800, 600);
        setDefaultCloseOperation(JFrame.DISPOSE_ON_CLOSE);
        setLocationRelativeTo(null);

        // Panel nhập liệu
        JPanel inputPanel = new JPanel(new GridLayout(3, 2, 10, 10));
        inputPanel.setBorder(BorderFactory.createTitledBorder("Thông tin Nhân Viên"));

        inputPanel.add(new JLabel("Mã NV:"));
        txtMaNv = new JTextField();
        inputPanel.add(txtMaNv);

        inputPanel.add(new JLabel("Họ Tên:"));
        txtHoTen = new JTextField();
        inputPanel.add(txtHoTen);

        inputPanel.add(new JLabel("Chức Vụ:"));
        txtChucVu = new JTextField();
        inputPanel.add(txtChucVu);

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
        String[] columns = { "Mã NV", "Họ Tên", "Chức Vụ" };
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
        btnThem.addActionListener(e -> themNhanVien());
        btnSua.addActionListener(e -> suaNhanVien());
        btnXoa.addActionListener(e -> xoaNhanVien());
        btnLamMoi.addActionListener(e -> lamMoi());

        table.getSelectionModel().addListSelectionListener(e -> {
            if (!e.getValueIsAdjusting()) {
                hienThiThongTin();
            }
        });
    }

    private void loadData() {
        tableModel.setRowCount(0);
        List<NhanVien> list = nhanVienService.getAll();

        for (NhanVien nv : list) {
            tableModel.addRow(new Object[] {
                    nv.getMaNv(),
                    nv.getHoTen(),
                    nv.getChucVu()
            });
        }
    }

    private void themNhanVien() {
        String maNv = txtMaNv.getText().trim();
        String hoTen = txtHoTen.getText().trim();
        String chucVu = txtChucVu.getText().trim();

        if (maNv.isEmpty() || hoTen.isEmpty() || chucVu.isEmpty()) {
            JOptionPane.showMessageDialog(this,
                    "Vui lòng nhập đầy đủ thông tin!",
                    "Cảnh báo", JOptionPane.WARNING_MESSAGE);
            return;
        }

        NhanVien nv = new NhanVien(maNv, hoTen, chucVu);
        if (nhanVienService.them(nv)) {
            JOptionPane.showMessageDialog(this,
                    "Thêm nhân viên thành công!",
                    "Thông báo", JOptionPane.INFORMATION_MESSAGE);
            loadData();
            lamMoi();
        } else {
            JOptionPane.showMessageDialog(this,
                    "Lỗi khi thêm nhân viên!",
                    "Lỗi", JOptionPane.ERROR_MESSAGE);
        }
    }

    private void suaNhanVien() {
        int selectedRow = table.getSelectedRow();
        if (selectedRow == -1) {
            JOptionPane.showMessageDialog(this,
                    "Vui lòng chọn nhân viên cần sửa!",
                    "Cảnh báo", JOptionPane.WARNING_MESSAGE);
            return;
        }

        String maNv = txtMaNv.getText().trim();
        String hoTen = txtHoTen.getText().trim();
        String chucVu = txtChucVu.getText().trim();

        if (maNv.isEmpty() || hoTen.isEmpty() || chucVu.isEmpty()) {
            JOptionPane.showMessageDialog(this,
                    "Vui lòng nhập đầy đủ thông tin!",
                    "Cảnh báo", JOptionPane.WARNING_MESSAGE);
            return;
        }

        NhanVien nv = new NhanVien(maNv, hoTen, chucVu);
        if (nhanVienService.sua(nv)) {
            JOptionPane.showMessageDialog(this,
                    "Cập nhật nhân viên thành công!",
                    "Thông báo", JOptionPane.INFORMATION_MESSAGE);
            loadData();
            lamMoi();
        } else {
            JOptionPane.showMessageDialog(this,
                    "Lỗi khi cập nhật nhân viên!",
                    "Lỗi", JOptionPane.ERROR_MESSAGE);
        }
    }

    private void xoaNhanVien() {
        int selectedRow = table.getSelectedRow();
        if (selectedRow == -1) {
            JOptionPane.showMessageDialog(this,
                    "Vui lòng chọn nhân viên cần xóa!",
                    "Cảnh báo", JOptionPane.WARNING_MESSAGE);
            return;
        }

        String maNv = txtMaNv.getText().trim();

        int confirm = JOptionPane.showConfirmDialog(this,
                "Bạn có chắc muốn xóa nhân viên " + maNv + "?",
                "Xác nhận", JOptionPane.YES_NO_OPTION);

        if (confirm == JOptionPane.YES_OPTION) {
            if (nhanVienService.xoa(maNv)) {
                JOptionPane.showMessageDialog(this,
                        "Xóa nhân viên thành công!",
                        "Thông báo", JOptionPane.INFORMATION_MESSAGE);
                loadData();
                lamMoi();
            } else {
                JOptionPane.showMessageDialog(this,
                        "Lỗi khi xóa nhân viên!",
                        "Lỗi", JOptionPane.ERROR_MESSAGE);
            }
        }
    }

    private void hienThiThongTin() {
        int selectedRow = table.getSelectedRow();
        if (selectedRow != -1) {
            txtMaNv.setText(tableModel.getValueAt(selectedRow, 0).toString());
            txtHoTen.setText(tableModel.getValueAt(selectedRow, 1).toString());
            txtChucVu.setText(tableModel.getValueAt(selectedRow, 2).toString());
        }
    }

    private void lamMoi() {
        txtMaNv.setText("");
        txtHoTen.setText("");
        txtChucVu.setText("");
        table.clearSelection();
        txtMaNv.requestFocus();
    }
}
