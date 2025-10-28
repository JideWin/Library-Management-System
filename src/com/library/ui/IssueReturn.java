package com.library.ui;

import com.library.db.DBConnection;
import java.awt.Color;
import java.awt.Font;
import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.sql.Statement;
import java.time.LocalDate;
import javax.swing.JOptionPane;
import javax.swing.table.DefaultTableModel;
import javax.swing.table.JTableHeader;

public class IssueReturn extends javax.swing.JFrame {

    public IssueReturn() {
        initComponents();
        setTitle("Issue / Return Books");
        setLocationRelativeTo(null);
        setResizable(false);
        
   
        JTableHeader header = loansTable.getTableHeader();
        header.setBackground(new Color(255, 140, 0));
        header.setForeground(Color.WHITE);
        header.setFont(new Font("Segoe UI", Font.BOLD, 14));
        
      
        loansTable.setSelectionBackground(new Color(255, 218, 185));
        loansTable.setSelectionForeground(Color.BLACK);
        loansTable.setGridColor(new Color(200, 200, 200));
        loansTable.setRowHeight(25);
        loansTable.setFont(new Font("Segoe UI", Font.PLAIN, 14));
        
       
        issueDateTextField.setText(LocalDate.now().toString());
        returnDateTextField.setText(LocalDate.now().toString());
        
     
        dueDateTextField.setText(LocalDate.now().plusDays(14).toString());
        
     
        loadAvailableBooks();
        loadBorrowers();
        loadActiveLoans();
        loadActiveLoansTable();
    }

  
    private void loadAvailableBooks() {
        bookComboBox.removeAllItems();
        String sql = "SELECT book_id, title FROM books WHERE is_available = true ORDER BY title";

        try (Connection conn = DBConnection.getConnection();
             Statement stmt = conn.createStatement();
             ResultSet rs = stmt.executeQuery(sql)) {

            while (rs.next()) {
              
                String display = "ID: " + rs.getInt("book_id") + " - " + rs.getString("title");
                bookComboBox.addItem(display);
            }
        } catch (SQLException e) {
            JOptionPane.showMessageDialog(this, "Error loading available books: " + e.getMessage(), 
                "Database Error", JOptionPane.ERROR_MESSAGE);
        }
    }

 
    private void loadBorrowers() {
        borrowerComboBox.removeAllItems();
        String sql = "SELECT borrower_id, first_name, last_name FROM borrowers ORDER BY first_name";

        try (Connection conn = DBConnection.getConnection();
             Statement stmt = conn.createStatement();
             ResultSet rs = stmt.executeQuery(sql)) {

            while (rs.next()) {
                // Display format: "ID: [id] - [FirstName] [LastName]"
                String display = "ID: " + rs.getInt("borrower_id") + " - " + 
                               rs.getString("first_name") + " " + rs.getString("last_name");
                borrowerComboBox.addItem(display);
            }
        } catch (SQLException e) {
            JOptionPane.showMessageDialog(this, "Error loading borrowers: " + e.getMessage(), 
                "Database Error", JOptionPane.ERROR_MESSAGE);
        }
    }

 
    private void loadActiveLoans() {
        loanComboBox.removeAllItems();
        String sql = "SELECT l.loan_id, b.title, br.first_name, br.last_name " +
                     "FROM loans l " +
                     "JOIN books b ON l.book_id = b.book_id " +
                     "JOIN borrowers br ON l.borrower_id = br.borrower_id " +
                     "WHERE l.return_date IS NULL " +
                     "ORDER BY l.loan_id";

        try (Connection conn = DBConnection.getConnection();
             Statement stmt = conn.createStatement();
             ResultSet rs = stmt.executeQuery(sql)) {

            while (rs.next()) {
        
                String display = "Loan ID: " + rs.getInt("loan_id") + " - " + 
                               rs.getString("title") + " borrowed by " + 
                               rs.getString("first_name") + " " + rs.getString("last_name");
                loanComboBox.addItem(display);
            }
        } catch (SQLException e) {
            JOptionPane.showMessageDialog(this, "Error loading active loans: " + e.getMessage(), 
                "Database Error", JOptionPane.ERROR_MESSAGE);
        }
    }


    private void loadActiveLoansTable() {
        DefaultTableModel model = (DefaultTableModel) loansTable.getModel();
        model.setRowCount(0); // Clear existing data

        String sql = "SELECT l.loan_id, b.title, br.first_name, br.last_name, " +
                     "l.issue_date, l.due_date " +
                     "FROM loans l " +
                     "JOIN books b ON l.book_id = b.book_id " +
                     "JOIN borrowers br ON l.borrower_id = br.borrower_id " +
                     "WHERE l.return_date IS NULL " +
                     "ORDER BY l.due_date";

        try (Connection conn = DBConnection.getConnection();
             Statement stmt = conn.createStatement();
             ResultSet rs = stmt.executeQuery(sql)) {

            while (rs.next()) {
                model.addRow(new Object[]{
                    rs.getInt("loan_id"),
                    rs.getString("title"),
                    rs.getString("first_name") + " " + rs.getString("last_name"),
                    rs.getDate("issue_date"),
                    rs.getDate("due_date")
                });
            }
        } catch (SQLException e) {
            JOptionPane.showMessageDialog(this, "Error loading loans table: " + e.getMessage(), 
                "Database Error", JOptionPane.ERROR_MESSAGE);
        }
    }

  
    private int extractIdFromComboBox(String displayText) {
        try {
            if (displayText == null || displayText.trim().isEmpty()) {
                return -1;
            }
            
            
            String[] parts = displayText.split(" ");
            for (int i = 0; i < parts.length; i++) {
                if (parts[i].endsWith(":") && i + 1 < parts.length) {
                   
                    String idStr = parts[i + 1].replaceAll("[^0-9]", "");
                    return Integer.parseInt(idStr);
                }
            }
        } catch (NumberFormatException e) {
            JOptionPane.showMessageDialog(this, "Error parsing ID from selection", 
                "Error", JOptionPane.ERROR_MESSAGE);
        }
        return -1;
    }
    @SuppressWarnings("unchecked")
    // <editor-fold defaultstate="collapsed" desc="Generated Code">//GEN-BEGIN:initComponents
    private void initComponents() {

        mainPanel = new javax.swing.JPanel();
        headerPanel = new javax.swing.JPanel();
        titleLabel = new javax.swing.JLabel();
        issueBookPanel = new javax.swing.JPanel();
        loanLabel = new javax.swing.JLabel();
        bookComboBox = new javax.swing.JComboBox<>();
        returnDateLabel = new javax.swing.JLabel();
        borrowerComboBox = new javax.swing.JComboBox<>();
        jLabel1 = new javax.swing.JLabel();
        issueDateTextField = new javax.swing.JTextField();
        jLabel2 = new javax.swing.JLabel();
        dueDateTextField = new javax.swing.JTextField();
        issueBookButton = new javax.swing.JButton();
        returnBookPanel = new javax.swing.JPanel();
        jLabel3 = new javax.swing.JLabel();
        loanComboBox = new javax.swing.JComboBox<>();
        jLabel4 = new javax.swing.JLabel();
        returnDateTextField = new javax.swing.JTextField();
        returnBookButton = new javax.swing.JButton();
        tablePanel = new javax.swing.JPanel();
        jScrollPane1 = new javax.swing.JScrollPane();
        loansTable = new javax.swing.JTable();
        buttonsPanel = new javax.swing.JPanel();
        refreshButton = new javax.swing.JButton();
        backButton = new javax.swing.JButton();

        setDefaultCloseOperation(javax.swing.WindowConstants.DISPOSE_ON_CLOSE);
        setTitle("Issue / Return Books");
        setResizable(false);

        mainPanel.setBackground(new java.awt.Color(255, 248, 225));
        mainPanel.setBorder(javax.swing.BorderFactory.createTitledBorder(null, "Issue Book", javax.swing.border.TitledBorder.DEFAULT_JUSTIFICATION, javax.swing.border.TitledBorder.DEFAULT_POSITION, new java.awt.Font("Segoe UI", 0, 12), new java.awt.Color(255, 255, 255))); // NOI18N
        mainPanel.setLayout(new org.netbeans.lib.awtextra.AbsoluteLayout());

        headerPanel.setBackground(new java.awt.Color(255, 140, 0));
        headerPanel.setLayout(new org.netbeans.lib.awtextra.AbsoluteLayout());

        titleLabel.setFont(new java.awt.Font("Poppins", 0, 24)); // NOI18N
        titleLabel.setForeground(new java.awt.Color(255, 255, 255));
        titleLabel.setHorizontalAlignment(javax.swing.SwingConstants.CENTER);
        titleLabel.setText("ISSUE & RETURN BOOKS");
        headerPanel.add(titleLabel, new org.netbeans.lib.awtextra.AbsoluteConstraints(20, 10, 850, 40));

        mainPanel.add(headerPanel, new org.netbeans.lib.awtextra.AbsoluteConstraints(0, 0, 850, 70));

        issueBookPanel.setBackground(new java.awt.Color(255, 255, 255));
        issueBookPanel.setBorder(javax.swing.BorderFactory.createTitledBorder(null, "Issue Book", javax.swing.border.TitledBorder.DEFAULT_JUSTIFICATION, javax.swing.border.TitledBorder.DEFAULT_POSITION, new java.awt.Font("Segoe UI", 1, 14), new java.awt.Color(30, 144, 255))); // NOI18N
        issueBookPanel.setForeground(new java.awt.Color(255, 255, 255));
        issueBookPanel.setLayout(new org.netbeans.lib.awtextra.AbsoluteLayout());

        loanLabel.setFont(new java.awt.Font("Segoe UI", 1, 14)); // NOI18N
        loanLabel.setForeground(new java.awt.Color(30, 144, 255));
        loanLabel.setText("Book:");
        issueBookPanel.add(loanLabel, new org.netbeans.lib.awtextra.AbsoluteConstraints(20, 35, 80, 25));

        bookComboBox.setFont(new java.awt.Font("Segoe UI", 0, 14)); // NOI18N
        bookComboBox.setForeground(new java.awt.Color(30, 144, 255));
        bookComboBox.setModel(new javax.swing.DefaultComboBoxModel<>(new String[] { "Item 1", "Item 2", "Item 3", "Item 4" }));
        bookComboBox.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                bookComboBoxActionPerformed(evt);
            }
        });
        issueBookPanel.add(bookComboBox, new org.netbeans.lib.awtextra.AbsoluteConstraints(110, 35, 240, 30));

        returnDateLabel.setFont(new java.awt.Font("Segoe UI", 1, 14)); // NOI18N
        returnDateLabel.setForeground(new java.awt.Color(30, 144, 255));
        returnDateLabel.setText("Borrower:");
        issueBookPanel.add(returnDateLabel, new org.netbeans.lib.awtextra.AbsoluteConstraints(20, 80, 80, 25));

        borrowerComboBox.setFont(new java.awt.Font("Segoe UI", 0, 14)); // NOI18N
        borrowerComboBox.setForeground(new java.awt.Color(30, 144, 255));
        borrowerComboBox.setModel(new javax.swing.DefaultComboBoxModel<>(new String[] { "Item 1", "Item 2", "Item 3", "Item 4" }));
        issueBookPanel.add(borrowerComboBox, new org.netbeans.lib.awtextra.AbsoluteConstraints(110, 80, 240, 30));

        jLabel1.setFont(new java.awt.Font("Segoe UI", 1, 14)); // NOI18N
        jLabel1.setForeground(new java.awt.Color(30, 144, 255));
        jLabel1.setText("Issue Date:");
        issueBookPanel.add(jLabel1, new org.netbeans.lib.awtextra.AbsoluteConstraints(20, 125, 80, 25));

        issueDateTextField.setFont(new java.awt.Font("Segoe UI", 0, 14)); // NOI18N
        issueDateTextField.setForeground(new java.awt.Color(30, 144, 255));
        issueBookPanel.add(issueDateTextField, new org.netbeans.lib.awtextra.AbsoluteConstraints(110, 125, 150, 30));

        jLabel2.setFont(new java.awt.Font("Segoe UI", 1, 14)); // NOI18N
        jLabel2.setForeground(new java.awt.Color(30, 144, 255));
        jLabel2.setText("Due Date:");
        issueBookPanel.add(jLabel2, new org.netbeans.lib.awtextra.AbsoluteConstraints(20, 170, 80, 25));

        dueDateTextField.setFont(new java.awt.Font("Segoe UI", 0, 14)); // NOI18N
        dueDateTextField.setForeground(new java.awt.Color(30, 144, 255));
        issueBookPanel.add(dueDateTextField, new org.netbeans.lib.awtextra.AbsoluteConstraints(110, 170, 150, 30));

        issueBookButton.setBackground(new java.awt.Color(30, 144, 255));
        issueBookButton.setFont(new java.awt.Font("Segoe UI", 1, 16)); // NOI18N
        issueBookButton.setForeground(new java.awt.Color(255, 255, 255));
        issueBookButton.setText("Issue Book");
        issueBookButton.setBorder(javax.swing.BorderFactory.createEmptyBorder(10, 10, 10, 10));
        issueBookButton.setCursor(new java.awt.Cursor(java.awt.Cursor.HAND_CURSOR));
        issueBookButton.setFocusPainted(false);
        issueBookButton.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                issueBookButtonActionPerformed(evt);
            }
        });
        issueBookPanel.add(issueBookButton, new org.netbeans.lib.awtextra.AbsoluteConstraints(110, 215, 160, 45));

        mainPanel.add(issueBookPanel, new org.netbeans.lib.awtextra.AbsoluteConstraints(25, 90, 380, 280));

        returnBookPanel.setBackground(new java.awt.Color(255, 255, 255));
        returnBookPanel.setBorder(javax.swing.BorderFactory.createTitledBorder(null, "Return Book", javax.swing.border.TitledBorder.DEFAULT_JUSTIFICATION, javax.swing.border.TitledBorder.DEFAULT_POSITION, new java.awt.Font("Segoe UI", 1, 14), new java.awt.Color(50, 205, 50))); // NOI18N
        returnBookPanel.setLayout(new org.netbeans.lib.awtextra.AbsoluteLayout());

        jLabel3.setFont(new java.awt.Font("Segoe UI", 1, 14)); // NOI18N
        jLabel3.setForeground(new java.awt.Color(50, 205, 50));
        jLabel3.setText("Active Loan:");
        returnBookPanel.add(jLabel3, new org.netbeans.lib.awtextra.AbsoluteConstraints(20, 35, 100, 25));

        loanComboBox.setFont(new java.awt.Font("Segoe UI", 0, 14)); // NOI18N
        loanComboBox.setForeground(new java.awt.Color(50, 205, 50));
        loanComboBox.setModel(new javax.swing.DefaultComboBoxModel<>(new String[] { "Item 1", "Item 2", "Item 3", "Item 4" }));
        returnBookPanel.add(loanComboBox, new org.netbeans.lib.awtextra.AbsoluteConstraints(130, 35, 240, 30));

        jLabel4.setFont(new java.awt.Font("Segoe UI", 1, 14)); // NOI18N
        jLabel4.setForeground(new java.awt.Color(50, 205, 50));
        jLabel4.setText("Return Date:");
        returnBookPanel.add(jLabel4, new org.netbeans.lib.awtextra.AbsoluteConstraints(20, 85, 100, 25));

        returnDateTextField.setFont(new java.awt.Font("Segoe UI", 0, 14)); // NOI18N
        returnDateTextField.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                returnDateTextFieldActionPerformed(evt);
            }
        });
        returnBookPanel.add(returnDateTextField, new org.netbeans.lib.awtextra.AbsoluteConstraints(130, 85, 150, 30));

        returnBookButton.setBackground(new java.awt.Color(50, 205, 50));
        returnBookButton.setFont(new java.awt.Font("Segoe UI", 1, 16)); // NOI18N
        returnBookButton.setForeground(new java.awt.Color(255, 255, 255));
        returnBookButton.setText("Return Book");
        returnBookButton.setBorder(javax.swing.BorderFactory.createEmptyBorder(10, 10, 10, 10));
        returnBookButton.setCursor(new java.awt.Cursor(java.awt.Cursor.HAND_CURSOR));
        returnBookButton.setFocusPainted(false);
        returnBookButton.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                returnBookButtonActionPerformed(evt);
            }
        });
        returnBookPanel.add(returnBookButton, new org.netbeans.lib.awtextra.AbsoluteConstraints(130, 135, 160, 45));

        mainPanel.add(returnBookPanel, new org.netbeans.lib.awtextra.AbsoluteConstraints(425, 90, 400, 230));

        tablePanel.setBackground(new java.awt.Color(255, 255, 255));
        tablePanel.setBorder(javax.swing.BorderFactory.createTitledBorder(null, "Active Loans", javax.swing.border.TitledBorder.DEFAULT_JUSTIFICATION, javax.swing.border.TitledBorder.DEFAULT_POSITION, new java.awt.Font("Segoe UI", 1, 14), new java.awt.Color(255, 140, 0))); // NOI18N
        tablePanel.setLayout(new org.netbeans.lib.awtextra.AbsoluteLayout());

        loansTable.setModel(new javax.swing.table.DefaultTableModel(
            new Object [][] {
                {null, null, null, null, null},
                {null, null, null, null, null},
                {null, null, null, null, null},
                {null, null, null, null, null}
            },
            new String [] {
                "ID", "Book Title", "Borrower", "Issue Date", "Due Date"
            }
        ) {
            Class[] types = new Class [] {
                java.lang.Integer.class, java.lang.String.class, java.lang.String.class, java.lang.String.class, java.lang.String.class
            };

            public Class getColumnClass(int columnIndex) {
                return types [columnIndex];
            }
        });
        jScrollPane1.setViewportView(loansTable);

        tablePanel.add(jScrollPane1, new org.netbeans.lib.awtextra.AbsoluteConstraints(15, 35, 770, 230));

        mainPanel.add(tablePanel, new org.netbeans.lib.awtextra.AbsoluteConstraints(25, 390, 800, 280));

        buttonsPanel.setBackground(new java.awt.Color(255, 248, 225));
        buttonsPanel.setLayout(new org.netbeans.lib.awtextra.AbsoluteLayout());

        refreshButton.setFont(new java.awt.Font("Segoe UI", 1, 14)); // NOI18N
        refreshButton.setText("Refresh");
        refreshButton.setBorder(javax.swing.BorderFactory.createEmptyBorder(1, 1, 1, 1));
        refreshButton.setCursor(new java.awt.Cursor(java.awt.Cursor.HAND_CURSOR));
        refreshButton.setFocusPainted(false);
        refreshButton.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                refreshButtonActionPerformed(evt);
            }
        });
        buttonsPanel.add(refreshButton, new org.netbeans.lib.awtextra.AbsoluteConstraints(20, 5, 120, 40));

        backButton.setBackground(new java.awt.Color(128, 128, 128));
        backButton.setFont(new java.awt.Font("Segoe UI", 1, 14)); // NOI18N
        backButton.setForeground(new java.awt.Color(255, 255, 255));
        backButton.setText("Back");
        backButton.setBorder(javax.swing.BorderFactory.createEmptyBorder(8, 8, 8, 8));
        backButton.setCursor(new java.awt.Cursor(java.awt.Cursor.HAND_CURSOR));
        backButton.setFocusPainted(false);
        backButton.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                backButtonActionPerformed(evt);
            }
        });
        buttonsPanel.add(backButton, new org.netbeans.lib.awtextra.AbsoluteConstraints(160, 5, 120, 40));

        mainPanel.add(buttonsPanel, new org.netbeans.lib.awtextra.AbsoluteConstraints(525, 690, 300, 50));

        javax.swing.GroupLayout layout = new javax.swing.GroupLayout(getContentPane());
        getContentPane().setLayout(layout);
        layout.setHorizontalGroup(
            layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(layout.createSequentialGroup()
                .addContainerGap()
                .addComponent(mainPanel, javax.swing.GroupLayout.PREFERRED_SIZE, 851, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addContainerGap(javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE))
        );
        layout.setVerticalGroup(
            layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(layout.createSequentialGroup()
                .addContainerGap()
                .addComponent(mainPanel, javax.swing.GroupLayout.DEFAULT_SIZE, 748, Short.MAX_VALUE)
                .addContainerGap())
        );

        pack();
    }// </editor-fold>//GEN-END:initComponents

    private void bookComboBoxActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_bookComboBoxActionPerformed
        // TODO add your handling code here:
    }//GEN-LAST:event_bookComboBoxActionPerformed

    private void returnDateTextFieldActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_returnDateTextFieldActionPerformed
        // TODO add your handling code here:
    }//GEN-LAST:event_returnDateTextFieldActionPerformed

    private void refreshButtonActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_refreshButtonActionPerformed
       loadAvailableBooks();
        loadBorrowers();
        loadActiveLoans();
        loadActiveLoansTable();
        JOptionPane.showMessageDialog(this, "Data refreshed successfully!");
    }//GEN-LAST:event_refreshButtonActionPerformed

    private void backButtonActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_backButtonActionPerformed
     new MainMenu().setVisible(true);
        this.dispose();
    }//GEN-LAST:event_backButtonActionPerformed

    private void issueBookButtonActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_issueBookButtonActionPerformed
         if (bookComboBox.getSelectedItem() == null || borrowerComboBox.getSelectedItem() == null) {
            JOptionPane.showMessageDialog(this, "Please select both a book and a borrower.", 
                "Selection Error", JOptionPane.WARNING_MESSAGE);
            return;
        }

        // Extract IDs from combo box selections
        int bookId = extractIdFromComboBox(bookComboBox.getSelectedItem().toString());
        int borrowerId = extractIdFromComboBox(borrowerComboBox.getSelectedItem().toString());
        String issueDate = issueDateTextField.getText().trim();
        String dueDate = dueDateTextField.getText().trim();

        if (bookId == -1 || borrowerId == -1) {
            JOptionPane.showMessageDialog(this, "Error extracting IDs. Please try again.", 
                "Error", JOptionPane.ERROR_MESSAGE);
            return;
        }

        // Start transaction
        Connection conn = null;
        try {
            conn = DBConnection.getConnection();
            conn.setAutoCommit(false); // Start transaction

            // 1. Insert new loan record
            String insertLoanSQL = "INSERT INTO loans (book_id, borrower_id, issue_date, due_date) VALUES (?, ?, ?, ?)";
            try (PreparedStatement pstmt = conn.prepareStatement(insertLoanSQL)) {
                pstmt.setInt(1, bookId);
                pstmt.setInt(2, borrowerId);
                pstmt.setString(3, issueDate);
                pstmt.setString(4, dueDate);
                pstmt.executeUpdate();
            }

            // 2. Update book availability to false
            String updateBookSQL = "UPDATE books SET is_available = false WHERE book_id = ?";
            try (PreparedStatement pstmt = conn.prepareStatement(updateBookSQL)) {
                pstmt.setInt(1, bookId);
                pstmt.executeUpdate();
            }

            // Commit transaction
            conn.commit();
            JOptionPane.showMessageDialog(this, "Book issued successfully!");

            // Refresh all data
            loadAvailableBooks();
            loadActiveLoans();
            loadActiveLoansTable();

        } catch (SQLException e) {
            // Rollback transaction in case of error
            try {
                if (conn != null) conn.rollback();
            } catch (SQLException rollbackEx) {
                rollbackEx.printStackTrace();
            }
            JOptionPane.showMessageDialog(this, "Error issuing book: " + e.getMessage(), 
                "Database Error", JOptionPane.ERROR_MESSAGE);
            e.printStackTrace();
        } finally {
            try {
                if (conn != null) conn.setAutoCommit(true);
            } catch (SQLException e) {
                e.printStackTrace();
            }
        }
    }//GEN-LAST:event_issueBookButtonActionPerformed

    private void returnBookButtonActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_returnBookButtonActionPerformed
        if (loanComboBox.getSelectedItem() == null) {
            JOptionPane.showMessageDialog(this, "Please select a loan to return.", 
                "Selection Error", JOptionPane.WARNING_MESSAGE);
            return;
        }

        int loanId = extractIdFromComboBox(loanComboBox.getSelectedItem().toString());
        String returnDate = returnDateTextField.getText().trim();

        if (loanId == -1) {
            JOptionPane.showMessageDialog(this, "Error extracting loan ID. Please try again.", 
                "Error", JOptionPane.ERROR_MESSAGE);
            return;
        }

        // Start transaction
        Connection conn = null;
        try {
            conn = DBConnection.getConnection();
            conn.setAutoCommit(false); // Start transaction

            // 1. Get the book_id from the loan
            String getBookIdSQL = "SELECT book_id FROM loans WHERE loan_id = ?";
            int bookId;
            try (PreparedStatement pstmt = conn.prepareStatement(getBookIdSQL)) {
                pstmt.setInt(1, loanId);
                ResultSet rs = pstmt.executeQuery();
                if (rs.next()) {
                    bookId = rs.getInt("book_id");
                } else {
                    throw new SQLException("Loan not found");
                }
            }

            // 2. Update loan with return date
            String updateLoanSQL = "UPDATE loans SET return_date = ? WHERE loan_id = ?";
            try (PreparedStatement pstmt = conn.prepareStatement(updateLoanSQL)) {
                pstmt.setString(1, returnDate);
                pstmt.setInt(2, loanId);
                pstmt.executeUpdate();
            }

            // 3. Update book availability to true
            String updateBookSQL = "UPDATE books SET is_available = true WHERE book_id = ?";
            try (PreparedStatement pstmt = conn.prepareStatement(updateBookSQL)) {
                pstmt.setInt(1, bookId);
                pstmt.executeUpdate();
            }

            // Commit transaction
            conn.commit();
            JOptionPane.showMessageDialog(this, "Book returned successfully!");

            // Refresh all data
            loadAvailableBooks();
            loadActiveLoans();
            loadActiveLoansTable();

        } catch (SQLException e) {
            // Rollback transaction in case of error
            try {
                if (conn != null) conn.rollback();
            } catch (SQLException rollbackEx) {
                rollbackEx.printStackTrace();
            }
            JOptionPane.showMessageDialog(this, "Error returning book: " + e.getMessage(), 
                "Database Error", JOptionPane.ERROR_MESSAGE);
            e.printStackTrace();
        } finally {
            try {
                if (conn != null) conn.setAutoCommit(true);
            } catch (SQLException e) {
                e.printStackTrace();
            }
        }
    }//GEN-LAST:event_returnBookButtonActionPerformed

    /**
     * @param args the command line arguments
     */
    public static void main(String args[]) {
        /* Set the Nimbus look and feel */
        //<editor-fold defaultstate="collapsed" desc=" Look and feel setting code (optional) ">
        /* If Nimbus (introduced in Java SE 6) is not available, stay with the default look and feel.
         * For details see http://download.oracle.com/javase/tutorial/uiswing/lookandfeel/plaf.html 
         */
        try {
            for (javax.swing.UIManager.LookAndFeelInfo info : javax.swing.UIManager.getInstalledLookAndFeels()) {
                if ("Nimbus".equals(info.getName())) {
                    javax.swing.UIManager.setLookAndFeel(info.getClassName());
                    break;
                }
            }
        } catch (ClassNotFoundException ex) {
            java.util.logging.Logger.getLogger(IssueReturn.class.getName()).log(java.util.logging.Level.SEVERE, null, ex);
        } catch (InstantiationException ex) {
            java.util.logging.Logger.getLogger(IssueReturn.class.getName()).log(java.util.logging.Level.SEVERE, null, ex);
        } catch (IllegalAccessException ex) {
            java.util.logging.Logger.getLogger(IssueReturn.class.getName()).log(java.util.logging.Level.SEVERE, null, ex);
        } catch (javax.swing.UnsupportedLookAndFeelException ex) {
            java.util.logging.Logger.getLogger(IssueReturn.class.getName()).log(java.util.logging.Level.SEVERE, null, ex);
        }
        //</editor-fold>

        /* Create and display the form */
        java.awt.EventQueue.invokeLater(new Runnable() {
            public void run() {
                new IssueReturn().setVisible(true);
            }
        });
    }

    // Variables declaration - do not modify//GEN-BEGIN:variables
    private javax.swing.JButton backButton;
    private javax.swing.JComboBox<String> bookComboBox;
    private javax.swing.JComboBox<String> borrowerComboBox;
    private javax.swing.JPanel buttonsPanel;
    private javax.swing.JTextField dueDateTextField;
    private javax.swing.JPanel headerPanel;
    private javax.swing.JButton issueBookButton;
    private javax.swing.JPanel issueBookPanel;
    private javax.swing.JTextField issueDateTextField;
    private javax.swing.JLabel jLabel1;
    private javax.swing.JLabel jLabel2;
    private javax.swing.JLabel jLabel3;
    private javax.swing.JLabel jLabel4;
    private javax.swing.JScrollPane jScrollPane1;
    private javax.swing.JComboBox<String> loanComboBox;
    private javax.swing.JLabel loanLabel;
    private javax.swing.JTable loansTable;
    private javax.swing.JPanel mainPanel;
    private javax.swing.JButton refreshButton;
    private javax.swing.JButton returnBookButton;
    private javax.swing.JPanel returnBookPanel;
    private javax.swing.JLabel returnDateLabel;
    private javax.swing.JTextField returnDateTextField;
    private javax.swing.JPanel tablePanel;
    private javax.swing.JLabel titleLabel;
    // End of variables declaration//GEN-END:variables
}
