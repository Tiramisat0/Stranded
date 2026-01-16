class List {
	private Node head;
	private Node foot;

	class Node {
		Bullet info;
		Node next;
		Node prev;

		Node(Bullet i, Node n, Node m) {
			info = i;
			next = n;
			prev = m;
		}
	}

	public void addAtFront(Bullet item) {
		head = foot = new Node(item, head, null);
	}

	public void addAtBack(Bullet item) {
		if (isEmpty()) {
			head = foot = new Node(item, head, null);
		} else {
			foot = foot.next = new Node(item, null, foot);
		}
	}

	public void deleteFirst() {
		if (isEmpty()) {
			System.out.println("Cannot delete first, list is empty");
		} else {
			head = head.next;
		}
	}

	public void deleteLast() {
		if (isEmpty()) {
			System.out.println("Cannot delete last, list is empty");
		} else {
			foot = foot.prev;
		}
	}

	public void deleteList() {
		head = null;
	}

	public void deleteItem() {
		Node current = head;
		Node previous = null;
		boolean located = false;

		while (!located && current != null) {
			if (current.info.getHitEdge() || current.info.getDestroy()) {
				located = true;
			} else {
				previous = current;
				current = current.next;
			}
		}

		if (located) {
			if (current == head) {
				head = head.next;
			} else {
				previous.next = current.next;
			}
		}
	}

	public boolean isEmpty() {
		if (head == null) {
			return true;
		} else {
			return false;
		}
	}

	public Bullet[] getBullets() {
		int index = 0;
		Node current = head;

		while (current != null) {
			index++;
			current = current.next;
		}

		Bullet[] bulletArray = new Bullet[index];

		current = head;

		for (int i = 0; i < index; i++) {
			bulletArray[i] = current.info;
			current = current.next;
		}
		return bulletArray;
	}
}
