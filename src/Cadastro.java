public class Cadastro {

    String id;
    String login;
    String senha;

    public Cadastro(String id, String login, String senha) {
        this.id = id;
        this.login = login;
        this.senha = senha;
    }

    public String getId() {
        return id;
    }

    public void setId(String id) {
        this.id = id;
    }

    public String getSenha() {
        return senha;
    }

    public void setSenha(String senha) {
        this.senha = senha;
    }

    public String getLogin() {
        return login;
    }

    public void setLogin(String login) {
        this.login = login;
    }

    @Override
    public String toString() {
        return this.getId().concat("|")
                .concat(this.getLogin()).concat("|")
                .concat(this.getSenha());
    }
}
