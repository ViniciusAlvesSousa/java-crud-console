import java.util.List;

public class UserService { 
    UserRepository repository = new UserRepository();

    public String inserir(int id, String nome, String email){
        if (repository.buscarPorId(id) != null) {
            return "Erro: ID já cadastrado.\n";
        }

        User usuario = new User(id, nome, email);
        repository.salvar(usuario);
        return "Cadastro concluido\n";
    }

    public List<User> listar(){
        return repository.listarTodos();
    }

    public User procurarId(int id){
        return repository.buscarPorId(id);
    }

    public Boolean excluir(int id){
        return repository.deletar(id);
    }
}
