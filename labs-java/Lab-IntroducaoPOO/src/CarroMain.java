public class CarroMain {
    public static void main(String[] args) {
        var carro = new Carro("Toyota", "Corolla", new Proprietario("João", 123456, 1980), new Placa("ABC1234", 1),
                new Motor(1, 2.0, 150));
        System.out.println(carro.getDescricao());
    }
}
