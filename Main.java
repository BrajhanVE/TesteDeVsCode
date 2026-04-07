public class Main {

    public static void main(String[] args) {
    System.out.println("Habla claro mano");
    var nome = new Main().getName();
    System.out.println("Hola panita, " + nome + "!");
    System.console().readLine("Aprieta la tecla ahi chamo no te quedes pegao");
    }

    public  String getName() {
        var response = System.console().readLine("Que lo que con el pana? habla claro identificate: ");
        return response;
    }

}
