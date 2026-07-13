package hw7;

import java.io.BufferedReader;
import java.io.File;
import java.io.FileReader;
import java.io.IOException;

public class FileReadTxt {

	public static void main(String[] args) {

        File file = new File("Sample.txt");

        // 計算位元組(Byte)
        long byteCount = file.length();

        int charCount = 0;
        int lineCount = 0;

        try {
            FileReader fr = new FileReader(file);
            BufferedReader br = new BufferedReader(fr);

            String str;

            while ((str = br.readLine()) != null) {

                lineCount++;

                // 每一列的字元數
                charCount += str.length();
            }

            br.close();
            fr.close();

            System.out.println("Sample.txt檔案共有"
                    + byteCount + "個位元組，"
                    + charCount + "個字元，"
                    + lineCount + "列資料");

        } catch (IOException e) {
            e.printStackTrace();
        }

    }
}
