package Controller;

import Model.Cliente;
import Model.EstoqueVeiculos;
import Model.PersistenciaDados;
import Model.Veiculo;
import java.io.IOException;
import java.util.ArrayList;

public class VeiculoController {
    private EstoqueVeiculos estoque;
    
    public VeiculoController() throws IOException, ClassNotFoundException{
        this.estoque = PersistenciaDados.carregarVeiculos();
    }
    
    public void cadastrarVeiculo(Veiculo veiculo) throws IOException{
        estoque.createVeiculo(veiculo);
        PersistenciaDados.salvarVeiculos(estoque);
    }
    
    public Veiculo consultarVeiculo(String placa){
        return estoque.readVeiculo(placa);
    }
    
    public void alterarVeiculo(String placa, Veiculo veiculo) throws IOException{
        estoque.updateVeiculo(placa, veiculo);
        PersistenciaDados.salvarVeiculos(estoque);
    }
    
    public void excluirVeiculo(String placa) throws IOException{
        estoque.deleteVeiculo(placa);
        PersistenciaDados.salvarVeiculos(estoque);
    }
    
    public ArrayList<Veiculo> listarVeiculos(){
        return estoque.listarTodosVeiculos();
    }
    
    public ArrayList<Veiculo> buscarCompativeis(Cliente cliente){
        return estoque.buscarVeiculosCompativeis(cliente);
    }
}
