package main;

import java.awt.Dimension;
import java.awt.Graphics;
import java.awt.Graphics2D;

import javax.swing.JPanel;

import entity.Player;
import maps.TileManager;

public class GamePanel extends JPanel implements Runnable {
	/**
	 * 
	 */
	private static final long serialVersionUID = -2915936482439046324L;
	final int originalSize=16;
	final int scale=3;
	public final int tileSize= originalSize*scale;
	public final int maxCol=16;
	public final int maxRow=12;
	public final int screenWidth=tileSize*maxCol;
	public final int screenHeight=tileSize*maxRow;
	public final int maxWorldCol=4000;
	public final int maxWorldRow=4000;
	public final int worldWidth=maxWorldCol*tileSize;
	public final int worldHeight=maxWorldRow*tileSize;
	int fps=60;
	
	KeyHandler key = new KeyHandler();
	
	Thread gamethread;
	public Player player=new Player(this,key);
	public TileManager tiles = new TileManager(this);
	public CollisionChecker cChecker= new CollisionChecker(this);
	public GamePanel() {
		this.setPreferredSize(new Dimension(screenWidth,screenHeight));
		this.setDoubleBuffered(true);
		this.addKeyListener(key);
		this.setFocusable(true);
//		this.setBackground(Color.BLACK);
	}
	public void startGamethread() {
		gamethread =new Thread(this);
		gamethread.start();
	}
	@Override
	public void run() {
		long nextTime=System.nanoTime();
		double drawInterval=1000000000/fps;
		long currentTime;
		double delta=0;
		long timeCounter=0;
		int drawCount=0;
		while(gamethread !=null) {
			currentTime=System.nanoTime();
			delta+=(currentTime-nextTime)/drawInterval;
			timeCounter+=currentTime-nextTime;
			nextTime=currentTime;
			if(delta>=1) {
				update();
				repaint();
				delta--;
				drawCount++;
			}
			if(timeCounter>=1000000000) {
				timeCounter=0;
				System.out.println("FPS: "+drawCount);
				drawCount=0;
			}
		}
	}
	public void update() {
		player.update();
	}
	public void paintComponent(Graphics g) {
		super.paintComponent(g);
		Graphics2D g2 =(Graphics2D)g;
		tiles.draw(g2);
		player.draw(g2);
		g2.dispose();
	}
}
