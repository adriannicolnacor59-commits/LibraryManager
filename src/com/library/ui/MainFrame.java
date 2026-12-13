
package com.library.ui;

import com.library.model.Book;
import com.library.model.Borrowable;
import com.library.model.LibraryItem;
import com.library.model.Magazine;
import com.library.service.Library;

import javax.swing.*;
import javax.swing.table.DefaultTableModel;
import java.awt.*;
import java.util.ArrayList;

public class MainFrame extends JFrame {

    private final Library library = new Library();
    private final DefaultTableModel tableModel;
    private final JTable table;
    private final JTextField searchField = new JTextField(20);

    public MainFrame() {
        setTitle("Personal Library Manager");
        setSize(850, 500);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setLocationRelativeTo(null);
        setLayout(new BorderLayout(10, 10));

        tableModel = new DefaultTableModel(
                new String[]{"ID", "Title", "Author", "Year", "Genre", "Status"}, 0
        ) {
            @Override
            public boolean isCellEditable(int row, int column) {
                return false;
            }
        };

        table = new JTable(tableModel);
        table.setSelectionMode(ListSelectionModel.SINGLE_SELECTION);
        table.setRowHeight(24);

        add(createSearchPanel(), BorderLayout.NORTH);
        add(new JScrollPane(table), BorderLayout.CENTER);
        add(createButtonPanel(), BorderLayout.SOUTH);

        addSampleItems();
        refreshTable(library.getAll());

        table.addMouseListener(new java.awt.event.MouseAdapter() {
            @Override
            public void mouseClicked(java.awt.event.MouseEvent e) {
                if (e.getClickCount() == 2) {
                    showSelectedDetails();
                }
            }
        });
    }

    private JPanel createSearchPanel() {
        JPanel panel = new JPanel(new FlowLayout(FlowLayout.LEFT));

        panel.add(new JLabel("Search title or author:"));
        panel.add(searchField);

        JButton searchButton = new JButton("Search");
        JButton clearButton = new JButton("Clear");

        searchButton.addActionListener(e ->
                refreshTable(library.search(searchField.getText()))
        );

        clearButton.addActionListener(e -> {
            searchField.setText("");
            refreshTable(library.getAll());
        });

        panel.add(searchButton);
        panel.add(clearButton);

        return panel;
    }

    private JPanel createButtonPanel() {
        JPanel panel = new JPanel(new FlowLayout(FlowLayout.CENTER));

        JButton addButton = new JButton("Add Book");
        JButton editButton = new JButton("Edit Selected");
        JButton deleteButton = new JButton("Delete Selected");
        JButton borrowButton = new JButton("Borrow");
        JButton returnButton = new JButton("Return");
        JButton showAllButton = new JButton("Show All");

        addButton.addActionListener(e -> addBook());
        editButton.addActionListener(e -> editSelected());
        deleteButton.addActionListener(e -> deleteSelected());
        borrowButton.addActionListener(e -> borrowSelected());
        returnButton.addActionListener(e -> returnSelected());

        showAllButton.addActionListener(e -> {
            searchField.setText("");
            refreshTable(library.getAll());
        });

        panel.add(addButton);
        panel.add(editButton);
        panel.add(deleteButton);
        panel.add(borrowButton);
        panel.add(returnButton);
        panel.add(showAllButton);

        return panel;
    }

    private void addSampleItems() {
        library.addItem(new Book(
                library.generateId(), "The Hobbit",
                "J.R.R. Tolkien", 1937, "Fantasy"
        ));

        library.addItem(new Book(
                library.generateId(), "Noli Me Tangere",
                "Jose Rizal", 1887, "Historical"
        ));

        library.addItem(new Magazine(
                library.generateId(), "Science Monthly", 2022, 12
        ));
    }

    private void addBook() {
        JTextField titleField = new JTextField();
        JTextField authorField = new JTextField();
        JTextField yearField = new JTextField();

        String[] genres = {
                "Fantasy", "Science", "History", "Romance",
                "Mystery", "Technology", "Historical", "Other"
        };

        JComboBox<String> genreBox = new JComboBox<>(genres);

        JPanel form = new JPanel(new GridLayout(0, 2, 8, 8));

        form.add(new JLabel("Title:"));
        form.add(titleField);
        form.add(new JLabel("Author:"));
        form.add(authorField);
        form.add(new JLabel("Year:"));
        form.add(yearField);
        form.add(new JLabel("Genre:"));
        form.add(genreBox);

        int result = JOptionPane.showConfirmDialog(
                this, form, "Add a Book", JOptionPane.OK_CANCEL_OPTION
        );

        if (result == JOptionPane.OK_OPTION) {
            try {
                int year = Integer.parseInt(yearField.getText().trim());

                Book book = new Book(
                        library.generateId(),
                        titleField.getText(),
                        authorField.getText(),
                        year,
                        (String) genreBox.getSelectedItem()
                );

                library.addItem(book);
                refreshTable(library.getAll());

                JOptionPane.showMessageDialog(this, "Book added successfully!");

            } catch (NumberFormatException ex) {
                showError("Year must be a whole number.");
            } catch (IllegalArgumentException ex) {
                showError(ex.getMessage());
            }
        }
    }

    private void editSelected() {
        LibraryItem selected = getSelectedItem();

        if (selected == null) return;

        JTextField titleField = new JTextField(selected.getTitle());
        JTextField yearField = new JTextField(String.valueOf(selected.getYear()));

        JTextField authorField = new JTextField(
                selected instanceof Book
                        ? ((Book) selected).getAuthor()
                        : ""
        );

        String[] genres = {
                "Fantasy", "Science", "History", "Romance",
                "Mystery", "Technology", "Historical", "Other"
        };

        JComboBox<String> genreBox = new JComboBox<>(genres);

        if (selected instanceof Book) {
            genreBox.setSelectedItem(((Book) selected).getGenre());
        }

        JPanel form = new JPanel(new GridLayout(0, 2, 8, 8));

        form.add(new JLabel("Title:"));
        form.add(titleField);
        form.add(new JLabel("Author (books):"));
        form.add(authorField);
        form.add(new JLabel("Year:"));
        form.add(yearField);
        form.add(new JLabel("Genre (books):"));
        form.add(genreBox);

        int result = JOptionPane.showConfirmDialog(
                this, form, "Edit Selected Item", JOptionPane.OK_CANCEL_OPTION
        );

        if (result == JOptionPane.OK_OPTION) {
            try {
                selected.setTitle(titleField.getText());
                selected.setYear(Integer.parseInt(yearField.getText().trim()));

                if (selected instanceof Book) {
                    Book book = (Book) selected;
                    book.setAuthor(authorField.getText());
                    book.setGenre((String) genreBox.getSelectedItem());
                }

                library.updateItem(selected);
                refreshTable(library.getAll());

                JOptionPane.showMessageDialog(this, "Item updated successfully!");

            } catch (NumberFormatException ex) {
                showError("Year must be a whole number.");
            } catch (IllegalArgumentException ex) {
                showError(ex.getMessage());
            }
        }
    }

    private void deleteSelected() {
        LibraryItem selected = getSelectedItem();

        if (selected == null) return;

        int choice = JOptionPane.showConfirmDialog(
                this,
                "Delete \"" + selected.getTitle() + "\"?",
                "Confirm Delete",
                JOptionPane.YES_NO_OPTION
        );

        if (choice == JOptionPane.YES_OPTION) {
            library.removeItem(selected.getId());
            refreshTable(library.getAll());
        }
    }

    private void borrowSelected() {
        LibraryItem selected = getSelectedItem();

        if (selected == null) return;

        if (!(selected instanceof Borrowable)) {
            showError("This item cannot be borrowed.");
            return;
        }

        Borrowable borrowable = (Borrowable) selected;

        if (borrowable.isBorrowed()) {
            showError("This book is already borrowed.");
            return;
        }

        String name = JOptionPane.showInputDialog(
                this, "Enter the borrower's name:"
        );

        iif (name == null) return;

name = name.trim();

if (name == null) return;

name = name.trim();

if (name.isEmpty()) {
    showError("Borrower's name cannot be empty.");
    return;
}

try {
    borrowable.borrow(name);
            refreshTable(library.getAll());

            JOptionPane.showMessageDialog(this, "Book borrowed successfully!");

        } catch (IllegalArgumentException | IllegalStateException ex) {
            showError(ex.getMessage());
        }
    }

    private void returnSelected() {
        LibraryItem selected = getSelectedItem();

        if (selected == null) return;

        if (!(selected instanceof Borrowable)) {
            showError("This item cannot be returned.");
            return;
        }

        Borrowable borrowable = (Borrowable) selected;

        if (!borrowable.isBorrowed()) {
            showError("This book is already available.");
            return;
        }

        borrowable.returnItem();
        refreshTable(library.getAll());

        JOptionPane.showMessageDialog(this, "Book returned successfully!");
    }

    private LibraryItem getSelectedItem() {
        int row = table.getSelectedRow();

        if (row == -1) {
            showError("Please select an item from the table first.");
            return null;
        }

        int id = (int) tableModel.getValueAt(row, 0);

        for (LibraryItem item : library.getAll()) {
            if (item.getId() == id) {
                return item;
            }
        }

        return null;
    }

    private void showSelectedDetails() {
        LibraryItem item = getSelectedItem();

        if (item != null) {
            JOptionPane.showMessageDialog(
                    this,
                    item.getDetails(),
                    "Item Details",
                    JOptionPane.INFORMATION_MESSAGE
            );
        }
    }

    private void refreshTable(ArrayList<LibraryItem> items) {
        tableModel.setRowCount(0);

        for (LibraryItem item : items) {
            if (item instanceof Book) {
                Book book = (Book) item;

                String status = book.isBorrowed()
                        ? "Borrowed by " + book.getBorrowerName()
                        : "Available";

                tableModel.addRow(new Object[]{
                        book.getId(),
                        book.getTitle(),
                        book.getAuthor(),
                        book.getYear(),
                        book.getGenre(),
                        status
                });

            } else if (item instanceof Magazine) {
                Magazine magazine = (Magazine) item;

                tableModel.addRow(new Object[]{
                        magazine.getId(),
                        magazine.getTitle(),
                        "—",
                        magazine.getYear(),
                        "Magazine",
                        "Reference Only (Issue " + magazine.getIssueNumber() + ")"
                });
            }
        }
    }

    private void showError(String message) {
        JOptionPane.showMessageDialog(
                this, message, "Error", JOptionPane.ERROR_MESSAGE
        );
    }
}
