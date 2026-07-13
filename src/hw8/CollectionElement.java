package hw8;

import java.math.BigInteger;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;

//請建立一個Collection物件並將以下資料加入:
//Integer(100)、Double(3.14)、Long(21L)、Short(“100”)、Double(5.1)、“Kitty”、Integer(100)、
//Object物件、“Snoopy”、BigInteger(“1000”)
//
//• 印出這個物件裡的所有元素(使用Iterator, 傳統for與foreach)
//• 移除不是java.lang.Number相關的物件
//• 再次印出這個集合物件的所有元素,觀察是否已將非Number相關的物件移除成功
public class CollectionElement {

	public static void main(String[] args) {
		
		Collection list = new ArrayList();
		
		list.add(new Integer(100));
		list.add(new Double(3.14));
		list.add(new Long(21L));
		list.add(new Short((short) 100));
		list.add(5.1);
		list.add("kitty");
		list.add(100);
		list.add(new Object());
		list.add("Snoopy");
		list.add(new BigInteger("1000"));
		
		//Interator
		System.out.println("Interator : ");
		
		Iterator objs = list.iterator();
		while(objs.hasNext()) {
			System.out.print(objs.next() + " ");
		}
		
		//for
		System.out.println();
		System.out.println("for : ");
		
		for(int i = 0; i < list.size(); i++) {
			Object obj = ((ArrayList) list).get(i);
			System.out.print(obj + " ");
		}
		
		//foreach
		System.out.println();
		System.out.println("foreach : ");
		
		for(Object obj : list) {
			System.out.print(obj + " ");
		}
		
		//remove
		Iterator removeItem = list.iterator();
		while(removeItem.hasNext()) {
			Object obj = removeItem.next();
			if(!(obj instanceof Number)) {
				removeItem.remove();
			}
		}
		
		System.out.println();
		System.out.println("非Number相關的物件移除後 : ");
		Iterator afterremove = list.iterator();
		while(afterremove.hasNext()) {
			System.out.print(afterremove.next() + " ");
		}
	}
}
