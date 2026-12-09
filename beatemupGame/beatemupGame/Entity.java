//Credits go to RyiSnow

import java.awt.image.BufferedImage;

public class Entity
{
   public int row,col;
   public int speed;
   
   public int hp;
   
   public BufferedImage up1, up2, down1, down2, left1, left2, right1, right2; //images for character movements
   public BufferedImage bleedFront1,bleedSide,bleedRight1,bleedRight2,bleedLeft1,bleedLeft2;//images for character movements with bleed
   
   public boolean bleedOn;
   
   public String direction;
   
   public int spriteCounter = 0;
   public int spriteNum = 1;
}