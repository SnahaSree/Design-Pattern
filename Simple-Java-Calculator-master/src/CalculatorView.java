import javax.swing.*;
import java.awt.*;
import java.util.HashMap;
public class CalculatorView {
    private final JFrame frame;
    private final JTextArea display;
    private final HashMap<String, JButton> buttons;
    public CalculatorView() {
        frame = new JFrame("Calculator");
        display = new JTextArea(1, 30);
        buttons = new HashMap<>();
        frame.setLayout(new BorderLayout());
        JPanel panel = new JPanel(new GridLayout(0, 4));
        String[] buttonLabels = {"0","1","2","3","4","5","6","7","8","9","+","-","*",
                "/","=","sqrt", "1/x", "cos", "sin", "tan" , "ln","x^y","log10(x)", "x%", "abs(x)", "x*x","C", "Bin"};
        for (String label : buttonLabels) {
            JButton b = new JButton(label);
            buttons.put(label, b);
            panel.add(b);
        }
        frame.add(display, BorderLayout.NORTH);
        frame.add(panel, BorderLayout.CENTER);
        frame.pack();
        frame.setVisible(true);
    }
    public void setDisplay(String value) {
        display.setText(value);
    }
    public String getDisplayText() {
        return display.getText();
    }
    public JButton getButton(String label) {
        return buttons.get(label);
    }
    public JFrame getFrame() {
        return frame;
    }
}
