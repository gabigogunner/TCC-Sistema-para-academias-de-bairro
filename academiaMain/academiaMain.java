package academiaMain;


import cadastrosAcademia.Cadastro;
import cadastrosDAO.cadastroDAO;

public class academiaMain {

	public static void main(String[] args) {
		cadastroDAO cadastrodao = new cadastroDAO();
		Cadastro cadastro = new Cadastro();
		cadastro.setNome("caua");
		cadastro.setCpf("50151183848");
		cadastro.setSenha("gabriel123");
		cadastro.setId(1);
		
		cadastrodao.save(cadastro);
		
	}

}
