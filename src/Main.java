// Press Shift twice to open the Search Everywhere dialog and type `show whitespaces`,
// then press Enter. You can now see whitespace characters in your code.
public class Main {
    public static void main(String[] args) {
        Cache c=new Cache(2);
        c.put(1,1);
        c.put(2, 2);
        c.get(1);
        c.put(3, 3);
        c.get(2);
        c.put(4,4);
        c.get(1);
        c.get(3);
        c.get(4);

    }
}