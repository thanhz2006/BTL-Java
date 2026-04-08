package com.chess.engine.pieces;

public class Tot extends Piece { // Tốt (Pawn)
    public Tot(int hang, int cot, boolean laMauTrang) {
        super(hang, cot, laMauTrang);
    }

    @Override
    public boolean nuocDiHopLe(int hangMoi, int cotMoi) {
        int huongDi = laMauTrang ? -1 : 1; // Trắng đi lên (hàng giảm), Đen đi xuống (hàng tăng)
        int hangXuatPhat = laMauTrang ? 6 : 1;
        
        // Đi thẳng 1 bước
        if (cotMoi == this.cot && hangMoi == this.hang + huongDi) {
            return true;
        }
        
        // Đi thẳng 2 bước từ vị trí ban đầu
        if (cotMoi == this.cot && this.hang == hangXuatPhat && hangMoi == this.hang + 2 * huongDi) {
            return true;
        }

        // Ăn chéo 1 bước
        if (Math.abs(cotMoi - this.cot) == 1 && hangMoi == this.hang + huongDi) {
            return true;
        }

        return false;
    }

    @Override
    public String layTen() {
        return "Tot";
    }

    @Override
    public String layBieuTuong() {
        return laMauTrang ? "♙" : "♟";
    }
}