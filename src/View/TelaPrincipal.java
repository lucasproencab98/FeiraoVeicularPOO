package View;

import Controller.*;
import Model.*;
import javax.swing.*;
import javax.swing.table.DefaultTableModel;
import java.awt.*;
import java.io.IOException;

public class TelaPrincipal extends JFrame {
    private final ClienteController clientes;
    private final VeiculoController veiculos;
    private final CardLayout layout = new CardLayout();
    private final JPanel centro = new JPanel(layout);
    private final DefaultTableModel tabelaClientes = modelo("Nome", "CPF", "Tipo", "Mínimo", "Máximo");
    private final DefaultTableModel tabelaVeiculos = modelo("Marca", "Modelo", "Placa", "Tipo", "Ano", "Valor");
    private final DefaultTableModel tabelaBusca = modelo("Marca", "Modelo", "Placa", "Tipo", "Ano", "Valor");
    private final FormularioCliente cadastroCliente = new FormularioCliente();
    private final FormularioVeiculo cadastroVeiculo = new FormularioVeiculo();
    private final FormularioCliente edicaoCliente = new FormularioCliente();
    private final FormularioVeiculo edicaoVeiculo = new FormularioVeiculo();
    private String cpfOriginal, placaOriginal;

    public TelaPrincipal() throws IOException, ClassNotFoundException {
        super("Feirão de Veículos");
        clientes = new ClienteController();
        veiculos = new VeiculoController();
        setDefaultCloseOperation(DO_NOTHING_ON_CLOSE);
        addWindowListener(new java.awt.event.WindowAdapter() {
            @Override
            public void windowClosing(java.awt.event.WindowEvent e) {
                int resposta = JOptionPane.showConfirmDialog(
                    TelaPrincipal.this,
                    "Tem certeza que deseja sair?",
                    "Confirmar saída",
                    JOptionPane.YES_NO_OPTION,
                    JOptionPane.QUESTION_MESSAGE);
                if (resposta == JOptionPane.YES_OPTION) {
                    dispose();
                }
            }
        });
        setSize(1100, 760);
        setLocationRelativeTo(null);
        String[] nomes = {"Início", "Cadastrar cliente", "Gerenciar clientes", "Cadastrar veículo", "Gerenciar veículos", "Buscar compatíveis"};
        JMenuBar menu = new JMenuBar();
        JMenu inicioMenu = new JMenu("Início");
        inicioMenu.addMenuListener(new javax.swing.event.MenuListener() {
            
            public void menuSelected(javax.swing.event.MenuEvent e) {
                executar(() -> { atualizar(); layout.show(centro, nomes[0]); });
            }
            public void menuDeselected(javax.swing.event.MenuEvent e) { }
            public void menuCanceled(javax.swing.event.MenuEvent e) { }
        });
        menu.add(inicioMenu);
        JMenu clienteMenu = new JMenu("Cliente");
        clienteMenu.add(itemMenu("Cadastrar Cliente", nomes[1]));
        clienteMenu.add(itemMenu("Gerenciar Cliente", nomes[2]));
        menu.add(clienteMenu);
        JMenu veiculoMenu = new JMenu("Veículo");
        veiculoMenu.add(itemMenu("Cadastrar Veículo", nomes[3]));
        veiculoMenu.add(itemMenu("Gerenciar Veículo", nomes[4]));
        menu.add(veiculoMenu);
        JMenu buscaMenu = new JMenu("Busca");
        buscaMenu.add(itemMenu("Buscar veículos compatíveis", nomes[5]));
        menu.add(buscaMenu);
        setJMenuBar(menu);
        add(centro,BorderLayout.CENTER);
        JLabel inicio = new JLabel("Bem-vindo ao Feirão de Veículos", SwingConstants.CENTER);
        inicio.setFont(new Font("SansSerif",Font.BOLD,26));
        centro.add(inicio,"Início");
        centro.add(pagina("Cadastrar cliente", cadastroCliente, "Cadastrar", () -> { clientes.cadastrarCliente(cadastroCliente.ler()); cadastroCliente.limpar(); atualizar(); sucesso("Cliente cadastrado!"); }), nomes[1]);
        centro.add(gerenciarClientes(),nomes[2]);
        centro.add(pagina("Cadastrar veículo", cadastroVeiculo,"Cadastrar", () -> { veiculos.cadastrarVeiculo(cadastroVeiculo.ler()); cadastroVeiculo.limpar(); atualizar(); sucesso("Veículo cadastrado!"); }),nomes[3]);
        centro.add(gerenciarVeiculos(),nomes[4]);
        centro.add(busca(),nomes[5]);
        centro.add(pagina("Alterar cliente",edicaoCliente,"Salvar alteração", () -> { clientes.alterarCliente(cpfOriginal,edicaoCliente.ler()); atualizar(); layout.show(centro,nomes[2]); sucesso("Cliente alterado!"); }),"Editar cliente");
        centro.add(pagina("Alterar veículo",edicaoVeiculo,"Salvar alteração", () -> { veiculos.alterarVeiculo(placaOriginal,edicaoVeiculo.ler()); atualizar(); layout.show(centro,nomes[4]); sucesso("Veículo alterado!"); }),"Editar veículo");
        atualizar();
    }
    
    private JMenuItem itemMenu(String texto, String painel) {
        JMenuItem item = new JMenuItem(texto);
        item.addActionListener(e -> executar(() -> { atualizar(); layout.show(centro, painel); }));
        return item;
    }
    
    private interface Acao { void executar() throws IOException; }
    private void executar(Acao a) {
        try { a.executar(); } catch (IOException e) { JOptionPane.showMessageDialog(this,"Não foi possível salvar os dados. Verifique o acesso aos arquivos.","Erro",JOptionPane.ERROR_MESSAGE); } catch (IllegalArgumentException e) { JOptionPane.showMessageDialog(this,e.getMessage(),"Erro",JOptionPane.ERROR_MESSAGE); }
    }
    
    private void sucesso(String s) { JOptionPane.showMessageDialog(this,s); }
    
    private JButton botao(String s, Acao a) { JButton b=new JButton(s); b.addActionListener(e -> executar(a)); return b; }
    
    private JPanel base(String titulo) {
        JPanel p=new JPanel(new BorderLayout(12,12)); p.setBorder(BorderFactory.createEmptyBorder(20,20,20,20));
        JLabel l=new JLabel(titulo); l.setFont(new Font("SansSerif",Font.BOLD,24)); p.add(l,BorderLayout.NORTH); return p;
    }
    
    private JPanel pagina(String titulo,JPanel form,String texto,Acao a) {
        JPanel p=base(titulo); p.add(new JScrollPane(form),BorderLayout.CENTER); p.add(botao(texto,a),BorderLayout.SOUTH); return p;
    }
    
    private static DefaultTableModel modelo(String... colunas) { 
        return new DefaultTableModel(colunas,0) { public boolean isCellEditable(int r,int c){return false;} }; }
    
    private void atualizar() {
        tabelaClientes.setRowCount(0);
        for(Cliente c:clientes.listarClientes()) 
            tabelaClientes.addRow(new Object[]{c.getNome()+" "+c.getSobrenome(),c.getCpf(),c.getTipoVeiculoDesejado(),c.getValorMinimo(),c.getValorMaximo()});
        tabelaVeiculos.setRowCount(0);
        for(Veiculo v:veiculos.listarVeiculos()) 
            linha(tabelaVeiculos,v);
        tabelaBusca.setRowCount(0);
    }
    private void linha(DefaultTableModel m,Veiculo v){m.addRow(new Object[]{v.getMarca(),v.getModelo(),v.getPlaca(),v.getTipoVeiculo(),v.getAno(),v.getValor()});}
    private String selecionado(JTable t,int coluna){int i=t.getSelectedRow(); if(i<0) throw new IllegalArgumentException("Selecione um registro na tabela."); return t.getValueAt(i,coluna).toString();}
    private JPanel gerenciarClientes(){
        JPanel p=base("Gerenciar clientes"); JTable t=new JTable(tabelaClientes); p.add(new JScrollPane(t)); JPanel b=new JPanel();
        b.add(botao("Consultar",()->sucesso(clientes.consultarCliente(selecionado(t,1)).toString())));
        b.add(botao("Alterar",()->{cpfOriginal=selecionado(t,1); edicaoCliente.preencher(clientes.consultarCliente(cpfOriginal)); layout.show(centro,"Editar cliente");}));
        b.add(botao("Excluir",()->{String cpf=selecionado(t,1); if(JOptionPane.showConfirmDialog(this,"Excluir cliente?","Confirmar",JOptionPane.YES_NO_OPTION)==JOptionPane.YES_OPTION){clientes.excluirCliente(cpf);atualizar();}}));
        p.add(b,BorderLayout.SOUTH);return p;
    }
    private JPanel gerenciarVeiculos(){
        JPanel p=base("Gerenciar veículos"); JTable t=new JTable(tabelaVeiculos);p.add(new JScrollPane(t)); JPanel b=new JPanel();
        b.add(botao("Consultar",()->sucesso(veiculos.consultarVeiculo(selecionado(t,2)).toString())));
        b.add(botao("Alterar",()->{placaOriginal=selecionado(t,2);edicaoVeiculo.preencher(veiculos.consultarVeiculo(placaOriginal));layout.show(centro,"Editar veículo");}));
        b.add(botao("Excluir",()->{String placa=selecionado(t,2);if(JOptionPane.showConfirmDialog(this,"Excluir veículo?","Confirmar",JOptionPane.YES_NO_OPTION)==JOptionPane.YES_OPTION){veiculos.excluirVeiculo(placa);atualizar();}}));
        p.add(b,BorderLayout.SOUTH);return p;
    }
    private JPanel busca(){
        JPanel p=base("Buscar veículos compatíveis"); JPanel corpo=new JPanel(new BorderLayout(8,8)); JPanel entrada=new JPanel(new BorderLayout(8,8)); JTextField cpf=new JTextField();
        entrada.add(new JLabel("CPF do cliente:"),BorderLayout.WEST); entrada.add(cpf); entrada.add(botao("Buscar",()->{tabelaBusca.setRowCount(0);Cliente c=clientes.consultarCliente(cpf.getText().trim());if(c==null)throw new IllegalArgumentException("Cliente não encontrado.");for(Veiculo v:veiculos.buscarCompativeis(c))linha(tabelaBusca,v);if(tabelaBusca.getRowCount()==0)sucesso("Nenhum veículo compatível.");}),BorderLayout.EAST);
        corpo.add(entrada,BorderLayout.NORTH);corpo.add(new JScrollPane(new JTable(tabelaBusca)));p.add(corpo);return p;
    }
    private static JTextField campo(JPanel p,String nome){JTextField t=new JTextField(20);t.setName(nome);p.add(new JLabel(nome));p.add(t);return t;}
    private static String txt(JTextField t){return t.getText().trim();}
    private static double decimal(JTextField t){if(txt(t).isEmpty()) throw new IllegalArgumentException("Preencha o campo: "+t.getName()+"."); try { double v=Double.parseDouble(txt(t).replace(',','.')); if(!Double.isFinite(v)) throw new NumberFormatException(); return v; } catch(NumberFormatException e){ throw new IllegalArgumentException("Informe um número válido no campo: "+t.getName()+"."); }}
    private static int inteiro(JTextField t){if(txt(t).isEmpty()) throw new IllegalArgumentException("Preencha o campo: "+t.getName()+"."); try { return Integer.parseInt(txt(t)); } catch(NumberFormatException e){ throw new IllegalArgumentException("Informe um número inteiro válido no campo: "+t.getName()+"."); }}
    private static class FormularioCliente extends JPanel {
        JTextField nome,sobrenome,cpf,telefone,min,max,rua,bairro,cidade,estado,cep,complemento,numero;
        JComboBox<EnumTipoVeiculo> tipo=new JComboBox<>(EnumTipoVeiculo.values());
        FormularioCliente(){super(new GridLayout(0,2,10,8));setBorder(BorderFactory.createEmptyBorder(12,12,12,12));nome=campo(this,"Nome");sobrenome=campo(this,"Sobrenome");cpf=campo(this,"CPF");telefone=campo(this,"Telefone");add(new JLabel("Tipo desejado"));add(tipo);min=campo(this,"Valor mínimo");max=campo(this,"Valor máximo");rua=campo(this,"Logradouro");bairro=campo(this,"Bairro");cidade=campo(this,"Cidade");estado=campo(this,"Estado");cep=campo(this,"CEP");complemento=campo(this,"Complemento");numero=campo(this,"Número");}
        Cliente ler(){Endereco e=new Endereco(txt(rua),txt(bairro),txt(cidade),txt(estado),txt(cep),txt(complemento),inteiro(numero));return new Cliente(txt(nome),txt(sobrenome),txt(cpf),txt(telefone),e,(EnumTipoVeiculo)tipo.getSelectedItem(),decimal(max),decimal(min));}
        void limpar(){for(Component c:getComponents())if(c instanceof JTextField)((JTextField)c).setText("");tipo.setSelectedIndex(0);}
        void preencher(Cliente c){nome.setText(c.getNome());sobrenome.setText(c.getSobrenome());cpf.setText(c.getCpf());telefone.setText(c.getTelefone());tipo.setSelectedItem(c.getTipoVeiculoDesejado());min.setText(""+c.getValorMinimo());max.setText(""+c.getValorMaximo());Endereco e=c.getEndereco();rua.setText(e.getLogradouro());bairro.setText(e.getBairro());cidade.setText(e.getCidade());estado.setText(e.getEstado());cep.setText(e.getCep());complemento.setText(e.getComplemento());numero.setText(""+e.getNumero());}
    }
    private static class FormularioVeiculo extends JPanel {
        JComboBox<EnumTipoVeiculo> tipo=new JComboBox<>(EnumTipoVeiculo.values());
        JTextField marca,modelo,placa,ano,valor,portas,carroceria,cilindradas,categoria;
        JCheckBox cambio=new JCheckBox("Automático"),partida=new JCheckBox("Elétrica");
        CardLayout especificos=new CardLayout(); JPanel detalhes=new JPanel(especificos);
        FormularioVeiculo(){super(new BorderLayout(10,10));setBorder(BorderFactory.createEmptyBorder(12,12,12,12));JPanel comum=new JPanel(new GridLayout(0,2,10,8));comum.add(new JLabel("Tipo"));comum.add(tipo);marca=campo(comum,"Marca");modelo=campo(comum,"Modelo");placa=campo(comum,"Placa");ano=campo(comum,"Ano");valor=campo(comum,"Valor");add(comum,BorderLayout.NORTH);JPanel carro=new JPanel(new GridLayout(0,2,10,8));portas=campo(carro,"Quantidade de portas");carroceria=campo(carro,"Carroceria");carro.add(new JLabel("Câmbio"));carro.add(cambio);JPanel moto=new JPanel(new GridLayout(0,2,10,8));cilindradas=campo(moto,"Cilindradas");categoria=campo(moto,"Categoria");moto.add(new JLabel("Partida"));moto.add(partida);detalhes.add(carro,"CARRO");detalhes.add(moto,"MOTO");JPanel painel=new JPanel(new BorderLayout());painel.add(detalhes,BorderLayout.NORTH);add(painel);tipo.addActionListener(e->especificos.show(detalhes,tipo.getSelectedItem().toString()));}
        Veiculo ler(){if(tipo.getSelectedItem()==EnumTipoVeiculo.CARRO)return new Carro(txt(marca),txt(modelo),txt(placa),inteiro(ano),decimal(valor),inteiro(portas),cambio.isSelected(),txt(carroceria));return new Moto(txt(marca),txt(modelo),txt(placa),inteiro(ano),decimal(valor),inteiro(cilindradas),txt(categoria),partida.isSelected());}
        void limpar(){for(JTextField t:new JTextField[]{marca,modelo,placa,ano,valor,portas,carroceria,cilindradas,categoria})t.setText("");cambio.setSelected(false);partida.setSelected(false);tipo.setSelectedIndex(0);}
        void preencher(Veiculo v){limpar();tipo.setSelectedItem(v.getTipoVeiculo());marca.setText(v.getMarca());modelo.setText(v.getModelo());placa.setText(v.getPlaca());ano.setText(""+v.getAno());valor.setText(""+v.getValor());if(v instanceof Carro){Carro c=(Carro)v;portas.setText(""+c.getQuantportas());carroceria.setText(c.getCarroceria());cambio.setSelected(c.isCambio());}else if(v instanceof Moto){Moto m=(Moto)v;cilindradas.setText(""+m.getCilindradas());categoria.setText(m.getCategoria());partida.setSelected(m.isPartidaEletrica());}}
    }
    public static void main(String[] args){UIManager.put("OptionPane.yesButtonText","Sim");UIManager.put("OptionPane.noButtonText","Não");UIManager.put("OptionPane.cancelButtonText","Cancelar");UIManager.put("OptionPane.okButtonText","OK");SwingUtilities.invokeLater(()->{try{new TelaPrincipal().setVisible(true);}catch(IOException | ClassNotFoundException e){JOptionPane.showMessageDialog(null,"Não foi possível iniciar o sistema. Verifique os arquivos de dados e a compatibilidade das classes.");}});}
}

