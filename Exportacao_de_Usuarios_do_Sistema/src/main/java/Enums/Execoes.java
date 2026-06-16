package Enums;

public enum Execoes {
    CONFIRMADO ("Escrito com sucesso !!!"),
    ERRO ("Erro.. tente novamente");

    private final String mensagemUsuario;

    Execoes (String mensagemUsuario){
        this.mensagemUsuario = mensagemUsuario;
    }

    public String getMensagemUsuario() {
        return mensagemUsuario;
    }
}
