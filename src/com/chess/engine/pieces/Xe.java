package com.chess.engine.pieces;

public class Xe extends Piece { // Xe (Rook)
    public Xe(int hang, int cot, boolean laMauTrang) {
        super(hang, cot, laMauTrang);
    }

    @Override
    public boolean nuocDiHopLe(int hangMoi, int cotMoi) {
        return (hangMoi == this.hang || cotMoi == this.cot); // Đi dọc hoặc ngang
    }

    @Override
    public String layTen() { return "Xe"; }

    @Override
    public String layBieuTuong() { return laMauTrang ? "♖" : "♜"; }
}