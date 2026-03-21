package entity;

public class FullTimeEmployee extends Employee {
private double bonus;
private double penalty;
public FullTimeEmployee(String id, String name, double basicSalary, double bonus, double penalty) {
	super(id, name, basicSalary);
	setBonus(bonus);
	setPenalty(penalty);
}
public double getBonus() {
	return bonus;
}
public void setBonus(double bonus) {
	if(bonus < 0) {
		throw new IllegalArgumentException("BẠN NHẬP SAI!!");
	}
	this.bonus=bonus;
}
public double getPenalty() {
	return penalty;
}
public void setPenalty(double penalty) {
	if(penalty < 0) {
		throw new IllegalArgumentException("BẠN NHẬP SAI!!");
	}
	this.penalty=penalty;
}
@Override
public double income() {
	return getBasicSalary() + bonus - penalty;
}
}
