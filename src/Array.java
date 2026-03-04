public class Array {
    private Pet[] lista=new Pet[2];
    private int contador=0;
    
    public void inserir(Pet pet){
      if(contador == lista.length){
        lista = novaInstancia();
      }         
      lista[contador++] = pet;
    }

    public void listar(){
        if(contador!=0){
            for (Pet pet : lista) {
                if(pet != null){
                    System.out.println(pet);
                }
            }
        }
    }

    public void listar(int indice){
        System.out.println(lista[indice]);
    }

    private Pet[] novaInstancia(){
        Pet[] novo = new Pet[lista.length+10];

        System.arraycopy(lista, 0, novo, 0, lista.length);

        return novo; 
    }


    // Busca linear
    public int buscaIdLinear(int id){

        for(int i = 0; i < lista.length; i++){
            if(lista[i] != null){
                if(lista[i].getId() == id){
                    return i;
                }
            }
        }
        return -1;
    }
}
