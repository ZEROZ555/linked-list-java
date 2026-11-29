public class ListNode
{
    private String info;
    private ListNode link;

    public ListNode(String info, ListNode link)
    {
        this.info = info;
        this.link = link;
    }

    public ListNode()
    {
        this(null, null);
    }

    public void setInfo(String info) { this.info = info; }
    public String getInfo()          { return info; }

    public void setLink(ListNode link) { this.link = link; }
    public ListNode getLink()          { return link; }
}
