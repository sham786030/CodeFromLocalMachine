package com.datastructure;

class ListNode<E> {
    ListNode<E> next;
    E data;

    public ListNode(E value) {
        data = value;
        next = null;
    }

    public ListNode(E value, ListNode<E> n) {
        data = value;
        next = n;
    }

   
	public void setNext(ListNode<E> n) {
        next = n;
    }
	

}