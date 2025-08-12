package Dsa;

public class LinkedListImpln {
	
	Node head,tail;
	
	void insert(int ele)
	{
	
	Node n = new Node(ele);  
	
	if(head==null)
	{
		head=n;
		tail = n;  
	}
	
	else       
	{
		tail.next = n;
		tail=n;
	}
//	System.out.println(ele+" had been inserted inside linkedlist..!!");      
	}
	
	
	
//    // implementation of displaying the linkedlist
    public void displayLL(){
        Node current = head;    
      
        if(head==null)
        {
        	System.out.println("Linked-List is Empty");
        }
        else {
 
        while(current != null){
            System.out.print(current.data + "->");
            current = current.next;
        }
    }
    }
        
        void deleteNode(int position)
        {
//        	LinkedList is empty
        	if(head==null)
        	{
        		return;  
        	}
            Node temp = head;
//          deletion is in the beginning of the node

          if (position == 0)
          {
               head = temp.next;
               return;
          }

//          deletion is not in the beginning of the node

          for (int i=0;temp!=null&&i<position-1;i++)
          {
              temp = temp.next;
          }

          if (temp == null && temp.next == null)
          {
              return;
          }
          temp.next=temp.next.next;
        	
        }
        
    }

