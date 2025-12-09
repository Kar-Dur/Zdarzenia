import javax.swing.*;
import java.awt.*;
import java.awt.event.*;
import java.util.HashMap;

public class MyFrame extends JFrame {
    private JTextArea TextArea;
    private JButton Button;
    private HashMap<Character, Integer> ZLiczanie = new HashMap<>();


    public MyFrame() {
        super("Aplikacja Diagnostyczna Zdarzeń");

        TextArea = new JTextArea(12, 40);
        TextArea.setEditable(false);
        JScrollPane scrollPane = new JScrollPane(TextArea);

        Button = new JButton("Usuń historie");
        setLayout(new BorderLayout());
            add(scrollPane, BorderLayout.CENTER);
            add(Button, BorderLayout.SOUTH);

        Button.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                TextArea.setText("");
                log("Usunięto historie.");
            }
        });

        TextArea.addMouseListener(new MouseAdapter() {
            @Override
            public void mouseClicked(MouseEvent e) {
                log("Myszka: Kliknięto kordy: [" + e.getX() + ", " + e.getY() + "]");
            }
        });

        TextArea.addKeyListener(new KeyListener() {
            @Override
            public void keyTyped(KeyEvent e) {
                char c = e.getKeyChar();
                ZLiczanie.put(c, ZLiczanie.getOrDefault(c, 0) + 1);
                log("Klawiatura: '" + c + "' — Kliknięto: " + ZLiczanie.get(c) + " razy");
            }

            @Override
            public void keyPressed(KeyEvent e) {}
            @Override
            public void keyReleased(KeyEvent e) {}
        });

        addWindowListener(new WindowAdapter() {
            @Override
            public void windowClosing(WindowEvent e) {
                int PotwierdzenieZamknięcia = JOptionPane.showConfirmDialog(
                        MyFrame.this,
                        "Chcesz wyjść z aplikacji?",
                        "Potwierdzenie zamknięcia",
                        JOptionPane.YES_NO_OPTION
                );
                if (PotwierdzenieZamknięcia == JOptionPane.YES_OPTION) {
                    System.exit(0);
                }
            }
        });

        setDefaultCloseOperation(DO_NOTHING_ON_CLOSE);
        setSize(500, 300);
        setLocationRelativeTo(null);
        setVisible(true);
    }

    private void log(String message) {
        TextArea.append(message + "\n");
    }
}