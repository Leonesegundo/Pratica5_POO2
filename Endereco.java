public class Endereco{

    private String rua ;
    private String cidade;
    private String bairro ; 
    private int numero;

    public Endereco( String rua , String cidade , String bairro , int numero){
        this.rua = rua ;
        this.cidade = cidade ;
        this.bairro = bairro ; 
        this.numero = numero; 

    }

    public String getRua(){
        return rua ;

    }

    public void setRua( String rua){
        this.rua =  rua ;

    
    }

    public String getCidade(){
        return cidade ;

    }


     public void setCidade( String cidade){
        this.cidade =  cidade ;
     }
        

     public String getBairro(){
        return bairro ;

    }


     public void setBairro( String bairro){
        this.bairro =  bairro ;
     }
    

     public int getNumero(){
        return numero ;

    }

    public void setNumero( int numero){
        this.numero =  numero ;

    
    }



}