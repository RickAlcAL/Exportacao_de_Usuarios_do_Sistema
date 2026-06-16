package Main;

import Menu.MenuUsuario;
import Rotina.Rotina;
import Usuario.Usuario;

import java.util.ArrayList;
import java.util.List;
import java.util.Scanner;

public class Main {
    static void main() {
        Scanner sc = new Scanner(System.in);
        List<Usuario> usuarios = new ArrayList<>();
        usuarios.add(new Usuario("Ricardo", "teste01@gmail.com", Integer.valueOf(18)));
        usuarios.add(new Usuario("Michel", "teste02@gmail.com", Integer.valueOf(19)));
        usuarios.add(new Usuario("Guilherme", "teste03@gmail.com", Integer.valueOf(20)));
        usuarios.add(new Usuario("Thiago", "teste04@gmail.com", Integer.valueOf(21)));
        usuarios.add(new Usuario("Rebecca", "teste05@gmail.com", Integer.valueOf(20)));

        System.out.println("Escreva o caminho que deseja criar (ex: C:\\Users\\Nome\\Documents)");

        String path = sc.nextLine() +"\\usuarios.csv";

        Rotina rot = new Rotina(path,);
        MenuUsuario menu = new MenuUsuario();

        menu.menuInterface();
    }
}
