package Controller;

//COMO CADASTROCLIENTES ESTÁ EM OUTRO PACOTE, PRECISA IMPORTAR
import Model.CadastroClientes;
import Model.Cliente;
import Model.PersistenciaDados;
import java.io.IOException;
import java.util.ArrayList;

public class ClienteController {
    private CadastroClientes cadastro;
    
    //CONSTRUTOR COM A PROPAGAÇÃO DA EXCEÇÃO
    public ClienteController() throws IOException, ClassNotFoundException{
        //O CONSTRUTOR INICIALIZA O ATRIBUTO CADASTRO RECUPERANDO OS DADOS ARMAZENADOS NO ARQUIVO
        this.cadastro = PersistenciaDados.carregarClientes();
    }
    
    //METODO PARA CADASTRAR O CLIENTE
    public void cadastrarCliente(Cliente cliente) throws IOException{
        cadastro.createCliente(cliente);
        PersistenciaDados.salvarClientes(cadastro);
    }
    
    //METODO PARA CONSULTAR O CLIENTE
    public Cliente consultarCliente(String cpf){
        return cadastro.readCliente(cpf);
    }
    
    //METODO ALTERAR CLIENTE
    public void alterarCliente(String cpf, Cliente cliente) throws IOException{
        cadastro.updateCliente(cpf, cliente);
        PersistenciaDados.salvarClientes(cadastro);
    }
    
    //METODO EXCLUIR CLIENTE
    public void excluirCliente(String cpf) throws IOException{
        cadastro.deleteCliente(cpf);
        PersistenciaDados.salvarClientes(cadastro);
    }
    
    //METODO LISTAR CLIENTE
    public ArrayList<Cliente> listarClientes(){
        return cadastro.listarTodosClientes();
    }
    
    
}
