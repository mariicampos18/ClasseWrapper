public class Exercicio8 {
    public static void main(String[] args) {
        String idadeTexto = "25";
        String alturaTexto = "1.70";
        String ativoTexto = "true";

        int idade = Integer.parseInt(idadeTexto);
        double altura = Double.parseDouble(alturaTexto);
        boolean ativo = Boolean.parseBoolean(ativoTexto);

        System.out.println("Idade: " + idade);
        System.out.println("Altura: " + altura);
        System.out.println("Ativo: " + ativo);
    }
}
