public class Aula2 {
    public static void main(String[] args) {
        //isntanciar a classe Array
        Array array = new Array();
        
        Pet pet1=new Pet("SRD", "Mel", 14.1f, 1);
        Pet pet2=new Pet("SRD", "Gaia", 14.5f, 2);

        array.inserir(pet1);
        array.inserir(pet2);

        array.exibir();
    }
}
