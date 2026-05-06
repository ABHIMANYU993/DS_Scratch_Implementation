public class DoublyLinkedList {
  private int size;
  private Node tail;
  private Node head;

  private static class Node {
    int data;
    Node prev;
    Node next;

    Node(int data) {
      this.data = data;
      this.prev = null;
      this.next = null;
    }
  }

  private DoublyLinkedList() {
    this.head = null;
    this.size = 0;
    this.tail = null;
  }

  public void addFirst(int data) {
    Node n = new Node(data);
    if (head == null) {
      head = n;
      tail = n;
      size++;
      return;
    }
    n.next = head;
    head.prev = n;
    head = n;
    size++;
  }

  public void addLast(int data) {
    Node n = new Node(data);
    if (head == null) {
      head = n;
      tail = n;
      size++;
      return;
    }
    tail.next = n;
    n.prev = tail;
    tail = n;
    size++;

  }

  public void deleteFirst() {
    if (head == null)
      return;
    if (head.next == null) {
      head = null;
      tail = null;
      size = 0;
      return;
    }
    head = head.next;
    head.prev = null;
    size--;
  }

  public void deleteLast() {
    if (head == null)
      return;
    if (head.next == null) {
      head = null;
      tail = null;
      size = 0;
      return;
    }
    tail = tail.prev;
    tail.next = null;
    size--;
  }

  public void addAt(int index, int data) {
    Node n = new Node(data);
    if (index < 0 || index > size)
      return;
    if (index == 0) {
      addFirst(data);
      return;
    }
    if (index == size) {
      addLast(data);
      return;
    }
    Node current = head;
    for (int i = 0; i < index; i++) {
      current = current.next;
    }
    n.prev = current.prev;
    n.next = current;
    current.prev.next = n;
    current.prev = n;
    size++;
  }

  public void deleteAt(int index) {
    if (index < 0 || index >= size)
      return;
    if (index == 0) {
      deleteFirst();
      return;
    }
    if (index == size - 1) {
      deleteLast();
      return;
    }
    Node current = head;
    for (int i = 0; i < index; i++)
      current = current.next;
    current.prev.next = current.next;
    current.next.prev = current.prev;
    size--;
  }

  public void printForward() {
    if (head == null)
      return;
    Node current = head;
    while (current != null) {
      System.out.print(current.data + "->");
      current = current.next;
    }
    System.out.print("null");
  }

  public void printBackward() {
    if (head == null)
      return;
    Node current = tail;
    while (current != null) {
      System.out.print(current.data + "<-");
      current = current.prev;
    }
    System.out.print("null");
  }

  public void reverse() {
    if (head == null || head.next == null)
      return;
    Node current = head;
    Node temp = null;
    while (current != null) {
      temp = current.next;
      current.next = current.prev;
      current.prev = temp;
      current = temp;
    }
    temp = head;
    head = tail;
    tail = temp;
  }
}
