public class LinkedList
{
    private ListNode first;

    // Insert at the head of the list
    public void insertAtHead(String info)
    {
        ListNode n = new ListNode(info, first);
        first = n;
    }

    // Insert at the end of the list
    public void insertLast(String info)
    {
        ListNode n = new ListNode(info, null);

        if (first == null)
            first = n;
        else
        {
            ListNode p = first;
            while (p.getLink() != null)
                p = p.getLink();
            p.setLink(n);
        }
    }

    // Insert right after the first node (does nothing on an empty list)
    public void insertSecond(String info)
    {
        if (first == null)
            return;

        ListNode n = new ListNode(info, null);
        n.setLink(first.getLink());
        first.setLink(n);
    }

    // Print all elements from first to last
    public void printList()
    {
        ListNode p = first;
        while (p != null)
        {
            System.out.println(p.getInfo());
            p = p.getLink();
        }
    }

    // Search for a value
    public boolean search(String info)
    {
        ListNode p = first;
        while (p != null)
        {
            if (p.getInfo().equals(info))
                return true;
            p = p.getLink();
        }
        return false;
    }

    // Delete the first node that holds the given value
    public void delete(String info)
    {
        if (first == null)
            return;

        if (first.getInfo().equals(info))
        {
            first = first.getLink();
            return;
        }

        ListNode prev = first;
        ListNode current = first.getLink();

        while (current != null)
        {
            if (current.getInfo().equals(info))
            {
                current = current.getLink();
                prev.setLink(current);
                return;
            }
            prev = current;
            current = current.getLink();
        }
    }

    public void deleteFromHead()
    {
        if (first == null)
            return;

        first = first.getLink();
    }

    public void deleteLast()
    {
        if (first == null)
            return;

        if (first.getLink() == null)
        {
            first = null;
            return;
        }

        ListNode prev = first;
        ListNode current = first.getLink();

        while (current.getLink() != null)
        {
            prev = current;
            current = current.getLink();
        }
        prev.setLink(null);
    }

    // Reverse the links of the list
    public void reverse()
    {
        if (first == null)
            return;

        ListNode prev = first;
        ListNode current = first.getLink();
        prev.setLink(null);

        while (current != null)
        {
            ListNode next = current.getLink();
            current.setLink(prev);
            prev = current;
            current = next;
        }
        first = prev;
    }

    // Append list L2 to the end of this list
    public void concat(LinkedList L2)
    {
        if (L2.first == null)
            return;

        if (first == null)
        {
            first = L2.first;
            return;
        }

        ListNode p = first;
        while (p.getLink() != null)
            p = p.getLink();

        p.setLink(L2.first);
    }
}
