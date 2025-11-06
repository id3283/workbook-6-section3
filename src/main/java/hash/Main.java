package hash;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;

public class Main {

    public static void main(String[] args) {
        List<String> names = new ArrayList<>(List.of("helena", "dave", "meron"));
        System.out.println(names);
        String s = "helena";
        // -102703842
//        System.out.println(s.hashCode());

        s = "dave";
//        System.out.println(s.hashCode());

        for (String name: names) {

        }

        HashMap<String, String> hashMap = new HashMap<>();
        for (String name: names) {
            hashMap.put(name, name);
        }

        String result = hashMap.getOrDefault("bob", "name not found");
        System.out.println(result);
    }
}
