public class Principal {

    public static void main(String[] args) {
        Array lista = new Array();

        lista.inserir(new Pet("Rex", "Cachorro", 10));
        lista.inserir(new Pet("Thor", "Cachorro", 5));
        lista.inserir(new Pet("Luna", "Cachorro", 3));
        lista.inserir(new Pet("Bob", "Cachorro", 7));
        lista.inserir(new Pet("Mel", "Cachorro", 2));
        lista.inserir(new Pet("Max", "Cachorro", 4));
        lista.inserir(new Pet("Beto", "Cachorro", 10));
        lista.inserir(new Pet("Geraldo", "Cachorro", 5));
        lista.inserir(new Pet("Claiton", "Cachorro", 3));
        lista.inserir(new Pet("Cid", "Cachorro", 7));
        lista.inserir(new Pet("Maio", "Cachorro", 2));
        lista.inserir(new Pet("Lupe", "Cachorro", 4));

        lista.listar();


        int teste1 = lista.buscaIdLinear(3);
        int teste2 = lista.buscaIdLinear(300);

        if(teste1 >= 0){
            System.out.println("\nTeste1 encontrado!");
        }
        else{
            System.out.println("\nTeste1 não encontrado");
        }

        if(teste2 >= 0){
            System.out.println("\nTeste2 encontrado!");
        }
        else{
            System.out.println("\nTeste2 não encontrado");
        }
    }
}