import javafx.application.Application;
import javafx.geometry.Insets;
import javafx.scene.Scene;
import javafx.scene.control.*;
import javafx.scene.layout.*;
import javafx.stage.Stage;

public class StudentForm extends Application {
    @Override
    public void start(Stage stage) {
        Label nameLabel = new Label("Name:");
        TextField nameField = new TextField();

        Label genderLabel = new Label("Gender:");
        RadioButton male = new RadioButton("Male");
        RadioButton female = new RadioButton("Female");
        ToggleGroup genderGroup = new ToggleGroup();
        male.setToggleGroup(genderGroup);
        female.setToggleGroup(genderGroup);

        Label deptLabel = new Label("Department:");
        ComboBox<String> deptBox = new ComboBox<>();
        deptBox.getItems().addAll("CSE", "ECE", "EEE", "MECH", "]IT");

        Button submit = new Button("Submit");
        TextArea output = new TextArea();
        output.setEditable(false);

        submit.setOnAction(e -> {
            String name = nameField.getText();
            RadioButton selectedGender = (RadioButton) genderGroup.getSelectedToggle();
            String gender = selectedGender != null ? selectedGender.getText() : "Not selected";
            String dept = deptBox.getValue();

            output.setText("Student Information:\n"
                    + "Name: " + name + "\n"
                    + "Gender: " + gender + "\n"
                    + "Department: " + dept);
        });

        VBox root = new VBox(10, nameLabel, nameField, genderLabel, male, female,
                deptLabel, deptBox, submit, output);
        root.setPadding(new Insets(20));

        Scene scene = new Scene(root, 350, 400);
        stage.setTitle("Student Information Form");
        stage.setScene(scene);
        stage.show();
    }

    public static void main(String[] args) {
        launch(args);
    }
}
