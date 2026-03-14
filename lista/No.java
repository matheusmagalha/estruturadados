package lista;

import modelo.Produto;

public class No {
    private Produto produto;
    private No prox;
    
    public No(Produto produto, No proximo) {
        this.produto = produto;
        this.prox = prox;
    }

    public Produto getProduto() {
        return produto;
    }

    public No getProximo() {
        return prox;
    }

    public void setProduto(Produto produto) {
        this.produto = produto;
    }

    public void setProximo(No proximo) {
        this.prox = prox;
    }

    
}
