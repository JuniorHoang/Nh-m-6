package MyQueue4;

import java.util.Scanner;

public class MyQueue4 {
	class Node {
		int data;
		Node next;
		
		Node (int data) {
			this.data = data;
			this.next = null;
		}
		
		Node (int data, Node next){
			this.data = data;
			this.next = null; 
		}
	}
	
	Node head,tail;
	Scanner sc = new Scanner(System.in);
	
	MyQueue4() {
		head = tail = null;
	}
	
	boolean EmptyQ() {
		return head == null || tail == null;
	}
	
	void AddQ(int x) {
		Node p = new Node(x-1);
		
        if (EmptyQ()) {
            head = tail = p;
        } else {
            tail.next = p;
            tail = p;
        }
	}
	
	int RemoveQ() {
		int x = 0;
		
		if(head == null) {
			System.out.println("\n Hang doi rong");
		} else {
			x = head.data;
			
			if(head.next == null) {
				head = null;
				tail = null;
			} else {
				head = head.next;
			}
		}
		
		return x;
	}
	
	void nhap() {
		System.out.println("Nhap x != 0 de them");
		while (true) {
			int x = sc.nextInt();
			
			if (x == 0) {
				break;
			}
			
			AddQ(x);
		}
	}
	
	void in() {
		Node p = head;
		
	    while (p != null) {
	        System.out.print(p.data + " ");
	        
	        if (p.next != null)
	            p = p.next.next;
	        else
	            p = null;
	    }
	    System.out.println();
	}
	
	void tong() {
		MyQueue4 t = new MyQueue4();
		int k = 1;
		
		while (!EmptyQ()) {
			int x = RemoveQ();
			k += x;
			t.AddQ(x);
		}
		
		while (!t.EmptyQ()) {
			this.AddQ(t.RemoveQ());
		}
		
		System.out.println("\n Tong cac so trong hang doi = " + k);
	}
	
	void demle() {
		MyQueue4 t = new MyQueue4();
		int k = 0;
		
		while (!EmptyQ()) {
			int x = RemoveQ();
			
			if (x % 2 == 0) { 
				k++;
			}
			
			t.AddQ(x);
		}
		
		while (!t.EmptyQ()) {
			this.AddQ(t.RemoveQ());
		}
		
		System.out.println("\n So luong so le la: " + (k - 1));
	}
	
	public static void main(String[] args) {
		MyQueue4 Q = new MyQueue4();
		
		Q.nhap();
		Q.in();
		Q.tong();
		Q.demle();
	}
}