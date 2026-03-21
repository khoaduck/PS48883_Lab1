package mainpackage;

import java.util.ArrayList;
import entity.*;
public class mainLab1 {
	public static void main(String[] args) {
		ArrayList<Product> listProduct = new ArrayList<Product>();
		Product p1 = new Product("Vs02", "Áo gió", 10);
		listProduct.add(p1);
		listProduct.add(new Product("vs03", "Áo ba lỗ", 8));
		listProduct.add(new ImportedProduct("vs08", "Quần jean", 13, 0.2,2));
		listProduct.add(new ImportedProduct("vs09", "Quần tây", 14, 0.3,2));
		listProduct.add(new ImportedProduct("vs04", "Quần short", 8, 0.1,2));
	for(Product p : listProduct) {
		System.out.println(p.toString());
	}
	}
}
