//Priority Queue class

public class Queue {

    int size;
    Task[] a;

    Queue(int cap){
        a=new Task[cap];
    }

    public void insert(Task task){
        if(size==a.length){
            resize();
        }

        a[size]=task;
        size++;
    }

    public Task getImpTask(){
        if(size==0){
            throw new IllegalStateException("Queue is Empty!");
        }

        int bestIndex=0;

        for(int i=0; i<size; i++){
            if(compare(a[i],a[bestIndex])<0){
                bestIndex=i;
            }
        }
        Task bestTask=a[bestIndex];

        for(int i=bestIndex; i<size-1;i++){
            a[i]=a[i+1];
        }

        a[size-1]=null;
        size--;
        return bestTask;
    }

    public Task peek(){
        if(size==0){
            throw new IllegalStateException("Queue is empty");
        }

        int bestIndex=0;

        for (int i=0; i<size; i++){
            if(compare(a[i],a[bestIndex])<0){
                bestIndex=i;
            }
        }

       return a[bestIndex];

    }

    public void removeById(String taskId){
        for(int i=0; i<size; i++){
            if(a[i].getTaskId().equals(taskId)){
                for(int j=i; j<size-1; j++){
                    a[j]=a[j+1];
                }
                a[size-1]=null;
                size--;
                return;

            }
        }
    }

    public boolean isEmpty(){
        if(size==0){
            return true;
        }
        return false;
    }


    public int priorityValue(String priority){
        switch(priority.toLowerCase()){
            case "high": return 1;
            case "medium": return 2;
            case "low": return 3;
            default: return 4;

        }
    }

    public int compare(Task t1, Task t2){
        int p1= priorityValue(t1.getPriority());
        int p2= priorityValue(t2.getPriority());

        if(p1<p2){
            return -1;
        }
        else if(p2<p1){
            return 1;
        }
        else {
            return t1.getDueDate().compareTo(t2.getDueDate());
        }
    }





    public void resize(){
        Task[] temp=a;
        a=new Task[size*2];
        System.arraycopy(temp,0,a,0,size);

    }

}
