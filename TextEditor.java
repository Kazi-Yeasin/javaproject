//problem faced when creating text area
//solution frame.setVisible(true) declare after complete the setup

import java.awt.BorderLayout;
import java.awt.Color;
import java.awt.Dimension;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;

import javax.swing.JFrame;
import javax.swing.JMenu;
import javax.swing.JMenuBar;
import javax.swing.JMenuItem;
import javax.swing.JScrollPane;
import javax.swing.JTextArea;


class TextEditor implements ActionListener{
    
    JFrame frame;
    JMenuBar menubar;
    JMenu file, edit, help;
    JMenuItem newfile, save, openfile, exitfile, minimize, undo, redo, cut, copy, paste, search;
    TextEditor(){
        
        //create window
        frame = new JFrame(); // creating set
        frame.setTitle("Text_Editor"); // set title
        frame.setSize(500, 500); // dimension for X axis & Y axis
        frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE); // closing the window
        frame.setLayout(new BorderLayout()); // borderlayout for whole area cover
                

        //create menu bar
        menubar = new JMenuBar();
        frame.setJMenuBar(menubar);
        
        //create menu in menubar which name File
        file = new JMenu("File");
        menubar.add(file);

        //create menu item in File menu
        newfile = new JMenuItem("New File");
        save = new JMenuItem("Save");
        openfile = new JMenuItem("Open File");
        exitfile = new JMenuItem("Exit File");
        minimize = new JMenuItem("Minimize");
        file.add(newfile);
        file.add(openfile);
        file.add(save);
        file.add(minimize);
        file.add(exitfile);
        newfile.addActionListener(this);//register listener
        openfile.addActionListener(this);//register listener
        exitfile.addActionListener(this);//register listener
        minimize.addActionListener(this);//register listener
        save.addActionListener(this);//register listener


        //create menu in menubar which name Edit
        edit = new JMenu("Edit");
        menubar.add(edit);

        //create menu item in Edit menu
        undo = new JMenuItem("Undo");
        redo = new JMenuItem("Redo");
        cut = new JMenuItem("Cut");
        copy = new JMenuItem("Copy");
        paste = new JMenuItem("Paste");
        edit.add(undo);
        edit.add(redo);
        edit.add(cut);
        edit.add(copy);
        edit.add(paste);
        undo.addActionListener(this);//register listener
        redo.addActionListener(this);//register listener
        cut.addActionListener(this);//register listener
        copy.addActionListener(this);//register listener
        paste.addActionListener(this);
        
        //create menu in menubar which name Help
        help = new JMenu("Help");
        menubar.add(help);

        //create menu item in help menu
        search = new JMenuItem("Search");
        help.add(search);

        // create text area for write something
        JTextArea textarea = new JTextArea();
        textarea.setLineWrap(true); // sentence edge er kasakasi gele automatic niche chole ashbe
        textarea.setWrapStyleWord(true); // word ta niche chole ashbe word bhangbe na
        textarea.setForeground(Color.BLACK); // font color
        textarea.setBackground(Color.LIGHT_GRAY); // textarea background

        //create scroll bar
        JScrollPane scrollpane = new JScrollPane(textarea);
        scrollpane.setPreferredSize(new Dimension(450, 425));
        frame.add(scrollpane);
    

        frame.setVisible(true); // this is for visible the set
    }
    
    @Override
    public void actionPerformed(ActionEvent e) {
       
       if(e.getSource()== exitfile){
            System.exit(0);
       }
       else if(e.getSource() == minimize){
            frame.setState(JFrame.ICONIFIED);
       }
    }
    public static void main(String[] args) {
        new TextEditor();
    }
}
