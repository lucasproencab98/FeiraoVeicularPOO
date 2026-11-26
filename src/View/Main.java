package View;

import Controller.ClienteController;
import Controller.VeiculoController;
import Model.Cliente;
import Model.Endereco;
import Model.EnumTipoVeiculo;
import Model.Veiculo;
import Model.Carro;
import Model.Moto;
import java.io.IOException;
import java.util.Scanner;
import java.util.ArrayList;
import java.util.InputMismatchException;

public class Main {

    // METODO PRINCIPAL DO SISTEMA
    public static void main(String[] args){

        Scanner scanner = new Scanner(System.in);

        try{
            // INICIALIZAR OS CONTROLLERS
            ClienteController clienteController = new ClienteController();
            VeiculoController veiculoController = new VeiculoController();

            int opcao = -1;

            do{
                exibirMenu();

                try{
                    opcao = scanner.nextInt();
                    scanner.nextLine();

                    switch(opcao){

                        // CADASTRAR CLIENTE
                        case 1: {
                            Cliente cliente = lerDadosCliente(scanner);

                            clienteController.cadastrarCliente(cliente);

                            System.out.println("Cliente cadastrado com sucesso!");
                            break;
                        }

                        // CONSULTAR CLIENTE
                        case 2: {
                            System.out.println("Digite o CPF:");
                            String cpf = scanner.nextLine();

                            Cliente cliente = clienteController.consultarCliente(cpf);

                            if(cliente == null){
                                System.out.println("Cliente não encontrado!");
                            }
                            else{
                                System.out.println(cliente);
                            }
                            break;
                        }

                        // ALTERAR CLIENTE
                        case 3: {
                            System.out.println("Digite o CPF do cliente que deseja alterar:");
                            String cpf = scanner.nextLine();

                            Cliente cliente = lerDadosCliente(scanner);

                            clienteController.alterarCliente(cpf, cliente);

                            System.out.println("Cliente alterado com sucesso!");
                            break;
                        }

                        // EXCLUIR CLIENTE
                        case 4: {
                            System.out.println("Digite o CPF:");
                            String cpf = scanner.nextLine();

                            clienteController.excluirCliente(cpf);

                            System.out.println("Cliente excluído com sucesso!");
                            break;
                        }

                        // LISTAR CLIENTES
                        case 5: {
                            ArrayList<Cliente> clientes = clienteController.listarClientes();

                            if(clientes.isEmpty()){
                                System.out.println("Nenhum cliente cadastrado!");
                            }
                            else{
                                for(Cliente cliente : clientes){
                                    System.out.println(cliente);
                                    System.out.println("--------------------");
                                }
                            }
                            break;
                        }

                        // CADASTRAR VEICULO
                        case 6: {
                            Veiculo veiculo = lerDadosVeiculo(scanner);

                            veiculoController.cadastrarVeiculo(veiculo);

                            System.out.println("Veículo cadastrado com sucesso!");
                            break;
                        }

                        // CONSULTAR VEICULO
                        case 7: {
                            System.out.println("Digite a placa:");
                            String placa = scanner.nextLine();

                            Veiculo veiculo = veiculoController.consultarVeiculo(placa);

                            if(veiculo == null){
                                System.out.println("Veículo não encontrado!");
                            }
                            else{
                                System.out.println(veiculo);
                            }
                            break;
                        }

                        // ALTERAR VEICULO
                        case 8: {
                            System.out.println("Digite a placa do veículo que deseja alterar:");
                            String placa = scanner.nextLine();

                            Veiculo veiculo = lerDadosVeiculo(scanner);

                            veiculoController.alterarVeiculo(placa, veiculo);

                            System.out.println("Veículo alterado com sucesso!");
                            break;
                        }

                        // EXCLUIR VEICULO
                        case 9: {
                            System.out.println("Digite a placa:");
                            String placa = scanner.nextLine();

                            veiculoController.excluirVeiculo(placa);

                            System.out.println("Veículo excluído com sucesso!");
                            break;
                        }

                        // LISTAR VEICULOS
                        case 10: {
                            ArrayList<Veiculo> veiculos = veiculoController.listarVeiculos();

                            if(veiculos.isEmpty()){
                                System.out.println("Nenhum veículo cadastrado!");
                            }
                            else{
                                for(Veiculo veiculo : veiculos){
                                    System.out.println(veiculo);
                                    System.out.println("--------------------");
                                }
                            }
                            break;
                        }

                        // BUSCAR VEICULOS COMPATIVEIS
                        case 11: {
                            System.out.println("Digite o CPF do cliente:");
                            String cpf = scanner.nextLine();

                            Cliente cliente = clienteController.consultarCliente(cpf);

                            if(cliente == null){
                                System.out.println("Cliente não encontrado!");
                            }
                            else{
                                ArrayList<Veiculo> compativeis =
                                    veiculoController.buscarCompativeis(cliente);

                                if(compativeis.isEmpty()){
                                    System.out.println("Nenhum veículo compatível encontrado!");
                                }
                                else{
                                    for(Veiculo veiculo : compativeis){
                                        System.out.println(veiculo);
                                        System.out.println("--------------------");
                                    }
                                }
                            }
                            break;
                        }

                        // ENCERRAR O SISTEMA
                        case 0:
                            System.out.println("Encerrando o sistema...");
                            break;

                        default:
                            System.out.println("Opção inválida!");
                            break;
                    }
                }

                // ERRO DE DIGITACAO DE NUMEROS
                catch(InputMismatchException e){
                    System.out.println("Digite um valor numérico válido!");
                    scanner.nextLine();
                }

                // ERRO NAS REGRAS DE NEGOCIO
                catch(IllegalArgumentException e){
                    System.out.println("Erro: " + e.getMessage());
                }

                // ERRO AO SALVAR OS DADOS
                catch(IOException e){
                    System.out.println("Erro ao salvar os dados: " + e.getMessage());
                }

            }while(opcao != 0);
        }

        // ERRO AO INICIALIZAR OS CONTROLLERS
        catch(IOException | ClassNotFoundException e){
            System.out.println("Erro ao inicializar o sistema: " + e.getMessage());
        }

        finally{
            scanner.close();
        }
    }


    // =====================================================
    // METODO PARA EXIBIR O MENU
    // =====================================================

    public static void exibirMenu(){

        System.out.println("\n================================");
        System.out.println("       FEIRÃO DE VEÍCULOS");
        System.out.println("================================");

        System.out.println("1 - Cadastrar cliente");
        System.out.println("2 - Consultar cliente");
        System.out.println("3 - Alterar cliente");
        System.out.println("4 - Excluir cliente");
        System.out.println("5 - Listar clientes");

        System.out.println();

        System.out.println("6 - Cadastrar veículo");
        System.out.println("7 - Consultar veículo");
        System.out.println("8 - Alterar veículo");
        System.out.println("9 - Excluir veículo");
        System.out.println("10 - Listar veículos");

        System.out.println();

        System.out.println("11 - Buscar veículos compatíveis");
        System.out.println("0 - Sair");

        System.out.println("================================");
        System.out.print("Digite uma opção: ");
    }


    // =====================================================
    // METODO PARA RECEBER OS DADOS DO CLIENTE
    // =====================================================

    public static Cliente lerDadosCliente(Scanner scanner){

        String nome, sobrenome, cpf, telefone;
        String logradouro, bairro, cidade, estado, cep, complemento;
        int numero;
        Endereco endereco;
        EnumTipoVeiculo tipoveiculo;
        double valorMaximo, valorMinimo;

        // DADOS DO CLIENTE

        System.out.println("=====DADOS DO CLIENTE=====");

        System.out.println("Digite o nome:");
        nome = scanner.nextLine();

        System.out.println("Digite o sobrenome:");
        sobrenome = scanner.nextLine();

        System.out.println("Digite o CPF:");
        cpf = scanner.nextLine();

        System.out.println("Digite o telefone:");
        telefone = scanner.nextLine();

        System.out.println("Digite o tipo de veículo (CARRO ou MOTO):");
        tipoveiculo = EnumTipoVeiculo.valueOf(
            scanner.nextLine().trim().toUpperCase()
        );

        System.out.println("Digite o valor MÁXIMO:");
        valorMaximo = scanner.nextDouble();

        System.out.println("Digite o valor MÍNIMO:");
        valorMinimo = scanner.nextDouble();

        scanner.nextLine();

        // DADOS DO ENDERECO

        System.out.println("=====DADOS DO ENDEREÇO=====");

        System.out.println("Digite o logradouro:");
        logradouro = scanner.nextLine();

        System.out.println("Digite o bairro:");
        bairro = scanner.nextLine();

        System.out.println("Digite a cidade:");
        cidade = scanner.nextLine();

        System.out.println("Digite o estado:");
        estado = scanner.nextLine();

        System.out.println("Digite o CEP:");
        cep = scanner.nextLine();

        System.out.println("Digite o complemento:");
        complemento = scanner.nextLine();

        System.out.println("Digite o número:");
        numero = scanner.nextInt();

        scanner.nextLine();

        // INSTANCIAR O ENDERECO
        endereco = new Endereco(
            logradouro, bairro, cidade, estado,
            cep, complemento, numero
        );

        // INSTANCIAR O CLIENTE
        Cliente cliente = new Cliente(
            nome, sobrenome, cpf, telefone,
            endereco, tipoveiculo, valorMaximo, valorMinimo
        );

        return cliente;
    }


    // =====================================================
    // METODO PARA RECEBER OS DADOS DO VEICULO
    // =====================================================

    public static Veiculo lerDadosVeiculo(Scanner scanner){

        String marca, modelo, placa;
        int ano;
        double valor;
        EnumTipoVeiculo tipo;

        System.out.println("=====DADOS DO VEÍCULO=====");

        System.out.println("Digite o tipo de veículo (CARRO ou MOTO):");
        tipo = EnumTipoVeiculo.valueOf(
            scanner.nextLine().trim().toUpperCase()
        );

        System.out.println("Digite a marca:");
        marca = scanner.nextLine();

        System.out.println("Digite o modelo:");
        modelo = scanner.nextLine();

        System.out.println("Digite a placa:");
        placa = scanner.nextLine();

        System.out.println("Digite o ano:");
        ano = scanner.nextInt();

        System.out.println("Digite o valor:");
        valor = scanner.nextDouble();

        scanner.nextLine();

        // ATRIBUTOS ESPECIFICOS DO CARRO
        if(tipo == EnumTipoVeiculo.CARRO){

            int quantPortas;
            boolean cambio;
            String carroceria;

            System.out.println("Digite a quantidade de portas:");
            quantPortas = scanner.nextInt();

            scanner.nextLine();

            System.out.println("O câmbio é automático? (true ou false)");
            cambio = scanner.nextBoolean();

            scanner.nextLine();

            System.out.println("Digite a carroceria:");
            carroceria = scanner.nextLine();

            Carro carro = new Carro(
                marca, modelo, placa, ano, valor,
                quantPortas, cambio, carroceria
            );

            return carro;
        }

        // ATRIBUTOS ESPECIFICOS DA MOTO
        else{

            int cilindradas;
            String categoria;
            boolean partida;

            System.out.println("Digite as cilindradas:");
            cilindradas = scanner.nextInt();

            scanner.nextLine();

            System.out.println("Digite a categoria:");
            categoria = scanner.nextLine();

            System.out.println("Possui partida elétrica? (true ou false)");
            partida = scanner.nextBoolean();

            scanner.nextLine();

            Moto moto = new Moto(
                marca, modelo, placa, ano, valor,
                cilindradas, categoria, partida
            );

            return moto;
        }
    }
}
