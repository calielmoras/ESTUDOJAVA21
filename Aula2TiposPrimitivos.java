package Classes.Testesjava.introdução;
public class Aula2TiposPrimitivos {
    public static void main(String[] args) {
        //int, double, float, byte, short, long, char, boolean
        int idadeDoPaiNaHoraDoCadastro = 30;
        double salarioDouble = 2500.00;
        float salarioFloat = 2500.00f;
        byte idadeByte = 30;
        short idadeShort = 30;
        boolean verdadeiro = true;
        boolean falso = false;
        char caractere = 'A';

        System.out.println("Idade do pai na hora do cadastro: " + idadeDoPaiNaHoraDoCadastro);
        System.out.println("Salário: " + salarioDouble);
        System.out.println("Salário: " + salarioFloat);
        System.out.println("Idade: " + idadeByte);
        System.out.println("Idade: " + idadeShort);
        System.out.println("Verdadeiro: " + verdadeiro);
        System.out.println("Falso: " + falso);
        System.out.println("Caractere: " + caractere);
    }
}
