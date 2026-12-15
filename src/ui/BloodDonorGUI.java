package ui;

import javax.swing.*;
import javax.swing.table.DefaultTableModel;
import java.awt.*;
import model.BloodDonor;
import service.DonorService;

public class BloodDonorGUI extends JFrame {
    private JTextField txtDonorId;
    private JTextField txtFullName;
    private JTextField txtContactPhone;
    private JTextField txtBloodGroup;
    private JTextField txtAge;

    private JButton btnAdd;
    private JButton btnUpdate;
    private JButton btnDelete;
    private JButton btnSearch;
    private JButton btnClear;

    private JTable donorTable;
    private DefaultTableModel tableModel;
    private DonorService donorService;

    public BloodDonorGUI() {
        donorService = new DonorService();

        setTitle("Blood Donor Registry System");
        setSize(1100, 650);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setLocationRelativeTo(null);

        JPanel mainPanel = new JPanel(new BorderLayout(10, 10));

        JLabel heading = new JLabel("BLOOD DONOR REGISTRY SYSTEM", SwingConstants.CENTER);
        heading.setFont(new Font("Arial", Font.BOLD, 25));
        mainPanel.add(heading, BorderLayout.NORTH);

        JPanel formPanel = new JPanel(new GridLayout(5, 2, 10, 15));
        formPanel.setBorder(BorderFactory.createTitledBorder("Donor Information"));

        formPanel.add(new JLabel("Donor ID:"));
        txtDonorId = new JTextField();
        formPanel.add(txtDonorId);

        formPanel.add(new JLabel("Full Name:"));
        txtFullName = new JTextField();
        formPanel.add(txtFullName);

        formPanel.add(new JLabel("Contact Phone:"));
        txtContactPhone = new JTextField();
        formPanel.add(txtContactPhone);

        formPanel.add(new JLabel("Blood Group:"));
        txtBloodGroup = new JTextField();
        formPanel.add(txtBloodGroup);

        formPanel.add(new JLabel("Age:"));
        txtAge = new JTextField();
        formPanel.add(txtAge);

        String[] columns = { "Donor ID", "Full Name", "Contact Phone", "Blood Group", "Age" };
        tableModel = new DefaultTableModel(columns, 0) {
            @Override
            public boolean isCellEditable(int row, int column) {
                return false;
            }
        };

        donorTable = new JTable(tableModel);
        JScrollPane scrollPane = new JScrollPane(donorTable);
        scrollPane.setBorder(BorderFactory.createTitledBorder("Registered Donors"));

        JPanel centerPanel = new JPanel(new GridLayout(1, 2, 15, 15));
        centerPanel.add(formPanel);
        centerPanel.add(scrollPane);
        mainPanel.add(centerPanel, BorderLayout.CENTER);

        JPanel buttonPanel = new JPanel(new GridLayout(1, 5, 10, 10));
        btnAdd = new JButton("Add Donor");
        btnUpdate = new JButton("Update");
        btnDelete = new JButton("Delete");
        btnSearch = new JButton("Search");
        btnClear = new JButton("Clear");

        buttonPanel.add(btnAdd);
        buttonPanel.add(btnUpdate);
        buttonPanel.add(btnDelete);
        buttonPanel.add(btnSearch);
        buttonPanel.add(btnClear);
        mainPanel.add(buttonPanel, BorderLayout.SOUTH);

        add(mainPanel);

        btnAdd.addActionListener(e -> addDonor());
        btnSearch.addActionListener(e -> searchDonor());
        btnUpdate.addActionListener(e -> updateDonor());
        btnDelete.addActionListener(e -> deleteDonor());
        btnClear.addActionListener(e -> clearFields());

        donorTable.getSelectionModel().addListSelectionListener(e -> {
            if (!e.getValueIsAdjusting()) {
                loadSelectedDonor();
            }
        });

        setVisible(true);
    }

    private void addDonor() {
        if (!validateFields()) {
            return;
        }

        String id = txtDonorId.getText().trim();
        String fullName = txtFullName.getText().trim();
        String contactPhone = txtContactPhone.getText().trim();
        String bloodGroup = txtBloodGroup.getText().trim();
        int age = Integer.parseInt(txtAge.getText().trim());

        BloodDonor donor = new BloodDonor(id, fullName, contactPhone, bloodGroup, age);
        boolean added = donorService.addDonor(donor);

        if (added) {
            refreshTable();
            JOptionPane.showMessageDialog(this, "Donor added successfully!");
            clearFields();
        } else {
            JOptionPane.showMessageDialog(this, "Donor ID already exists!");
        }
    }

    private void searchDonor() {
        String id = txtDonorId.getText().trim();
        if (id.isEmpty()) {
            JOptionPane.showMessageDialog(this, "Please enter Donor ID.");
            return;
        }

        BloodDonor donor = donorService.searchDonor(id);
        if (donor != null) {
            txtFullName.setText(donor.getFullName());
            txtContactPhone.setText(donor.getContactPhone());
            txtBloodGroup.setText(donor.getBloodGroup());
            txtAge.setText(String.valueOf(donor.getAge()));
            JOptionPane.showMessageDialog(this, "Donor found successfully!");
        } else {
            JOptionPane.showMessageDialog(this, "Donor not found!");
        }
    }

    private void updateDonor() {
        if (!validateFields()) {
            return;
        }

        String id = txtDonorId.getText().trim();
        String fullName = txtFullName.getText().trim();
        String contactPhone = txtContactPhone.getText().trim();
        String bloodGroup = txtBloodGroup.getText().trim();
        int age = Integer.parseInt(txtAge.getText().trim());

        boolean updated = donorService.updateDonor(id, fullName, contactPhone, bloodGroup, age);
        if (updated) {
            refreshTable();
            JOptionPane.showMessageDialog(this, "Donor updated successfully!");
            clearFields();
        } else {
            JOptionPane.showMessageDialog(this, "Donor not found!");
        }
    }

    private void deleteDonor() {
        String id = txtDonorId.getText().trim();
        if (id.isEmpty()) {
            JOptionPane.showMessageDialog(this, "Please enter Donor ID.");
            return;
        }

        BloodDonor donor = donorService.searchDonor(id);
        if (donor == null) {
            JOptionPane.showMessageDialog(this, "Donor not found!");
            return;
        }

        int choice = JOptionPane.showConfirmDialog(
                this,
                "Are you sure you want to delete this donor?",
                "Delete Confirmation",
                JOptionPane.YES_NO_OPTION);

        if (choice == JOptionPane.YES_OPTION) {
            donorService.deleteDonor(id);
            refreshTable();
            JOptionPane.showMessageDialog(this, "Donor deleted successfully!");
            clearFields();
        }
    }

    private void clearFields() {
        txtDonorId.setText("");
        txtFullName.setText("");
        txtContactPhone.setText("");
        txtBloodGroup.setText("");
        txtAge.setText("");
        donorTable.clearSelection();
    }

    private boolean validateFields() {
        String id = txtDonorId.getText().trim();
        String fullName = txtFullName.getText().trim();
        String contactPhone = txtContactPhone.getText().trim();
        String bloodGroup = txtBloodGroup.getText().trim();
        String ageText = txtAge.getText().trim();

        if (id.isEmpty() || fullName.isEmpty() || contactPhone.isEmpty() || bloodGroup.isEmpty() || ageText.isEmpty()) {
            JOptionPane.showMessageDialog(this, "Please fill in all fields.");
            return false;
        }

        try {
            int age = Integer.parseInt(ageText);
            if (age < 18 || age > 65) {
                JOptionPane.showMessageDialog(this, "Age must be between 18 and 65.");
                return false;
            }
        } catch (NumberFormatException ex) {
            JOptionPane.showMessageDialog(this, "Please enter a valid Age.");
            return false;
        }

        return true;
    }

    private void refreshTable() {
        tableModel.setRowCount(0);
        for (BloodDonor d : donorService.getAllDonors()) {
            Object[] row = {
                    d.getDonorId(),
                    d.getFullName(),
                    d.getContactPhone(),
                    d.getBloodGroup(),
                    d.getAge()
            };
            tableModel.addRow(row);
        }
    }

    private void loadSelectedDonor() {
        int selectedRow = donorTable.getSelectedRow();
        if (selectedRow >= 0) {
            txtDonorId.setText(tableModel.getValueAt(selectedRow, 0).toString());
            txtFullName.setText(tableModel.getValueAt(selectedRow, 1).toString());
            txtContactPhone.setText(tableModel.getValueAt(selectedRow, 2).toString());
            txtBloodGroup.setText(tableModel.getValueAt(selectedRow, 3).toString());
            txtAge.setText(tableModel.getValueAt(selectedRow, 4).toString());
        }
    }
}