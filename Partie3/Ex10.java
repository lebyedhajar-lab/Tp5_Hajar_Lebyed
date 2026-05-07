package Partie3;

class User {
    String nom;
    String email;
    public User(String nom, String email) {
        this.nom = nom;
        this.email = email;
    }
    public String toString() {
        return "User{nom='" + nom + "', email='" + email + "'}";
    }
}
class Repository<T> {
    void save(T obj) {
        System.out.println("Sauvegarde : " + obj);
    }
}
class UserRepository extends Repository<User> {
    void save(User obj) {
        System.out.println("Sauvegarde utilisateur -> " + obj);
    }
    void findByNom(String nom) {
        System.out.println("Recherche de l'utilisateur : " + nom);
    }
}
public class Ex10{
    public static void main(String[] args) {
        UserRepository repo = new UserRepository();

        User u1 = new User("Hajar", "hajar@gmail.com");
        User u2 = new User("Ahmed", "ahmed@gmail.com");

        repo.save(u1);
        repo.save(u2);
        repo.findByNom("Hajar");
    }
}