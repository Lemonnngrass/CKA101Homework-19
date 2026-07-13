package hw7;

import java.io.BufferedWriter;
import java.io.FileWriter;
import java.io.IOException;

public class WriteData {

    public static void main(String[] args) {

        try {
            FileWriter fw = new FileWriter("Data.txt", true); // true：append
            BufferedWriter bw = new BufferedWriter(fw);

            for (int i = 1; i <= 10; i++) {
                int num = (int)(Math.random() * 1000) + 1;
                bw.write(num + " ");
            }

            bw.newLine();   // 每次執行換一行

            bw.close();
            fw.close();

            System.out.println("資料寫入完成!");

        } catch (IOException e) {
            e.printStackTrace();
        }

    }

}