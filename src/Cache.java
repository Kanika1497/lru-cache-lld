import java.util.HashMap;
import java.util.Map;

public class Cache {
    private Map<Integer, Node> map;
    private Node head;
    private Node tail;

    private int capacity;

    public Cache(int capacity){
        this.capacity=capacity;
        this.map=new HashMap<>();
        head=new Node(-1,-1);
        tail=new Node(-1,-1);
        head.setNext(tail);
        tail.setPrev(head);
    }
    private Node removeFromTail(){
        Node n=tail.getPrev();
        tail.setPrev(n.getPrev());
        tail.getPrev().setNext(tail);

        return n;
    }
    private void insertAtHead(Node node){
        node.setNext(head.getNext());
        head.getNext().setPrev(node);
        node.setPrev(head);
        head.setNext(node);
    }
    private void remove(Node node){
        Node n=map.get(node.getKey());
       // System.out.println(n.getValue()+" is getting removed");
        n.getPrev().setNext(n.getNext());
       // System.out.println(n.getValue()+" is getting removed2");
        n.getNext().setPrev(n.getPrev());


    }

    public void put(int key , int value){
        if(map.containsKey(key)){
            map.get(key).setValue(value);
            remove(map.get(key));
            insertAtHead(map.get(key));
        }
        else{
            if(map.size()==capacity){
                Node n=removeFromTail();
                assert n != null;
                map.remove(n.getKey());

            }
            Node ne=new Node(key,value);
            insertAtHead(ne);
            map.put(key,ne);
        }
        System.out.println("After inserting " + key );
        print();
    }

    public void  print(){
        Node n=head;
        while(n!=null){
            System.out.print("("+n.getKey()+","+n.getValue()+") -> ");
            n=n.getNext();
        }
        System.out.println();
    }

    public int get(int key){
        Node n=map.get(key);
        if(n!=null){
            remove(n);
            insertAtHead(n);
        }
        else{
            System.out.println("key not present");
            return -999;
        }
        System.out.println("After getting " + key );
        print();
        return 0;
    }
}
