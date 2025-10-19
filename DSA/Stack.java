public class Stack {

    int size;
    Node top;

    public void push(Task task){
        top=new Node(task, top);
        size++;
    }

    public Task pop(){
        if(size==0){
            throw new IllegalStateException("Stack empty");
        }

        Task oldTop= top.task;
        top=top.next;
        size--;
        return oldTop;
    }

    public Task peek(){
        if(top==null){
            throw new IllegalStateException("Stack empty");
        }
        return top.task;
    }

    public boolean isEmpty(){
        if(size==0){
            return true;
        }
        return false;
    }

    public void display(){
        Node p=top;

        while(p!=null){
            System.out.println(p.task);
            p=p.next;
        }
    }






}
