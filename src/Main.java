public class Main
{
    public static void main(String[] args)
    {
        LinkedList L = new LinkedList();

        L.insertLast("Ali");
        L.insertLast("Sami");
        L.insertLast("Fuad");
        L.insertAtHead("Omar");
        L.insertSecond("Khaled");

        System.out.println("After insertions:");
        L.printList();

        System.out.println("search(Sami) = " + L.search("Sami"));
        System.out.println("search(Zed)  = " + L.search("Zed"));

        L.delete("Sami");
        L.deleteFromHead();
        L.deleteLast();
        System.out.println("After deletions:");
        L.printList();

        L.reverse();
        System.out.println("After reverse:");
        L.printList();

        LinkedList L2 = new LinkedList();
        L2.insertLast("X");
        L2.insertLast("Y");
        L.concat(L2);
        System.out.println("After concat:");
        L.printList();
    }
}
