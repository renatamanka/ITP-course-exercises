package lab13;
import java.util.Objects;

public class Animal {
    private String nickname;
    public Animal(String nickname){
        this.nickname = nickname;
    }
    public String getNickname() {
        return nickname;
    }
    public void voice() {
        System.out.println("Animal sounds hehehe");
    }
    
}
