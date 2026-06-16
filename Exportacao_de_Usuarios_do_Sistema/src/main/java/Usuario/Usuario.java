package Usuario;

public class Usuario {
    private String nomeUsuario;
    private String emailUsuario;
    private Integer idadeUsuario;

    public Usuario (String nomeUsuario,String emailUsuario, Integer idadeUsuario){
        this.nomeUsuario = nomeUsuario;
        this.emailUsuario = emailUsuario;
        this.idadeUsuario = idadeUsuario;
    }

    public Usuario() {

    }

    public String getNomeUsuario() {
        return nomeUsuario;
    }

    public void setNomeUsuario(String nomeUsuario) {
        this.nomeUsuario = nomeUsuario;
    }

    public String getEmailUsuario() {
        return emailUsuario;
    }

    public void setEmailUsuario(String emailUsuario) {
        this.emailUsuario = emailUsuario;
    }

    public Integer getIdadeUsuario() {
        return idadeUsuario;
    }

    public void setIdadeUsuario(Integer idadeUsuario) {
        this.idadeUsuario = idadeUsuario;
    }

    public String toString () {
        return  nomeUsuario +";"+emailUsuario+";"+idadeUsuario;
    }
}
