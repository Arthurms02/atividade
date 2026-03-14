public class Main {
    public static void main(String[] args) {


        Cliente c2 = new Cliente("Bob", 34);
        Cliente c3 = new Cliente("Charlie");



        try{
            c2.idadeInvalida(150);
        }catch (IdadeInvalidaException e){
            System.out.println("O erro foi " + e.getMessage());
        }

        System.out.println(c2.idade);

        System.out.println(Cliente.getContadorClientes());

        System.out.println("Número de clientes: " + Cliente.contadorClientes);

        System.out.println(Cliente.mensagem());



    }
}