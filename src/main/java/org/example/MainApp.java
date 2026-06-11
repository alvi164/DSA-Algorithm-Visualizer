package org.example;

import javax.swing.*;
import java.awt.*;
import java.util.LinkedHashMap;
import java.util.Map;

public class MainApp extends JFrame {
    private final JPanel navigationPanel = new JPanel();
    private final JPanel moduleDeck = new JPanel(new CardLayout());
    private final Map<String, JButton> navButtons = new LinkedHashMap<>();

    public MainApp() {
        setTitle("DSA Visualizer Studio");
        setMinimumSize(new Dimension(1280, 820));
        setSize(1440, 900);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setLocationRelativeTo(null);
        setLayout(new BorderLayout());
        getContentPane().setBackground(AppTheme.BACKGROUND);

        add(createHeader(), BorderLayout.NORTH);
        add(createNavigation(), BorderLayout.WEST);
        add(moduleDeck, BorderLayout.CENTER);

        registerModule("Sorting", "Array algorithms", new SortingModule());
        registerModule("DSA Tour", "Core concepts", new DSAFundamentalsTourModule());
        registerModule("Graph Traversal", "BFS and DFS", new GraphTraversalModule());
        registerModule("Stack & Queue", "Linear structures", new StackQueueModule());
        registerModule("BST & Heaps", "Tree operations", new BSTHeapModule());
        registerModule("Linked List", "Pointer memory", new LinkedListModule());
        registerModule("Memory Lab", "Address simulation", new MemoryModule());

        showModule("Sorting");
    }

    private JComponent createHeader() {
        JPanel header = new JPanel(new BorderLayout(24, 0));
        header.setBackground(AppTheme.BACKGROUND);
        header.setBorder(BorderFactory.createEmptyBorder(18, 24, 14, 24));

        JPanel titleBlock = new JPanel();
        titleBlock.setOpaque(false);
        titleBlock.setLayout(new BoxLayout(titleBlock, BoxLayout.Y_AXIS));

        JLabel eyebrow = new JLabel("INTERACTIVE LEARNING WORKBENCH");
        eyebrow.setForeground(AppTheme.ACCENT);
        eyebrow.setFont(new Font("Segoe UI", Font.BOLD, 11));

        JLabel title = new JLabel("DSA Visualizer Studio");
        title.setForeground(AppTheme.TEXT);
        title.setFont(new Font("Segoe UI", Font.BOLD, 28));

        JLabel subtitle = new JLabel("Professional algorithm animations, dry-run tracing, and memory-state inspection in one desktop app.");
        subtitle.setForeground(AppTheme.TEXT_MUTED);
        subtitle.setFont(new Font("Segoe UI", Font.PLAIN, 13));

        titleBlock.add(eyebrow);
        titleBlock.add(Box.createRigidArea(new Dimension(0, 4)));
        titleBlock.add(title);
        titleBlock.add(Box.createRigidArea(new Dimension(0, 4)));
        titleBlock.add(subtitle);

        JPanel stats = new JPanel(new GridLayout(1, 3, 10, 0));
        stats.setOpaque(false);
        stats.add(createMetric("7", "Modules"));
        stats.add(createMetric("Real-time", "Execution trace"));
        stats.add(createMetric("Java 17", "Swing desktop"));

        header.add(titleBlock, BorderLayout.CENTER);
        header.add(stats, BorderLayout.EAST);
        return header;
    }

    private JComponent createMetric(String value, String label) {
        JPanel panel = new JPanel();
        panel.setLayout(new BoxLayout(panel, BoxLayout.Y_AXIS));
        panel.setBackground(AppTheme.SURFACE);
        panel.setBorder(AppTheme.darkCardBorder());

        JLabel valueLabel = new JLabel(value);
        valueLabel.setForeground(AppTheme.TEXT);
        valueLabel.setFont(new Font("Segoe UI", Font.BOLD, 18));
        JLabel labelText = new JLabel(label);
        labelText.setForeground(AppTheme.TEXT_MUTED);
        labelText.setFont(new Font("Segoe UI", Font.PLAIN, 11));

        panel.add(valueLabel);
        panel.add(Box.createRigidArea(new Dimension(0, 4)));
        panel.add(labelText);
        return panel;
    }

    private JComponent createNavigation() {
        navigationPanel.setLayout(new BoxLayout(navigationPanel, BoxLayout.Y_AXIS));
        navigationPanel.setPreferredSize(new Dimension(230, 0));
        navigationPanel.setBackground(AppTheme.SURFACE);
        navigationPanel.setBorder(BorderFactory.createCompoundBorder(
                BorderFactory.createMatteBorder(1, 0, 0, 1, AppTheme.BORDER),
                BorderFactory.createEmptyBorder(18, 14, 18, 14)
        ));

        JLabel label = new JLabel("MODULES");
        label.setForeground(AppTheme.TEXT_MUTED);
        label.setFont(new Font("Segoe UI", Font.BOLD, 11));
        label.setAlignmentX(Component.LEFT_ALIGNMENT);
        navigationPanel.add(label);
        navigationPanel.add(Box.createRigidArea(new Dimension(0, 12)));
        navigationPanel.add(Box.createVerticalGlue());
        return navigationPanel;
    }

    private void registerModule(String name, String description, JPanel module) {
        moduleDeck.add(module, name);

        JButton button = new JButton("<html><b>" + name + "</b><br><span style='font-size:10px;'>" + description + "</span></html>");
        button.setHorizontalAlignment(SwingConstants.LEFT);
        button.setMaximumSize(new Dimension(Integer.MAX_VALUE, 58));
        button.setAlignmentX(Component.LEFT_ALIGNMENT);
        button.addActionListener(e -> showModule(name));
        navButtons.put(name, button);

        int glueIndex = navigationPanel.getComponentCount() - 1;
        navigationPanel.add(button, glueIndex);
        navigationPanel.add(Box.createRigidArea(new Dimension(0, 8)), glueIndex + 1);
    }

    private void showModule(String name) {
        CardLayout layout = (CardLayout) moduleDeck.getLayout();
        layout.show(moduleDeck, name);
        navButtons.forEach((moduleName, button) -> {
            boolean selected = moduleName.equals(name);
            Color background = selected ? AppTheme.PRIMARY : AppTheme.SURFACE_ELEVATED;
            Color foreground = selected ? Color.WHITE : AppTheme.TEXT;
            AppTheme.styleButton(button, background, foreground);
        });
    }
}
