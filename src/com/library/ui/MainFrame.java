package com.library.ui;

import com.library.model.Book;
import com.library.model.LibraryItem;
import com.library.service.Library;
import java.awt.BorderLayout;
import java.awt.Color;
import java.awt.Dimension;
import java.awt.FlowLayout;
import java.awt.GridLayout;
import java.awt.event.MouseAdapter;
import java.awt.event.MouseEvent;
import java.io.File;
import java.io.IOException;
import java.util.List;
import javax.swing.BorderFactory;
import javax.swing.JButton;
import javax.swing.JFrame;
import javax.swing.JLabel;
import javax.swing.JMenu;
import javax.swing.JMenuBar;
import javax.swing.JMenuItem;
import javax.swing.JOptionPane;
import javax.swing.JPanel;
import javax.swing.JScrollPane;
import javax.swing.JTable;
import javax.swing.JTextField;
import javax.swing.ListSelectionModel;
import javax.swing.event.DocumentEvent;
import javax.swing.event.DocumentListener;
import javax.swing.table.DefaultTableModel;

public class MainFrame extends JFrame {
    private static final String[] COLUMN_NAMES = {"Title", "Author", "Year", "Genre", "Status", "Id"};
    private static final int YEAR_COLUMN = 2;
    private static final int ID_COLUMN = 5;
    private static final File DATA_FILE = new File("library.txt");

    private final Library library = new Library();
    private final ItemFormPanel formPanel = new ItemFormPanel();
    private final JTextField searchField = new JTextField(30);
    private final DefaultTableModel tableModel = new DefaultTableModel(COLUMN_NAMES, 0) {
        @Override
        public boolean isCellEditable(int row, int column) {
            return false;
        }

        @Override
        public Class<?> getColumnClass(int column) {
            return column == YEAR_COLUMN ? Integer.class : String.class;
        }
    };
    private final JTable table = new JTable(tableModel);
    private final JLabel summaryLabel = new JLabel();

    public MainFrame() {
        super("Personal Library Manager");
        addSampleItems();

        table.setSelectionMode(ListSelectionModel.SINGLE_SELECTION);
        table.setAutoCreateRowSorter(true);
        table.removeColumn(table.getColumnModel().getColumn(ID_COLUMN));

        setJMenuBar(createMenuBar());
        styleTable();
        getContentPane().setBackground(Theme.BACKGROUND);
        setLayout(new BorderLayout(0, 12));
        add(createNorthPanel(), BorderLayout.NORTH);
        add(createTablePanel(), BorderLayout.CENTER);
        add(createButtonPanel(), BorderLayout.SOUTH);

        registerTableEvents();
        refreshTable();

        setSize(900, 620);
        setMinimumSize(new Dimension(760, 500));
        setLocationRelativeTo(null);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
    }

    private void addSampleItems() {
        library.add("Noli Me Tangere", "Jose Rizal", 1887, "Fiction");
        library.add("A Brief History of Time", "Stephen Hawking", 1988, "Science");
        library.add("National Geographic", 2020, 5);
    }

    private JMenuBar createMenuBar() {
        JMenuItem saveItem = new JMenuItem("Save");
        JMenuItem loadItem = new JMenuItem("Load");
        JMenuItem exitItem = new JMenuItem("Exit");
        saveItem.addActionListener(event -> saveLibrary());
        loadItem.addActionListener(event -> loadLibrary());
        exitItem.addActionListener(event -> dispose());

        JMenu fileMenu = new JMenu("File");
        fileMenu.add(saveItem);
        fileMenu.add(loadItem);
        fileMenu.add(exitItem);

        JMenuBar menuBar = new JMenuBar();
        menuBar.add(fileMenu);
        return menuBar;
    }

    private void styleTable() {
        Theme.RowRenderer renderer = new Theme.RowRenderer();
        table.setDefaultRenderer(String.class, renderer);
        table.setDefaultRenderer(Integer.class, renderer);
        table.setRowHeight(34);
        table.setShowGrid(false);
        table.setIntercellSpacing(new Dimension(0, 0));
        table.setSelectionBackground(Theme.SELECTION);
        table.setSelectionForeground(Theme.TEXT);
        table.setFillsViewportHeight(true);
        table.setBackground(Theme.CARD);
        table.getTableHeader().setFont(Theme.BOLD_FONT);
        table.getTableHeader().setBackground(Theme.SELECTION);
        table.getTableHeader().setForeground(Theme.PRIMARY);
        table.getTableHeader().setPreferredSize(new Dimension(0, 34));
    }

    private JPanel createHeaderPanel() {
        JLabel titleLabel = new JLabel("Personal Library Manager");
        titleLabel.setFont(Theme.TITLE_FONT);
        titleLabel.setForeground(Color.WHITE);
        summaryLabel.setFont(Theme.PLAIN_FONT);
        summaryLabel.setForeground(Color.WHITE);

        JPanel headerPanel = Theme.gradientPanel();
        headerPanel.setLayout(new GridLayout(2, 1, 0, 2));
        headerPanel.setBorder(BorderFactory.createEmptyBorder(14, 20, 14, 20));
        headerPanel.add(titleLabel);
        headerPanel.add(summaryLabel);
        return headerPanel;
    }

    private JPanel createTablePanel() {
        JScrollPane scrollPane = new JScrollPane(table);
        scrollPane.setBorder(BorderFactory.createLineBorder(Theme.LINE));

        JPanel tablePanel = new JPanel(new BorderLayout());
        tablePanel.setOpaque(false);
        tablePanel.setBorder(BorderFactory.createEmptyBorder(0, 16, 0, 16));
        tablePanel.add(scrollPane, BorderLayout.CENTER);
        return tablePanel;
    }

    private JPanel createNorthPanel() {
        JPanel searchPanel = new JPanel(new FlowLayout(FlowLayout.LEFT, 0, 0));
        searchPanel.setOpaque(false);
        JLabel searchLabel = new JLabel("Search title or author:  ");
        searchLabel.setFont(Theme.BOLD_FONT);
        searchLabel.setForeground(Theme.TEXT);
        Theme.styleInput(searchField);
        searchField.setBorder(Theme.fieldBorder());
        searchPanel.add(searchLabel);
        searchPanel.add(searchField);
        searchField.getDocument().addDocumentListener(new DocumentListener() {
            @Override
            public void insertUpdate(DocumentEvent event) {
                refreshTable();
            }

            @Override
            public void removeUpdate(DocumentEvent event) {
                refreshTable();
            }

            @Override
            public void changedUpdate(DocumentEvent event) {
                refreshTable();
            }
        });

        JPanel formCard = new JPanel(new BorderLayout());
        formCard.setBackground(Theme.CARD);
        formCard.setBorder(Theme.cardBorder());
        formCard.add(formPanel, BorderLayout.CENTER);

        JPanel controlPanel = new JPanel(new BorderLayout(0, 12));
        controlPanel.setOpaque(false);
        controlPanel.setBorder(BorderFactory.createEmptyBorder(0, 16, 0, 16));
        controlPanel.add(formCard, BorderLayout.CENTER);
        controlPanel.add(searchPanel, BorderLayout.SOUTH);

        JPanel northPanel = new JPanel(new BorderLayout(0, 12));
        northPanel.setOpaque(false);
        northPanel.add(createHeaderPanel(), BorderLayout.NORTH);
        northPanel.add(controlPanel, BorderLayout.CENTER);
        return northPanel;
    }

    private JPanel createButtonPanel() {
        JButton addButton = Theme.button("Add Book", Theme.PRIMARY);
        JButton updateButton = Theme.button("Update", Theme.ACCENT.darker());
        JButton deleteButton = Theme.button("Delete", Theme.DANGER);
        JButton borrowButton = Theme.button("Borrow", Theme.WARNING);
        JButton returnButton = Theme.button("Return", Theme.SUCCESS);
        JButton clearButton = Theme.button("Clear", Theme.MUTED);

        addButton.addActionListener(event -> addBook());
        updateButton.addActionListener(event -> updateSelected());
        deleteButton.addActionListener(event -> deleteSelected());
        borrowButton.addActionListener(event -> borrowSelected());
        returnButton.addActionListener(event -> returnSelected());
        clearButton.addActionListener(event -> {
            searchField.setText("");
            formPanel.clear();
            refreshTable();
        });

        JPanel buttonPanel = new JPanel(new FlowLayout(FlowLayout.CENTER, 10, 4));
        buttonPanel.setOpaque(false);
        buttonPanel.setBorder(BorderFactory.createEmptyBorder(0, 0, 8, 0));
        buttonPanel.add(addButton);
        buttonPanel.add(updateButton);
        buttonPanel.add(deleteButton);
        buttonPanel.add(borrowButton);
        buttonPanel.add(returnButton);
        buttonPanel.add(clearButton);
        return buttonPanel;
    }

    private void registerTableEvents() {
        table.getSelectionModel().addListSelectionListener(event -> {
            if (!event.getValueIsAdjusting() && table.getSelectedRow() >= 0) {
                formPanel.showItem(itemAtViewRow(table.getSelectedRow()));
            }
        });
        table.addMouseListener(new MouseAdapter() {
            @Override
            public void mouseClicked(MouseEvent event) {
                if (event.getClickCount() == 2 && table.getSelectedRow() >= 0) {
                    LibraryItem item = itemAtViewRow(table.getSelectedRow());
                    JOptionPane.showMessageDialog(MainFrame.this, item.getDetails(),
                            "Item Details", JOptionPane.INFORMATION_MESSAGE);
                }
            }
        });
    }

    private void refreshTable() {
        boolean hadSelection = table.getSelectedRow() >= 0;
        tableModel.setRowCount(0);
        String keyword = searchField.getText();
        List<LibraryItem> items = keyword.trim().isEmpty() ? library.getAll() : library.search(keyword);
        for (LibraryItem item : items) {
            Book book = item instanceof Book ? (Book) item : null;
            tableModel.addRow(new Object[] {
                item.getTitle(),
                book == null ? "-" : book.getAuthor(),
                item.getYear(),
                book == null ? "Magazine" : book.getGenre(),
                item.getStatus(),
                String.valueOf(item.getId())
            });
        }
        if (hadSelection) {
            formPanel.clear();
        }
        updateSummary();
    }

    private void updateSummary() {
        List<LibraryItem> allItems = library.getAll();
        long borrowedCount = allItems.stream().filter(LibraryItem::isBorrowed).count();
        summaryLabel.setText("Total: " + allItems.size()
                + "    Available: " + (allItems.size() - borrowedCount)
                + "    Borrowed: " + borrowedCount);
    }

    private LibraryItem itemAtViewRow(int viewRow) {
        int modelRow = table.convertRowIndexToModel(viewRow);
        int id = Integer.parseInt((String) tableModel.getValueAt(modelRow, ID_COLUMN));
        return library.findById(id);
    }

    private LibraryItem getSelectedItem() {
        if (table.getSelectedRow() < 0) {
            showError("Select a row first.");
            return null;
        }
        return itemAtViewRow(table.getSelectedRow());
    }

    private void addBook() {
        if (table.getSelectedRow() >= 0 && !(itemAtViewRow(table.getSelectedRow()) instanceof Book)) {
            showError("Click Clear before adding a new book.");
            return;
        }
        try {
            library.add(formPanel.getTitleText(), formPanel.getAuthorText(),
                    formPanel.getYearValue(), formPanel.getGenre());
            refreshTable();
            formPanel.clear();
        } catch (IllegalArgumentException exception) {
            showError(exception.getMessage());
        }
    }

    private void updateSelected() {
        LibraryItem item = getSelectedItem();
        if (item == null) {
            return;
        }
        try {
            if (item instanceof Book) {
                library.update(item.getId(), formPanel.getTitleText(), formPanel.getAuthorText(),
                        formPanel.getYearValue(), formPanel.getGenre());
            } else {
                library.update(item.getId(), formPanel.getTitleText(), formPanel.getYearValue());
            }
            refreshTable();
        } catch (IllegalArgumentException exception) {
            showError(exception.getMessage());
        }
    }

    private void deleteSelected() {
        LibraryItem item = getSelectedItem();
        if (item == null) {
            return;
        }
        int choice = JOptionPane.showConfirmDialog(this, "Delete \"" + item.getTitle() + "\"?",
                "Confirm Delete", JOptionPane.YES_NO_OPTION);
        if (choice == JOptionPane.YES_OPTION) {
            library.remove(item.getId());
            refreshTable();
        }
    }

    private void borrowSelected() {
        LibraryItem item = getSelectedItem();
        if (item == null) {
            return;
        }
        if (item.isBorrowed()) {
            showError("This item is already borrowed.");
            return;
        }
        String borrowerName = JOptionPane.showInputDialog(this, "Borrower's name:");
        if (borrowerName == null) {
            return;
        }
        try {
            library.borrow(item.getId(), borrowerName);
            refreshTable();
        } catch (IllegalArgumentException exception) {
            showError(exception.getMessage());
        }
    }

    private void returnSelected() {
        LibraryItem item = getSelectedItem();
        if (item == null) {
            return;
        }
        try {
            library.returnItem(item.getId());
            refreshTable();
        } catch (IllegalStateException exception) {
            showError(exception.getMessage());
        }
    }

    private void saveLibrary() {
        try {
            library.save(DATA_FILE);
            JOptionPane.showMessageDialog(this, "Saved to " + DATA_FILE.getName() + ".");
        } catch (IOException exception) {
            showError("Could not save: " + exception.getMessage());
        }
    }

    private void loadLibrary() {
        try {
            library.load(DATA_FILE);
            formPanel.clear();
            refreshTable();
        } catch (IOException | IllegalArgumentException exception) {
            showError("Could not load: " + exception.getMessage());
        }
    }

    private void showError(String message) {
        JOptionPane.showMessageDialog(this, message, "Error", JOptionPane.ERROR_MESSAGE);
    }
}
