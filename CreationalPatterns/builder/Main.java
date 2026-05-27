package LLD.CreationalPatterns.builder;

public class Main {
    public static void main(String args[]){
        User user = new User.UserBuilder("aashray","aashraymahajan374@gmail.com")
                    .setAge(21)
                    .setAddress("prayagraj")
                    .build();

        System.out.println(user.toString());
    }
}
