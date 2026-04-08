package com.chess.engine.pieces;

public class Ma extends Piece { // Mã (Knight)
    public Ma(int hang, int cot, boolean laMauTrang) {
        super(hang, cot, laMauTrang);
    }

    @Override
    public boolean nuocDiHopLe(int hangMoi, int cotMoi) {
        // Đi hình chữ L
        int h = Math.abs(hangMoi - this.hang);
        int c = Math.abs(cotMoi - this.cot);
        return (h == 2 && c == 1) || (h == 1 && c == 2);
    }

    @Override
    public String layTen() { return "Ma"; }

    @Override
    public String layBieuTuong() { return laMauTrang ? "♘" : "♞"; }
}