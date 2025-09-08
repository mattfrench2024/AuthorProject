public class Author {
    private String name;
    private String email;
    private char gender;

    // Construtor
    public Author(String name, String email, char gender) {
        this.name = name;
        this.email = email;
        this.gender = gender;
    }

    // Getters
    public String getName() {
        return this.name;
    }

    public String getEmail() {
        return this.email;
    }

    public String getGender() {
    if (this.gender == 'm' || this.gender == 'M') {
        return "Masculino";
    } else if (this.gender == 'f' || this.gender == 'F') {
        return "Feminino";
    } else {
        return "Genero invalido";
    }
}


    public void setEmail(String email) {
        this.email = email;
    }

    @Override
    public String toString() {
        return "Author[name=" + name + ",email=" + email + ",gender=" + gender + "]";
    }
}
