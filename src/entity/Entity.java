package entity;

import java.awt.Rectangle;
import java.awt.image.BufferedImage;

public class Entity {
	public int worldX;
	public int worldY;
	public int speed;
	public BufferedImage up1,up2,down1,down2,left1,left2,right1,right2;
	public String direction;
	int spiritCounter=0;
	int spiritNum=1;
	public Rectangle solidArea;
	public boolean collision=false;
}
