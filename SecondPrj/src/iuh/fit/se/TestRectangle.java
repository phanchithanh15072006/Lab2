/**
 *@description:the object is a rectangle
 *@author:Phan Chí Thanh
 *@version:1.0
 *@created:Aug 27, 2025 10:04:45 PM
 */
package iuh.fit.se;

import java.util.Scanner;

public class TestRectangle {
public static void main(String[] args) {
		Scanner sc = new Scanner(System.in);
		
		try {
			System.out.print("Nhap chieu dai: ");
			double length = sc.nextDouble();
			System.out.print("Nhap chieu rong: ");
			double width = sc.nextDouble();
		
			Rectangle rect = new Rectangle(length, width);
			
		    System.out.println("Chieu dai: " + rect.getLength());
		    System.out.println("Chieu rong: " + rect.getWidth());
		    System.out.println("Dien tich: " + rect.getArea());
		    System.out.println("Chu vi: " + rect.getPerimeter());
		    System.out.println("Thong tin: " + rect.toString());
		
		} catch(IllegalArgumentException e) {
			System.out.println("Loi: " + e.getMessage());
		}
		sc.close();
}
}
