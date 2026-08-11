package br.edu.icomp.ufam.lab_heranca;

public class FormasMain {
    public static void main(String[] args) {
        Circulo c1 = new Circulo(0, 0, 5);
        System.out.println(c1);

        Retangulo r1 = new Retangulo(10, 10, 4, 6);
        System.out.println(r1);

        Quadrado q1 = new Quadrado(20, 20, 3);
        System.out.println(q1);
    }
}
