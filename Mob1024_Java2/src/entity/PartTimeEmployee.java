package entity;

public class PartTimeEmployee extends Employee{
private double workingHours;
private double hourlyRate;
public PartTimeEmployee(String id, String name, double workingHours, double hourlyRate) {
	super(id, name, 0);
	setWorkingHours(workingHours);
	setHourlyRate(hourlyRate);
}
public double getWorkingHours() {
	return workingHours;
}
public void setWorkingHours(double workingHours) {
	if(workingHours < 0) {
		throw new IllegalArgumentException("BẠN NHẬP SAI!!");
	}
	this.workingHours=workingHours;
}
public double getHourlyRate() {
	return hourlyRate;
}
public void setHourlyRate(double hourlyRate) {
	if(hourlyRate < 0) {
		throw new IllegalArgumentException("BẠN NHẬP SAI!!");
	}
	this.hourlyRate=hourlyRate;
}
@Override
public double income() {
	return workingHours*hourlyRate;
}
}
