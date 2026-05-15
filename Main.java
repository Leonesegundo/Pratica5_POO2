import java.util.Scanner;

import Pratica4.Produto;


public class Main{
    public static void main(String[] arguments){
    
       
        Scanner ler = new Scanner(System.in);

       System.out.println("Cadastro Cliente : ");
       
       System.out.print("CPF : ");
        String cpf = ler.nextLine();
        
       System.out.print("nome : ");
        String nome = ler.nextLine();
        
        System.out.print("cidade : ");
        String cidade = ler.nextLine();

         System.out.print("bairro : ");
        String bairro = ler.nextLine();


        System.out.print("rua : ");
        String rua = ler.nextLine();
       
        System.out.print("Numero : ");
        int numero = ler.nextInt();
        ler.nextLine();
        
            Endereco enderecoCliente = new Endereco(rua, cidade, bairro, numero);
            Cliente cliente = new Cliente(cpf, nome, enderecoCliente);

            
         System.out.println("\n");
       
       
    
        System.out.println("Cadastrado :  \n");
        System.out.println("Cliente : " + cliente.getNome() );
        System.out.println("cpf     : " + cliente.getCpf() );
        System.out.println("cidade  : " + cidade);
        System.out.println("rua     : " + rua);
        System.out.println("Numero  : " + numero + "\n");
   
        System.out.println("           caixa           " + "\n");
        System.out.println("finalizar compra : 0000   " );
        
        String parada = "0000";
        Venda venda = new Venda(cliente);

        int cont = 0;
        while (true) {
            

            System.out.println("Produto ( " + cont + " ) : "  );

            System.out.print("nome  : "  );
                String nomeProduto = ler.nextLine();
                
                if (nomeProduto.equals("0000")) {
                break;
                 
                }
            
            System.out.print("preco : " );
            double produtoPreco = ler.nextDouble();
            ler.nextLine();

            System.out.print("codigo: ");
                String codigoProduto = ler.nextLine();

                 
                cont++;
            
                System.out.print("\n");

            Produto pro1 = new Produto(nomeProduto ,produtoPreco , codigoProduto);
                venda.colocaNoArray(pro1); 


        }

        double soma = 0;
        System.out.println("\n Produtos cadastrados: \n");

        for (int i = 0; i < venda.getProdutos().size(); i++) {

            Produto p = venda.getProdutos().get(i);

            System.out.println("Nome: " + p.getNomeProduto());
            System.out.println("Preco: " + p.getPreco());
            System.out.println("Codigo: " + p.getCodigo());
            System.out.println("\n");
            
            soma  += p.getPreco();
       
       
        }

        System.out.println("Nota fiscal: " + "\n");


        for (int i = 0; i < venda.getProdutos().size(); i++) {

            Produto p = venda.getProdutos().get(i);
            
            System.out.println("----------------------------" + "\n");
            
            System.out.println("Nome: " + p.getNomeProduto());
            
            System.out.println("Preco: " + p.getPreco());
            
            System.out.println("Codigo: " + p.getCodigo());

            System.out.println("-----------------------------" + "\n");
            
            
       
       
        }
   
        System.out.println("conta :  " + soma + "\n");
    }



}