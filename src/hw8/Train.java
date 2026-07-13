package hw8;

import java.util.Objects;

//請設計一個Train類別,並包含以下屬性:
//- 班次 number,型別為int - 車種 type,型別為String - 出發地 start,型別為String
//- 目的地 dest,型別為String - 票價 price,型別為double
//• 設計對應的getter/setter方法,並在main方法裡透過建構子產生以下7個Train的物件,放到每小題
//需使用的集合裡
//- (202, “普悠瑪”, “樹林”, “花蓮”, 400)
//- (1254, “區間”, “屏東”, “基隆”, 700)
//- (118, “自強”, “高雄”, “台北”, 500)
//- (1288, “區間”, “新竹”, “基隆”, 400)
//- (122, “自強”, “台中”, “花蓮”, 600)
//- (1222, “區間”, “樹林”, 七堵, 300)
//- (1254, “區間”, “屏東”, “基隆”, 700)
public class Train implements Comparable<Train> {

    private int number;
    private String type;
    private String start;
    private String dest;
    private double price;

    // Setter
    public void setNumber(int number) {
        this.number = number;
    }

    public void setType(String type) {
        this.type = type;
    }

    public void setStart(String start) {
        this.start = start;
    }

    public void setDest(String dest) {
        this.dest = dest;
    }

    public void setPrice(double price) {
        this.price = price;
    }

    // Getter
    public int getNumber() {
        return number;
    }

    public String getType() {
        return type;
    }

    public String getStart() {
        return start;
    }

    public String getDest() {
        return dest;
    }

    public double getPrice() {
        return price;
    }

    // 建構子
    public Train(int number, String type, String start, String dest, double price) {
        this.number = number;
        this.type = type;
        this.start = start;
        this.dest = dest;
        this.price = price;
    }

    public Train(int number) {
        this(number, "-", "-", "-", 0);
    }

    public Train(String type) {
        this(0, type, "-", "-", 0);
    }

    public Train() {
        this(0, "-", "-", "-", 0);
    }

    // 顯示資料
    public void display() {
        System.out.println("班次：" + number);
        System.out.println("車種：" + type);
        System.out.println("出發地：" + start);
        System.out.println("目的地：" + dest);
        System.out.println("票價：" + price);
        System.out.println("=================");
    }

    // Comparable
    @Override
    public int compareTo(Train t) {

        // 大到小排序
        if (this.number < t.number) {
            return 1;
        } else if (this.number == t.number) {
            return 0;
        } else {
            return -1;
        }
    }

    // 判斷是否相同
    @Override
    public boolean equals(Object obj) {

        if (this == obj)
            return true;

        if (obj != null && this.getClass() == obj.getClass()) {

            if (obj instanceof Train t) {

                if (this.number == t.number &&
                    this.type.equals(t.type) &&
                    this.start.equals(t.start) &&
                    this.dest.equals(t.dest) &&
                    this.price == t.price) {

                    return true;
                }

            }

        }

        return false;
    }

    // HashCode
    @Override
    public int hashCode() {

        final int prime = 31;
        int result = 1;

        result = prime * result + number;
        result = prime * result + (type == null ? 0 : type.hashCode());
        result = prime * result + (start == null ? 0 : start.hashCode());
        result = prime * result + (dest == null ? 0 : dest.hashCode());

        long temp = Double.doubleToLongBits(price);
        result = prime * result + (int)(temp ^ (temp >>> 32));

        return result;
    }

    @Override
    public String toString() {
        return number + "\t" +
               type + "\t" +
               start + "\t" +
               dest + "\t" +
               price;
    }

}