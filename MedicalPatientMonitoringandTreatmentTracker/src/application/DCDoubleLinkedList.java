package application;

import java.util.Iterator;

public class DCDoubleLinkedList<T extends Comparable<T>> implements Iterable<T> {

	private Node dummy = new Node(null);
	private Node head = dummy;

	public DCDoubleLinkedList() {

		dummy.setNext(dummy);
		dummy.setPrev(dummy);
	}

	public void addFirst(T data) {// we have two cases in adding

		Node newNode = new Node(data);

		if (dummy.getNext() == dummy) { // first if the list is empty (it just containg the dummy node ) so we need to
										// be curful when changing pointer espcaily it is curcular list

			newNode.setPrev(dummy);

			newNode.setNext(dummy);

			dummy.setNext(newNode);

			dummy.setPrev(newNode);

		} else { // else treat it like double linked list

			newNode.setNext(dummy.getNext());//
			newNode.setPrev(dummy);

			dummy.getNext().setPrev(newNode);

			dummy.setNext(newNode);
		}

	}

	public void print() {
		System.out.print(" head <-> dummy <-> ");
		Node current = dummy.getNext();
		while (current != dummy) {
			System.out.print(current.getData() + " <-> ");
			current = current.getNext();

		}

	}

	public void printreverse() { // print reverse to check every pointer is refere in right way from the back
		// فائدة كمان مرة للسيركيولار اذا بدي اطبع ريفير خلص بمشي من اول نود و بضل احرك
		// البريفياس هيك فعالية احسن بالكود
		Node current = dummy.getPrev();
		while (current != dummy) {

			System.out.print(current.getData() + " ");
			current = current.getPrev();

		}

	}

	public boolean delete(T data) {
		Node current = dummy.getNext();

		if (current == dummy) { // if the list is empty
			System.out.println(" اول نود ");
			return false;
		}
		while (current != dummy) {// هان انا علقت
									// في الدبل سيركيولار لينكد ليست حالات الحذف بتقل يعني بلزمش افحص اخر نود و اقعد
									// اغير في البوينتر تبعونها يعني خلص دامها سيركيولا بكفيه اغير تو بوينتر
									// الخارجيات يعني اذا بدي احف نود ما بخلي اشي ياشر عليها و خلص بتروح للكاربيج
			if (current.getData().equals(data)) {
				current.getPrev().setNext(current.getNext());
				current.getNext().setPrev(current.getPrev());
				return true;

			}

			current = current.getNext();

		}

		return false;
	}

	public boolean search(T data) { // عملية البحث و بدي اخليها توخذ اقل تايم ممكن ف بدي من الاول ادخل عليها القيم
									// يلي بدي ياها سورتد عللى اساس تلاقي القيم في best case
		Node current = dummy.getNext();
		while (current != dummy) {// عشان يعمل للترتمينت و الميديكشين ماتش المفروض اعمل سيرتش تمام بس عشانن قبل
									// كنت كانتب طول ما الكارينت نيكست لا يساوي دامي ما كان يوصل اخر نود
									// هيهههههههههههههههههههههههههههههههاااااااااااااااااا زببببببطت
			if (current.getData().equals(data)) {
				return true;
			}
			current = current.getNext();

		}
		return false;

	}

	public void insertSorted(T data) {
		Node newNode = new Node(data);
		if (dummy.getNext() == dummy) { // ها معناه الليست فاضية و بضيف عليها القيمة يلي انا دخلتها و بناء عليها انا
										// ببلش اقارن
			newNode.setPrev(dummy);
			newNode.setNext(dummy);
			dummy.setNext(newNode);

			dummy.setPrev(newNode);

			return;
		}

		Node current = dummy.getNext();

		while (current != dummy && current.getData().compareTo(data) < 0) {// و لانها سيركيولار بتعامل مع حالات الانسيرت
																			// بالاول و بالاخر و الوسط بنفس الاش و هاد
																			// بخفف علي كثير اني احط كةنديشن if statment
			current = current.getNext();

		}
		// زبطت بعد طلوع الروح الفكرة : اول اشي لانها سيركيولار اختصرت علي كثير اضافات
		// add first add last and add between ف يلي بده يصير بجمعهم كلهم ب خطوة
		// اذا بطلع الكارينت اصغر من الداتا يلي دخلت بخليه يمشي خطوة و بضيف الداتا يلي
		// دخلت قبل الكارينت بعد ما حركته طبعا

		newNode.setNext(current);
		newNode.setPrev(current.getPrev());
		current.getPrev().setNext(newNode);
		current.setPrev(newNode);

	}

	private class DCDoubleLinkedListIterator implements Iterator<T> {
		private Node<T> current = dummy.getNext();// ببلش من اول نود فعليا فيها داتا

		@Override
		public boolean hasNext() { // لاني بتعامل مع دبل دامي سيركيولار التنفيذ تبع هاي الميثود بختلف يعني اذا وصل
									// النيكست للدامي فعليا هو خلث كل الليست و رجع للاول
			// TODO Auto-generated method stub

			return current != dummy;
		}

		@Override
		public T next() { // يوم انا بمشي نسكت مش بس بدي امشي على النود بدي اضمن كمان انو الداتا برضو مشت
							// معي و اضمن ريتيرن داتا صحيح
			// TODO Auto-generated method stub
			T t = current.getData();
			current = current.getNext();
			return t;
		}

	}

	public String toString() {
		StringBuilder printer = new StringBuilder("[");
		Node<T> current = head.getNext();

		while (current != head) {
			printer.append(current.getData().toString());

			if (current.getNext() != head) {
				printer.append(","); /// يقطع شرك هيها
			}
			current = current.getNext();
		}
		printer.append("]");
		return printer.toString();
	}

	public boolean isEmpty() {
		if (dummy.getNext() == dummy && dummy.getPrev() == dummy) {
			return true;

		}
		return false;

	}

	@Override
	public Iterator<T> iterator() {
		// TODO Auto-generated method stub
		return new DCDoubleLinkedListIterator();
	}
}
