package Model;

import java.io.Serializable;
import java.util.ArrayList;

public class EstoqueVeiculos implements Serializable {
    //POR CONTA DO POLIMORFISMO, PODEMOS CRIAR UMA LISTA DE UM TIPO GENERALIZADO QUE NESTE CASO
    //É VEICULO, E ARMAZENAR CARRO E MOTO (QUE SAO CLASSES FILHAS DE VEICULO)
    private ArrayList <Veiculo> ListaVeiculos;
    
    public EstoqueVeiculos(){
        ListaVeiculos = new ArrayList<>();
    }
    //CRIAÇÃO DO CRUD (CREATE - READ - UPDATE - DELETE)
    
    //O METODO CREATE SEMPRE SERA DO TIPO VOID E RECEBERÁ UM PARAMETRO DO TIPO DO OBJETO QUE SERÁ ARMAZENADO
    public void createVeiculo(Veiculo veiculo){
        if(veiculo == null)
            throw new IllegalArgumentException("Veículo precisa estar preenchido");
        
        Veiculo veiculoArmazenado = readVeiculo(veiculo.getPlaca());
        
        if(veiculoArmazenado != null)
            throw new IllegalArgumentException("O veiculo já existe na lista");
        
        ListaVeiculos.add(veiculo);
    }
    
    
    //O METODO READ SEMPRE SERÁ DO TIPO DO OBJETO ARMAZENADO NA LISTA E RECEBERÁ UMA STRING QUE SERÁ USADA 
    //COMO COMPARAÇÃO EM CADA POSIÇÃO DA LISTA
    public Veiculo readVeiculo(String placa){
        if(placa == null || placa.isBlank())
            throw new IllegalArgumentException("Placa precisa estar preenchida");
        
        for(Veiculo teste: ListaVeiculos){
            if(teste.getPlaca().equals(placa))
                return teste;        
        }
        return null;   
    }
    
    //O METODO UPDATE SERA DO TIPO VOID E RECEBERÁ UMA STRING QUE SERÁ USADA PARA COMPARAÇÃO
    // E O TIPO DE DADO QUE ESTA ARMAZENADO NA LISTA
    public void updateVeiculo(String placa, Veiculo veiculoTeste){
        if(veiculoTeste == null)
            throw new IllegalArgumentException("Veiculo teste precisa ser preenchido");
        
        Veiculo veiculoAntigo = readVeiculo(placa);
        
        if(veiculoAntigo == null)
            throw new IllegalArgumentException("O veiculo não está cadastrado");
        
        Veiculo veiculoEncontrado = readVeiculo(veiculoTeste.getPlaca());
        
        if(veiculoEncontrado != null && veiculoEncontrado != veiculoAntigo)
            throw new IllegalArgumentException("PLACA já cadastrada");
        
        int indice = ListaVeiculos.indexOf(veiculoAntigo);
        
        ListaVeiculos.set(indice, veiculoTeste);
    }
    
    //METODO DELETE SERA DO TIPO VOID E RECEBERA A STRING QUE SERVIRÁ DE COMPARAÇÃO
    public void deleteVeiculo(String placa){
       Veiculo excluir = readVeiculo(placa);
       
       if(excluir == null)
           throw new IllegalArgumentException("O veiculo não existe na base de dados");
       
       ListaVeiculos.remove(excluir);
    }
    
    public ArrayList<Veiculo> listarTodosVeiculos(){
        ArrayList<Veiculo> exibirVeiculos = new ArrayList<>(ListaVeiculos);
        return exibirVeiculos;
    }
    
    //METODO PARA RETORNAR UMA LISTA ESPECÍFICA
    public ArrayList<Veiculo> buscarVeiculosCompativeis(Cliente cliente){
        if(cliente == null)
            throw new IllegalArgumentException("Cliente não existe");
        
        double valorMax = cliente.getValorMaximo();
        double valorMin = cliente.getValorMinimo();
        
        ArrayList<Veiculo> veiculosCompativeis = new ArrayList<>();
        
        for(Veiculo teste: ListaVeiculos){
            double valorVeiculo = teste.getValor();
            //ENUM ACEITA ==
            if(cliente.getTipoVeiculoDesejado() == (teste.getTipoVeiculo())){
                if(valorMax >= valorVeiculo && valorMin <= valorVeiculo)
                    veiculosCompativeis.add(teste);
            }     
        }
        return veiculosCompativeis;
    }
    
}
