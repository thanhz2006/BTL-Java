package com.chess.gui;

import com.chess.engine.Board;
import com.chess.engine.pieces.Piece;
import com.chess.storage.GameManager;
import java.awt.*;
import javax.swing.*;

public class MainFrame extends JFrame {
    private Board banCoLogic;
    private BoardPanel khungBanCo;
    private JLabel nhanLuotDi; // Nhãn để hiển thị lượt đi hiện tại
    private JLabel nhanDiemSo; // Hiển thị ưu thế điểm số
    private JLabel nhanTrangDaAn; // Các quân đen bị trắng ăn
    private JLabel nhanDenDaAn; // Các quân trắng bị đen ăn

    public MainFrame() {
        super("Game Cờ Vua Java 2D"); // Tiêu đề của khung cửa sổ

        // 1. Khởi tạo logic Game
        banCoLogic = new Board();

        // 2. Khởi tạo giao diện đồ họa (GUI)
        khungBanCo = new BoardPanel(banCoLogic, this);

        // --- TẠO KHU VỰC THÔNG TIN (PHÍA TRÊN) ---
        JPanel panelThongTin = new JPanel(new GridLayout(3, 1));
        nhanLuotDi = new JLabel("Lượt: Quân TRẮNG", SwingConstants.CENTER);
        nhanLuotDi.setFont(new Font("Arial", Font.BOLD, 18));

        nhanDiemSo = new JLabel("Điểm: Trắng 0 - 0 Đen", SwingConstants.CENTER);
        nhanDiemSo.setFont(new Font("Arial", Font.PLAIN, 14));

        JPanel panelDaAn = new JPanel(new GridLayout(1, 2));
        nhanTrangDaAn = new JLabel("Trắng Đã Ăn: ", SwingConstants.CENTER);
        nhanTrangDaAn.setFont(new Font("Arial Unicode MS", Font.PLAIN, 18));
        nhanDenDaAn = new JLabel("Đen Đã Ăn: ", SwingConstants.CENTER);
        nhanDenDaAn.setFont(new Font("Arial Unicode MS", Font.PLAIN, 18));
        panelDaAn.add(nhanTrangDaAn);
        panelDaAn.add(nhanDenDaAn);

        panelThongTin.add(nhanLuotDi);
        panelThongTin.add(nhanDiemSo);
        panelThongTin.add(panelDaAn);
        panelThongTin.setBorder(BorderFactory.createEmptyBorder(10, 0, 10, 0));

        // --- TẠO KHU VỰC ĐIỀU KHIỂN (PHÍA DƯỚI) ---
        JPanel panelDieuKhien = new JPanel();
        panelDieuKhien.setBorder(BorderFactory.createEmptyBorder(10, 10, 10, 10));

        JButton btnDauHang = new JButton("Đầu Hàng");
        btnDauHang.setBackground(new Color(220, 53, 69)); // Đỏ mờ
        btnDauHang.setForeground(Color.WHITE);
        btnDauHang.setFont(new Font("Arial", Font.BOLD, 14));
        btnDauHang.setFocusPainted(false);

        JButton btnCauHoa = new JButton("Cầu Hòa");
        btnCauHoa.setBackground(new Color(255, 193, 7)); // Vàng nhạt
        btnCauHoa.setForeground(Color.BLACK);
        btnCauHoa.setFont(new Font("Arial", Font.BOLD, 14));
        btnCauHoa.setFocusPainted(false);

        btnDauHang.addActionListener(e -> xuLyDauHang());
        btnCauHoa.addActionListener(e -> xuLyCauHoa());

        panelDieuKhien.add(btnDauHang);
        panelDieuKhien.add(btnCauHoa);

        // Đặt panel bàn cờ và thông tin vào cửa sổ
        setLayout(new BorderLayout());
        add(panelThongTin, BorderLayout.NORTH);
        add(khungBanCo, BorderLayout.CENTER);
        add(panelDieuKhien, BorderLayout.SOUTH);

        // 3. Tạo thanh menu chứa nút Lưu và Tải
        taoThanhMenu();

        // 4. Các cài đặt cơ bản của cửa sổ
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE); // Tắt chương trình khi bấm X
        pack(); // Tự động thu gọn khung vừa vặn với kích thước bàn cờ (600x600)
        setLocationRelativeTo(null); // Hiển thị cửa sổ ở chính giữa màn hình
        setResizable(false); // Không cho người dùng kéo giãn cửa sổ làm hỏng tỉ lệ
    }

    // Xử lý đầu hàng
    private void xuLyDauHang() {
        String pheHienTai = banCoLogic.isLuotTrang() ? "TRẮNG" : "ĐEN";
        String pheThang = banCoLogic.isLuotTrang() ? "ĐEN" : "TRẮNG";
        int confirm = JOptionPane.showConfirmDialog(this, "Quân " + pheHienTai + " muốn đầu hàng?", "Xác nhận",
                JOptionPane.YES_NO_OPTION);
        if (confirm == JOptionPane.YES_OPTION) {
            JOptionPane.showMessageDialog(this, "Quân " + pheHienTai + " đã đầu hàng.\n" + pheThang + " THẮNG!",
                    "Kết thúc", JOptionPane.INFORMATION_MESSAGE);
            // Reset game hoặc tăt đi
            banCoLogic = new Board();
            khungBanCo.setBanCoLogic(banCoLogic);
            capNhatToanBoThongTin();
        }
    }

    // Xử lý cầu hòa
    private void xuLyCauHoa() {
        String pheHienTai = banCoLogic.isLuotTrang() ? "TRẮNG" : "ĐEN";
        String pheDoi = banCoLogic.isLuotTrang() ? "ĐEN" : "TRẮNG";
        int confirm = JOptionPane.showConfirmDialog(this,
                "Quân " + pheHienTai + " muốn xin hòa.\nQuân " + pheDoi + " có đồng ý không?", "Cầu hòa",
                JOptionPane.YES_NO_OPTION);
        if (confirm == JOptionPane.YES_OPTION) {
            JOptionPane.showMessageDialog(this, "Hai bên đã thỏa thuận hòa cờ!", "Hòa Cờ",
                    JOptionPane.INFORMATION_MESSAGE);
            banCoLogic = new Board();
            khungBanCo.setBanCoLogic(banCoLogic);
            capNhatToanBoThongTin();
        }
    }

    // Cập nhật text hiển thị lượt đi, điểm số và các quân bị ăn
    public void capNhatToanBoThongTin() {
        if (banCoLogic.isLuotTrang()) {
            nhanLuotDi.setText("Lượt: Quân TRẮNG");
        } else {
            nhanLuotDi.setText("Lượt: Quân ĐEN");
        }

        // Cập nhật điểm số
        int diemTrang = banCoLogic.tinhDiem(true);
        int diemDen = banCoLogic.tinhDiem(false);
        nhanDiemSo.setText("Điểm: Trắng " + diemTrang + " - " + diemDen + " Đen");

        // Cập nhật danh sách quân bị ăn
        StringBuilder chuoiTrangAn = new StringBuilder("Trắng Đã Ăn: ");
        for (Piece p : banCoLogic.getQuanDenBiAn()) {
            chuoiTrangAn.append(p.layBieuTuong()).append(" ");
        }
        nhanTrangDaAn.setText(chuoiTrangAn.toString());

        StringBuilder chuoiDenAn = new StringBuilder("Đen Đã Ăn: ");
        for (Piece p : banCoLogic.getQuanTrangBiAn()) {
            chuoiDenAn.append(p.layBieuTuong()).append(" ");
        }
        nhanDenDaAn.setText(chuoiDenAn.toString());
    }

    // Tương thích với code cũ
    public void capNhatLuotDi() {
        capNhatToanBoThongTin();
    }

    // Kiểm tra và hiển thị Pop-up trạng thái (Chiếu, Chiếu Bí, Hòa)
    public void kiemTraTrangThaiGame() {
        boolean luotHienTaiTrang = banCoLogic.isLuotTrang();
        boolean biChieu = banCoLogic.isVuaBiChieu(luotHienTaiTrang);
        boolean hetNuoc = banCoLogic.hetNuocDi(luotHienTaiTrang); // Tính toán xem phe bị chiếu còn đường chạy không

        String pheHienTai = luotHienTaiTrang ? "TRẮNG" : "ĐEN";
        String pheDoiPhuong = luotHienTaiTrang ? "ĐEN" : "TRẮNG";

        if (hetNuoc) {
            if (biChieu) {
                // Hết nước + Bị chiếu = Chiếu Bí
                String thongBao = "CHIẾU BÍ!!!\nQuân " + pheHienTai + " đã hết đường chạy.\nTuyệt vời, bên "
                        + pheDoiPhuong + " CHIẾN THẮNG!!!";
                JOptionPane.showMessageDialog(this, thongBao, "KẾT THÚC VÁN CỜ", JOptionPane.INFORMATION_MESSAGE);
            } else {
                // Hết nước + KHÔNG Bị chiếu = Hòa cờ (Stalemate)
                String thongBao = "HÒA CỜ (Stalemate)!!!\nQuân " + pheHienTai
                        + " không bị chiếu nhưng không còn nước đi nào hợp lệ.";
                JOptionPane.showMessageDialog(this, thongBao, "HÒA CỜ", JOptionPane.INFORMATION_MESSAGE);
            }
        } else if (biChieu) {
            // Vẫn còn nước đi + Bị chiếu = Cảnh báo chiếu
            JOptionPane.showMessageDialog(this, "CẢNH BÁO!!!\nVua quân " + pheHienTai + " đang bị CHIẾU TƯỚNG!",
                    "BỊ CHIẾU", JOptionPane.WARNING_MESSAGE);
            nhanLuotDi.setText("Lượt: Quân " + pheHienTai + " (ĐANG BỊ CHIẾU!)");
            nhanLuotDi.setForeground(Color.RED); // Tô đỏ chữ để gây chú ý
        } else {
            nhanLuotDi.setForeground(Color.BLACK); // An toàn thì trả về màu đen
        }
    }

    // Tạo thanh công cụ trên cùng
    private void taoThanhMenu() {
        JMenuBar thanhMenu = new JMenuBar();
        JMenu menuTuyChon = new JMenu("Tùy Chọn Game");

        JMenuItem itemLuu = new JMenuItem("Lưu ván cờ");
        JMenuItem itemTai = new JMenuItem("Tải ván cờ");

        // Sự kiện khi bấm "Lưu ván cờ"
        itemLuu.addActionListener(e -> {
            GameManager.luuGame(banCoLogic, "savegame.dat");
            JOptionPane.showMessageDialog(this, "Đã lưu ván cờ thành công!");
        });

        // Sự kiện khi bấm "Tải ván cờ"
        itemTai.addActionListener(e -> {
            try {
                Board banCoLuuTien = GameManager.taiGame("savegame.dat");
                if (banCoLuuTien != null) {
                    this.banCoLogic = banCoLuuTien;
                    khungBanCo.setBanCoLogic(this.banCoLogic);
                    capNhatToanBoThongTin();
                    JOptionPane.showMessageDialog(this, "Đã tải ván cờ thành công!");
                }
            } catch (Exception ex) {
                JOptionPane.showMessageDialog(this, "Không tìm thấy file lưu hoặc lỗi dữ liệu: " + ex.getMessage());
            }
        });

        menuTuyChon.add(itemLuu);
        menuTuyChon.add(itemTai);
        thanhMenu.add(menuTuyChon);
        setJMenuBar(thanhMenu);
    }
}