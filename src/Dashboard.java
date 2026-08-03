
import java.awt.Color;
import java.awt.Font;
import java.awt.Insets;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import java.awt.event.MouseEvent;
import java.awt.event.MouseListener;
import java.util.HashMap;
import java.util.Map;
import java.util.function.Supplier;

import javax.swing.BorderFactory;
import javax.swing.ImageIcon;
import javax.swing.JButton;
import javax.swing.JFrame;
import javax.swing.JLabel;
import javax.swing.JPanel;
import javax.swing.SwingConstants;
import javax.swing.border.CompoundBorder;
import javax.swing.border.EmptyBorder;
import javax.swing.border.LineBorder;

public class Dashboard extends JFrame implements ActionListener, MouseListener, Runnable {

    private static final long serialVersionUID = 1L;
    JButton b1, b2, b3, b4, b5, b6, b7, b8, b9, b10, b11, b12, b13, b14, b15, b16;
    String username;
    JLabel l4;
    Thread t1;

    // Modern color palette
    private final Color NAVY_HEADER = new Color(15, 23, 42);      // #0F172A
    private final Color DARK_SIDEBAR = new Color(30, 41, 59);     // #1E293B
    private final Color HOVER_SIDEBAR = new Color(51, 65, 85);    // #334155
    private final Color ACCENT_CYAN = new Color(56, 189, 248);    // #38BDF8
    private final Color ACCENT_BLUE = new Color(14, 165, 233);    // #0EA5E9
    private final Color TEXT_LIGHT = new Color(248, 250, 252);    // #F8FAFC
    private final Color TEXT_MUTED = new Color(148, 163, 184);   // #94A3B8

    Dashboard(String username) {
        this.username = username;
        setTitle("Travel with Nexus - Dashboard");
        setExtendedState(JFrame.MAXIMIZED_BOTH);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);

        t1 = new Thread(this);

        // Header Panel (p1)
        JPanel p1 = new JPanel();
        p1.setLayout(null);
        p1.setBounds(0, 0, 1540, 65);
        p1.setBackground(NAVY_HEADER);
        p1.setBorder(BorderFactory.createMatteBorder(0, 0, 2, 0, ACCENT_BLUE));
        add(p1);

        // Dashboard Logo
        ImageIcon i6 = ImageLoader.loadAndScaleImage("dashboard.png", 45, 45);
        JLabel l2 = new JLabel(i6);
        l2.setBounds(15, 10, 45, 45);
        p1.add(l2);

        // Dashboard Title
        JLabel l3 = new JLabel("TRAVEL WITH NEXUS");
        l3.setFont(new Font("Segoe UI", Font.BOLD, 22));
        l3.setForeground(TEXT_LIGHT);
        l3.setBounds(75, 12, 450, 40);
        p1.add(l3);

        // User Badge
        JLabel userBadge = new JLabel("Logged in as: " + username);
        userBadge.setFont(new Font("Segoe UI", Font.BOLD, 14));
        userBadge.setForeground(ACCENT_CYAN);
        userBadge.setBounds(1250, 18, 250, 30);
        userBadge.setHorizontalAlignment(SwingConstants.RIGHT);
        p1.add(userBadge);

        // Sidebar Panel (p2)
        JPanel p2 = new JPanel();
        p2.setLayout(null);
        p2.setBounds(0, 65, 260, 810);
        p2.setBackground(DARK_SIDEBAR);
        p2.setBorder(BorderFactory.createMatteBorder(0, 0, 0, 1, new Color(51, 65, 85)));
        add(p2);

        // Add Dashboard Menu Buttons
        b1 = createStyledButton("Add Personal Details", 0);
        b2 = createStyledButton("Update Personal Details", 42);
        b3 = createStyledButton("View Details", 84);
        b4 = createStyledButton("Delete Personal Details", 126);
        b5 = createStyledButton("Check Package", 168);
        b6 = createStyledButton("Book Package", 210);
        b7 = createStyledButton("View Package", 252);
        b8 = createStyledButton("View Hotels", 294);
        b9 = createStyledButton("Book Hotel", 336);
        b10 = createStyledButton("View Booked Hotel", 378);
        b11 = createStyledButton("Destinations", 420);
        b12 = createStyledButton("Payment", 462);
        b13 = createStyledButton("Calculator", 504);
        b14 = createStyledButton("Notepad", 546);
        b15 = createStyledButton("About", 588);
        b16 = createStyledButton("Logout", 630);

        p2.add(b1); p2.add(b2); p2.add(b3); p2.add(b4);
        p2.add(b5); p2.add(b6); p2.add(b7); p2.add(b8);
        p2.add(b9); p2.add(b10); p2.add(b11); p2.add(b12);
        p2.add(b13); p2.add(b14); p2.add(b15); p2.add(b16);

        // Copyright label
        JLabel copyright = new JLabel("© 2025 Travel with Nexus");
        copyright.setFont(new Font("Segoe UI", Font.PLAIN, 12));
        copyright.setForeground(TEXT_MUTED);
        copyright.setBounds(20, 680, 200, 25);
        p2.add(copyright);

        // Main Dashboard Background & Hero Text
        ImageIcon i3 = ImageLoader.loadAndScaleImage("home.jpg", 1540, 810);
        JLabel l1 = new JLabel(i3);
        l1.setBounds(0, 0, 1540, 810);
        add(l1);

        // Hero Banner with Smooth Bounded Horizontal Motion
        l4 = new JLabel("  Travel with Nexus  ", SwingConstants.CENTER);
        l4.setBounds(420, 85, 760, 65);
        l4.setForeground(TEXT_LIGHT);
        l4.setBackground(new Color(15, 23, 42, 220));
        l4.setOpaque(true);
        l4.setBorder(BorderFactory.createCompoundBorder(
                new LineBorder(ACCENT_BLUE, 2, true),
                new EmptyBorder(10, 20, 10, 20)
        ));
        l4.setFont(new Font("Segoe UI", Font.BOLD, 36));
        l1.add(l4);

        // Start animation thread
        t1.start();
    }

    private JButton createStyledButton(String text, int yPos) {
        JButton btn = new JButton("  " + text);
        btn.setBackground(DARK_SIDEBAR);
        btn.setForeground(TEXT_LIGHT);
        btn.setFont(new Font("Segoe UI", Font.BOLD, 15));
        btn.setHorizontalAlignment(SwingConstants.LEFT);
        btn.setBounds(0, yPos, 260, 42);
        btn.setFocusPainted(false);
        btn.setMargin(new Insets(0, 15, 0, 0));
        btn.setBorder(new CompoundBorder(
                BorderFactory.createMatteBorder(0, 3, 1, 0, ACCENT_BLUE),
                new EmptyBorder(5, 10, 5, 5)
        ));
        btn.addActionListener(this);
        btn.addMouseListener(this);
        return btn;
    }

    // Track single active window so previous tabs close automatically when opening a new one
    private JFrame currentActiveWindow = null;

    /**
     * Tab Management System: Automatically closes the previously opened window/card
     * so only one clean tab is displayed centered on the screen at a time.
     */
    private void openSingleWindow(Supplier<JFrame> frameSupplier) {
        if (currentActiveWindow != null && currentActiveWindow.isDisplayable()) {
            currentActiveWindow.dispose();
        }

        JFrame frame = frameSupplier.get();
        frame.setDefaultCloseOperation(JFrame.DISPOSE_ON_CLOSE);
        frame.setLocationRelativeTo(null); // Centered on screen
        frame.setVisible(true);

        currentActiveWindow = frame;
    }

    @Override
    public void actionPerformed(ActionEvent ae) {
        Object src = ae.getSource();
        if (src == b1) {
            openSingleWindow(() -> new AddCustomer(username));
        } else if (src == b2) {
            openSingleWindow(() -> new UpdateCustomer(username));
        } else if (src == b3) {
            openSingleWindow(() -> new ViewCustomer(username));
        } else if (src == b4) {
            openSingleWindow(() -> new DeleteCustomer(username));
        } else if (src == b5) {
            openSingleWindow(() -> new CheckPackage());
        } else if (src == b6) {
            openSingleWindow(() -> new BookPackage(username));
        } else if (src == b7) {
            openSingleWindow(() -> new ViewPackage(username));
        } else if (src == b8) {
            openSingleWindow(() -> new CheckHotals());
        } else if (src == b9) {
            openSingleWindow(() -> new BookHotel(username));
        } else if (src == b10) {
            openSingleWindow(() -> new ViewBookedHotel(username));
        } else if (src == b11) {
            openSingleWindow(() -> new Destinations());
        } else if (src == b12) {
            openSingleWindow(() -> new Payment());
        } else if (src == b13) {
            try {
                Runtime.getRuntime().exec("calc.exe");
            } catch (Exception e) {
                e.printStackTrace();
            }
        } else if (src == b14) {
            try {
                Runtime.getRuntime().exec("notepad.exe");
            } catch (Exception e) {
                e.printStackTrace();
            }
        } else if (src == b15) {
            openSingleWindow(() -> new About());
        } else if (src == b16) {
            if (currentActiveWindow != null && currentActiveWindow.isDisplayable()) {
                currentActiveWindow.dispose();
            }
            this.setVisible(false);
            new Login().setVisible(true);
        }
    }

    @Override
    public void mouseEntered(MouseEvent e) {
        if (e.getSource() instanceof JButton) {
            JButton btn = (JButton) e.getSource();
            btn.setBackground(HOVER_SIDEBAR);
            btn.setForeground(ACCENT_CYAN);
            btn.setBorder(new CompoundBorder(
                    BorderFactory.createMatteBorder(0, 5, 1, 0, ACCENT_CYAN),
                    new EmptyBorder(5, 10, 5, 5)
            ));
        }
    }

    @Override
    public void mouseExited(MouseEvent e) {
        if (e.getSource() instanceof JButton) {
            JButton btn = (JButton) e.getSource();
            btn.setBackground(DARK_SIDEBAR);
            btn.setForeground(TEXT_LIGHT);
            btn.setBorder(new CompoundBorder(
                    BorderFactory.createMatteBorder(0, 3, 1, 0, ACCENT_BLUE),
                    new EmptyBorder(5, 10, 5, 5)
            ));
        }
    }

    @Override
    public void mouseClicked(MouseEvent e) {}

    @Override
    public void mousePressed(MouseEvent e) {}

    @Override
    public void mouseReleased(MouseEvent e) {}

    @Override
    public void run() {
        int x = 420;
        int y = 85;
        boolean movingRight = true;

        while (true) {
            if (movingRight) {
                x += 1;
                if (x >= 520) {
                    movingRight = false;
                    l4.setForeground(ACCENT_CYAN);
                    l4.setBorder(BorderFactory.createCompoundBorder(
                            new LineBorder(ACCENT_CYAN, 2, true),
                            new EmptyBorder(10, 20, 10, 20)
                    ));
                }
            } else {
                x -= 1;
                if (x <= 420) {
                    movingRight = true;
                    l4.setForeground(TEXT_LIGHT);
                    l4.setBorder(BorderFactory.createCompoundBorder(
                            new LineBorder(ACCENT_BLUE, 2, true),
                            new EmptyBorder(10, 20, 10, 20)
                    ));
                }
            }

            l4.setLocation(x, y);

            try {
                Thread.sleep(35);
            } catch (Exception e) {
                e.printStackTrace();
            }
        }
    }
}
