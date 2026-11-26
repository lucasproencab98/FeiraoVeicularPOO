package Model;

import java.io.Serializable;
import java.util.ArrayList;

public class CadastroClientes implements Serializable{
    private ArrayList<Cliente> Listaclientes;
    
    
    //CRIAÇÃO DO CRUD (CREATE - READ - UPDATE - DELETE)
    public CadastroClientes(){
        this.Listaclientes = new ArrayList<>();
    }
    
    public void createCliente(Cliente cliente){
        if(cliente == null)
            throw new IllegalArgumentException("Cliente precisa estar preenchido");

        if(readCliente(cliente.getCpf()) != null)
            throw new IllegalArgumentException("Cliente já cadastrado");

        Listaclientes.add(cliente);
    }
    
    //DEPOIS DE CRIAR O READ, PODE-SE USAR ESTE METODO NO CREATE
    public Cliente readCliente(String cpf){
        if(cpf == null || cpf.isBlank())
            throw new IllegalArgumentException("CPF não pode ser vazio");
        
        for(Cliente teste: Listaclientes){
            if(teste.getCpf().equals(cpf))
                return teste;  
        }
        return null;
    }
    
    public void updateCliente(String cpf, Cliente clienteTeste){
        // Valida o novo objeto
        if(clienteTeste == null)
            throw new IllegalArgumentException("Cliente precisa estar preenchido");

        // Busca o cliente antigo
        Cliente clienteAntigo = readCliente(cpf);

        // Verifica se o cliente existe
        if(clienteAntigo == null)
            throw new IllegalArgumentException("Cliente não encontrado");

        // Busca pelo novo CPF
        Cliente clienteEncontrado = readCliente(clienteTeste.getCpf());

        // Verifica se o CPF pertence a outro cliente
        if(clienteEncontrado != null && clienteEncontrado != clienteAntigo)
            throw new IllegalArgumentException("CPF já cadastrado");

        // Localiza a posição do cliente antigo
        int indice = Listaclientes.indexOf(clienteAntigo);

        // Substitui o cliente antigo pelo novo
        Listaclientes.set(indice, clienteTeste);
    }
    
    public void deleteCliente(String cpf){
        Cliente clienteExcluido = readCliente(cpf);
        
        if(clienteExcluido == null)
            throw new IllegalArgumentException("Cliente não encontrado");
        
        int indice = Listaclientes.indexOf(clienteExcluido);
        
        Listaclientes.remove(indice); 
    }
    
    public ArrayList<Cliente> listarTodosClientes(){
       return new ArrayList<>(Listaclientes);
    }
    
    
}
