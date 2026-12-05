package dao;

import java.io.FileReader;
import java.io.IOException;
import java.io.BufferedReader;

public class UsuarioDAO {

	public boolean autenticar(String usuario, String senha) throws IOException { //pra saber se os dados estão no banco 
		FileReader arq = new FileReader("senhas.txt"); //objeto que abre o arquivo
		BufferedReader leitor = new BufferedReader(arq);// lê o arquivo
		String linha;
		
		while ((linha = leitor.readLine()) != null) {
			if(linha.equals(usuario+";"+senha)) {
				leitor.close();
				return true;
			}	
		}
		leitor.close();
		return false;
	}
}
