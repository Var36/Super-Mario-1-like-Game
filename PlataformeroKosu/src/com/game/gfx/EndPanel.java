package com.game.gfx;

import javax.swing.JButton;
import javax.swing.JPanel;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;

import com.game.main.Game;
import java.awt.Color;
import java.awt.Dimension;
import java.awt.Font;
import javax.swing.JLabel;
import javax.swing.SwingConstants;

public class EndPanel extends JPanel {
	
	private JLabel lblTitulo;
	
	public EndPanel(Game game, boolean isVictory) {
		setBackground(new Color(0, 0, 0));
		setLayout(null);
		
		lblTitulo = new JLabel();
		lblTitulo.setHorizontalAlignment(SwingConstants.CENTER);;
		lblTitulo.setFont(new Font("Copperplate Gothic Bold", Font.PLAIN, 43));
        lblTitulo.setBounds(245, 145, 438, 169);
        add(lblTitulo);
		
        JButton btnReiniciar = new JButton("REINICIAR");
        btnReiniciar.setForeground(new Color(255, 255, 0));
        btnReiniciar.setBackground(new Color(0, 0, 0));
        btnReiniciar.setFont(new Font("Copperplate Gothic Bold", Font.PLAIN, 18));
        btnReiniciar.setBounds(245, 466, 153, 30);
        btnReiniciar.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                game.restart();
            }
        });
        add(btnReiniciar);
        
        JButton btnSalir = new JButton("SALIR");
        btnSalir.setForeground(new Color(255, 255, 0));
        btnSalir.setBackground(new Color(0, 0, 0));
        btnSalir.setFont(new Font("Copperplate Gothic Bold", Font.PLAIN, 18));
        btnSalir.setBounds(553, 466, 130, 30);
        btnSalir.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                System.exit(0);
            }
        });
        add(btnSalir);
        
        setPreferredSize(new Dimension(Game.getVentanaWidth(), Game.getVentanaHeight()));
        
        updatePanel(isVictory);
	}
	
	public void updatePanel(boolean isVictory) {
		if(isVictory) {
			lblTitulo.setText("¡VICTORIA!");
			lblTitulo.setForeground(new Color(0, 128, 0));
			//Logica para mostrar el puntaje
		} else {
			lblTitulo.setText("PERDISTE :(");
			lblTitulo.setForeground(Color.RED);
		}
	}
	
}
