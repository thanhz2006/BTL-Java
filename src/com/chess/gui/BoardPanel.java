package com.chess.gui;

import com.chess.engine.Board;
import com.chess.engine.pieces.Piece;
import java.awt.*;
import java.awt.event.MouseAdapter;
import java.awt.event.MouseEvent;
import javax.swing.*;

public class BoardPanel extends JPanel {
    private final int SO_HANG = 8;
    private final int SO_COT = 8;
    private Board banCoLogic;
    private MainFrame mainFrame; // Tham chiếu đến cửa sổ chính để update giao diện

    // Biến lưu trữ vị trí đang được chọn (để di chuyển)
    private int hangDuocChon = -1;
    private int cotDuocChon = -1;

    public BoardPanel(Board banCoLogic, MainFrame mainFrame) {
        this.banCoLogic = banCoLogic;
        this.mainFrame = mainFrame;
        // Thiết lập kích thước cho bàn cờ là 600x600 pixel
        setPreferredSize(new Dimension(600, 600));

        // Lắng nghe sự kiện click chuột
        addMouseListener(new MouseAdapter() {
            @Override
            public void mouseClicked(MouseEvent e) {
                xyLyClickChuot(e.getX(), e.getY());
            }
        });
    }

    public void setBanCoLogic(Board banCoMoi) {
        this.banCoLogic = banCoMoi;
        this.hangDuocChon = -1;
        this.cotDuocChon = -1;
        repaint();
    }

    // Xử lý logic khi người dùng click vào bàn cờ
    private void xyLyClickChuot(int toaDoX, int toaDoY) {
        int chieuRongO = getWidth() / SO_COT;
        int chieuCaoO = getHeight() / SO_HANG;

        int cotVuaBanh = toaDoX / chieuRongO;
        int hangVuaBanh = toaDoY / chieuCaoO;

        // Nếu chưa chọn quân cờ nào
        if (hangDuocChon == -1 && cotDuocChon == -1) {
            Piece quanCo = banCoLogic.layQuanCo(hangVuaBanh, cotVuaBanh);
            // Chỉ cho phép chọn quân cờ của phe đang tới lượt
            if (quanCo != null && quanCo.isMauTrang() == banCoLogic.isLuotTrang()) {
                hangDuocChon = hangVuaBanh;
                cotDuocChon = cotVuaBanh;
            }
        } else {
            // Nếu người dùng click vào một quân cờ khác cùng màu, đổi sang chọn quân đó
            Piece quanVuaClick = banCoLogic.layQuanCo(hangVuaBanh, cotVuaBanh);
            if (quanVuaClick != null && quanVuaClick.isMauTrang() == banCoLogic.isLuotTrang()) {
                hangDuocChon = hangVuaBanh;
                cotDuocChon = cotVuaBanh;
            } else {
                // Nếu click ô trống hoặc đối phương, thử thực hiện di chuyển
                boolean diChuyenThanhCong = banCoLogic.thucHienDiChuyen(hangDuocChon, cotDuocChon, hangVuaBanh, cotVuaBanh);
                if (diChuyenThanhCong) {
                    mainFrame.capNhatLuotDi(); // Cập nhật chữ Lượt đi trên giao diện
                    mainFrame.kiemTraTrangThaiGame(); // Bật thông báo rà soát Chiếu Bí / Hòa Cờ
                }
                hangDuocChon = -1;
                cotDuocChon = -1;
            }
        }

        // Báo cho Swing biết cần vẽ lại giao diện
        repaint();
    }

    // Hàm vẽ giao diện, được tự động gọi bởi Java Swing
    @Override
    protected void paintComponent(Graphics g) {
        super.paintComponent(g);
        veCacOCo(g);
        veGoiYNuocDi(g);
        veCacQuanCo(g);
    }

    // Vẽ gợi ý (dấu chấm) cho các nước đi hợp lệ của quân cờ đang chọn
    private void veGoiYNuocDi(Graphics g) {
        if (hangDuocChon != -1 && cotDuocChon != -1) {
            int chieuRongO = getWidth() / SO_COT;
            int chieuCaoO = getHeight() / SO_HANG;
            
            // Màu xanh lá để đánh dấu (bán trong suốt)
            g.setColor(new Color(50, 205, 50, 150)); 
            
            for (int h = 0; h < SO_HANG; h++) {
                for (int c = 0; c < SO_COT; c++) {
                    if (banCoLogic.kiemTraDiChuyenAnToan(hangDuocChon, cotDuocChon, h, c)) {
                        // Tính toán tọa độ và vẽ một hình tròn nhỏ giữa ô
                        int thutVaoX = chieuRongO / 3;
                        int thutVaoY = chieuCaoO / 3;
                        int sizeX = chieuRongO / 3;
                        int sizeY = chieuCaoO / 3;
                        
                        g.fillOval(c * chieuRongO + thutVaoX, h * chieuCaoO + thutVaoY, sizeX, sizeY);
                    }
                }
            }
        }
    }

    // Vẽ 64 ô màu trắng đen xen kẽ
    private void veCacOCo(Graphics g) {
        int chieuRongO = getWidth() / SO_COT;
        int chieuCaoO = getHeight() / SO_HANG;

        for (int hang = 0; hang < SO_HANG; hang++) {
            for (int cot = 0; cot < SO_COT; cot++) {
                // Nếu tổng (hàng + cột) là số chẵn -> ô màu sáng, lẻ -> ô màu tối
                boolean laOSang = (hang + cot) % 2 == 0;
                
                // Chọn màu sắc (Màu gỗ sáng / Màu gỗ tối)
                g.setColor(laOSang ? new Color(240, 217, 181) : new Color(181, 136, 99));
                
                // Vẽ hình chữ nhật lấp đầy 1 ô
                g.fillRect(cot * chieuRongO, hang * chieuCaoO, chieuRongO, chieuCaoO);
                
                // Nếu ô này đang được chọn, tô viền màu đỏ để nổi bật
                if (hang == hangDuocChon && cot == cotDuocChon) {
                    g.setColor(Color.RED);
                    g.drawRect(cot * chieuRongO, hang * chieuCaoO, chieuRongO, chieuCaoO);
                }
            }
        }
    }

    // Vẽ các quân cờ lên bàn cờ
    private void veCacQuanCo(Graphics g) {
        int chieuRongO = getWidth() / SO_COT;
        int chieuCaoO = getHeight() / SO_HANG;

        // Đặt font chữ lớn để hiển thị mã Unicode cờ vua
        g.setFont(new Font("Segoe UI Symbol", Font.PLAIN, 40));

        for (int hang = 0; hang < SO_HANG; hang++) {
            for (int cot = 0; cot < SO_COT; cot++) {
                Piece quanCo = banCoLogic.layQuanCo(hang, cot);
                if (quanCo != null) {
                    // Nếu là quân Trắng (hoặc Đen), có thể tuỳ chỉnh màu sắc chữ
                   g.setColor(quanCo.isMauTrang() ? Color.WHITE : Color.BLACK);
                   
                   // Lấy mã Unicode (ví dụ ♖) và vẽ ra màn hình
                   String bieuTuong = quanCo.layBieuTuong();
                   
                   // Căn chỉnh vị trí chữ vào giữa ô
                   FontMetrics metrics = g.getFontMetrics(g.getFont());
                   int toaDoX = (cot * chieuRongO) + (chieuRongO - metrics.stringWidth(bieuTuong)) / 2;
                   int toaDoY = (hang * chieuCaoO) + ((chieuCaoO - metrics.getHeight()) / 2) + metrics.getAscent();
                   
                   g.drawString(bieuTuong, toaDoX, toaDoY);
                }
            }
        }
    }
}