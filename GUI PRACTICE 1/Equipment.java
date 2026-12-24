import javafx.application.Application;
import javafx.geometry.Insets;
import javafx.scene.Scene;
import javafx.scene.control.Button;
import javafx.scene.control.Label;
import javafx.scene.control.TextField;
import javafx.scene.layout.GridPane;
import javafx.scene.layout.HBox;
import javafx.scene.layout.VBox;
import javafx.stage.Stage;

public class Equipment extends Application{
@Override
public void start(Stage stage){

Label l1=new Label("Student Name:");
TextField t1=new TextField();
t1.setPromptText("Enter your name here ");

Label l2=new Label("Student Reg No.:");
TextField t2=new TextField();
t2.setPromptText("Enter your RegNo. here ");

Label l3=new Label();

Button b1=new Button("NEXT");
b1.setOnAction(e->{

if(t1.getText().isEmpty() && t2.getText().isEmpty()){
	l3.setText("please fill in the box");}
else{
	System.out.println(t1.getText() + "|" + t2.getText());
Stage s2=new Stage();
stage.hide();
Label s2l1=new Label("Student Name:" + " " + t1.getText());
Label s2l2=new Label("Student Reg No.:" + " " + t2.getText());

Label s2l3=new Label("Equipment name:");
TextField s2t3=new TextField();
s2t3.setPromptText("Enter your EQ Name here");

Label s2l4=new Label("DailyRate:");
TextField s2t4=new TextField();
s2t4.setPromptText("Enter your DailyRate here");

Label s2l5=new Label("RentalDays");
TextField s2t5=new TextField();
s2t5.setPromptText("Enter your rental days  here");

Label s2l8=new Label(s2t3.getText() + "|" + s2t4.getText() + "|" + s2t5.getText());
Label s2l9=new Label();

Label s2l10=new Label();
Label s2l11=new Label();
Label s2l12=new Label();
Label s2l13=new Label();
Label s2l14=new Label();
Label s2l15=new Label();

Button s2b1=new Button("CALCULATE RENTAL");
Button s2b2=new Button("BACK");
Button s2b3=new Button("CLEAR");
Button s2b4=new Button("EXIT");

s2b4.setOnAction(e1->{
	s2.close();
	});
s2b3.setOnAction(e2->{
	s2t3.clear();
	s2t4.clear();
	s2t5.clear();
});
s2b2.setOnAction(e3->{
s2.close();
stage.show();
});

s2b1.setOnAction(e4->{
String name=t1.getText().trim();
String EQ=s2t3.getText().trim();
	if(EQ.isEmpty()){
	s2l9.setText("eq cannot be empty");
}

	
int day;
try{
	day=Integer.parseInt(s2t5.getText().trim());
	if(day<=0){
	s2l9.setText("no must be greater than 0");
return;
}}
catch(NumberFormatException ex){
	s2l9.setText("no must be valid");
return;}

double rate;
try{
 rate = Double.parseDouble(s2t4.getText().trim());
            if (rate <= 0 ){
	s2l9.setText("rate must be bigger than 0");
return;
}}
 catch (NumberFormatException ex) {
            s2l9.setText("Daily rate must be a valid number.");
            return;
}
RentalApp r = new RentalApp(name,EQ,day,rate) ;

s2l10.setText("eq name:" + r.getEqName());
s2l11.setText("eq days:" + r. getRentalDays());
s2l12.setText("eq rate:" + r.getDailyRate());
s2l13.setText("eq subtotal:" + r.calculateSubTotal());
s2l14.setText("eq discount:" + r.calculateDiscount());
s2l15.setText("eq TOTAL:" + r.calculateTotal());

HBox hb1=new HBox(200,s2l10);
HBox hb2=new HBox(200,s2l11);
HBox hb3=new HBox(200,s2l12);
HBox hb4=new HBox(200,s2l13);
HBox hb5=new HBox(200,s2l14);
HBox hb6=new HBox(200,s2l15);
VBox vb1=new VBox(20,hb1,hb2,hb3,hb4,hb5,hb6);
Scene sc2=new Scene(vb1,700,600);
s2.setScene(sc2);
s2.show();
});
Label s2l6=new Label("RENTAL INPUTS");
s2l6.setStyle("-fx-font-weight:bold;");
Label s2l7=new Label("RENTAL summary");
s2l7.setStyle("-fx-font-weight:bold;");


HBox hb1=new HBox(20,s2l1,s2l2);
HBox hb2=new HBox(100,s2l6,s2l7);
HBox hb3=new HBox(20,s2l3,s2t3);
HBox hb4=new HBox(30,s2l4,s2t4);
HBox hb5=new HBox(30,s2l5,s2t5);
HBox hb6=new HBox(15,s2b1,s2b2,s2b3,s2b4);
HBox hb7=new HBox(100,hb3,s2l8);
VBox v1=new VBox(20,hb1,hb2,hb7,hb4,hb5,hb6);
 Scene scene2=new Scene(v1,700,500);
s2.setScene(scene2);
s2.setTitle("RENTA DETAILS FORM");
s2.show();


}
});


GridPane grid=new GridPane();
grid.setHgap(10);
grid.setVgap(15);
grid.setPadding(new Insets(25));

grid.add(l1,0,0);
grid.add(t1,1,0);

grid.add(l2,0,1);
grid.add(t2,1,1);

grid.add(b1,0,2);
grid.add(l3,0,3);

VBox root=new VBox(10);
root.getChildren().add(grid);

Scene scene = new Scene(root,450,350);
stage.setScene(scene);
stage.setTitle("REGISTATION FORM");	
stage.show();
}

public static void main(String []args){
	launch(args);
}
	}

