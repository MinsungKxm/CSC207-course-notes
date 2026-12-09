import java.awt.FlowLayout;
import javax.swing.BoxLayout;
import javax.swing.JButton;
import javax.swing.JFrame;
import javax.swing.JLabel;
import javax.swing.JPanel;
import javax.swing.JTextField;
import javax.swing.SwingUtilities;

public class RegistrationForm {

  /**
   * Builds the form panel with two stacked labelled text fields and centred
   * Submit/Cancel buttons beneath them.
   *
   * @return the form's root panel
   */
  public static JPanel buildForm() {
    JPanel panel = new JPanel();
    panel.setLayout(new BoxLayout(panel, BoxLayout.Y_AXIS));

    panel.add(createFieldRow("First name:", 12));
    panel.add(createFieldRow("Last name:", 12));
    panel.add(createButtonRow());

    return panel;
  }

  private static JPanel createFieldRow(String labelText, int columns) {
    JPanel row = new JPanel(new FlowLayout(FlowLayout.RIGHT));
    row.add(new JLabel(labelText));
    row.add(new JTextField(columns));
    return row;
  }

  private static JPanel createButtonRow() {
    JPanel buttonRow = new JPanel(new FlowLayout(FlowLayout.CENTER));
    buttonRow.add(new JButton("Submit"));
    buttonRow.add(new JButton("Cancel"));
    return buttonRow;
  }

  /** Shows the form in a window so you can compare it with the target picture. */
  public static void main(String[] args) {
    SwingUtilities.invokeLater(
        () -> {
          JFrame frame = new JFrame("Registration");
          frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
          frame.setContentPane(buildForm());
          frame.pack();
          frame.setVisible(true);
        });
  }
}