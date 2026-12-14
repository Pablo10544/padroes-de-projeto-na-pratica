public class Main {
    public static void main(String[] args) {
        Doc modelo = new Doc("Relatorio");
        modelo.adicionar("Introducao");
        modelo.adicionar("Conclusao");

        Doc copia = modelo.copiar();
        copia.setTitulo("Relatorio mensal");
        copia.getPartes().get(0).setTexto("Introducao do mes");
        copia.adicionar("Anexos");
    }
}
