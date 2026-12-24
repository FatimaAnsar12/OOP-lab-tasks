import javafx.application.Application;
import javafx.geometry.*;
import javafx.scene.Scene;
import javafx.scene.control.*;
import javafx.scene.layout.*;
import javafx.stage.Stage;
import java.io.*;

public class Resturant extends Application{
@Override
public void start(Stage stage){

Label l1=new Label("Customer Name:");
TextField t1=new TextField();
t1.setPromptText("Enter your Name");

Label l2=new Label("Customer's Phone");
TextField t2=new TextField();
t2.setPromptText("Enter your PH#");


Label l3=new Label("Select your table ");
l3.setStyle("-fx-font-weight:bold;");


RadioButton r1=new RadioButton("1");
RadioButton r2=new RadioButton("2");
RadioButton r3=new RadioButton("3");
RadioButton r4=new RadioButton("4");
RadioButton r5=new RadioButton("5");
RadioButton r6=new RadioButton("6");


ToggleGroup grp1=new ToggleGroup();
r1.setToggleGroup(grp1);
r2.setToggleGroup(grp1);
r3.setToggleGroup(grp1);
r4.setToggleGroup(grp1);
r5.setToggleGroup(grp1);
r6.setToggleGroup(grp1);


Label l4=new Label("FOOD ITEMS");
l4.setStyle("-fx-font-weight:bold;");

CheckBox c1=new CheckBox("Hot Dog");
CheckBox c2=new CheckBox("Loaded Fries");
CheckBox c3=new CheckBox("DOUBLE Smash BURGER");
CheckBox c4=new CheckBox("WINGS");
CheckBox c5=new CheckBox("Masala Maggie");
CheckBox c6=new CheckBox("CHICKEN Sandoo");

Label l5=new Label("ORDER TYPE");
l5.setStyle("-fx-font-weight:bold;");

Label l6=new Label();

RadioButton l5r1=new RadioButton("Dine-In");
RadioButton l5r2=new RadioButton("Take awayy");
ToggleGroup grp2=new ToggleGroup();

l5r1.setToggleGroup(grp2);
l5r2.setToggleGroup(grp2);

CheckBox cb1=new CheckBox("EXTRA CHESE,YES PLS!!");

Button b1=new Button("NEXT");
Button b2=new Button("CLEAR");

b1.setOnAction(e->{
	if(t1.getText().isEmpty() || t2.getText().isEmpty()){
	l6.setText("PLEASE FILL IN THE PERSONAL DETAILS");
	}
	else if(!r1.isSelected() || !r2.isSelected() || !r3.isSelected() || !r4.isSelected() 		|| !r5.isSelected() || !r6.isSelected()){
	l6.setText("PLEASE SELECT ANY TABLE");
	}
	else if(!c1.isSelected() || !c2.isSelected() || !c3.isSelected() || !c4.isSelected() 		|| !c5.isSelected() || !c6.isSelected()){
	l6.setText("PLEASE SELECT ANY FOOD ITEM/S");
	}
	else{
	Stage s2=new Stage();
	stage.close();
	














}
});

b2.setOnAction(e->{
	t1.clear();	
	t2.clear();
	r1.setSelected(false);
	r2.setSelected(false);
	r3.setSelected(false);
	r4.setSelected(false);
	r5.setSelected(false);
	r6.setSelected(false);

	c1.setSelected(false);
	c2.setSelected(false);
	c3.setSelected(false);
	c4.setSelected(false);
	c5.setSelected(false);
	c6.setSelected(false);

	l5r1.setSelected(false);
	l5r2.setSelected(false);
	cb1.setSelected(false);

	








});




















HBox hb1=new HBox(20,l1,t1);
HBox hb2=new HBox(10,l2,t2);
HBox hb3=new HBox(50,l3);
HBox hb4=new HBox(20,r1,r2,r3);
HBox hb5=new HBox(20,r4,r5,r6);
HBox hb6=new HBox(50,l4);
HBox hb7=new HBox(10,c1,c2,c3);
HBox hb8=new HBox(10,c4,c5,c6);
HBox hb9=new HBox(50,l5);
HBox hb10=new HBox(20,l5r1);
HBox hb11=new HBox(20,l5r2);
HBox hb12=new HBox(20,cb1);
HBox hb13=new HBox(50,b1,b2);
HBox hb14=new HBox(20,l6);

VBox v1=new VBox(10,hb1,hb2,hb3,hb4,hb5,hb6,hb7,hb8,hb9,hb10,hb11,hb12,hb13,hb14);

Scene scene=new Scene(v1,500,400);
stage.setScene(scene);
stage.setTitle("WELCOME TO FATIMA'S BAWARCHI-KHANA");
stage.show();
}
public static void main(String[]args){
	launch(args);}
	}
































