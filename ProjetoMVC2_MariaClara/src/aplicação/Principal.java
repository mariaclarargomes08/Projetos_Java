package aplicação;

import java.awt.EventQueue;

import controle.Controlador;
import visao.TelaLogin;

public class Principal {
	
	public static void main(String[] args) {
		EventQueue.invokeLater(new Runnable() {
			public void run() {
				try {
					TelaLogin tela = new TelaLogin();
					Controlador controle = new Controlador(tela);
					
					tela.setVisible(true);
				} catch (Exception e) {
					e.printStackTrace();
				}
			}
		});
	}
}
