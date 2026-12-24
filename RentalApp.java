public class RentalApp{
private String studentName;
private String equipmentName;
private int rentalDays;
private double dailyRate;

public RentalApp(String studentName,String equipmentName,int rentalDays,double dailyRate){
	this.studentName=studentName;
	this.equipmentName=equipmentName;
	this.rentalDays=rentalDays;
	this.dailyRate=dailyRate;
	}

public String getName(){
	return this.studentName;
	}
public void setName(String studentName){
	this.studentName=studentName;}

public String getEqName(){
	return this.equipmentName;

	}
public void setEqName(String equipmentName){
	this.equipmentName=equipmentName;}

public int getRentalDays(){
	return this.rentalDays;
	}
public void setRentalDays(){
	this.rentalDays=rentalDays;
	}

public void setDailyRate(int DailyRate){
	this.dailyRate=dailyRate;
}

public double getDailyRate(){
	return this.dailyRate;
}

public double calculateSubTotal(){
	return rentalDays*dailyRate;
	

}
public double  calculateDiscount(){
	if(rentalDays==5 ||rentalDays>5){
	return 	calculateSubTotal()* 0.15;}
else{
	return 0.0;
	}
}
public double calculateTotal(){
	return  calculateSubTotal()-calculateDiscount();
}
@Override
public String toString(){
	return "studentName" + studentName + "/n" + "equipmentName" + equipmentName + "/n" + 	"rentalDays" + rentalDays + "/n" + "dailyRate" + dailyRate;
	





}
}
