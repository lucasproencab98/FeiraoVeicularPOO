package Model;

//IMPORTS PARA SERIALIZAÇÂO
import java.io.FileInputStream;
import java.io.FileOutputStream;
import java.io.ObjectOutputStream;
import java.io.IOException;
import java.io.ObjectInputStream;
//IMPORT PARA O ARQUIVO CRIADO
import java.io.File;

public class PersistenciaDados {
    private static final File PASTA = new File(
        javax.swing.filechooser.FileSystemView.getFileSystemView().getDefaultDirectory(),
        "feiraoVeicular");
    private static final File ARQUIVO_CLIENTES = new File(PASTA, "clientes.dat");
    private static final File ARQUIVO_VEICULOS = new File(PASTA, "veiculos.dat");

    private static void criarPasta() throws IOException {
        java.nio.file.Files.createDirectories(PASTA.toPath());
    }
    
    //O METODO salvarClientes RECEBE A CLASSE CADASTROCLIENTES INTEIRA, E NAO SOMENTE A LISTA DELA
    //SÓ E POSSIVEL POIS FORAM IMPLEMENTADOS SERIALIZABLE 
    //UTILIZANDO O THROWS AQUI, DIZEMOS QUE A EXCEÇÃO QUE PODE DAR, DEVERÁ SER TRATADA POR QUEM CHAMAR ESSE MÉTODO
    public static void salvarClientes(CadastroClientes cadastro) throws IOException{
        criarPasta();
       
        //O TRY COM () FUNCIONA GARANTINDO O FECHAMENTO AUTOMATICO DE RECURSOS QUE FORAM ABERTOS
        //DISPENSANDO O CLOSE()
        try(
            //ABRE O ARQUIVO_CLIENTES DO TIPO FILE CASO EXSITA, CASO NÃO EXISTA CRIA, E O REFERENCIA NA VARIAVEL ARQUIVO
            FileOutputStream arquivo = new FileOutputStream(ARQUIVO_CLIENTES);
        
            //CRIA O FLUXO PARA SERIALIZAR O OBJETO E O REFERENCIA NA VARIAVEL OBJETO
            ObjectOutputStream objeto = new ObjectOutputStream(arquivo);
            ){
                //GRAVA O OBJETO CADASTRO RECEBIDO NO METODO NO ARQUIVO
                objeto.writeObject(cadastro);
            }
    }
    
    public static CadastroClientes carregarClientes() throws IOException, ClassNotFoundException{
        criarPasta();
        if(!ARQUIVO_CLIENTES.exists())
            return new CadastroClientes();
        
        try(
        //ABRIR O ARQUIVO PARA LEITURA
        FileInputStream arquivo = new FileInputStream(ARQUIVO_CLIENTES);
        
        //CRIAR FLUXO PARA DESSERIALIZAÇÂO
        ObjectInputStream objeto = new ObjectInputStream(arquivo);
        
        ){
            //RECUPERAR O OBJETO ARMAZENADO
            CadastroClientes cadastro = (CadastroClientes) objeto.readObject();
        
            //RETORNAR O OBJETO RECUPERADO
            return cadastro;
        }
    }
    
//----------------------------------------------------------------------------------------------------------------//
    public static void salvarVeiculos(EstoqueVeiculos estoque) throws IOException{
        criarPasta();
        try(
            FileOutputStream arquivo = new FileOutputStream(ARQUIVO_VEICULOS);
        
            ObjectOutputStream objeto = new ObjectOutputStream(arquivo);
        ){
            objeto.writeObject(estoque);
        }
    }
    
    public static EstoqueVeiculos carregarVeiculos() throws IOException, ClassNotFoundException{
        criarPasta();
        if(!ARQUIVO_VEICULOS.exists())
            return new EstoqueVeiculos();
        
        try(
                FileInputStream arquivo = new FileInputStream(ARQUIVO_VEICULOS);
            
                ObjectInputStream objeto = new ObjectInputStream(arquivo);
            ){
                EstoqueVeiculos cadastro = (EstoqueVeiculos) objeto.readObject();
                
                return cadastro;
            }
    }
}
