package com.chess.engine.pieces;

public class Vua extends Piece { // Vua (King)
    public Vua(int hang, int cot, boolean laMauTrang) {
        super(hang, cot, laMauTrang);
    }

    @Override
    public boolean nuocDiHopLe(int hangMoi, int cotMoi) {
        // Đi 1 ô xung quanh
        return Math.abs(hangMoi - this.hang) <= 1 && Math.abs(cotMoi - this.cot) <= 1;
    }

    @Override
    public String layTen() { return "Vua"; }

    @Override
    public String layBieuTuong() { return laMauTrang ? "♔" : "♚"; }
}