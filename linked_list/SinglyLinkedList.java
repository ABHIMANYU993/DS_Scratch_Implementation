public class SinglyLinkedList {

  private static class Node {
    private int data;
    Node next;

    private Node(int data) {
      this.data = data;
      this.next = null;
    }
  }

  private Node head;
  private int size;

  public SinglyLinkedList() {
    this.head = null;
    this.size = 0;
  }

  public void addFirst(int data) {
    Node n = new Node(data);
    n.next = head;
    head = n;
    size++;
  }

  public boolean isEmpty() {
    return head == null;
  }

  public void addLast(int data) {
    Node n = new Node(data);
    if (isEmpty()) {
      head = n;
      size++;
      return;
    }
    Node current = head;
    while (current.next != null) {
      current = current.next;
    }
    current.next = n;
    size++;
    return;
  }

  public void deleteFirst() {
    if (isEmpty())
      return;
    head = head.next;
    size--;
  }

  public void deleteLast() {
    if (isEmpty())
      return;
    if (head.next == null) {
      head = null;
      size--;
      return;
    }
    Node current = head.next;
    while (current.next.next != null)
      current = current.next;
    current.next = null;
    size--;
  }

  public void deleteByValue(int data) {
    if (isEmpty())
      return;
    if (head.data == data) {
      head = head.next;
      size--;
      return;
    }
    Node current = head;
    while (current.next != null) {
      if (current.next.data == data) {
        current.next = current.next.next;
        size--;
        return;
      }
      current = current.next;
    }

  }

  public boolean search(int data) {
    if (isEmpty())
      return false;
    if (head.data == data)
      return true;
    Node current = head;
    while (current.next != null) {
      if (current.next.data == data)
        return true;
      current = current.next;
    }
    return false;
  }

  public void reverse() {
    if (head == null || head.next == null)
      return;
    Node prev = null;
    Node current = head;
    Node nextTemp = null;
    while (current != null) {
      nextTemp = current.next;
      current.next = prev;
      prev = current;
      current = nextTemp;
    }
    head = prev;
  }

  public void print() {
    if (head == null) {
      System.out.print("list is empty");
      return;
    }
    if (head.next == null) {
      System.out.print(head.data + "->null");
      return;
    }
    Node current = head;
    while (current != null) {
      System.out.print(current.data + "->");
      current = current.next;
    }
    System.out.print("null");
  }

  public int getMiddle() {
    if (head == null)
      return -1;
    Node slow = head, fast = head;
    while (fast != null && fast.next != null) {
      slow = slow.next;
      fast = fast.next.next;
    }
    return slow.data;
  }

  public boolean hasCycle() {

    if (head == null)
      return false;
    Node slow = head, fast = head;
    while (fast != null && fast.next != null) {
      slow = slow.next;
      fast = fast.next.next;
      if (slow == fast)
        return true;
    }
    return false;
  }

  public int getNthFromLast(int data) {
    if (head == null || data <= 0)
      return -1;
    Node first = head;
    Node second = head;
    for (int i = 0; i < data; i++) {
      first = first.next;
      if (first == null && i < data - 1)
        return -1;
    }
    while (first != null) {
      first = first.next;
      second = second.next;
    }
    return second.data;
  }

  public void insertAt(int index, int data) {
    if (index > size || index < 0)
      return;
    if (index == 0) {
      addFirst(data);
      return;
    }
    if (index == size) {
      addLast(data);
      return;
    }
    Node n = new Node(data);
    Node current = head;
    int i = 1;
    while (i < index - 1 && current != null) {
      current = current.next;
      i++;
    }
    n.next = current.next;
    current.next = n;
    size++;
  }

  public int get(int index) {
    if (isEmpty() || index >= size || index < 0)
      return -1;
    if (index == 0)
      return head.data;
    Node current = head;
    for (int i = 1; i <= index && current != null; i++) {
      current = current.next;
    }
    return current.data;
  }

  public int set(int index, int data) {
    if (isEmpty() || index >= size || index < 0)
      return -1;
    if (index == 0) {
      int old = head.data;
      head.data = data;
      return old;
    }
    Node current = head;
    for (int i = 1; i <= index && current != null; i++)
      current = current.next;
    int old = current.data;
    current.data = data;
    return old;
  }

  public int indexOf(int data) {
    if (isEmpty())
      return -1;
    if (head.data == data)
      return 0;
    Node current = head.next;
    int i = 1;
    while (current != null) {
      if (current.data == data)
        return i;
      current = current.next;
      i++;
    }
    return -1;
  }

  public void clear() {
    head = null;
    size = 0;
  }

  public void deleteAt(int index) {
    if (isEmpty() || index >= size || index < 0)
      return;
    if (index == 0) {
      deleteFirst();
      return;
    }
    Node current = head;
    for (int i = 0; i < index - 1 && current != null; i++) {
      current = current.next;
    }
    current.next = current.next.next;
    size--;
  }

  public void removeDuplicatesSorted() {
    if (isEmpty())
      return;
    if (head.next == null)
      return;
    Node current = head;
    while (current.next != null) {
      if (current.data == current.next.data) {
        current.next = current.next.next;
        size--;
        continue;
      }
      current = current.next;
    }
  }

  public static SinglyLinkedList mergeSorted(SinglyLinkedList list1, SinglyLinkedList list2) {
    SinglyLinkedList result = new SinglyLinkedList();
    Node p1 = list1.head;
    Node p2 = list2.head;
    while (p1 != null && p2 != null) {
      if (p1.data <= p2.data) {
        result.addLast(p1.data);
        p1 = p1.next;

      } else {
        result.addLast(p2.data);
        p2 = p2.next;
      }
    }
    while (p1 != null) {
      result.addLast(p1.data);
      p1 = p1.next;
    }
    while (p2 != null) {
      result.addLast(p2.data);
      p2 = p2.next;
    }
    return result;
  }

  public static int findIntersection(SinglyLinkedList list1, SinglyLinkedList list2) {
    if (list1.size <= 0 || list2.size <= 0)
      return -1;
    if (list1.head == list2.head)
      return list1.head.data;
    Node p1 = list1.head;
    Node p2 = list2.head;
    if (list1.size < list2.size) {
      for (int i = 0; i < Math.abs(list1.size - list2.size); i++) {
        p2 = p2.next;
      }
    } else {

      for (int i = 0; i < Math.abs(list1.size - list2.size); i++) {
        p1 = p1.next;
      }
    }
    while (p1 != null && p2 != null) {
      if (p1 == p2)
        return p1.data;
      p1 = p1.next;
      p2 = p2.next;
    }
    return -1;
  }
}
