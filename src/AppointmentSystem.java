import javax.swing.*;
import javax.swing.border.EmptyBorder;
import javax.swing.border.LineBorder;
import java.awt.*;
import java.time.LocalDate;
import java.time.YearMonth;
import java.util.ArrayList;

public class AppointmentSystem extends JFrame {

    private static final Color PAGE_COLOR = new Color(239, 241, 242);
    private static final Color FORM_COLOR = new Color(232, 234, 234);
    private static final Color NAVY = new Color(24, 72, 112);
    private static final Color DARK_BORDER = new Color(35, 58, 82);
    private static final Color ORANGE = new Color(205, 126, 31);
    private static final Color CALENDAR_CELL = new Color(238, 239, 239);

    private final CardLayout cardLayout = new CardLayout();
    private final JPanel mainPanel = new JPanel(cardLayout);
    private final ArrayList<BookingItem> requests = new ArrayList<>();

    private JPanel certificateListPanel;
    private JComboBox<String> timeBox;
    private JLabel selectedDateLabel;
    private JTextArea confirmationText;
    private LocalDate selectedDate;

    private static int bookingCount = 0;

    public AppointmentSystem() {
        setTitle("Appointment System");
        setSize(1100, 650);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setLocationRelativeTo(null);
        
        mainPanel.add(createCertificatePage(), "CERTIFICATES");
        mainPanel.add(createDatePage(), "DATE");
        mainPanel.add(createConfirmationPage(), "CONFIRM");

        add(mainPanel);
        cardLayout.show(mainPanel, "CERTIFICATES");
    }
    
    private JPanel createCertificatePage() {
        JPanel page = new JPanel(new BorderLayout(12, 14));
        page.setBorder(new EmptyBorder(25, 35, 25, 35));
        page.setBackground(PAGE_COLOR);

        JLabel heading = new JLabel("Please enter the certificates you are requesting for.");
        heading.setFont(new Font("Serif", Font.BOLD, 19));
        heading.setBorder(BorderFactory.createCompoundBorder(
                new LineBorder(DARK_BORDER, 2), 
                new EmptyBorder(10, 12, 10, 12)
        ));
        
        page.add(heading, BorderLayout.NORTH);

        certificateListPanel = new JPanel();
        certificateListPanel.setLayout(new BoxLayout(certificateListPanel, BoxLayout.Y_AXIS));
        certificateListPanel.setBackground(PAGE_COLOR);

        JScrollPane certificateScroll = new JScrollPane(certificateListPanel);
        certificateScroll.setBorder(null);
        certificateScroll.getVerticalScrollBar().setUnitIncrement(16);
        page.add(certificateScroll, BorderLayout.CENTER);
        
        JButton backButton = createBlueButton("Back");
        backButton.addActionListener(e ->
                JOptionPane.showMessageDialog(this, "You are already on the first page."));

        JButton nextButton = createBlueButton("Next");
        nextButton.addActionListener(e -> goToDatePage());

        JPanel navigation = new JPanel(new BorderLayout());
        navigation.setOpaque(false);
        navigation.add(backButton, BorderLayout.WEST);
        navigation.add(nextButton, BorderLayout.EAST);
        page.add(navigation, BorderLayout.SOUTH);

        addCertificateForm();
        return page;
    }

    private void addCertificateForm() {
        int number = getCertificateFormCount() + 1;

        JPanel form = new JPanel(new GridBagLayout());
        form.setBackground(FORM_COLOR);
        form.setBorder(BorderFactory.createCompoundBorder(
                new LineBorder(new Color(145, 151, 155), 1),
                new EmptyBorder(10, 12, 10, 12)
        ));
        form.setAlignmentX(Component.LEFT_ALIGNMENT);

        GridBagConstraints gbc = new GridBagConstraints();
        gbc.insets = new Insets(5, 6, 5, 6);
        gbc.fill = GridBagConstraints.HORIZONTAL;
        gbc.weightx = 1;
        
        JLabel numberLabel = new JLabel("Certificate #" + number);
        numberLabel.setFont(new Font("Serif", Font.BOLD, 15));
        numberLabel.setBorder(BorderFactory.createCompoundBorder(
                new LineBorder(DARK_BORDER, 1),
                new EmptyBorder(4, 12, 4, 12)
        ));

        gbc.gridx = 0;
        gbc.gridy = 0;
        gbc.gridwidth = 1;
        gbc.weightx = 0;
        gbc.fill = GridBagConstraints.NONE;
        gbc.anchor = GridBagConstraints.WEST;

        form.add(numberLabel, gbc);

        JButton removeButton = createOrangeButton("Remove Certificate");
        gbc.gridx = 2;
        gbc.gridy = 0;
        gbc.gridwidth = 1;
        gbc.weightx = 0;
        gbc.anchor = GridBagConstraints.EAST;
        form.add(removeButton, gbc);

        JComboBox<String> certificateType = new JComboBox<>(new String[]{
                "--Certificate Type--", "Birth Certificate", "Marriage Certificate", "Death Certificate", "CENOMAR"
        });

        JComboBox<String> relationship = new JComboBox<>(new String[]{
                "--Relationship--", "Self", "Mother", "Father", "Spouse", "Child", "Sibling", "Other"
        });
        
        JTextField firstName = new JTextField();
        JTextField middleName = new JTextField();
        JTextField lastName = new JTextField();

        addField(form, gbc, "Certificate Type", certificateType, 1, 0, 3);
        addField(form, gbc, "Relationship", relationship, 2, 0, 3);
        addField(form, gbc, "First Name", firstName, 3, 0, 1);
        addField(form, gbc, "Middle Name", middleName, 3, 1, 1);
        addField(form, gbc, "Last Name", lastName, 3, 2, 1);

        form.putClientProperty("certificateType", certificateType);
        form.putClientProperty("relationship", relationship);
        form.putClientProperty("firstName", firstName);
        form.putClientProperty("middleName", middleName);
        form.putClientProperty("lastName", lastName);

        removeButton.addActionListener(e -> {
            if (getCertificateFormCount() == 1) {
                JOptionPane.showMessageDialog(
                        this, "At least one certificate form is required.");
                return;
            }

            Component spacer = spacerAfter(form);
            certificateListPanel.remove(form);
            if (spacer != null) {
                certificateListPanel.remove(spacer);
            }

            refreshCertificateNumbers();
            certificateListPanel.revalidate();
            certificateListPanel.repaint();
        });
        
        JButton addButton = createBlueButton("Add another certificate");
        addButton.addActionListener(e -> addCertificateForm());

        gbc.gridx = 0;
        gbc.gridy = 8;
        gbc.gridwidth = 3;
        gbc.weightx = 1;
        gbc.fill = GridBagConstraints.NONE;
        gbc.anchor = GridBagConstraints.EAST;
        form.add(addButton, gbc);

        certificateListPanel.add(form);
        certificateListPanel.add(Box.createVerticalStrut(10));
        certificateListPanel.revalidate();
        certificateListPanel.repaint();
    }

    private void addField(JPanel panel, GridBagConstraints gbc, String label, JComponent field, 
        int row, int column, int width) {
        JLabel fieldLabel = new JLabel(label);
        fieldLabel.setFont(new Font("Serif", Font.BOLD, 15));

        gbc.fill = GridBagConstraints.HORIZONTAL;
        gbc.weightx = 1;
        gbc.gridwidth = width;
        gbc.gridx = column;
        gbc.gridy = row * 2;
        gbc.anchor = GridBagConstraints.WEST;
        panel.add(fieldLabel, gbc);

        gbc.gridy = row * 2 + 1;
        panel.add(field, gbc);
        gbc.gridwidth = 1;
    }
    
    private Component spacerAfter(JPanel form) {
        Component[] components = certificateListPanel.getComponents();

        for (int i = 0; i < components.length; i++) {
            if (components[i] == form && i + 1 < components.length) {
                return components[i + 1];
            }
        }
        return null;
    }

    private int getCertificateFormCount() {
        int count = 0;
        for (Component component : certificateListPanel.getComponents()) {
            if (component instanceof JPanel) {
                count++;
            }
        }
        return count;
    }

    private void refreshCertificateNumbers() {
        int number = 1;

        for (Component component : certificateListPanel.getComponents()) {
            if (component instanceof JPanel form) {

                for (Component child : form.getComponents()) {
                    if (child instanceof JLabel label) {
                        if (label.getText().startsWith("Certificate #")) {
                            label.setText("Certificate #" + number++);
                            break;
                        }
                    }
                }
            }
        }
    }
    
     private void goToDatePage() {
        requests.clear();

        for (Component component : certificateListPanel.getComponents()) {
            if (!(component instanceof JPanel)) {
                continue;
            }

            JPanel form = (JPanel) component;

            JComboBox<?> type =
                    (JComboBox<?>) form.getClientProperty("certificateType");
            JComboBox<?> relation =
                    (JComboBox<?>) form.getClientProperty("relationship");
            JTextField first =
                    (JTextField) form.getClientProperty("firstName");
            JTextField middle =
                    (JTextField) form.getClientProperty("middleName");
            JTextField last =
                    (JTextField) form.getClientProperty("lastName");

            if (type.getSelectedIndex() == 0
                    || relation.getSelectedIndex() == 0
                    || first.getText().trim().isEmpty()
                    || last.getText().trim().isEmpty()) {
                JOptionPane.showMessageDialog(this,
                        "Please complete the certificate type, relationship, " + "first name, and last name.");
                return;
            }

            requests.add(new CertificateRequest(
                    type.getSelectedItem().toString(),
                    relation.getSelectedItem().toString(),
                    first.getText().trim(),
                    middle.getText().trim(),
                    last.getText().trim()
                ));
        }
         if (requests.isEmpty()) {
            JOptionPane.showMessageDialog(
                    this, "Please add at least one certificate.");
            return;
        }

        cardLayout.show(mainPanel, "DATE");
    }

    // Calendar layout 
    private JPanel createDatePage() {
        JPanel page = new JPanel(new BorderLayout(12, 12));
        page.setBorder(new EmptyBorder(25, 35, 25, 35));
        page.setBackground(PAGE_COLOR);

        JLabel heading = new JLabel("Please select your preferred date and time for appointment.");
        heading.setFont(new Font("Serif", Font.BOLD, 19));
        heading.setBorder(BorderFactory.createCompoundBorder(
                new LineBorder(DARK_BORDER, 2),
                new EmptyBorder(10, 12, 10, 12)
        ));
        page.add(heading, BorderLayout.NORTH);

        JPanel calendarContent = new JPanel();
        calendarContent.setLayout(new BoxLayout(calendarContent, BoxLayout.Y_AXIS));
        calendarContent.setBackground(FORM_COLOR);
        calendarContent.setBorder(new EmptyBorder(14, 12, 14, 12));

        JLabel monthLabel = new JLabel("October 2024", SwingConstants.CENTER);
        monthLabel.setFont(new Font("Serif", Font.BOLD, 29));
        monthLabel.setAlignmentX(Component.CENTER_ALIGNMENT);
        
        JPanel monthPanel = new JPanel(new BorderLayout());
        monthPanel.setBackground(FORM_COLOR);
        monthPanel.setBorder(new EmptyBorder(0, 0, 14, 0));
        monthPanel.add(monthLabel, BorderLayout.CENTER);
        monthPanel.setMaximumSize(new Dimension(Integer.MAX_VALUE, 55));
        calendarContent.add(monthPanel);

        JPanel daysPanel = new JPanel(new GridLayout(0, 7, 5, 5));
        daysPanel.setBackground(FORM_COLOR);

        String[] dayNames = {"Sun", "Mon", "Tue", "Wed", "Thu", "Fri", "Sat"};
        for (String day : dayNames) {
            JLabel dayLabel = new JLabel(day, SwingConstants.CENTER);
            dayLabel.setFont(new Font("SansSerif", Font.PLAIN, 23));
            dayLabel.setForeground(Color.BLACK);
            daysPanel.add(dayLabel);
        }

        YearMonth month = YearMonth.of(2024, 10);
        int firstDayOffset = month.atDay(1).getDayOfWeek().getValue() % 7;

        for (int i = 0; i < firstDayOffset; i++) {
            daysPanel.add(new JLabel(""));
        }

        for (int day = 1; day <= month.lengthOfMonth(); day++) {
            final int selectedDay = day;

            JButton dateButton = new JButton(String.valueOf(day));
            dateButton.setFont(new Font("Serif", Font.PLAIN, 17));
            dateButton.setBackground(CALENDAR_CELL);
            dateButton.setForeground(Color.BLACK);
            dateButton.setFocusPainted(false);
            dateButton.setOpaque(true);
            dateButton.setBorder(
            new LineBorder(new Color(125, 130, 133), 1));
            dateButton.setPreferredSize(new Dimension(130, 48));

            dateButton.addActionListener(e -> {
                selectedDate = LocalDate.of(2024, 10, selectedDay);
                selectedDateLabel.setText("Selected date: " + selectedDate);
            });

            daysPanel.add(dateButton);
        }

        daysPanel.setMaximumSize(new Dimension(Integer.MAX_VALUE, 340));
        calendarContent.add(daysPanel);

        JPanel selectionPanel = new JPanel(new FlowLayout(FlowLayout.CENTER, 12, 14));
        selectionPanel.setBackground(FORM_COLOR);

        selectedDateLabel = new JLabel("Selected date: None");
        selectedDateLabel.setFont(new Font("SansSerif", Font.PLAIN, 15));

        timeBox = new JComboBox<>(new String[]{
                "--Select Time--",
                "8:00 AM", "9:00 AM", "10:00 AM",
                "11:00 AM", "1:00 PM", "2:00 PM", "3:00 PM"
        });
        
        selectionPanel.add(selectedDateLabel);
        selectionPanel.add(new JLabel("Preferred Time:"));
        selectionPanel.add(timeBox);
        selectionPanel.setMaximumSize(new Dimension(Integer.MAX_VALUE, 65));
        calendarContent.add(selectionPanel);

        JScrollPane calendarScroll = new JScrollPane(
                calendarContent,
                JScrollPane.VERTICAL_SCROLLBAR_AS_NEEDED,
                JScrollPane.HORIZONTAL_SCROLLBAR_NEVER
        );
        calendarScroll.setBorder(null);
        calendarScroll.getViewport().setBackground(FORM_COLOR);
        calendarScroll.getVerticalScrollBar().setUnitIncrement(18);
        page.add(calendarScroll, BorderLayout.CENTER);

        JButton backButton = createBlueButton("Back");
        backButton.addActionListener(e ->
                cardLayout.show(mainPanel, "CERTIFICATES"));

        JButton nextButton = createBlueButton("Next");
        nextButton.addActionListener(e -> {
            if (selectedDate == null || timeBox.getSelectedIndex() == 0) {
                JOptionPane.showMessageDialog(
                        this, "Please select a date and time.");
                return;
            }

            updateConfirmationPage();
            cardLayout.show(mainPanel, "CONFIRM");
        });

        JPanel navigation = new JPanel(new BorderLayout());
        navigation.setOpaque(false);
        navigation.add(backButton, BorderLayout.WEST);
        navigation.add(nextButton, BorderLayout.EAST);
        page.add(navigation, BorderLayout.SOUTH);
        
         return page;
    }

    // Booking summary
    private JPanel createConfirmationPage() {
        JPanel page = new JPanel(new BorderLayout(12, 12));
        page.setBorder(new EmptyBorder(25, 35, 25, 35));
        page.setBackground(PAGE_COLOR);

        JLabel heading = new JLabel("Appointment Booking Summary");
        heading.setFont(new Font("Serif", Font.BOLD, 22));
        page.add(heading, BorderLayout.NORTH);

        confirmationText = new JTextArea();
        confirmationText.setEditable(false);
        confirmationText.setFont(new Font("SansSerif", Font.PLAIN, 15));
        confirmationText.setMargin(new Insets(12, 12, 12, 12));
        page.add(new JScrollPane(confirmationText), BorderLayout.CENTER);

        JButton backButton = createBlueButton("Back");
        backButton.addActionListener(e ->
                cardLayout.show(mainPanel, "DATE"));

        JButton confirmButton = createBlueButton("Confirm Appointment");
        confirmButton.addActionListener(e -> {
            bookingCount++;
            JOptionPane.showMessageDialog(this, "Your appointment request has been recorded!\n" + "Booking number: " + bookingCount);
            resetSystem();
        });
        
        JPanel buttons = new JPanel(new BorderLayout());
        buttons.setOpaque(false);
        buttons.add(backButton, BorderLayout.WEST);
        buttons.add(confirmButton, BorderLayout.EAST);
        page.add(buttons, BorderLayout.SOUTH);

        return page;
    }

    private void updateConfirmationPage() {
        StringBuilder details =
                new StringBuilder("CERTIFICATE REQUESTS\n\n");

        int number = 1;
        for (BookingItem item : requests) {
            details.append("Certificate #")
                    .append(number++)
                    .append("\n")
                    .append(item.getSummary())
                    .append("\n\n");
        }

        details.append("APPOINTMENT DETAILS\n");
        details.append("Date: ").append(selectedDate).append("\n");
        details.append("Time: ").append(timeBox.getSelectedItem()).append("\n");

        confirmationText.setText(details.toString());
    }
    
    private void resetSystem() {
        requests.clear();
        selectedDate = null;
        timeBox.setSelectedIndex(0);
        selectedDateLabel.setText("Selected date: None");

        certificateListPanel.removeAll();
        addCertificateForm();

        cardLayout.show(mainPanel, "CERTIFICATES");
    }

    // Add another certificate, Back, Next and Confirm
    private JButton createBlueButton(String text) {
        JButton button = new JButton(text);
        button.setFont(new Font("Serif", Font.BOLD, 14));
        button.setBackground(NAVY);
        button.setForeground(Color.WHITE);
        button.setFocusPainted(false);
        button.setOpaque(true);
        button.setBorder(BorderFactory.createCompoundBorder(
                new LineBorder(NAVY, 1),
                new EmptyBorder(4, 9, 4, 9)
        ));
        return button;
    }
    
    private JButton createOrangeButton(String text) {
        JButton button = new JButton(text);
        button.setFont(new Font("Serif", Font.BOLD, 14));
        button.setBackground(ORANGE);
        button.setForeground(Color.WHITE);
        button.setFocusPainted(false);
        button.setOpaque(true);
        button.setBorder(BorderFactory.createCompoundBorder(
                new LineBorder(ORANGE, 1),
                new EmptyBorder(4, 9, 4, 9)
        ));
        return button;
    }

    public static void main(String[] args) {
        SwingUtilities.invokeLater(() ->
                new AppointmentSystem().setVisible(true));
    }
}

