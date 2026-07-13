package hw8;

import java.util.ArrayList;
import java.util.Collections;
import java.util.HashSet;
import java.util.Iterator;
import java.util.TreeSet;

//• 請寫一隻程式,能印出不重複的Train物件
//
//• 請寫一隻程式,讓Train物件印出時,能以班次編號由大到小印出
//
//• 承上,不僅能讓班次編號由大排到小印出, 還可以不重複印出Train物件
//
//• (以上三題請根據使用的集合,練習各種取值寫法,如迭代器、for迴圈或foreach等)
public class TrainTest {

    public static void main(String[] args) {

        Train t1 = new Train(202, "普悠瑪", "樹林", "花蓮", 400);
        Train t2 = new Train(1254, "區間", "屏東", "基隆", 700);
        Train t3 = new Train(118, "自強", "高雄", "台北", 500);
        Train t4 = new Train(1288, "區間", "新竹", "基隆", 400);
        Train t5 = new Train(122, "自強", "台中", "花蓮", 600);
        Train t6 = new Train(1222, "區間", "樹林", "七堵", 300);
        Train t7 = new Train(1254, "區間", "屏東", "基隆", 700);

        //==============================
        // 第一題 HashSet 去除重複
        //==============================

        System.out.println("===== 第一題 =====");

        HashSet<Train> hs = new HashSet<>();

        hs.add(t1);
        hs.add(t2);
        hs.add(t3);
        hs.add(t4);
        hs.add(t5);
        hs.add(t6);
        hs.add(t7);

        Iterator<Train> it = hs.iterator();

        while (it.hasNext()) {
            System.out.println(it.next());
        }

        //==============================
        // 第二題 ArrayList 排序
        //==============================

        System.out.println("\n===== 第二題 =====");

        ArrayList<Train> list = new ArrayList<>();

        list.add(t1);
        list.add(t2);
        list.add(t3);
        list.add(t4);
        list.add(t5);
        list.add(t6);
        list.add(t7);

        Collections.sort(list);

        for (Train train : list) {
            System.out.println(train);
        }

        //==============================
        // 第三題 TreeSet 排序+去重複
        //==============================

        System.out.println("\n===== 第三題 =====");

        TreeSet<Train> ts = new TreeSet<>();

        ts.add(t1);
        ts.add(t2);
        ts.add(t3);
        ts.add(t4);
        ts.add(t5);
        ts.add(t6);
        ts.add(t7);

        for(Train train : ts) {
            System.out.println(train);
        }

    }

}
