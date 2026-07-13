package hw5;
//身為程式設計師的你,收到一個任務,要幫系統的註冊新增驗證碼的功能,請設計一個方法
//genAuthCode(),當呼叫此方法時,會回傳一個8位數的驗證碼,此驗證碼內容包含了英文大小寫
//與數字的亂數組合
public class AuthCode {
	
	public static String genAuthCode() {
		String code = "";
		String str = "ABCDEFGHIJKLMNOPQRSTUVWXYZabcdefghijklmnopqrstuvwxyz0123456789";
		
		for(int i = 0; i < 8; i++) {
			int index = (int)(Math.random() * str.length());
			code += str.charAt(index);
		}
		
		return code;
	}

	public static void main(String[] args) {
		System.out.println("本次隨機產生驗證碼為:");
		System.out.println(genAuthCode());
	}
}
