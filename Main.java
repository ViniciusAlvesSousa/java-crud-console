import java.util.Scanner;
import java.util.List;
public class Main {
     public static void main(String[] args) {
        String texto = "\n:::::SISTEMA DE USUÁRIOS:::::\n"+
                                "1 - Criar usuário\n" +
                                "2 - Listar usuários\n" +
                                "3 - Buscar por ID\n" +
                                "4 - Deletar usuário\n" +
                                "0 - Sair\n";
                                
        Scanner ler = new Scanner(System.in);
        UserService uService = new UserService();
        System.out.println(texto);
        String escolha = ler.nextLine();

        while (!escolha.equals("0")) {
            switch (escolha) {
                case "1":
                    System.out.println("\n:::::CADASTRADO USUÁRIO:::::");
                    System.out.print("\nDigite o id do usuário: ");
                    int id = ler.nextInt();
                    ler.nextLine();
                    System.out.print("\ndigite o nome do usuário: ");
                    String nome = ler.nextLine();
                    System.out.print("\ndigite o email do usuário: ");
                    String email = ler.nextLine();
                    
                    System.out.println(uService.inserir(id,nome, email));
                    break;

                case "2":
                    System.out.println("\n:::::USUÁRIOS CADASTRADOS:::::\n");
                    List<User> usuarios = uService.listar();
                    if (!usuarios.isEmpty()) {
                        for (User user : usuarios) {
                            System.out.println("-Id: "+user.id()+" nome: "+user.nome()+ " email: "+user.email()+"\n");
                        }
                    }else{
                        System.out.println("\nNenhum usuário cadastrado\n");
                    }
                    
                    break;

                case "3":
                    System.out.println("\n:::::BUSCAR USUÁRIO:::::");
                    System.out.print("\nDigite o id do usuário: ");
                    int busca = ler.nextInt();
                    ler.nextLine();
                    User encontrado = uService.procurarId(busca);
                    if (encontrado != null) {
                        System.out.println("\n-Id: "+encontrado.id()+" nome: "+encontrado.nome()+ " email: "+encontrado.email()+"\n");
                    }
                    else{
                        System.out.println("\nUsuário não encontrado");
                    }
                    break;

                case "4":
                    System.out.println("\n:::::EXCLUIR USUÁRIO:::::");
                    System.out.print("\nDigite o id do usuário: ");
                    int excluir = ler.nextInt();
                    ler.nextLine();
                    if(uService.excluir(excluir)){
                        System.out.println("\nusuário excluido");
                    }else{
                        System.out.println("\nusuário não encontrado");
                    }
                    break;

                default:
                    System.out.println("\nOpção não encontrada\n");
                    break;
            }
            System.out.println(texto);
            escolha = ler.nextLine();
        }
        
        ler.close();
        System.out.println(":::::FIM DO PROGRAMA:::::");
     }

}