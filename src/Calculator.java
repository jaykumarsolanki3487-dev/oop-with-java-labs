
import java.awt.*;          // AWT controls ke liye
import java.awt.event.*;    // Button click events ke liye

// Calculator class window aur button events handle karti hai
class Calculator extends Frame implements ActionListener {

    TextField t;             // Number aur result dikhane ke liye
    double  a, b;              // Do numbers store karne ke liye
    char op;                  // Operator (+, -, *, /) store karta hai

    Calculator() {            // Calculator ka constructor

        t = new TextField();  // TextField banata hai
        t.setBounds(30, 50, 220, 30); // TextField ki position aur size
        add(t);               // Window mein TextField add karta hai

        // Calculator ke buttons ke naam
        String keys[] = {
                "7", "8", "9", "/",
                "4", "5", "6", "*",
                "1", "2", "3", "-",
                "C", "0", "=", "+"
        };

        setLayout(null);      // Components ki position manually set hogi
        int x = 30, y = 100;  // Buttons ki starting position

        // Har button banane ke liye loop
        for (int i = 0; i < keys.length; i++) {

            Button btn = new Button(keys[i]); // Button banata hai
            btn.setBounds(x, y, 45, 35);      // Button ka size aur position
            btn.addActionListener(this);      // Button click ko handle karta hai
            add(btn);                         // Button window mein add karta hai

            x += 55;              // Agle button ko right mein rakhta hai

            // Har 4 buttons ke baad next row mein jata hai
            if ((i + 1) % 4 == 0) {
                x = 30;           // X position dobara starting par
                y += 40;          // Y position neeche karta hai
            }
        }

        setTitle("Calculator");   // Window ka title set karta hai
        setSize(290, 280);        // Window ka size set karta hai
        setVisible(true);         // Calculator window dikhata hai

        // Window band karne par program close karta hai
        addWindowListener(new WindowAdapter() {
            public void windowClosing(WindowEvent e) {
                dispose();        // Window close karta hai
            }
        });
    }

    // Button click hone par ye method chalta hai
    public void actionPerformed(ActionEvent e) {

        String s = e.getActionCommand(); // Click kiye gaye button ka text

        // Agar C button click hua
        if (s.equals("C")) {
            t.setText("");        // TextField clear karta hai
            a = 0;                // Pehla number reset karta hai
            b = 0;                // Doosra number reset karta hai
            op = '\0';            // Operator reset karta hai
        }

        // Agar koi mathematical operator click hua
        else if (s.equals("+") || s.equals("-") ||
                s.equals("*") || s.equals("/")) {

            // Agar TextField khaali hai, kuch nahi karega
            if (t.getText().isEmpty())
                return;

            a = Double.parseDouble(t.getText()); // Pehla number store karta hai
            op = s.charAt(0);                    // Operator store karta hai
            t.setText("");                       // Doosre number ke liye clear
        }

        // Agar = button click hua
        else if (s.equals("=")) {

            // Agar TextField khaali hai, calculation nahi hogi
            if (t.getText().isEmpty())
                return;

            b = Double.parseDouble(t.getText()); // Doosra number store karta hai

            // Operator ke according calculation hoti hai
            if (op == '+')
                a = a + b;       // Addition

            else if (op == '-')
                a = a - b;       // Subtraction

            else if (op == '*')
                a = a * b;       // Multiplication

            else if (op == '/') { // Division

                // Zero se divide nahi kar sakte
                if (b == 0) {
                    t.setText("Cannot divide by zero");
                    return;
                }

                a = a / b;       // Division karta hai
            }

            t.setText("" + a);   // Result TextField mein dikhata hai
        }

        // Agar number button click hua
        else {
            // Purane text ke saath naya number jodta hai
            t.setText(t.getText() + s);
        }
    }

    // Program yahan se start hota hai
    public static void main(String[] args) {
        new Calculator();        // Calculator window banata hai
    }
}
