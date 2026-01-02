import java.awt.*;
import javax.swing.*;
import java.awt.event.*;

public class VendingMachine extends JPanel {
    private final int WINDOW_WIDTH = 300;
    private final int WINDOW_HEIGHT = 200;
    private JPanel[] panels = new JPanel[6];
    private String[] labelTexts = {"Snickers, MilkyWay, PayDay, Kit Kat, Butterfinger, Baby Ruth"};
    private String[] buttonTexts = {"Snicker Bar, MilkyWayBar, PayDay bar, Kitkat bar, butterfinger bar, babyruth bar"};
    private JButton[] buttons = new JButton[6];
}