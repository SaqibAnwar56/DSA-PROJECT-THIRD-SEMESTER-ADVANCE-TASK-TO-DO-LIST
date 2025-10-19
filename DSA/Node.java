public class Node {
    Task task;
    Node next;

    Node(Task task){
        this.task=task;
        this.next=null;
    }

    Node(Task task, Node next){
        this.task=task;
        this.next=next;
    }

    public static Node insertAtEnd(Node head, Task task){
       Node newNode=new Node(task);
       if(head==null){
           head=newNode;
           return head;
       }
       Node p=head;

       while(p.next!=null){
           p=p.next;
       }
       p.next=newNode;
       return head;
    }

    public static Node insertAtBeginning(Node head, Task task){
        Node newNode=new Node(task);
        if(head==null){
            head=newNode;
            return head;
        }

        newNode.next=head;
        return newNode;

    }

   public Task searchById(Node head, String id){
        if(head==null){
            throw new IllegalStateException("List  is empty!");
        }
        Node p=head;

        while(p!=null){
          if(p.task.getTaskId().equalsIgnoreCase(id)){
              return p.task;
          }
          p=p.next;
        }

        return null;
   }

    public static Node deleteById(Node head, String id){
        if(head==null){
            throw new IllegalStateException("List  is empty!");
        }
        if(head.task.getTaskId().equalsIgnoreCase(id)){
            return head.next;
        }

        Node p=head;

       while(p.next!=null){
           if(p.next.task.getTaskId().equalsIgnoreCase(id)){
               p.next=p.next.next;
               return head;
           }
           p=p.next;
       }

       return head;
    }

    public void display(Node head){
        Node p=head;
        while(p!=null){
            System.out.println(p.task+"->");
            p=p.next;
        }
        System.out.println("Null");
    }




}
