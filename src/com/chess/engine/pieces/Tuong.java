package com.chess.engine.pieces;

public class Tuong extends Piece { // Tượng (Bishop)
    public Tuong(int hang, int cot, boolean laMauTrang) {
        super(hang, cot, laMauTrang);
    }

    @Override
    public boolean nuocDiHopLe(int hangMoi, int cotMoi) {
        // Đi chéo
        return Math.abs(hangMoi - this.hang) == Math.abs(cotMoi - this.cot);
    }

    @Override
    public String layTen() { return "Tuong"; }

    @Override
    public String layBieuTuong() { return laMauTrang ? "♗" : "♝"; }
}