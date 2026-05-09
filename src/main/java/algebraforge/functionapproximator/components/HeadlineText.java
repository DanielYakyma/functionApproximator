package algebraforge.functionapproximator.components;

import algebraforge.functionapproximator.util.Style;
import javafx.scene.text.Text;

public class HeadlineText extends Text {
    public HeadlineText(String text) {
        super(text);
        updateStyle();
    }

    public HeadlineText() {
        super("");
    }

    public void updateStyle() {
        setFont(Style.headlineMedium);
        setFill(Style.grey8);
    }
}
