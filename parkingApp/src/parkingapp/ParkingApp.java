package parkingapp;

import java.awt.Color;
import javax.swing.DefaultComboBoxModel;
import java.time.Instant;
import java.time.ZoneId;
import java.time.format.DateTimeFormatter;
import javax.swing.JOptionPane;
import javax.swing.JScrollPane;
import javax.swing.JTextArea;
import javax.swing.table.DefaultTableModel;

public class ParkingApp extends javax.swing.JFrame {

    private final CustomDoublyLinkedList parkingList = new CustomDoublyLinkedList();
    private final CustomDoublyLinkedList exitHistory = new CustomDoublyLinkedList();
    private DefaultTableModel tableModel;
    private DefaultComboBoxModel<String> typeModel;

    private static final DateTimeFormatter TIME_FORMAT
            = DateTimeFormatter.ofPattern("MMM dd, yyyy hh:mm a").withZone(ZoneId.systemDefault());
    private static final DateTimeFormatter TABLE_TIME_FORMAT
            = DateTimeFormatter.ofPattern("MMM dd, hh:mm a").withZone(ZoneId.systemDefault());

    public ParkingApp() {
        initComponents();

        tableModel = (DefaultTableModel) tableRecords.getModel();
        typeModel = (DefaultComboBoxModel<String>) cbType.getModel();
        setLocationRelativeTo(null);

        if (!loadSavedData()) {
            parkingList.add(sampleVehicle(new Car("ABC-1234", "John Doe", "A-01", "Sedan - Blue"), 150));
            parkingList.add(sampleVehicle(new Motorcycle("XYZ-9876", "Jane Smith", "B-12", "150cc Helmet Included"), 45));
            parkingList.add(sampleVehicle(new CustomVehicle("TRK-5555", "Mark Wilson", "C-09", "Truck", "Heavy Duty"), 200));
        }

        refreshTableData(parkingList.toArray());
    }

    // Data file sits in the folder the program is started from.
    private static final java.io.File DATA_FILE = new java.io.File("parking_data.csv");

    private boolean loadSavedData() {
        if (!DATA_FILE.exists()) {
            return false;
        }
        try {
            ParkingStorage.load(DATA_FILE, parkingList, exitHistory);
            return true;
        } catch (Exception ex) {
            JOptionPane.showMessageDialog(this, "Could not read " + DATA_FILE.getName()
                    + ". Starting with sample data.\n" + ex.getMessage(),
                    "Load Error", JOptionPane.WARNING_MESSAGE);
            return false;
        }
    }

    private void saveData() {
        try {
            ParkingStorage.save(DATA_FILE, parkingList.toArray(), exitHistory.toArray());
        } catch (java.io.IOException ex) {
            JOptionPane.showMessageDialog(this, "Could not save " + DATA_FILE.getName() + ".\n" + ex.getMessage(),
                    "Save Error", JOptionPane.ERROR_MESSAGE);
        }
    }

    public void setLoggedInUser(String username) {
        lblStatus.setText(" Status: Logged in as " + username);
        lblStatus.setForeground(new Color(0, 128, 0));
    }

    // Backdates a sample vehicle so the fee is easy to see when it exits.
    private Vehicle sampleVehicle(Vehicle vehicle, int minutesAgo) {
        vehicle.setEntryTime(System.currentTimeMillis() - minutesAgo * 60000L);
        return vehicle;
    }

    @SuppressWarnings("unchecked")
    private void initComponents() {
        java.awt.GridBagConstraints gridBagConstraints;

        searchPanel = new javax.swing.JPanel();
        lblSearch = new javax.swing.JLabel();
        txtSearch = new javax.swing.JTextField();
        btnSearch = new javax.swing.JButton();
        btnShowAll = new javax.swing.JButton();
        lblStatus = new javax.swing.JLabel();
        formPanel = new javax.swing.JPanel();
        lblPlate = new javax.swing.JLabel();
        txtPlate = new javax.swing.JTextField();
        lblOwner = new javax.swing.JLabel();
        txtOwner = new javax.swing.JTextField();
        lblSpot = new javax.swing.JLabel();
        txtSpot = new javax.swing.JTextField();
        lblType = new javax.swing.JLabel();
        cbType = new javax.swing.JComboBox<>();
        lblNotes = new javax.swing.JLabel();
        txtNotes = new javax.swing.JTextField();
        btnAddType = new javax.swing.JButton();
        btnAdd = new javax.swing.JButton();
        btnExit = new javax.swing.JButton();
        btnHistory = new javax.swing.JButton();
        scrollRecords = new javax.swing.JScrollPane();
        tableRecords = new javax.swing.JTable();

        setDefaultCloseOperation(javax.swing.WindowConstants.EXIT_ON_CLOSE);
        setTitle("Parking Vehicle Management System");

        searchPanel.setBorder(javax.swing.BorderFactory.createTitledBorder("Search Vehicle"));
        searchPanel.setLayout(new java.awt.FlowLayout(java.awt.FlowLayout.LEFT, 10, 10));

        lblSearch.setText("Plate / Spot / Owner / Type:");
        searchPanel.add(lblSearch);

        txtSearch.setColumns(15);
        searchPanel.add(txtSearch);

        btnSearch.setText("Search");
        btnSearch.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                btnSearchActionPerformed(evt);
            }
        });
        searchPanel.add(btnSearch);

        btnShowAll.setText("Show All");
        btnShowAll.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                btnShowAllActionPerformed(evt);
            }
        });
        searchPanel.add(btnShowAll);

        lblStatus.setFont(new java.awt.Font("SansSerif", 1, 12));
        lblStatus.setText(" Status: Ready");
        searchPanel.add(lblStatus);

        getContentPane().add(searchPanel, java.awt.BorderLayout.NORTH);

        formPanel.setBorder(javax.swing.BorderFactory.createTitledBorder("Park New Vehicle"));
        formPanel.setLayout(new java.awt.GridBagLayout());

        lblPlate.setText("Plate Number:");
        gridBagConstraints = new java.awt.GridBagConstraints();
        gridBagConstraints.gridx = 0;
        gridBagConstraints.gridy = 0;
        gridBagConstraints.fill = java.awt.GridBagConstraints.HORIZONTAL;
        gridBagConstraints.insets = new java.awt.Insets(5, 5, 5, 5);
        formPanel.add(lblPlate, gridBagConstraints);

        txtPlate.setColumns(12);
        gridBagConstraints = new java.awt.GridBagConstraints();
        gridBagConstraints.gridx = 1;
        gridBagConstraints.gridy = 0;
        gridBagConstraints.fill = java.awt.GridBagConstraints.HORIZONTAL;
        gridBagConstraints.insets = new java.awt.Insets(5, 5, 5, 5);
        formPanel.add(txtPlate, gridBagConstraints);

        lblOwner.setText("Owner Name:");
        gridBagConstraints = new java.awt.GridBagConstraints();
        gridBagConstraints.gridx = 0;
        gridBagConstraints.gridy = 1;
        gridBagConstraints.fill = java.awt.GridBagConstraints.HORIZONTAL;
        gridBagConstraints.insets = new java.awt.Insets(5, 5, 5, 5);
        formPanel.add(lblOwner, gridBagConstraints);

        txtOwner.setColumns(12);
        gridBagConstraints = new java.awt.GridBagConstraints();
        gridBagConstraints.gridx = 1;
        gridBagConstraints.gridy = 1;
        gridBagConstraints.fill = java.awt.GridBagConstraints.HORIZONTAL;
        gridBagConstraints.insets = new java.awt.Insets(5, 5, 5, 5);
        formPanel.add(txtOwner, gridBagConstraints);

        lblSpot.setText("Spot ID:");
        gridBagConstraints = new java.awt.GridBagConstraints();
        gridBagConstraints.gridx = 0;
        gridBagConstraints.gridy = 2;
        gridBagConstraints.fill = java.awt.GridBagConstraints.HORIZONTAL;
        gridBagConstraints.insets = new java.awt.Insets(5, 5, 5, 5);
        formPanel.add(lblSpot, gridBagConstraints);

        txtSpot.setColumns(12);
        gridBagConstraints = new java.awt.GridBagConstraints();
        gridBagConstraints.gridx = 1;
        gridBagConstraints.gridy = 2;
        gridBagConstraints.fill = java.awt.GridBagConstraints.HORIZONTAL;
        gridBagConstraints.insets = new java.awt.Insets(5, 5, 5, 5);
        formPanel.add(txtSpot, gridBagConstraints);

        lblType.setText("Vehicle Type:");
        gridBagConstraints = new java.awt.GridBagConstraints();
        gridBagConstraints.gridx = 0;
        gridBagConstraints.gridy = 3;
        gridBagConstraints.fill = java.awt.GridBagConstraints.HORIZONTAL;
        gridBagConstraints.insets = new java.awt.Insets(5, 5, 5, 5);
        formPanel.add(lblType, gridBagConstraints);

        cbType.setModel(new javax.swing.DefaultComboBoxModel<>(new String[] { "Car", "Motorcycle", "Truck", "+ Add New Type..." }));
        cbType.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                cbTypeActionPerformed(evt);
            }
        });
        gridBagConstraints = new java.awt.GridBagConstraints();
        gridBagConstraints.gridx = 1;
        gridBagConstraints.gridy = 3;
        gridBagConstraints.fill = java.awt.GridBagConstraints.HORIZONTAL;
        gridBagConstraints.insets = new java.awt.Insets(5, 5, 5, 5);
        formPanel.add(cbType, gridBagConstraints);

        lblNotes.setText("Notes/Details:");
        gridBagConstraints = new java.awt.GridBagConstraints();
        gridBagConstraints.gridx = 0;
        gridBagConstraints.gridy = 4;
        gridBagConstraints.fill = java.awt.GridBagConstraints.HORIZONTAL;
        gridBagConstraints.insets = new java.awt.Insets(5, 5, 5, 5);
        formPanel.add(lblNotes, gridBagConstraints);

        txtNotes.setColumns(12);
        gridBagConstraints = new java.awt.GridBagConstraints();
        gridBagConstraints.gridx = 1;
        gridBagConstraints.gridy = 4;
        gridBagConstraints.fill = java.awt.GridBagConstraints.HORIZONTAL;
        gridBagConstraints.insets = new java.awt.Insets(5, 5, 5, 5);
        formPanel.add(txtNotes, gridBagConstraints);

        btnAddType.setText("+ Manage/Add Vehicle Type");
        btnAddType.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                btnAddTypeActionPerformed(evt);
            }
        });
        gridBagConstraints = new java.awt.GridBagConstraints();
        gridBagConstraints.gridx = 0;
        gridBagConstraints.gridy = 5;
        gridBagConstraints.gridwidth = 2;
        gridBagConstraints.fill = java.awt.GridBagConstraints.HORIZONTAL;
        gridBagConstraints.insets = new java.awt.Insets(5, 5, 5, 5);
        formPanel.add(btnAddType, gridBagConstraints);

        btnAdd.setText("Park Vehicle");
        btnAdd.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                btnAddActionPerformed(evt);
            }
        });
        gridBagConstraints = new java.awt.GridBagConstraints();
        gridBagConstraints.gridx = 0;
        gridBagConstraints.gridy = 6;
        gridBagConstraints.gridwidth = 2;
        gridBagConstraints.fill = java.awt.GridBagConstraints.HORIZONTAL;
        gridBagConstraints.insets = new java.awt.Insets(5, 5, 5, 5);
        formPanel.add(btnAdd, gridBagConstraints);

        btnExit.setText("Record Exit & Calculate Fee");
        btnExit.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                btnExitActionPerformed(evt);
            }
        });
        gridBagConstraints = new java.awt.GridBagConstraints();
        gridBagConstraints.gridx = 0;
        gridBagConstraints.gridy = 7;
        gridBagConstraints.gridwidth = 2;
        gridBagConstraints.fill = java.awt.GridBagConstraints.HORIZONTAL;
        gridBagConstraints.insets = new java.awt.Insets(5, 5, 5, 5);
        formPanel.add(btnExit, gridBagConstraints);

        btnHistory.setText("Exit History & Revenue");
        btnHistory.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                btnHistoryActionPerformed(evt);
            }
        });
        gridBagConstraints = new java.awt.GridBagConstraints();
        gridBagConstraints.gridx = 0;
        gridBagConstraints.gridy = 8;
        gridBagConstraints.gridwidth = 2;
        gridBagConstraints.fill = java.awt.GridBagConstraints.HORIZONTAL;
        gridBagConstraints.anchor = java.awt.GridBagConstraints.NORTH;
        gridBagConstraints.weighty = 1.0;
        gridBagConstraints.insets = new java.awt.Insets(5, 5, 5, 5);
        formPanel.add(btnHistory, gridBagConstraints);

        getContentPane().add(formPanel, java.awt.BorderLayout.WEST);

        scrollRecords.setPreferredSize(new java.awt.Dimension(680, 420));

        tableRecords.setModel(new javax.swing.table.DefaultTableModel(
            new Object [][] {

            },
            new String [] {
                "Plate Number", "Owner Name", "Spot ID", "Type", "Entry Time", "Notes / Details"
            }
        ) {
            boolean[] canEdit = new boolean [] {
                false, false, false, false, false, false
            };

            public boolean isCellEditable(int rowIndex, int columnIndex) {
                return canEdit [columnIndex];
            }
        });
        scrollRecords.setViewportView(tableRecords);

        getContentPane().add(scrollRecords, java.awt.BorderLayout.CENTER);

        pack();
    }

    private void cbTypeActionPerformed(java.awt.event.ActionEvent evt) {
        String selected = (String) cbType.getSelectedItem();
        if (selected != null && selected.equals("+ Add New Type...")) {
            promptAddNewType();
        }
    }

    private void btnAddTypeActionPerformed(java.awt.event.ActionEvent evt) {
        promptAddNewType();
    }

    private void btnAddActionPerformed(java.awt.event.ActionEvent evt) {
        addRecord();
    }

    private void btnExitActionPerformed(java.awt.event.ActionEvent evt) {
        recordExit();
    }

    private void btnHistoryActionPerformed(java.awt.event.ActionEvent evt) {
        showExitHistory();
    }

    private void btnSearchActionPerformed(java.awt.event.ActionEvent evt) {
        performSearch();
    }

    private void btnShowAllActionPerformed(java.awt.event.ActionEvent evt) {
        refreshTableData(parkingList.toArray());
    }

    private void promptAddNewType() {
        String newType = JOptionPane.showInputDialog(this,
                "Enter new Vehicle Type (e.g., Van, Scooter, Bus):",
                "Add Vehicle Type", JOptionPane.QUESTION_MESSAGE);

        if (newType != null && !newType.trim().isEmpty()) {
            newType = newType.trim();

            for (int i = 0; i < typeModel.getSize(); i++) {
                if (typeModel.getElementAt(i).equalsIgnoreCase(newType)) {
                    cbType.setSelectedItem(typeModel.getElementAt(i));
                    return;
                }
            }

            int insertIndex = typeModel.getSize() - 1;
            typeModel.insertElementAt(newType, insertIndex);
            cbType.setSelectedItem(newType);
            lblStatus.setText(" Status: Added new vehicle type '" + newType + "'");
            lblStatus.setForeground(new Color(0, 128, 0));
        } else {
            cbType.setSelectedIndex(0);
        }
    }

    private String formatTime(long millis) {
        return TIME_FORMAT.format(Instant.ofEpochMilli(millis));
    }

    private String formatTableTime(long millis) {
        return TABLE_TIME_FORMAT.format(Instant.ofEpochMilli(millis));
    }

    private void updateSlotTitle() {
        setTitle("Parking Vehicle Management System - Slots used: "
                + parkingList.getSize() + "/" + ParkingLot.MAX_SLOTS);
    }

    private void refreshTableData(Vehicle[] vehicles) {
        updateSlotTitle();
        tableModel.setRowCount(0);
        for (Vehicle v : vehicles) {
            tableModel.addRow(new Object[]{
                v.getPlateNumber(),
                v.getOwnerName(),
                v.getSpotId(),
                v.getVehicleType(),
                formatTableTime(v.getEntryTime()),
                v.getNotes()
            });
        }
    }

    private void addRecord() {
        String plate = txtPlate.getText().trim();
        String owner = txtOwner.getText().trim();
        String spot = txtSpot.getText().trim();
        String selectedType = (String) cbType.getSelectedItem();
        String notes = txtNotes.getText().trim();

        if (selectedType == null || selectedType.equals("+ Add New Type...")) {
            JOptionPane.showMessageDialog(this, "Please select or add a valid vehicle type.",
                    "Validation Error", JOptionPane.ERROR_MESSAGE);
            return;
        }

        if (plate.isEmpty() || owner.isEmpty() || spot.isEmpty()) {
            JOptionPane.showMessageDialog(this, "Plate Number, Owner Name, and Spot ID are required fields.",
                    "Validation Error", JOptionPane.ERROR_MESSAGE);
            return;
        }

        if (ParkingLot.isFull(parkingList.getSize())) {
            JOptionPane.showMessageDialog(this, "The parking lot is full (" + ParkingLot.MAX_SLOTS
                    + " slots). A vehicle must exit before another can park.",
                    "Parking Full", JOptionPane.WARNING_MESSAGE);
            return;
        }

        if (parkingList.findByPlate(plate) != null) {
            JOptionPane.showMessageDialog(this, "Plate Number " + plate + " is already parked.",
                    "Duplicate Plate", JOptionPane.ERROR_MESSAGE);
            return;
        }

        Vehicle spotOwner = parkingList.findBySpot(spot);
        if (spotOwner != null) {
            JOptionPane.showMessageDialog(this, "Spot " + spot + " is already taken by "
                    + spotOwner.getPlateNumber() + ".",
                    "Spot Occupied", JOptionPane.ERROR_MESSAGE);
            return;
        }

        if (notes.isEmpty()) {
            notes = "N/A";
        }

        if (selectedType.equals("Car")) {
            parkingList.add(new Car(plate, owner, spot, notes));
        } else if (selectedType.equals("Motorcycle")) {
            parkingList.add(new Motorcycle(plate, owner, spot, notes));
        } else {
            parkingList.add(new CustomVehicle(plate, owner, spot, selectedType, notes));
        }

        saveData();
        refreshTableData(parkingList.toArray());
        clearInputs();
        lblStatus.setText(" Status: Parked " + selectedType + " (" + plate + ")");
        lblStatus.setForeground(new Color(0, 128, 0));
    }

    private void recordExit() {
        int selectedRow = tableRecords.getSelectedRow();
        String plate;

        if (selectedRow != -1) {
            plate = tableModel.getValueAt(selectedRow, 0).toString();
        } else {
            plate = txtPlate.getText().trim();
        }

        if (plate.isEmpty()) {
            JOptionPane.showMessageDialog(this, "Select a row or enter a Plate Number to record an exit.",
                    "Selection Error", JOptionPane.WARNING_MESSAGE);
            return;
        }

        Vehicle vehicle = parkingList.findByPlate(plate);
        if (vehicle == null) {
            JOptionPane.showMessageDialog(this, "Plate Number not found in system.",
                    "Error", JOptionPane.ERROR_MESSAGE);
            return;
        }

        long exitTime = System.currentTimeMillis();
        double fee = ParkingFee.calculate(vehicle.getVehicleType(), vehicle.getEntryTime(), exitTime);
        vehicle.recordExit(exitTime, fee);
        parkingList.removeByPlate(vehicle.getPlateNumber());
        exitHistory.add(vehicle);
        saveData();

        refreshTableData(parkingList.toArray());
        clearInputs();
        lblStatus.setText(" Status: " + vehicle.getPlateNumber() + " exited, fee " + formatMoney(fee));
        lblStatus.setForeground(Color.BLUE);

        JOptionPane.showMessageDialog(this, buildReceipt(vehicle),
                "Exit Receipt", JOptionPane.INFORMATION_MESSAGE);
    }

    private String buildReceipt(Vehicle v) {
        return "Plate Number: " + v.getPlateNumber()
                + "\nOwner: " + v.getOwnerName()
                + "\nSpot: " + v.getSpotId()
                + "\nType: " + v.getVehicleType()
                + "\nEntry: " + formatTime(v.getEntryTime())
                + "\nExit: " + formatTime(v.getExitTime())
                + "\nDuration: " + ParkingFee.formatDuration(v.getEntryTime(), v.getExitTime())
                + "\nRate: " + formatMoney(ParkingFee.getHourlyRate(v.getVehicleType())) + " per hour"
                + "\nFee: " + formatMoney(v.getFee());
    }

    private String formatMoney(double amount) {
        return String.format(java.util.Locale.US, "PHP %,.2f", amount);
    }

    private void showExitHistory() {
        Vehicle[] exited = exitHistory.toArray();
        if (exited.length == 0) {
            JOptionPane.showMessageDialog(this, "No vehicles have exited yet.",
                    "Exit History", JOptionPane.INFORMATION_MESSAGE);
            return;
        }

        StringBuilder text = new StringBuilder();
        double total = 0;
        for (Vehicle v : exited) {
            text.append(v.getPlateNumber()).append(" | ")
                    .append(v.getVehicleType()).append(" | ")
                    .append(ParkingFee.formatDuration(v.getEntryTime(), v.getExitTime())).append(" | ")
                    .append(formatMoney(v.getFee())).append("\n");
            total += v.getFee();
        }
        text.append("\nVehicles exited: ").append(exited.length);
        text.append("\nTotal collected: ").append(formatMoney(total));

        JTextArea area = new JTextArea(text.toString(), 12, 40);
        area.setEditable(false);
        JOptionPane.showMessageDialog(this, new JScrollPane(area),
                "Exit History & Revenue", JOptionPane.INFORMATION_MESSAGE);
    }

    private void performSearch() {
        String query = txtSearch.getText().trim();
        if (query.isEmpty()) {
            JOptionPane.showMessageDialog(this, "Enter a search query.",
                    "Input Required", JOptionPane.WARNING_MESSAGE);
            return;
        }

        Vehicle result = parkingList.search(query);
        if (result != null) {
            refreshTableData(new Vehicle[]{result});
            lblStatus.setText(" Status: Found vehicle '" + query + "'");
            lblStatus.setForeground(new Color(0, 128, 0));
        } else {
            tableModel.setRowCount(0);
            lblStatus.setText(" Status: No match found for '" + query + "'");
            lblStatus.setForeground(Color.RED);
        }
    }

    private void clearInputs() {
        txtPlate.setText("");
        txtOwner.setText("");
        txtSpot.setText("");
        txtNotes.setText("");
    }

    public static void main(String[] args) {
        java.awt.EventQueue.invokeLater(new Runnable() {
            public void run() {
                new LoginFrame().setVisible(true);
            }
        });
    }

    private javax.swing.JButton btnAdd;
    private javax.swing.JButton btnAddType;
    private javax.swing.JButton btnExit;
    private javax.swing.JButton btnHistory;
    private javax.swing.JButton btnSearch;
    private javax.swing.JButton btnShowAll;
    private javax.swing.JComboBox<String> cbType;
    private javax.swing.JPanel formPanel;
    private javax.swing.JLabel lblNotes;
    private javax.swing.JLabel lblOwner;
    private javax.swing.JLabel lblPlate;
    private javax.swing.JLabel lblSearch;
    private javax.swing.JLabel lblSpot;
    private javax.swing.JLabel lblStatus;
    private javax.swing.JLabel lblType;
    private javax.swing.JScrollPane scrollRecords;
    private javax.swing.JPanel searchPanel;
    private javax.swing.JTable tableRecords;
    private javax.swing.JTextField txtNotes;
    private javax.swing.JTextField txtOwner;
    private javax.swing.JTextField txtPlate;
    private javax.swing.JTextField txtSearch;
    private javax.swing.JTextField txtSpot;
}