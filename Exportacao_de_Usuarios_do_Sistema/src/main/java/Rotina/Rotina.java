package Rotina;

import Enums.Execoes;
import Usuario.Usuario;

import java.io.*;
import java.util.ArrayList;
import java.util.List;

public class Rotina extends Usuario {
    private List<Usuario> users;
    private String path;

    public Rotina(String nomeUsuario, String emailUsuario, Integer idadeUsuario, ArrayList<Usuario> users, String path) {
        super(nomeUsuario, emailUsuario, idadeUsuario);
        this.users = users;
        this.path = path;
    }

    public Rotina() {
    }


    public void salvarUsuario () {
        try (BufferedWriter bw = new BufferedWriter(new FileWriter(String.valueOf(users)))){
            for (Usuario line: users){
                bw.write(line.toString());
                bw.newLine();
            }
            System.out.println(Execoes.CONFIRMADO.getMensagemUsuario());
        }catch (IOException e){
            e.printStackTrace();
            System.out.println(Execoes.ERRO.getMensagemUsuario());
        }
    }

    public void exibirInformacoes () {
        File arquivo = new File(path);
        String linha;
        try (BufferedReader br = new BufferedReader(new FileReader(arquivo))){
            while ((linha = br.readLine()) != null){
                String [] dados = linha.split(";");
                System.out.println(String.join(" ", dados));
            }
        }catch (IOException e){
            System.out.println(Execoes.ERRO.getMensagemUsuario());
        }
    }
}
