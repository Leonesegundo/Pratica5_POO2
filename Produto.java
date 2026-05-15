public class Produto{
    
    private String nomeProduto ; 
    private double preco;
    private String codigo ;



    public Produto (String nomeProduto ,double preco , String codigo ){
      
        this.nomeProduto = nomeProduto ;
        this.preco = preco ;
        this.codigo = codigo;


    }

    public String getNomeProduto(){
        return nomeProduto;

    }
    
    public void setNomeProduto(String nomeProduto){
        this.nomeProduto = nomeProduto;

    }

    public double getPreco(){
        return preco;

    }
    
    public void setPreco(double preco){
        this.preco = preco;

    }
    
    public String getCodigo(){
        return codigo;

    }
    
    public void setCodigo(String codigo){
        this.codigo = codigo;

    }




}