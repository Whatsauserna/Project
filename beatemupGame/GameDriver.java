import java.io.*;
import java.util.*;
import java.awt.*;
import java.awt.event.*;
import javax.swing.*;
import java.awt.Graphics;
import java.awt.Color;
import java.awt.event.KeyEvent;
import java.awt.event.KeyListener;
import java.awt.Font;

public class GameDriver
{
   

   public static void main(String[] args)
   {
      
      
      JFrame frame = new JFrame("Beat up cryptids I guess");
      frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
      frame.setResizable(false);
      
      CustomizedPanel screen = new CustomizedPanel();
      screen.setBounds(0,0,CustomizedPanel.SIZE,CustomizedPanel.SIZE);
      
      frame.pack();
      
      frame.setLayout(null);
      frame.setSize(CustomizedPanel.SIZE,CustomizedPanel.SIZE);
      frame.setLocationRelativeTo(null);
      frame.setVisible(true);
      frame.add(screen);
      frame.setContentPane(screen);
      screen.startGameThread();
      
   }
}