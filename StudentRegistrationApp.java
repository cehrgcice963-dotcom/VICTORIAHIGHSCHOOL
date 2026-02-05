import javafx.application.Application;
import javafx.geometry.Insets;
import javafx.scene.Scene;
import javafx.scene.control.*;
import javafx.scene.layout.GridPane;
import javafx.stage.Stage;

import java.io.FileWriter;
import java.io.IOException;
import java.time.LocalDate;

public class StudentRegistrationApp extends Application {

    private static int counter = 1;

    @Override
    public void start(Stage stage) {

        TextField fname = new TextField();
        TextField lname = new TextField();
        TextField email = new TextField();
        TextField cemail = new TextField();
        PasswordField pass = new PasswordField();
        PasswordField cpass = new PasswordField();

        ComboBox<Integer> year = new ComboBox<>();
        ComboBox<String> month = new ComboBox<>();
        ComboBox<Integer> day = new ComboBox<>();

        for (int y = 1965; y <= 2010; y++) year.getItems().add(y);
        month.getItems().addAll("Jan","Feb","Mar","Apr","May","Jun","Jul","Aug","Sep","Oct","Nov","Dec");
        for (int d = 1; d <= 31; d++) day.getItems().add(d);

        ToggleGroup gender = new ToggleGroup();
        RadioButton male = new RadioButton("Male");
        RadioButton female = new RadioButton("Female");
        male.setToggleGroup(gender);
        female.setToggleGroup(gender);

        ComboBox<String> dept = new ComboBox<>();
        dept.getItems().addAll("Civil","CSE","Electrical","E&C","Mechanical");

        TextArea output = new TextArea();
        output.setEditable(false);

        Button submit = new Button("Submit");

        submit.setOnAction(e -> {
            try {
                String id = LocalDate.now().getYear() + "-" + String.format("%05d", counter++);
                String genderVal = male.isSelected() ? "M" : "F";
                String record = id + " | " + fname.getText() + " " + lname.getText()
                        + " | " + genderVal + " | " + dept.getValue()
                        + " | " + email.getText();

                output.appendText(record + "\n");

                FileWriter fw = new FileWriter("students.csv", true);
                fw.write(record + "\n");
                fw.close();

            } catch (IOException ex) {
                ex.printStackTrace();
            }
        });

        GridPane grid = new GridPane();
        grid.setPadding(new Insets(10));
        grid.setVgap(8);
        grid.setHgap(8);

        grid.add(new Label("First Name"),0,0); grid.add(fname,1,0);
        grid.add(new Label("Last Name"),0,1); grid.add(lname,1,1);
        grid.add(new Label("Email"),0,2); grid.add(email,1,2);
        grid.add(new Label("Confirm Email"),0,3); grid.add(cemail,1,3);
        grid.add(new Label("Password"),0,4); grid.add(pass,1,4);
        grid.add(new Label("Confirm Password"),0,5); grid.add(cpass,1,5);

        grid.add(new Label("DOB"),0,6);
        grid.add(year,1,6); grid.add(month,2,6); grid.add(day,3,6);

        grid.add(male,1,7); grid.add(female,2,7);
        grid.add(new Label("Department"),0,8); grid.add(dept,1,8);
        grid.add(submit,1,9);
        grid.add(output,4,0,1,10);

        stage.setScene(new Scene(grid, 900, 400));
        stage.setTitle("Student Registration");
        stage.show();
    }

    public static void main(String[] args) {
        launch();
    }
}