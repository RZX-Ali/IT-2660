// Data Structures & Algorithms Lab 6 | Ali Sahi
public class Main {
    public static void main(String[] args) {
        // Step 3 and 4
        MyMap<String, Integer> creditHours = new MyHashMap<>();
        creditHours.put("IT-1025", 3);
        creditHours.put("IT-1050", 3);
        creditHours.put("IT-1150", 3);
        creditHours.put("IT-2310", 3);
        creditHours.put("IT-2320", 4);
        creditHours.put("IT-2351", 4);
        creditHours.put("IT-2650", 4);
        creditHours.put("IT-2660", 4);
        creditHours.put("IT-2030", 4);

        // Step 5
        System.out.println("Map has the key IT-1025: " + creditHours.containsKey("IT-1025"));
        System.out.println("Map has the key IT-2110: " + creditHours.containsKey("IT-2110"));

        // Step 6
        System.out.println("\nHere is every course and its credit hours:");
        for (MyMap.Entry<String, Integer> entry : creditHours.entrySet()) {
            System.out.println(entry.getKey()+": "+entry.getValue());
        }

        // Step 7
        creditHours.remove("IT-2030");
        creditHours.remove("IT-1150");

        // Step 8
        System.out.println("\nRemaining credit hours:");
        for (Integer value:creditHours.values()) {
            System.out.println(value);
        }
    }
}
