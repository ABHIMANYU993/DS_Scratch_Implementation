public class CircularLinkedList {
  private Node head;
  private Node tail;
  private int size;

  private static class Node {
    private int data;
    private Node next;

    private Node(int data) {
      this.data = data;
      this.next = null;
    }
  }

  private CircularLinkedList() {
    this.head = null;
    this.size = 0;
    this.tail = null;
  }

  public void addFirst(int data) {
    Node n = new Node(data);
    if (head == null) {
      head = n;
      head.next = head;
      tail = n;
      size++;
      return;
    }
    n.next = head;
    head = n;
    tail.next = n;
    size++;
  }

  public void addLast(int data) {
    Node n = new Node(data);
    if (head == null) {
      head = n;
      head.next = head;
      size++;
      tail = n;
      return;
    }
    tail.next = n;
    n.next = head;
    size++;
    tail = n;
  }

  public void deleteFirst() {
    if (head == null)
      return;
    if (head.next == head) {
      head = null;
      tail = null;
      size--;
      return;
    }
    head = head.next;
    tail.next = head;
    size--;
  }

  public void deleteLast() {
    if (head == null)
      return;
    if (head.next == head) {
      head = null;
      tail = null;
      size--;
      return;
    }
    Node current = head;
    while (current.next != tail)
      current = current.next;
    current.next = head;
    tail = current;
    size--;
  }

  public void printForward() {
    if (head == null)
      return;
    Node current = head;
    while (current != tail) {
      System.out.print(current.data + "->");
      current = current.next;
    }
    System.out.print(current.data + "->head(circle)");
  }
}
