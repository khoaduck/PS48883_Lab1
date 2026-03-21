package entity;

public class Employee {
private String id;
private String name;
private double basicSalary;
public Employee(String id, String name, double basicSalary) {
    setId(id);
    setName(name);
    setBasicSalary(basicSalary);
}
public String getId() {
	return id;
}
public void setId(String id) {
	if(id == null || id.trim().isBlank()) {
		throw new IllegalArgumentException("KHÔNG ĐƯỢC RỖNG!!");
	}
	this.id=id;
}
public String getName() {
	return name;
}
public void setName(String name) {
	this.name=name;
}
public double getBasicSalary() {
	return basicSalary;
}
public void setBasicSalary(double basicSalary) {
	if(basicSalary < 0) {
		throw new IllegalArgumentException("BẠN ĐÃ NHẬP SAI!!");
	}
	this.basicSalary=basicSalary;
}
public double income() {
	return basicSalary;
}
@Override
public String toString() {
	return "Employee [id=" + id + ", name=" + name + ", income()=" + income() + "]";
}

}
