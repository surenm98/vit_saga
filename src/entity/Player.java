package entity;

import java.awt.Graphics2D;
import java.awt.Rectangle;
import java.awt.image.BufferedImage;
import java.io.IOException;

import javax.imageio.ImageIO;

import main.GamePanel;
import main.KeyHandler;

public class Player extends Entity{
	GamePanel gp;
	KeyHandler key;
	public final int screenX,screenY;
	public Player(GamePanel gp,KeyHandler key) {
		this.gp=gp;
		this.key=key;
		screenX=gp.screenWidth/2 -gp.tileSize/2;
		screenY=gp.screenHeight/2-gp.tileSize/2;
		solidArea=new Rectangle();
		solidArea.x=8;
		solidArea.y=16;
		solidArea.width=32;
		solidArea.height=32;
		setDefault();
		getPlayerImage();
	}
	public void setDefault() {
		worldX=gp.tileSize*21;
		worldY=gp.tileSize*23;
		
		speed=4;
		direction ="down";
	}
	public void update() {
		if(key.pressedUp==true||key.pressedDown==true||key.pressedRight==true||key.pressedLeft==true)
		{
			if(key.pressedUp==true) {
				direction="up";
			}
			if(key.pressedDown==true) {
				direction="down";
			}
			if(key.pressedLeft==true) {
				direction="left";
			}
			if(key.pressedRight==true) {
				direction="right";
			}
			collision =false;
			gp.cChecker.checkTile(this);
//			System.out.println(collision);
			if(collision==false) {
				switch(direction) {
					case "up":
						worldY-=speed;
						break;
					case "down":
						worldY+=speed;
						break;
					case "left":
						worldX-=speed;
						break;
					case "right":
						worldX+=speed;
						break;
				}
			}
			spiritCounter++;
			if(spiritCounter>=12) {
				if(spiritNum==1) {
					spiritNum=2;
				}
				else if(spiritNum==2) {
					spiritNum=1;
				}
				spiritCounter=0;
			}
		}	
	}
	public void getPlayerImage() {
		try {
			up1=ImageIO.read(getClass().getResourceAsStream("/player/up1.png"));
			up2=ImageIO.read(getClass().getResourceAsStream("/player/up2.png"));
			down1=ImageIO.read(getClass().getResourceAsStream("/player/down1.png"));
			down2=ImageIO.read(getClass().getResourceAsStream("/player/down2.png"));
			left1=ImageIO.read(getClass().getResourceAsStream("/player/left1.png"));
			left2=ImageIO.read(getClass().getResourceAsStream("/player/left2.png"));
			right1=ImageIO.read(getClass().getResourceAsStream("/player/right1.png"));
			right2=ImageIO.read(getClass().getResourceAsStream("/player/right2.png"));
		} catch (IOException e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
		}
	}
	public void draw(Graphics2D g2) {
		
		BufferedImage img= null;
		if(direction=="up") {
			if(spiritNum==1)img=up1;
			if(spiritNum==2)img=up2;
		}
		if(direction=="down") {
			if(spiritNum==1)img=down1;
			if(spiritNum==2)img=down2;
		}
		if(direction=="left") {
			if(spiritNum==1)img=right2;
			if(spiritNum==2)img=right1;
		}
		if(direction=="right") {
			if(spiritNum==1)img=left1;
			if(spiritNum==2)img=left2;
		}
		g2.drawImage(img, screenX, screenY, gp.tileSize, gp.tileSize, null);
	}
}
