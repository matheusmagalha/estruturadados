public class Array {

    private Pet[]lista = new Pet[3];
    private int contador=0;

    /**
     * insere um objeto do tipo pet no array list.
     * @param pet pet
     */

    public void inserir(Pet pet){
        lista[contador++]=pet;

    }

    /**
     * exibir o conteúdo relevante do array lista.
     */

    public void exibir(){
        for(int i=0; i<contador;i++){
            System.out.println(lista[i]);
            
        }
    }


}
 