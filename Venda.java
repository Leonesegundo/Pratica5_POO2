import java.util.ArrayList;

import Pratica4.Produto; 

public class Venda{

Cliente cliente ;

ArrayList< Produto > produto ;

public Venda( Cliente cliente){
    this.cliente = cliente ;
    this.produto = new ArrayList<>();

}

public void colocaNoArray(Produto p){
    produto.add(p);
}


public ArrayList<Produto> getProdutos() {
        return produto;
    }



    public Cliente getCliente() {
        return cliente;
    }

}