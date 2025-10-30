import java.awt.event.KeyEvent;
import java.awt.event.KeyListener;
import javax.swing.JFrame;
import java.util.HashMap;

public class KeyRemapUtility extends JFrame implements KeyListener {
    private HashMap<Integer, Integer> keyMap = new HashMap<>();

    public KeyRemapUtility() {
        setTitle("Key Remap Utility");
        setSize(300, 100);
        setDefaultCloseOperation(EXIT_ON_CLOSE);
        addKeyListener(this);
        loadMappings();
        setVisible(true);
    }

    private void loadMappings() {
        // Example: remap 'A' to 'B'
        keyMap.put(KeyEvent.VK_A, KeyEvent.VK_B);
        // You can load from a config file here
    }

    @Override
    public void keyPressed(KeyEvent e) {
        int originalKey = e.getKeyCode();
        int remappedKey = keyMap.getOrDefault(originalKey, originalKey);
        System.out.println("Pressed: " + KeyEvent.getKeyText(remappedKey));
        // You could simulate key press here using Robot class
    }

    @Override public void keyReleased(KeyEvent e) {}
    @Override public void keyTyped(KeyEvent e) {}

    public static void main(String[] args) {
        new KeyRemapUtility();
    }
}
