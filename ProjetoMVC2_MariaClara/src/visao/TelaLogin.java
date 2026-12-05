package visao;

import javax.swing.JFrame;
import javax.swing.JPanel;
import javax.swing.border.EmptyBorder;


import java.awt.BorderLayout;

import javax.swing.JLabel;
import javax.swing.SwingConstants;
import javax.swing.JTextField;
import javax.swing.JButton;
import javax.swing.border.LineBorder;

import java.awt.Color;
import java.awt.FlowLayout;
import net.miginfocom.swing.MigLayout;
import java.awt.Font;

public class TelaLogin extends JFrame {

	private static final long serialVersionUID = 1L;
	private JPanel contentPane;
	private JTextField fieldUsuario, fieldSenha;
	private JButton botaoAutenticar, botaoLimpa;

	/**
	 * Create the frame.
	 */
	public TelaLogin() {
		setTitle("Tela Login");
		setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
		setBounds(100, 100, 321, 252);
		setResizable(false);
		contentPane = new JPanel();
		contentPane.setBorder(new EmptyBorder(5, 5, 5, 5));
		setContentPane(contentPane);
		contentPane.setLayout(new BorderLayout(0, 0));
		
		JPanel panelAutenticar = new JPanel();
		panelAutenticar.setBackground(Color.PINK);
		panelAutenticar.setBorder(new LineBorder(Color.PINK));
		contentPane.add(panelAutenticar, BorderLayout.SOUTH);
		
		botaoAutenticar = new JButton("Autenticar");
		panelAutenticar.add(botaoAutenticar);
			
		 botaoLimpa = new JButton("Limpar");
		panelAutenticar.add(botaoLimpa);
		
		JPanel panelDados = new JPanel();
		panelDados.setBorder(new LineBorder(Color.PINK));
		panelDados.setBackground(Color.PINK);
		contentPane.add(panelDados, BorderLayout.CENTER);
		FlowLayout fl_panelDados = new FlowLayout(FlowLayout.CENTER, 5, 5);
		panelDados.setLayout(fl_panelDados);
		
		JPanel panel = new JPanel();
		panel.setBackground(Color.PINK);
		panelDados.add(panel);
		panel.setLayout(new MigLayout("", "[254.00]", "[][]"));
		
		JLabel labelUsuario = new JLabel("Usuário");
		labelUsuario.setFont(new Font("Tahoma", Font.BOLD, 25));
		labelUsuario.setHorizontalAlignment(SwingConstants.CENTER);
		panel.add(labelUsuario, "flowy,cell 0 0,alignx center");
		
		fieldUsuario = new JTextField();
		panel.add(fieldUsuario, "cell 0 0,growx");
		fieldUsuario.setColumns(20);
		
		JLabel labelSenha = new JLabel("Senha");
		labelSenha.setFont(new Font("Tahoma", Font.BOLD, 25));
		panel.add(labelSenha, "flowy,cell 0 1,alignx center");
		
		fieldSenha = new JTextField();
		panel.add(fieldSenha, "cell 0 1,growx");
		fieldSenha.setColumns(10);

	}
	
	public JButton getBotaoAutenticar() {
		return botaoAutenticar;
	}

	public JButton getBotaoLimpa() {
		return botaoLimpa;
	}

	public void limparCampos() {
		fieldUsuario.setText("");
		fieldSenha.setText("");
	}
	
	public String getUsuario() {
	    return fieldUsuario.getText();
	}

	public String getSenha() {
	    return fieldSenha.getText();
	}



}
