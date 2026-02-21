public class Pet {
    private String raca, nome;
    private float peso;
    private int id;

    public Pet(){

    }

    public Pet(String raca, String nome, Float peso, int id){
        this.raca = raca;
        this.nome = nome;
        this.peso = peso;
        this.id = id;

    }

    //metodos acessores

    public String getRaca(){
        return raca;
    }

    public void setRaca(String raca){
        this.raca = raca;
    }

    public String getNome(){
        return nome;
    }

    public void setNome(String Nome){
        this.nome = nome;
    }

    public float getPeso(){
        return peso;
    }

    public void setPeso(float peso){
        this.peso = peso;
    }

    public int getId(){
        return id;
    }

    public void setId(int id){
        this.id = id;
    }



    @Override
    public String toString(){
        return "nome: "+nome+" Raça: "+raca+" peso "+peso+" Id: "+id;
    }

}
