package main;

import java.awt.Color;

import javax.swing.JFrame;

public class Main {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		JFrame window= new JFrame();
		window.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
		window.setLocationRelativeTo(null);
		GamePanel gamepanel=new GamePanel();
		window.add(gamepanel);
		window.setLocationRelativeTo(null);
		gamepanel.setBackground(Color.BLACK);
		window.pack();
		window.setResizable(false);
		window.setVisible(true);
		gamepanel.startGamethread();
	}

}
