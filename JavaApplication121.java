
package javaapplication121;
import javax.swing.*;
import java.awt.*;
import java.awt.event.ActionListener;

public class JavaApplication121 {

    
    public static void main(String[] args) {
        SwingUtilities.invokeLater(() -> {
            JFrame frame = new JFrame("Workshop Registration Form");
            frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
            frame.setSize(700, 340);
            frame.setLocationRelativeTo(null);
            frame.setLayout(new BorderLayout(10, 10));

            // Üst Başlık
            JLabel titleLabel = new JLabel("  Workshop registration");
            titleLabel.setFont(new Font("Arial", Font.BOLD, 16));
            frame.add(titleLabel, BorderLayout.NORTH);

            // Orta 3 Sütunlu Panel
            JPanel centerPanel = new JPanel(new GridLayout(1, 3, 15, 0));
            centerPanel.setBorder(BorderFactory.createEmptyBorder(10, 15, 10, 15));

            // 1. Sütun: İsim ve Atölye
            JPanel leftPanel = new JPanel();
            leftPanel.setLayout(new BoxLayout(leftPanel, BoxLayout.Y_AXIS));

            JTextField nameField = new JTextField();
            nameField.setMaximumSize(new Dimension(Integer.MAX_VALUE, 28));

            String[] workshops = {"Robotics", "Design", "Coding"};
            JComboBox<String> workshopBox = new JComboBox<>(workshops);
            workshopBox.setSelectedIndex(-1); // Başlangıçta seçimsiz (Task 1)
            workshopBox.setMaximumSize(new Dimension(Integer.MAX_VALUE, 28));

            JLabel infoLabel = new JLabel("<html>Robotics · 150 TL<br>Design · 100 TL<br>Coding · 120 TL</html>");
            infoLabel.setForeground(Color.GRAY);

            leftPanel.add(new JLabel("Participant name"));
            leftPanel.add(Box.createVerticalStrut(4));
            leftPanel.add(nameField);
            leftPanel.add(Box.createVerticalStrut(12));
            leftPanel.add(new JLabel("Workshop"));
            leftPanel.add(Box.createVerticalStrut(4));
            leftPanel.add(workshopBox);
            leftPanel.add(Box.createVerticalStrut(8));
            leftPanel.add(infoLabel);

            // 2. Sütun: Oturum, Materyal Kiti, Ücret ve Butonlar
            JPanel midPanel = new JPanel();
            midPanel.setLayout(new BoxLayout(midPanel, BoxLayout.Y_AXIS));

            JRadioButton morningBtn = new JRadioButton("Morning");
            JRadioButton afternoonBtn = new JRadioButton("Afternoon");
            ButtonGroup sessionGroup = new ButtonGroup();
            sessionGroup.add(morningBtn);
            sessionGroup.add(afternoonBtn);

            JPanel radioRow = new JPanel(new FlowLayout(FlowLayout.LEFT, 0, 0));
            radioRow.add(morningBtn);
            radioRow.add(Box.createHorizontalStrut(10));
            radioRow.add(afternoonBtn);
            radioRow.setMaximumSize(new Dimension(Integer.MAX_VALUE, 28));

            JCheckBox kitBox = new JCheckBox("Materials kit (+30 TL)");
            JLabel feeLabel = new JLabel("Total fee: 0 TL");
            feeLabel.setFont(new Font("Arial", Font.BOLD, 13));

            JButton confirmBtn = new JButton("Confirm");
            JButton clearBtn = new JButton("Clear");
            JPanel btnRow = new JPanel(new FlowLayout(FlowLayout.LEFT, 0, 0));
            btnRow.add(confirmBtn);
            btnRow.add(Box.createHorizontalStrut(8));
            btnRow.add(clearBtn);

            midPanel.add(new JLabel("Session"));
            midPanel.add(radioRow);
            midPanel.add(Box.createVerticalStrut(10));
            midPanel.add(new JLabel("Optional materials"));
            midPanel.add(kitBox);
            midPanel.add(Box.createVerticalStrut(12));
            midPanel.add(feeLabel);
            midPanel.add(Box.createVerticalStrut(12));
            midPanel.add(btnRow);

            // 3. Sütun: Kayıt Özeti
            JPanel rightPanel = new JPanel(new BorderLayout(0, 5));
            JTextArea summaryArea = new JTextArea();
            summaryArea.setEditable(false);
            summaryArea.setBorder(BorderFactory.createLineBorder(Color.GRAY));
            rightPanel.add(new JLabel("Registration summary"), BorderLayout.NORTH);
            rightPanel.add(new JScrollPane(summaryArea), BorderLayout.CENTER);

            centerPanel.add(leftPanel);
            centerPanel.add(midPanel);
            centerPanel.add(rightPanel);
            frame.add(centerPanel, BorderLayout.CENTER);

            // Alt Uyarı Etiketi (Task 3)
            JLabel warningLabel = new JLabel("  ");
            warningLabel.setForeground(Color.RED);
            warningLabel.setBorder(BorderFactory.createEmptyBorder(0, 15, 10, 15));
            frame.add(warningLabel, BorderLayout.SOUTH);

            // Anlık Ücret Hesaplama (Task 2)
            ActionListener updateFee = e -> {
                int idx = workshopBox.getSelectedIndex();
                if (idx == -1) {
                    feeLabel.setText("Total fee: 0 TL");
                    return;
                }
                int fee = (idx == 0) ? 150 : (idx == 1) ? 100 : 120;
                if (kitBox.isSelected()) fee += 30;
                feeLabel.setText("Total fee: " + fee + " TL");
            };
            workshopBox.addActionListener(updateFee);
            kitBox.addActionListener(updateFee);

            // Confirm Butonu (Task 3 & 4)
            confirmBtn.addActionListener(e -> {
                String name = nameField.getText().trim();
                int idx = workshopBox.getSelectedIndex();
                if (name.isEmpty()) {
                    warningLabel.setText("Enter participant name.");
                    return;
                }
                if (idx == -1) {
                    warningLabel.setText("Select a workshop.");
                    return;
                }
                if (!morningBtn.isSelected() && !afternoonBtn.isSelected()) {
                    warningLabel.setText("Select a session.");
                    return;
                }

                warningLabel.setText(" ");
                String workshop = (String) workshopBox.getSelectedItem();
                String session = morningBtn.isSelected() ? "Morning" : "Afternoon";
                String kit = kitBox.isSelected() ? "Yes" : "No";
                int fee = ((idx == 0) ? 150 : (idx == 1) ? 100 : 120) + (kitBox.isSelected() ? 30 : 0);

                summaryArea.setText(
                    "Name: " + name + "\n" +
                    "Workshop: " + workshop + "\n" +
                    "Session: " + session + "\n" +
                    "Materials kit: " + kit + "\n" +
                    "Total fee: " + fee + " TL"
                );
            });

            // Clear Butonu (Task 5)
            clearBtn.addActionListener(e -> {
                nameField.setText("");
                workshopBox.setSelectedIndex(-1);
                sessionGroup.clearSelection();
                kitBox.setSelected(false);
                warningLabel.setText(" ");
                summaryArea.setText("");
                feeLabel.setText("Total fee: 0 TL");
            });

            frame.setVisible(true);
        });
    }
}
