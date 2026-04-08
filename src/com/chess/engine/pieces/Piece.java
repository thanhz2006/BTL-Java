package com.chess.engine.pieces;

import java.io.Serializable;

public abstract class Piece implements Serializable {
    private static final long serialVersionUID = 1L;
    
    protected int hang; // Hàng (row) từ 0 đến 7
    protected int cot;  // Cột (column) từ 0 đến 7
    protected boolean laMauTrang; // true nếu là quân trắng, false nếu là quân đen

    public Piece(int hang, int cot, boolean laMauTrang) {
        this.hang = hang;
        this.cot = cot;
        this.laMauTrang = laMauTrang;
    }

    // Hàm kiểm tra nước đi hợp lệ (sẽ được ghi đè bởi từng loại quân)
    public abstract boolean nuocDiHopLe(int hangMoi, int cotMoi);
    
    // Lấy tên quân cờ để hiển thị hoặc lưu trữ (VD: "Vua", "Hau")
    public abstract String layTen();

    // Lấy ký tự Unicode của quân cờ để vẽ lên bàn cờ
    public abstract String layBieuTuong();

    public boolean isMauTrang() {
        return laMauTrang;
    }

    // Cập nhật vị trí khi di chuyển
    public void datViTri(int hangMoi, int cotMoi) {
        this.hang = hangMoi;
        this.cot = cotMoi;
    }
}