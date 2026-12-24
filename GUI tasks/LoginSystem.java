import javafx.application.Application;
import javafx.stage.Stage;
import javafx.scene.Scene;
import javafx.scene.control.Button;
import javafx.scene.control.*;
import javafx.scene.layout.*;
import javafx.geometry.*;
public class LoginSystem extends Application{
@Override 
public void start(Stage stage){

Label l1=new Label("USERNAME:");
TextField t1=new TextField();
t1.setPromptText("Enter your Name here ");

Label l2=new Label("PASSWORD");
PasswordField p2=new PasswordField();
p2.setPromptText("Enter your Password here ");

CheckBox c1=new CheckBox("I AM NOT A ROBORT");

Button b1=new Button("LOGIN");
Button b2=new Button("CLEAR");

Label result=new Label();

GridPane grid=new GridPane();
grid.setHgap(10);
grid.setVgap(15);

grid.add(l1,0,0);
grid.add(t1,1,0);

grid.add(l2,0,1);
grid.add(p2,1,1);

grid.add(b1,0,2);
grid.add(b2,1,2);

grid.add(result,1,3);
grid.add(c1,1,4);

VBox root=new VBox(10);
root.getChildren().add(grid);
b1.setOnAction(e->{
	String userName=t1.getText();
	String userPassword=p2.getText();

if(userName.isEmpty() || userPassword.isEmpty()){
	result.setText("PLEASE ENTER USERNAME & PASWORD");}
else if(userName.equals("admin") && userPassword.equals("1234")){
	result.setText("WELCOME TO SYSTEM");}
else{
	result.setText("INVALID ENTRY");};
});
b2.setOnAction(e->{
	t1.clear();
	p2.clear();
	result.setText("  ");});


Scene scene=new Scene (root, 400,300);
stage.setTitle("LOGIN SYSTEM");
stage.setScene(scene);
stage.show();
}
public static void main(String args[]){
	launch(args);
}
	}




