package com.chess;

import com.chess.gui.MainFrame;
import javax.swing.SwingUtilities;

public class Main {
    public static void main(String[] args) {
        // Dùng SwingUtilities để khởi chạy GUI an toàn trên luồng giao diện của Java
        SwingUtilities.invokeLater(() -> {
            // Tạo mới cửa sổ chính và cho hiển thị lên màn hình
            MainFrame cuaSoGame = new MainFrame();
            cuaSoGame.setVisible(true);
        });
    }
}