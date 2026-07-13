package hw5;
//請另外建立一個MyRectangleMain類別,此類別只有main方法
//(1) 使用public MyRectangle()建構子建立物件,設定width, depth為10, 20,透過getArea()印出結果
//(2) 使用public MyRectangle(double width, double depth)建構子建立物件,設定width, depth為10, 20,透過getArea()印出結果
public class MyRectangleMain {

	public static void main(String[] args) {
		
		//(1) MyRectangle()
		MyRectangle mr1 = new MyRectangle();
		
		mr1.setWidth(10);
		mr1.setDepth(20);
		System.out.println("mr1 面積為 " + mr1.getArea());
		
		//(2) MyRectangle(double width, double depth)
		MyRectangle mr2 = new MyRectangle(10, 20);
		System.out.println("mr2 面積為 " + mr2.getArea());
		
	}
}
