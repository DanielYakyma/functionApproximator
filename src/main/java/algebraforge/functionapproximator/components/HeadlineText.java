package algebraforge.functionapproximator.components;

import algebraforge.functionapproximator.util.Style;
import javafx.scene.text.Text;

public class HeadlineText extends Text {
    public HeadlineText(String text){
        super(text);
        setFont(Style.headlineMedium);
        setFill(Style.grey8);
    }

    public HeadlineText(){
        super("");
    }
}
