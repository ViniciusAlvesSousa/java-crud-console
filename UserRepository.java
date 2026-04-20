import java.util.ArrayList;
import java.util.List;

public class UserRepository {
    List<User> usuarios = new ArrayList<>();

    public void salvar(User user){
        usuarios.add(user);
    }

    public List<User> listarTodos(){
        return usuarios;
    }

    public User buscarPorId(int id) {
        for (User u : usuarios) {
            if (u.id() == id){ 
                return u;
            }
        }
        return null;
    }

    public Boolean deletar(int id){
        int i = 0;
        for (User u : usuarios) {
            if (u.id() == id){ 
                usuarios.remove(i);
                return true;
            }
            i++;
        }
        return false;
    }
}
