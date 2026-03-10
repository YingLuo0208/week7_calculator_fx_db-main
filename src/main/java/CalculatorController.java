
import javafx.fxml.FXML;
import javafx.scene.control.Label;
import javafx.scene.control.TextField;

public class CalculatorController {

    @FXML private TextField number1Field;
    @FXML private TextField number2Field;
    @FXML private Label resultLabel;

    @FXML
    private void onCalculateClick() {
        try {
            double num1 = Double.parseDouble(number1Field.getText());
            double num2 = Double.parseDouble(number2Field.getText());

            double sum = num1 + num2;
            double product = num1 * num2;
            double subtract = ResultService.subtract(num1, num2);

            String divisionResult;
            try {
                double division = ResultService.divide(num1, num2);
                divisionResult = String.valueOf(division);
            } catch (ArithmeticException e) {
                divisionResult = "Cannot divide by zero";
            }

            resultLabel.setText("Sum: " + sum + ", Product: " + product +
                              ", Subtract: " + subtract + ", Division: " + divisionResult);

            // Save to DB
            ResultService.saveResult(num1, num2, sum, product);

        } catch (NumberFormatException e) {
            resultLabel.setText("Please enter valid numbers!");
        }
    }
}