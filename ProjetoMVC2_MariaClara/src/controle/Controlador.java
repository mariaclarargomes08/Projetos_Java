package controle;

import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;

import javax.swing.JOptionPane;

import dao.UsuarioDAO;
import visao.TelaLogin;

public class Controlador implements ActionListener{
	private TelaLogin tela;
	private UsuarioDAO dao;
	
	public Controlador(TelaLogin tela) {
		super();
		this.tela = tela;
		this.tela.getBotaoLimpa().addActionListener(this);
		this.tela.getBotaoAutenticar().addActionListener(this);
		this.dao = new UsuarioDAO();
	}


	@Override
	public void actionPerformed(ActionEvent e) { 
		if(e.getSource()== tela.getBotaoLimpa()) { //Se apertar o botão limpar, todos os campos limpam
			tela.limparCampos();
    	}else if(e.getSource() == tela.getBotaoAutenticar()) { //Se apertar o botão autenticar
    		try {
    		    String usuario = tela.getUsuario();
    		    String senha = tela.getSenha();

    		    if (usuario.isEmpty() || senha.isEmpty()) { //se algum dos campos estiver vazio, cira exceção
    		        throw new Exception("Preencha todos os campos!");
    		    }   
    		    
    		    if(dao.autenticar(usuario, senha)) {
    		      JOptionPane.showMessageDialog(tela, "Autenticação realizada com sucesso!");
    		    }else {
    		      JOptionPane.showMessageDialog(tela, "Falha na autenticação.");
    		      tela.limparCampos();
    		    }
    		  
    		} catch (Exception x) {
    		    JOptionPane.showMessageDialog(tela, x.getMessage()); //cria uma janela de diálogo mostrando a mensagem do Exception
    		}
}
	
}
	
}
