package algebraforge.functionapproximator.components;

import algebraforge.functionapproximator.util.ProcessorData;
import algebraforge.functionapproximator.util.Style;
import javafx.beans.binding.When;
import javafx.beans.property.BooleanProperty;
import javafx.beans.property.SimpleBooleanProperty;
import javafx.beans.property.StringProperty;
import javafx.scene.layout.HBox;

public class Point extends HBox {
    public BooleanProperty activeProperty() {
        return isActive;
    }

    public void setActive(boolean isActive) {
        this.isActive.set(isActive);
    }

    private final BooleanProperty isActive = new SimpleBooleanProperty();


    public StringProperty getNumberProperty() {
        return number.textProperty();
    }

    public int getNumber() {
        return Integer.parseInt(number.getText());
    }


    private final NormalText number = new NormalText();

    {
        number.setFont(Style.headlineMedium);
    }

    public void setX(Number x) {
        xInput.setValue(String.valueOf(x));
    }

    public double getX() {
        return xInput.getDoubleValue();
    }


    public void setY(Number y) {
        yInput.setValue(String.valueOf(y));
    }

    public double getY() {
        return yInput.getDoubleValue();
    }

    public boolean isOk() {
        return xInput.isOk() && yInput.isOk();
    }


    private final InputProcessor xInput = new InputProcessor(ProcessorData.createDoubleProcessor("x має бути числом"));
    private final InputProcessor yInput = new InputProcessor(ProcessorData.createDoubleProcessor("y має бути числом"));

    public Point() {
        getChildren().addAll(number, xInput, yInput);
        setSpacing(16);

        number.fillProperty().bind(new When(activeProperty())
                .then(Style.blue600)
                .otherwise(Style.grey8));
    }

    public void setXIsWrong() {
        xInput.getInputField().setWrongState();
    }

    public void setDefault() {
        xInput.getInputField().setDefaultState();
    }
}
