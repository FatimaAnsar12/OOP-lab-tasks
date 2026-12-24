import javafx.application.Application;
import javafx.geometry.*;
import javafx.scene.Scene;
import javafx.scene.control.*;
import javafx.scene.layout.*;
import javafx.stage.Stage;
import java.io.*;

public class FileHandling extends Application{
public void start(Stage stage ){
Label l1=new Label("STUDENT NAME: ");
TextField t1=new TextField ();
t1.setPromptText("Enter your Name ");

Label l2=new Label("STUDENT REG: ");
TextField t2=new TextField ();
t2.setPromptText("Enter your RegNo. : ");

Label l3=new Label();

Button b1=new Button("SAVE");
Button b2=new Button("VIEW RECORDS ");
Button b3=new Button("CLEAR");

b1.setOnAction(e->{
	String name=t1.getText().trim();
	String RegNo=t2.getText().trim();
	if(name.isEmpty() || RegNo.isEmpty()){
	l3.setText("PLEASE FILL IN THE BOX");
	return;
	}
	try{
	FileWriter fw=new FileWriter("students_records.txt",true);
	BufferedWriter bw=new BufferedWriter (fw);
	bw.write("STUDENT NAME:" + name);
	bw.newLine();
	bw.write("STUDENT RegNo:" + RegNo);
	bw.newLine();
	bw.close();
	l3.setText("File saved successfully ! ");
	t1.clear();
	t2.clear();
	
	}
	catch(IOException ex){
	l3.setText("FILE SAVEING ERROR");
	ex.printStackTrace();
	}

	
});
	TextArea area=new TextArea();
	area.setEditable(false);
	area.setWrapText(true);
	
b2.setOnAction(e->{
	try {
	
	FileReader fr=new FileReader("students_records.txt");
	BufferedReader br=new BufferedReader(fr);
	String line;
	String records=" ";
	while((line=br.readLine())!=null){
		records=records + line + "\n";
	}
	br.close();
	if(records.isEmpty()){
	l3.setText("FILE IS EMPTY");}
	else{
		area.setText(records);	}
}
	catch (IOException ex){
	l3.setText("ERROR WHILE READING");
	};
	
});
b3.setOnAction(e->{
	t1.clear();
	t2.clear();
	area.clear();});

GridPane grid = new GridPane();

grid.setHgap(15);
grid.setVgap(20);

grid.add(l1, 0, 0);
grid.add(t1, 1, 0);
grid.add(l2, 0, 1);
grid.add(t2, 1, 1);
grid.add(b1,0,2);
grid.add(b2,1,2);
grid.add(b3,2,2);
grid.add(l3,0,3);
grid.add(area,0,5,50,50);
grid.setPadding(new Insets(20));
grid.setAlignment(Pos.CENTER);
VBox root=new VBox(10);
root.getChildren().add(grid);

Scene scene=new Scene(root,750,500);
stage.setScene(scene);
stage.setTitle("FILE HANDLING PRACTICE");
stage.show();
}
public static void main(String[]args){

	launch(args);}
	}
