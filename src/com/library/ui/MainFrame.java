package com.library.ui;

import com.library.model.Book;
import com.library.model.LibraryItem;
import com.library.model.Magazine;
import com.library.service.Library;

import javax.swing.*;
import javax.swing.table.DefaultTableModel;
import java.awt.*;
import java.awt.event.MouseAdapter;
import java.awt.event.MouseEvent;
import java.util.List;

public class MainFrame extends JFrame {
    private Library library;

    private JTextField txtTitle;
    private JTextField txtAuthor;
    private JTextField txtYear;
    private JTextField txtSearch;
    private JComboBox<String> cmbGenre;

    private JTable table;
    private DefaultTableModel model;

    public MainFrame() {
        library = new Library();

        setTitle("Personal Library Manager");
        setSize(800, 500);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setLocationRelativeTo(null);
        setLayout(new BorderLayout(10, 10));

        Color lightPurple = new Color(242, 238, 250);
        getContentPane().setBackground(lightPurple);

        JPanel topPanel = new JPanel(new BorderLayout(5, 5));
        topPanel.setBackground(lightPurple);

        JPanel formPanel = new JPanel(new GridLayout(2, 4, 8, 8));
        formPanel.setBackground(lightPurple);
        formPanel.setBorder(BorderFactory.createTitledBorder("Book Details"));

        txtTitle = new JTextField();
        txtAuthor = new JTextField();
        txtYear = new JTextField();
        String[] genres = {"Fiction", "Non-Fiction", "Fantasy", "Sci-Fi", "Technology", "History", "Biography"};
        cmbGenre = new JComboBox<>(genres);

        formPanel.add(new JLabel("Title:"));
        formPanel.add(txtTitle);
        formPanel.add(new JLabel("Author:"));
        formPanel.add(txtAuthor);
        formPanel.add(new JLabel("Year:"));
        formPanel.add(txtYear);
        formPanel.add(new JLabel("Genre:"));
        formPanel.add(cmbGenre);

        JPanel searchPanel = new JPanel(new FlowLayout(FlowLayout.LEFT));
        searchPanel.setBackground(lightPurple);
        txtSearch = new JTextField(20);
        JButton btnSearch = new JButton("Search");
        JButton btnClearSearch = new JButton("Clear");

        searchPanel.add(new JLabel("Search (Title/Author):"));
        searchPanel.add(txtSearch);
        searchPanel.add(btnSearch);
        searchPanel.add(btnClearSearch);

        topPanel.add(formPanel, BorderLayout.CENTER);
        topPanel.add(searchPanel, BorderLayout.SOUTH);
        add(topPanel, BorderLayout.NORTH);

        String[] columns = {"ID", "Title", "Author / Info", "Year", "Genre / Type", "Status"};
        model = new DefaultTableModel(columns, 0) {
            @Override
            public boolean isCellEditable(int row, int column) {
                return false;
            }
        };

        table = new JTable(model);
        table.setSelectionMode(ListSelectionModel.SINGLE_SELECTION);
        table.setAutoCreateRowSorter(true);
        add(new JScrollPane(table), BorderLayout.CENTER);

        JPanel buttonPanel = new JPanel(new FlowLayout(FlowLayout.CENTER, 10, 10));
        buttonPanel.setBackground(lightPurple);

        JButton btnAdd = new JButton("Add Book");
        JButton btnEdit = new JButton("Edit");
        JButton btnDelete = new JButton("Delete");
        JButton btnBorrow = new JButton("Borrow / Return");
        JButton btnClearForm = new JButton("Clear Form");

        buttonPanel.add(btnAdd);
        buttonPanel.add(btnEdit);
        buttonPanel.add(btnDelete);
        buttonPanel.add(btnBorrow);
        buttonPanel.add(btnClearForm);
        add(buttonPanel, BorderLayout.SOUTH);

        btnAdd.addActionListener(e -> addBook());
        btnEdit.addActionListener(e -> editBook());
        btnDelete.addActionListener(e -> deleteItem());
        btnBorrow.addActionListener(e -> borrowOrReturn());
        btnClearForm.addActionListener(e -> clearFields());

        btnSearch.addActionListener(e -> refreshTable(library.search(txtSearch.getText())));
        btnClearSearch.addActionListener(e -> {
            txtSearch.setText("");
            refreshTable(library.getAll());
        });

        table.getSelectionModel().addListSelectionListener(e -> {
            if (!e.getValueIsAdjusting() && table.getSelectedRow() != -1) {
                int row = table.convertRowIndexToModel(table.getSelectedRow());
                int id = (int) model.getValueAt(row, 0);
                LibraryItem item = library.findById(id);
                if (item instanceof Book) {
                    Book b = (Book) item;
                    txtTitle.setText(b.getTitle());
                    txtAuthor.setText(b.getAuthor());
                    txtYear.setText(String.valueOf(b.getYear()));
                    cmbGenre.setSelectedItem(b.getGenre());
                }
            }
        });

        table.addMouseListener(new MouseAdapter() {
            @Override
            public void mouseClicked(MouseEvent e) {
                if (e.getClickCount() == 2 && table.getSelectedRow() != -1) {
                    int row = table.convertRowIndexToModel(table.getSelectedRow());
                    int id = (int) model.getValueAt(row, 0);
                    LibraryItem item = library.findById(id);
                    if (item != null) {
                        JOptionPane.showMessageDialog(MainFrame.this, item.getDetails(), "Item Details", JOptionPane.INFORMATION_MESSAGE);
                    }
                }
            }
        });

        refreshTable(library.getAll());
    }

    private void addBook() {
        try {
            String title = txtTitle.getText();
            String author = txtAuthor.getText();
            int year = Integer.parseInt(txtYear.getText().trim());
            String genre = (String) cmbGenre.getSelectedItem();

            library.addBook(title, author, year, genre);
            refreshTable(library.getAll());
            clearFields();
        } catch (NumberFormatException ex) {
            JOptionPane.showMessageDialog(this, "Year must be a whole number.", "Error", JOptionPane.ERROR_MESSAGE);
        } catch (IllegalArgumentException ex) {
            JOptionPane.showMessageDialog(this, ex.getMessage(), "Error", JOptionPane.ERROR_MESSAGE);
        }
    }

    private void editBook() {
        int selected = table.getSelectedRow();
        if (selected == -1) {
            JOptionPane.showMessageDialog(this, "Select a row to edit.");
            return;
        }

        int row = table.convertRowIndexToModel(selected);
        int id = (int) model.getValueAt(row, 0);
        LibraryItem item = library.findById(id);

        if (!(item instanceof Book)) {
            JOptionPane.showMessageDialog(this, "Only books can be edited here.");
            return;
        }

        try {
            Book b = (Book) item;
            b.setTitle(txtTitle.getText());
            b.setAuthor(txtAuthor.getText());
            b.setYear(Integer.parseInt(txtYear.getText().trim()));
            b.setGenre((String) cmbGenre.getSelectedItem());

            refreshTable(library.getAll());
            clearFields();
        } catch (NumberFormatException ex) {
            JOptionPane.showMessageDialog(this, "Year must be a whole number.", "Error", JOptionPane.ERROR_MESSAGE);
        } catch (IllegalArgumentException ex) {
            JOptionPane.showMessageDialog(this, ex.getMessage(), "Error", JOptionPane.ERROR_MESSAGE);
        }
    }

    private void deleteItem() {
        int selected = table.getSelectedRow();
        if (selected == -1) {
            JOptionPane.showMessageDialog(this, "Select a row to delete.");
            return;
        }

        int confirm = JOptionPane.showConfirmDialog(this, "Delete this item?", "Confirm Delete", JOptionPane.YES_NO_OPTION);
        if (confirm == JOptionPane.YES_OPTION) {
            int row = table.convertRowIndexToModel(selected);
            int id = (int) model.getValueAt(row, 0);
            library.remove(id);
            refreshTable(library.getAll());
            clearFields();
        }
    }

    private void borrowOrReturn() {
        int selected = table.getSelectedRow();
        if (selected == -1) {
            JOptionPane.showMessageDialog(this, "Select an item first.");
            return;
        }

        int row = table.convertRowIndexToModel(selected);
        int id = (int) model.getValueAt(row, 0);
        LibraryItem item = library.findById(id);

        if (item == null) return;

        if (item.isBorrowed()) {
            int confirm = JOptionPane.showConfirmDialog(this, "Return this item?", "Return", JOptionPane.YES_NO_OPTION);
            if (confirm == JOptionPane.YES_OPTION) {
                item.returnItem();
                refreshTable(library.getAll());
            }
        } else {
            String name = JOptionPane.showInputDialog(this, "Enter borrower's name:");
            if (name != null) {
                try {
                    item.borrow(name);
                    refreshTable(library.getAll());
                } catch (IllegalArgumentException ex) {
                    JOptionPane.showMessageDialog(this, ex.getMessage(), "Error", JOptionPane.ERROR_MESSAGE);
                }
            }
        }
    }

    private void refreshTable(List<LibraryItem> items) {
        model.setRowCount(0);
        for (LibraryItem item : items) {
            if (item instanceof Book) {
                Book b = (Book) item;
                model.addRow(new Object[]{b.getId(), b.getTitle(), b.getAuthor(), b.getYear(), b.getGenre(), b.getStatusText()});
            } else if (item instanceof Magazine) {
                Magazine m = (Magazine) item;
                model.addRow(new Object[]{m.getId(), m.getTitle(), "Issue #" + m.getIssueNumber(), m.getYear(), "Magazine", m.getStatusText()});
            }
        }
    }

    private void clearFields() {
        txtTitle.setText("");
        txtAuthor.setText("");
        txtYear.setText("");
        cmbGenre.setSelectedIndex(0);
        table.clearSelection();
    }
}