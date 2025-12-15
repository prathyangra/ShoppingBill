package src;
import java.util.Scanner;
public class ShoppingBill {
	public static void main(String args[]) {
		Scanner s=new Scanner(System.in);
		System.out.println("Enter Product Price: ");
		double price=s.nextDouble();
		System.out.println("Enter Quantity: ");
		int qty=s.nextInt();
		double total=price*qty;
		double discount=total*0.10;
		double finalAmount=total-discount;
		System.out.println("Total Amount: "+total);
		System.out.println("Discount: "+discount);
		System.out.println("Final Amount: "+finalAmount);
	}
}
