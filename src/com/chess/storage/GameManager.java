package com.chess.storage;

import com.chess.engine.Board;
import java.io.*;

public class GameManager {
    
    // Hàm lưu trạng thái bàn cờ vào file
    public static void luuGame(Board banCo, String tenFile) {
        try (ObjectOutputStream oos = new ObjectOutputStream(new FileOutputStream(tenFile))) {
            oos.writeObject(banCo);
            System.out.println("Đã lưu game vào file " + tenFile);
        } catch (IOException e) {
            System.out.println("Lỗi khi lưu game: " + e.getMessage());
            e.printStackTrace();
        }
    }

    // Hàm tải trạng thái bàn cờ từ file
    public static Board taiGame(String tenFile) throws IOException, ClassNotFoundException {
        try (ObjectInputStream ois = new ObjectInputStream(new FileInputStream(tenFile))) {
            Board banCo = (Board) ois.readObject();
            System.out.println("Đã tải game từ file " + tenFile);
            return banCo;
        }
    }
}