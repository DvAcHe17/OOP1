// С наступающим вас!
public class Main {
    public static void main(String[] args) {
        MyNavigableMap<Integer, String> tree = new MyTreeMap<>();
        showRoles("TreeMap", tree);
        System.out.println("Ближайший ключ снизу для 25: " + tree.floorKey(25));
        System.out.println("Ключи от 10 до 30 без правой границы: " + tree.subMap(10, 30).keys());

        MyBidiMap<Integer, String> roles = new MyBidiTreeMap<>();
        showRoles("BidiMap", roles);
        System.out.println("Ключ администратора: " + roles.getKey("Администратор"));
        roles.inverse().put("Автор", 40);
        System.out.println("Добавили через обратную карту: 40 => " + roles.get(40));
    }

    private static void showRoles(String name, MyMap<Integer, String> roles) {
        roles.put(20, "Редактор");
        roles.put(10, "Администратор");
        System.out.println("\n" + name + " до повтора: " + roles);
        roles.put(30, "Администратор");
        System.out.println("После повтора роли: " + roles);
        System.out.println("Остался ключ 10: " + (roles.containsKey(10) ? "да" : "нет"));
    }
}
