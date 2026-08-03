
import javax.swing.ImageIcon;
import javax.swing.JFrame;
import javax.swing.JLabel;

public class Splash {

    public static void main(String[] args) {
        SplashFrame frame = new SplashFrame();
        frame.setVisible(true);
    }
}

class SplashFrame extends JFrame implements Runnable {
    Thread t1;

    SplashFrame() {
        try {
            setUndecorated(true);
            ImageIcon i1 = ImageLoader.loadAndScaleImage("splash.jpg", 960, 500);
            if (i1 == null) {
                System.out.println("Could not load splash image");
                return;
            }
            JLabel l1 = new JLabel(i1);
            add(l1);
            setSize(960, 500);
            setLocationRelativeTo(null); // Perfectly centered on screen
            
            t1 = new Thread(this);
            t1.start();
        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    @Override
    public void run() {
        try {
            Thread.sleep(4000);
            this.setVisible(false);

            try {
                Login l = new Login();
                l.setVisible(true);
            } catch (Exception e) {
                System.out.println("Login window error: " + e.getMessage());
                e.printStackTrace();
                this.setVisible(true);
            }
        } catch (Exception e) {
            e.printStackTrace();
        }
    }
}
