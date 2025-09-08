public class Test {
    public static void main(String[] args) {
        Author author = new Author("Davi", "davi@email.com", 'm');

        System.out.println(">> Testando toString:");
        System.out.println(author.toString());

        System.out.println("\n>> Testando Getters:");
        System.out.println("Nome: " + author.getName());
        System.out.println("Email: " + author.getEmail());
        System.out.println("Genero: " + author.getGender());

        System.out.println("\n>> Testando Setter:");
        author.setEmail("davide@email.com");
        System.out.println("Email atualizado: " + author.getEmail());
    }
}
