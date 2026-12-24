import javafx.application.Application;
import javafx.stage.Stage;
import javafx.scene.Scene;
import javafx.scene.control.Button;
import javafx.scene.control.*;
import javafx.scene.layout.*;
import javafx.geometry.*;
public class Practice extends Application{
@Override 
public void start(Stage stage){

Label l1=new Label("USERNAME1");
TextField t1=new TextField();
t1.setPromptText("Enter your Name");
RadioButton r1=new RadioButton("MALE");
RadioButton r2=new RadioButton("FEMALE");


Label l2=new Label("USERNAME2");
TextField t2=new TextField();
t2.setPromptText("Enter your Name");
RadioButton r3=new RadioButton("MALE");
RadioButton r4=new RadioButton("FEMALE");


Label l3=new Label("USERNAME3");
TextField t3=new TextField();
t3.setPromptText("Enter your Name");
RadioButton r5=new RadioButton("MALE");
RadioButton r6=new RadioButton("FEMALE");



ToggleGroup group1=new ToggleGroup();
r1.setToggleGroup(group1);
r2.setToggleGroup(group1);

ToggleGroup group2=new ToggleGroup();
r3.setToggleGroup(group2);
r4.setToggleGroup(group2);

ToggleGroup group3=new ToggleGroup();
r5.setToggleGroup(group3);
r6.setToggleGroup(group3);

CheckBox c1=new CheckBox("I am not Robot");
Label l4=new Label();
Label l5=new Label();


Button b1=new Button("NEXT");
Button b2=new Button("CLOSE");
b2.setOnAction(e->{
stage.close();});


b1.setOnAction(e->{

if(t1.getText().isEmpty() ||t2.getText().isEmpty() ||t3.getText().isEmpty() ||(!c1.isSelected())){
	l5.setText("please enter username and check robort");}
else{
Stage s2=new Stage();
stage.hide();

Label s2l1=new Label("REGISTRATION NUMBER 1");
TextField s2t1=new TextField();
s2t1.setPromptText("Enter REG Number 1 here");

Label s2l2=new Label("REGISTRATION NUMBER 2");
TextField s2t2=new TextField();
s2t2.setPromptText("Enter REG Number 2 here");

Label s2l3=new Label("REGISTRATION NUMBER 3");
TextField s2t3=new TextField();
s2t3.setPromptText("Enter REG Number 3 here");

Label s2l4=new Label();


Button s2b1=new Button("SAVE");
Button s2b2=new Button("PREVIOUS");
Button s2b3=new Button("CLEAR");
Button s2b4=new Button("CLOSE");

s2b4.setOnAction(e1->{
s2.close();});

s2b3.setOnAction(e2->{
s2t1.clear();
s2t2.clear();
s2t3.clear();});

s2b2.setOnAction(e3->{
s2.close();
stage.show();});

s2b1.setOnAction(e4->{
s2l4.setText("INFORMATION SAVED");
System.out.println("saved");});

GridPane grid2=new GridPane();
grid2.setHgap(15);
grid2.setVgap(20);

grid2.add(s2l1,0,0);
grid2.add(s2t1,1,0);

grid2.add(s2l2,0,1);
grid2.add(s2t2,1,1);

grid2.add(s2l3,0,2);
grid2.add(s2t3,1,2);

grid2.add(s2b1,0,3);
grid2.add(s2b2,1,3);

grid2.add(s2b3,0,4);
grid2.add(s2b4,1,4);

grid2.add(s2l4,0,5);

VBox root1=new VBox(10);
root1.getChildren().add(grid2);
Scene scene1=new Scene(root1,400,300);
s2.setTitle("NEXT INTERFACE");
s2.setScene(scene1);
s2.show();}


});









GridPane grid=new GridPane();
grid.setHgap(10);
grid.setVgap(15);
grid.setPadding(new Insets(25));
grid.setAlignment(Pos.CENTER);


grid.add(l1,0,0);
grid.add(t1,1,0);
grid.add(r1,2,0);
grid.add(r2,3,0);

grid.add(l2,0,1);
grid.add(t2,1,1);
grid.add(r3,2,1);
grid.add(r4,3,1);


grid.add(l3,0,2);
grid.add(t3,1,2);
grid.add(r5,2,2);
grid.add(r6,3,2);


grid.add(b1,0,3);
grid.add(b2,1,3);
grid.add(c1,0,4,5,5);
grid.add(l4,0,5);
grid.add(l5,0,6,5,5);

VBox root=new VBox(50);
root.getChildren().add(grid);

Scene scene=new Scene(root,500,400);
stage.setTitle("JAVAFX GUI");
stage.setScene(scene);
stage.show();
}
public static void main (String args[]){
	launch (args);}
	}


















