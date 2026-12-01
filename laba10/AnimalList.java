package laba10;
import java.util.*;
enum Command {
    ADD,
    REMOVE,
    UPDATE,
    SHOW,
    UNIQUE,
    COUNT,
    FILTER,
    EXIT
}
public class AnimalList {
    public static void main(String[] args){
        ArrayList<String> animals = new ArrayList<>();
    Scanner scanner = new Scanner(System.in);

    while(true){
    String animal = scanner.nextLine();
        if (animal.equals("0")){
            break;
        } else {
            animals.add(animal);
        }
    }
    
    while(true){
    String cmd = scanner.nextLine();
        if (cmd.equals("0")){
            break;
        } else {
            cmd = cmd.toUpperCase();
            Command command = Command.valueOf(cmd);
            switch (command) {
                case ADD:
                    System.out.println("adding animal: ");
                    String animal = scanner.nextLine();

                    animals.add(animal);
                    break;
                case REMOVE:
                    System.out.println("removing animal: ");
                    String animal_remove = scanner.nextLine();

                    animals.remove(animal_remove);
                    break;
                case UPDATE:
                    System.out.println("set animal");
                    int animal_ind = Integer.parseInt(scanner.nextLine());
                    String animal_set = scanner.nextLine();


                    animals.set(animal_ind, animal_set);
                    break;
                case SHOW:
                    System.out.println("animals: ");
                    for (String anim : animals){
                        System.out.println(anim);
                    }
                    break;
                case UNIQUE:
                    Set<String> animalSet = new HashSet<>(animals);
                    System.out.println("adding animal");
                    for (String anim : animalSet){
                        System.out.println(anim);
                    }
                    break;
                case COUNT:
                    System.out.println("counting animal");
                    Map<String, Integer> counts = new HashMap<>();

                    for (String anim : animals){
                        if (counts.containsKey(anim)){
                            int count = counts.get(anim);
                            counts.put(anim, count + 1);
                        } else {
                            counts.put(anim, 1);
                        }
                        
                    }
                    System.out.println(counts);
                    break;
                case FILTER:
                    Set<String> animalset = new HashSet<>(animals);

                    System.out.println("filter animal");
                    animalset.removeIf(anim -> anim.length() % 2 == 1);
                    System.out.println(animalset);
                    break;
                case EXIT:
                    return;
        }
        }
        }
}
}