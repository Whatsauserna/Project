import java.awt.Color;
import javax.swing.ImageIcon;
import java.awt.event.KeyEvent;
import java.awt.event.KeyListener;
import java.awt.Graphics;
import java.awt.Graphics2D;
import java.awt.Rectangle;
import java.awt.Image;
import java.awt.*;
import java.util.*;
import javax.imageio.ImageIO;
import java.io.*;
import java.awt.image.BufferedImage;

public class Masachuusetts extends Background
{
   public Masachuusetts()
   {
   }
   
   public void getPlayerImage() //imports all images for the background
   {
      try{
         back = ImageIO.read(getClass().getResourceAsStream("/Assets/Backgrounds/forest1/Background.png"));
         overlay1 = ImageIO.read(getClass().getResourceAsStream("/Assets/Backgrounds/forest1/Trees.png"));
         overlay2 = ImageIO.read(getClass().getResourceAsStream("/Assets/Backgrounds/forest1/Overlay.png"));
      
      }catch(IOException e)
      {
         e.printStackTrace();
      }
   }
   
   public void paintBackground(Graphics g)
   {
      Graphics2D g2 = (Graphics2D) g;
   }
}