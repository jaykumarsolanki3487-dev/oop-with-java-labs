
import javax.swing.*;
import java.awt.event.*;
import java.io.*;

public class Notepad extends JFrame implements ActionListener {

    JTextArea area = new JTextArea();
    JMenuItem open, save, cut, copy, paste, exit, newFile;

    Notepad() {
        setTitle("Notepad");
        setSize(600, 400);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        add(new JScrollPane(area));

        JMenuBar bar = new JMenuBar();
        JMenu file = new JMenu("File");
        JMenu edit = new JMenu("Edit");

        newFile = new JMenuItem("New");
        open = new JMenuItem("Open");
        save = new JMenuItem("Save");
        exit = new JMenuItem("Exit");
        cut = new JMenuItem("Cut");
        copy = new JMenuItem("Copy");
        paste = new JMenuItem("Paste");

        JMenuItem[] items = {
                newFile, open, save, exit, cut, copy, paste
        };

        for (JMenuItem item : items)
            item.addActionListener(this);

        file.add(newFile);
        file.add(open);
        file.add(save);
        file.add(exit);

        edit.add(cut);
        edit.add(copy);
        edit.add(paste);

        bar.add(file);
        bar.add(edit);
        setJMenuBar(bar);
        setVisible(true);
    }

    public void actionPerformed(ActionEvent e) {
        Object source = e.getSource();

        if (source == newFile)
            area.setText("");
        else if (source == cut)
            area.cut();
        else if (source == copy)
            area.copy();
        else if (source == paste)
            area.paste();
        else if (source == exit)
            System.exit(0);
        else if (source == open || source == save) {
            JFileChooser chooser = new JFileChooser();

            int result = (source == open)
                    ? chooser.showOpenDialog(this)
                    : chooser.showSaveDialog(this);

            if (result == JFileChooser.APPROVE_OPTION) {
                File selectedFile = chooser.getSelectedFile();

                try {
                    if (source == open) {
                        area.read(new FileReader(selectedFile), null);
                    } else {
                        area.write(new FileWriter(selectedFile));
                    }
                } catch (IOException ex) {
                    JOptionPane.showMessageDialog(this, "File Error!");
                }
            }
        }
    }

    public static void main(String[] args) {
        new Notepad();
    }
}
