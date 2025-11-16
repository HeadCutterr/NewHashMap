package Main;

public class Main {
    public static void main(String[] args) {
        NewHashMap<String, Integer> map = new NewHashMap<>();
        map.put("one", 1);
        map.put("oneg", 2);
        map.put("text", 3);
        map.put("word", 4);
        map.put("NN", 5);
        map.put("NoName", 6);
        System.out.println(map.get("one"));
        System.out.println(map.get("NN"));
        System.out.println(map.size());
        map.remove("nety");
        System.out.println(map.size());

    }
}