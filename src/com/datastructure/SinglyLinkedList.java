package com.datastructure;

import java.awt.HeadlessException;

public class SinglyLinkedList {

	private ListNode head;

	public void display() {
		
		ListNode current=head;
		while(current!=null) {
			System.out.println(current.data);
			current=current.next;
		}
		//System.out.println("null");
	}
	
	public static void main(String[] args) {
		// TODO Auto-generated method stub
		
		SinglyLinkedList linkedList=new SinglyLinkedList();
		linkedList.head=new ListNode(10);	
		ListNode second=new ListNode(1);
		ListNode third=new ListNode(20);
		ListNode fourth=new ListNode(50);
		linkedList.display();
		
		linkedList.head.next=second;
		second.next=third;
		third.next=fourth;
		fourth.next=null;
		System.out.println(linkedList);

	}

}
