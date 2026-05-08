package algebraforge.functionapproximator.util;

public abstract class ProcessorData {
    public final String message;

    public ProcessorData(String message) {
        this.message = message;
    }

    public abstract Number process(String input);


    public static ProcessorData createDoubleProcessor(String message) {
        return new ProcessorData(message) {
            @Override
            public Number process(String input) {
                return Double.parseDouble(input);
            }
        };
    }
}
