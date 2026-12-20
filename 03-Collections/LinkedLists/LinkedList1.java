package LinkedLists;

import java.util.*;

public class LinkedList1 {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		LinkedList<String> playlist = new LinkedList<>();
		System.out.println(playlist);
		playlist.addFirst("dheera dheera ");
		System.out.println(playlist);
		playlist.addFirst("MANOHARI ");
		playlist.addLast("pacha bottu");
		System.out.println(playlist);
		playlist.addFirst("NAMASTE from DC");
		System.out.println(playlist);
		playlist.removeFirst();
		
		System.out.println(playlist);
	}

}
