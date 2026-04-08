package com.chess.engine;

import com.chess.engine.pieces.Hau;
import com.chess.engine.pieces.Ma;
import com.chess.engine.pieces.Piece;
import com.chess.engine.pieces.Tot;
import com.chess.engine.pieces.Tuong;
import com.chess.engine.pieces.Vua;
import com.chess.engine.pieces.Xe;
import java.io.Serializable;
import java.util.ArrayList;
import java.util.List;
import javax.swing.JOptionPane;

public class Board implements Serializable {
    private static final long serialVersionUID = 1L;

    // Mảng 2 chiều 8x8 lưu trữ các quân cờ
    private Piece[][] oCo;
    private boolean luotTrang; // Xác định lượt đi: true là Trắng, false là Đen
    
    // Danh sách các quân cờ đã bị ăn
    private List<Piece> quanDenBiAn;
    private List<Piece> quanTrangBiAn;

    public Board() {
        oCo = new Piece[8][8];
        luotTrang = true; // Trắng đi trước
        quanDenBiAn = new ArrayList<>();
        quanTrangBiAn = new ArrayList<>();
        khoiTaoBanCo();
    }

    // Hàm khởi tạo vị trí ban đầu của các quân cờ
    private void khoiTaoBanCo() {
        // Khởi tạo quân cờ cho ĐEN (trên cùng)
        oCo[0][0] = new Xe(0, 0, false);
        oCo[0][1] = new Ma(0, 1, false);
        oCo[0][2] = new Tuong(0, 2, false);
        oCo[0][3] = new Hau(0, 3, false);
        oCo[0][4] = new Vua(0, 4, false);
        oCo[0][5] = new Tuong(0, 5, false);
        oCo[0][6] = new Ma(0, 6, false);
        oCo[0][7] = new Xe(0, 7, false);
        // Hàng 1 là Tốt Đen
        for (int i = 0; i < 8; i++) {
            oCo[1][i] = new Tot(1, i, false);
        }

        // Khởi tạo quân cờ cho TRẮNG (dưới cùng)
        oCo[7][0] = new Xe(7, 0, true);
        oCo[7][1] = new Ma(7, 1, true);
        oCo[7][2] = new Tuong(7, 2, true);
        oCo[7][3] = new Hau(7, 3, true);
        oCo[7][4] = new Vua(7, 4, true);
        oCo[7][5] = new Tuong(7, 5, true);
        oCo[7][6] = new Ma(7, 6, true);
        oCo[7][7] = new Xe(7, 7, true);
        // Hàng 6 là Tốt Trắng
        for (int i = 0; i < 8; i++) {
            oCo[6][i] = new Tot(6, i, true);
        }
    }

    // Lấy quân cờ tại một vị trí
    public Piece layQuanCo(int hang, int cot) {
        if (hang >= 0 && hang < 8 && cot >= 0 && cot < 8) {
            return oCo[hang][cot];
        }
        return null; // Trả về null nếu ô trống hoặc ngoài bàn cờ
    }

    // Di chuyển quân cờ và trả về xem có thành công hay không
    public boolean thucHienDiChuyen(int hangCu, int cotCu, int hangMoi, int cotMoi) {
        Piece quanCo = oCo[hangCu][cotCu];
        
        // 1. Kiểm tra có quân cờ không và có đúng lượt không
        if (quanCo == null || quanCo.isMauTrang() != luotTrang) {
            return false;
        }

        // 2. Chặn nước đi sai luật hoặc đẩy Vua vào thế bị chiếu
        if (!kiemTraDiChuyenAnToan(hangCu, cotCu, hangMoi, cotMoi)) {
            return false;
        }

        // --- NẾU QUA ĐƯỢC TẤT CẢ KIỂM TRA BÊN TRÊN -> ĐƯỢC PHÉP ĐI ---
        Piece quanBiAnNuocNay = oCo[hangMoi][cotMoi];
        if (quanBiAnNuocNay != null) {
            // Thêm vào danh sách quân cờ bị ăn
            if (quanBiAnNuocNay.isMauTrang()) {
                quanTrangBiAn.add(quanBiAnNuocNay);
            } else {
                quanDenBiAn.add(quanBiAnNuocNay);
            }
        }
        
        oCo[hangMoi][cotMoi] = quanCo;
        quanCo.datViTri(hangMoi, cotMoi);
        oCo[hangCu][cotCu] = null;
        
        // 3. LUẬT QUỐC TẾ: Phong cấp Tốt (Pawn Promotion)
        if (quanCo instanceof Tot && (hangMoi == 0 || hangMoi == 7)) {
            // Cho phép người chơi tự chọn quân để phong cấp
            String[] luaChon = {"Hậu", "Xe", "Tượng", "Mã"};
            int chon = JOptionPane.showOptionDialog(
                    null, 
                    "Bạn muốn phong cấp Tốt thành quân gì?", 
                    "Phong cấp Tốt", 
                    JOptionPane.DEFAULT_OPTION, 
                    JOptionPane.QUESTION_MESSAGE, 
                    null, 
                    luaChon, 
                    luaChon[0]
            );

            boolean isTrang = quanCo.isMauTrang();
            switch (chon) {
                case 1:
                    oCo[hangMoi][cotMoi] = new Xe(hangMoi, cotMoi, isTrang);
                    break;
                case 2:
                    oCo[hangMoi][cotMoi] = new Tuong(hangMoi, cotMoi, isTrang);
                    break;
                case 3:
                    oCo[hangMoi][cotMoi] = new Ma(hangMoi, cotMoi, isTrang);
                    break;
                default: // Hoặc bằng 0 - Hậu
                    oCo[hangMoi][cotMoi] = new Hau(hangMoi, cotMoi, isTrang);
                    break;
            }
        }

        // Đổi lượt đi
        luotTrang = !luotTrang;
        
        return true;
    }

    // Mô phỏng nước đi để kiểm tra xem có an toàn cho Vua hay không
    public boolean kiemTraDiChuyenAnToan(int hangCu, int cotCu, int hangMoi, int cotMoi) {
        Piece quanCo = oCo[hangCu][cotCu];
        if (quanCo == null) return false;
        
        // 1. Kiểm tra logic di chuyển cơ bản (chặn đường, hình dáng nước đi...)
        if (!kiemTraNuocDiCoBan(hangCu, cotCu, hangMoi, cotMoi)) return false;

        // 2. Mô phỏng di chuyển (Lưu trạng thái hiện tại)
        Piece quanBiAn = oCo[hangMoi][cotMoi];
        oCo[hangMoi][cotMoi] = quanCo;
        oCo[hangCu][cotCu] = null;
        quanCo.datViTri(hangMoi, cotMoi);

        // 3. Kiểm tra xem sau khi đi, Vua phe mình có bị chiếu không?
        boolean anToan = !isVuaBiChieu(quanCo.isMauTrang());

        // 4. Hoàn tác lại trạng thái ban đầu của bàn cờ
        oCo[hangCu][cotCu] = quanCo;
        oCo[hangMoi][cotMoi] = quanBiAn;
        quanCo.datViTri(hangCu, cotCu);

        return anToan;
    }

    // Tách riêng luồng kiểm tra cơ bản để có thể tái sử dụng
    private boolean kiemTraNuocDiCoBan(int hangCu, int cotCu, int hangMoi, int cotMoi) {
        Piece quanCo = oCo[hangCu][cotCu];
        if (quanCo == null) return false;

        // Không được ăn quân cùng màu
        Piece quanDich = oCo[hangMoi][cotMoi];
        if (quanDich != null && quanDich.isMauTrang() == quanCo.isMauTrang()) {
            return false;
        }

        if (!quanCo.nuocDiHopLe(hangMoi, cotMoi)) {
            return false;
        }

        // Riêng với Tốt có thêm cấm đi nhảy qua đầu
        if (quanCo instanceof Tot) {
            if (cotCu == cotMoi) { // Đi thẳng
                if (quanDich != null) return false; // Có vật cản không được đi thẳng
                if (Math.abs(hangMoi - hangCu) == 2) { // Đi 2 bước
                    int hangGiua = hangCu + (hangMoi - hangCu) / 2;
                    if (oCo[hangGiua][cotCu] != null) return false; // Không được nhảy qua đầu quân khác
                }
            } else { // Đi chéo ăn quân
                if (quanDich == null) return false; 
            }
        }

        // Kiểm tra vật cản đường thẳng (Tượng, Xe, Hậu, Tốt)
        if (!(quanCo instanceof Ma) && biCanDuong(hangCu, cotCu, hangMoi, cotMoi)) {
            return false;
        }
        
        return true;
    }

    // LUẬT QUỐC TẾ: Kiểm tra Vua có đang bị chiếu hay không?
    public boolean isVuaBiChieu(boolean laMauTrang) {
        // Tìm vị trí của Vua
        int hangVua = -1, cotVua = -1;
        for (int h = 0; h < 8; h++) {
            for (int c = 0; c < 8; c++) {
                Piece p = oCo[h][c];
                if (p instanceof Vua && p.isMauTrang() == laMauTrang) {
                    hangVua = h; cotVua = c;
                    break;
                }
            }
        }
        if (hangVua == -1) return false;

        // Quét toàn bộ bàn cờ xem có quân địch nào soi tới Vua được không
        for (int h = 0; h < 8; h++) {
            for (int c = 0; c < 8; c++) {
                Piece p = oCo[h][c];
                if (p != null && p.isMauTrang() != laMauTrang) {
                    if (kiemTraNuocDiCoBan(h, c, hangVua, cotVua)) {
                        return true; // Có quân địch ăn được Vua!
                    }
                }
            }
        }
        return false;
    }

    // Thuật toán kiểm tra vật cản trên đường thẳng/chéo
    private boolean biCanDuong(int hangCu, int cotCu, int hangMoi, int cotMoi) {
        int buocHang = Integer.compare(hangMoi, hangCu); // Sẽ là -1, 0 hoặc 1
        int buocCot = Integer.compare(cotMoi, cotCu);

        int h = hangCu + buocHang;
        int c = cotCu + buocCot;

        // Quét từng ô trên đường đi cho tới trước điểm đến
        while (h != hangMoi || c != cotMoi) {
            if (oCo[h][c] != null) {
                return true; // Bị cản đường
            }
            h += buocHang;
            c += buocCot;
        }
        return false; // Đường trống
    }

    // Lấy lượt hiện tại
    public boolean isLuotTrang() {
        return luotTrang;
    }

    public List<Piece> getQuanTrangBiAn() {
        return quanTrangBiAn;
    }

    public List<Piece> getQuanDenBiAn() {
        return quanDenBiAn;
    }

    // Tính điểm của một phe (dựa vào số quân trên bàn)
    public int tinhDiem(boolean laMauTrang) {
        int diem = 0;
        for (int h = 0; h < 8; h++) {
            for (int c = 0; c < 8; c++) {
                Piece p = oCo[h][c];
                if (p != null && p.isMauTrang() == laMauTrang) {
                    diem += layGiaTriQuanCo(p);
                }
            }
        }
        return diem;
    }

    private int layGiaTriQuanCo(Piece p) {
        if (p instanceof Tot) return 1;
        if (p instanceof Ma) return 3;
        if (p instanceof Tuong) return 3;
        if (p instanceof Xe) return 5;
        if (p instanceof Hau) return 9;
        return 0; // Vua không tính điểm
    }

    // Di chuyển quân cờ (Giữ lại hàm cũ tạm hoặc xóa đi, ta nên xóa bớt nếu không dùng)
    @Deprecated
    public void diChuyen(int hangCu, int cotCu, int hangMoi, int cotMoi) {
        thucHienDiChuyen(hangCu, cotCu, hangMoi, cotMoi);
    }

    // Thuật toán kiểm tra xem phe hiện tại còn nước đi hợp lệ nào không (dùng để xác định Chiếu Bí hoặc Hòa Cờ)
    public boolean hetNuocDi(boolean laMauTrang) {
        for (int hCu = 0; hCu < 8; hCu++) {
            for (int cCu = 0; cCu < 8; cCu++) {
                Piece p = oCo[hCu][cCu];
                // Lấy toàn bộ quân cờ của phe hiện tại
                if (p != null && p.isMauTrang() == laMauTrang) {
                    // Thử quét xem có thể chạy đến bất kỳ đâu trên bàn cờ hay không
                    for (int hMoi = 0; hMoi < 8; hMoi++) {
                        for (int cMoi = 0; cMoi < 8; cMoi++) {
                            if (kiemTraDiChuyenAnToan(hCu, cCu, hMoi, cMoi)) {
                                return false; // Vẫn còn ít nhất 1 nước đi thì chưa phải đường cùng
                            }
                        }
                    }
                }
            }
        }
        return true; // Thực sự đã hết đường để đi
    }
}