package mainpackage;

import java.util.ArrayList;

import entity.Employee;
import entity.FullTimeEmployee;
import entity.PartTimeEmployee;

public class mainlab1_2 {
public static void main(String[] args) {
	ArrayList<Employee> list = new ArrayList<Employee>();
	
	
	list.add(new FullTimeEmployee("FT01", "An", 5000, -1, 200));
    list.add(new FullTimeEmployee("FT02", "Binh", 6000, 500, 100));
    list.add(new PartTimeEmployee("PT01", "Cuong", 80, 50));
    list.add(new PartTimeEmployee("PT02", "Dung", 60, 60));
    list.add(new FullTimeEmployee("FT03", "Huy", 5500, 800, 300));
    System.out.println("Danh sách nhân viên:");
    for (Employee e : list) {
        System.out.println(e);
    }
    Employee max = list.get(0);
    for (Employee e : list) {
        if (e.income() > max.income()) {
            max = e;
        }
    }

    System.out.println("\nNhân viên có thu nhập cao nhất:");
    System.out.println(max);  
}
}
