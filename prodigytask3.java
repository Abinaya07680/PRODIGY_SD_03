import javax.swing.*;
import javax.swing.table.DefaultTableModel;
import java.awt.*;
import java.awt.event.*;
import java.io.*;

public class prodigytask3 extends JFrame {

    private JTextField nameField, phoneField, emailField;
    private JTable table;
    private DefaultTableModel model;
    private final String FILE_NAME = "contacts.txt";

    public prodigytask3() {
        setTitle("Simple Contact Management System");
        setSize(700, 400);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setLocationRelativeTo(null);
        setLayout(new BorderLayout());

        // ===== Input Panel =====
        JPanel inputPanel = new JPanel(new GridLayout(4, 2, 5, 5));
        inputPanel.setBorder(BorderFactory.createTitledBorder("Contact Details"));

        inputPanel.add(new JLabel("Name:"));
        nameField = new JTextField();
        inputPanel.add(nameField);

        inputPanel.add(new JLabel("Phone:"));
        phoneField = new JTextField();
        inputPanel.add(phoneField);

        inputPanel.add(new JLabel("Email:"));
        emailField = new JTextField();
        inputPanel.add(emailField);

        JButton addButton = new JButton("Add Contact");
        JButton updateButton = new JButton("Update Contact");

        inputPanel.add(addButton);
        inputPanel.add(updateButton);

        add(inputPanel, BorderLayout.NORTH);

        // ===== Table =====
        model = new DefaultTableModel(new String[]{"Name", "Phone", "Email"}, 0);
        table = new JTable(model);
        add(new JScrollPane(table), BorderLayout.CENTER);

        // ===== Bottom Buttons =====
        JPanel buttonPanel = new JPanel();
        JButton deleteButton = new JButton("Delete Contact");
        JButton loadButton = new JButton("Load Contacts");

        buttonPanel.add(deleteButton);
        buttonPanel.add(loadButton);

        add(buttonPanel, BorderLayout.SOUTH);

        // ===== Button Actions =====
        addButton.addActionListener(e -> addContact());
        updateButton.addActionListener(e -> updateContact());
        deleteButton.addActionListener(e -> deleteContact());
        loadButton.addActionListener(e -> loadContacts());

        table.addMouseListener(new MouseAdapter() {
            public void mouseClicked(MouseEvent e) {
                int row = table.getSelectedRow();
                nameField.setText(model.getValueAt(row, 0).toString());
                phoneField.setText(model.getValueAt(row, 1).toString());
                emailField.setText(model.getValueAt(row, 2).toString());
            }
        });

        loadContacts();
    }

    private void addContact() {
        if (nameField.getText().isEmpty()) {
            JOptionPane.showMessageDialog(this, "Name is required!");
            return;
        }
        model.addRow(new Object[]{
                nameField.getText(),
                phoneField.getText(),
                emailField.getText()
        });
        saveContacts();
        clearFields();
    }

    private void updateContact() {
        int row = table.getSelectedRow();
        if (row < 0) {
            JOptionPane.showMessageDialog(this, "Select a contact to update!");
            return;
        }
        model.setValueAt(nameField.getText(), row, 0);
        model.setValueAt(phoneField.getText(), row, 1);
        model.setValueAt(emailField.getText(), row, 2);
        saveContacts();
        clearFields();
    }

    private void deleteContact() {
        int row = table.getSelectedRow();
        if (row >= 0) {
            model.removeRow(row);
            saveContacts();
        } else {
            JOptionPane.showMessageDialog(this, "Select a contact to delete!");
        }
    }

    private void saveContacts() {
        try (BufferedWriter bw = new BufferedWriter(new FileWriter(FILE_NAME))) {
            for (int i = 0; i < model.getRowCount(); i++) {
                bw.write(
                        model.getValueAt(i, 0) + "," +
                        model.getValueAt(i, 1) + "," +
                        model.getValueAt(i, 2)
                );
                bw.newLine();
            }
        } catch (IOException e) {
            JOptionPane.showMessageDialog(this, "Error saving contacts!");
        }
    }

    private void loadContacts() {
        model.setRowCount(0);
        File file = new File(FILE_NAME);
        if (!file.exists()) return;

        try (BufferedReader br = new BufferedReader(new FileReader(FILE_NAME))) {
            String line;
            while ((line = br.readLine()) != null) {
                model.addRow(line.split(","));
            }
        } catch (IOException e) {
            JOptionPane.showMessageDialog(this, "Error loading contacts!");
        }
    }

    private void clearFields() {
        nameField.setText("");
        phoneField.setText("");
        emailField.setText("");
    }

    public static void main(String[] args) {
        SwingUtilities.invokeLater(() -> new prodigytask3().setVisible(true));
    }
}
