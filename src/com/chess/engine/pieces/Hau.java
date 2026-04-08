package com.chess.engine.pieces;

public class Hau extends Piece { // Hậu (Queen)
    public Hau(int hang, int cot, boolean laMauTrang) {
        super(hang, cot, laMauTrang);
    }

    @Override
    public boolean nuocDiHopLe(int hangMoi, int cotMoi) {
        // Đi dọc, ngang hoặc chéo
        boolean docNgang = (hangMoi == this.hang || cotMoi == this.cot);
        boolean cheo = Math.abs(hangMoi - this.hang) == Math.abs(cotMoi - this.cot);
        return docNgang || cheo;
    }

    @Override
    public String layTen() { return "Hau"; }

    @Override
    public String layBieuTuong() { return laMauTrang ? "♕" : "♛"; }
}