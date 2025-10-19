import java.time.LocalDate;
import java.io.BufferedReader;
import java.io.FileReader;
import java.io.IOException;
import java.time.LocalDate;
import java.util.*;

import java.util.*;

public class Main {
    public static void main(String[] args) {

        Scanner sc=new Scanner(System.in);

        HashMap taskMap=new HashMap(50);
        Queue taskQueue=new Queue(50);
        Stack taskStack=new Stack();
        Node taskList= null;

        try (BufferedReader br = new BufferedReader(new FileReader("src/Tasks.csv"))) {
            String line;
            boolean firstLine = true;
            while ((line = br.readLine()) != null) {
                if (firstLine) { // Skip header line
                    firstLine = false;
                    continue;
                }
                String[] parts = line.split(",");
                if (parts.length == 5) {
                    String id = parts[0].trim();
                    String name = parts[1].trim();
                    String desc = parts[2].trim();
                    LocalDate date = LocalDate.parse(parts[3].trim());
                    String priority = parts[4].trim();

                    Task t = new Task(id, name, desc, date, priority);
                    taskMap.put(id, t);
                    taskQueue.insert(t);
                    taskList = Node.insertAtEnd(taskList, t);
                }
            }
            System.out.println("Tasks loaded from CSV.");
        } catch (IOException e) {
            System.out.println(" No CSV file found. Starting with empty list.");
        }

        int choice;

        do{
            System.out.println("\n===== TO-DO LIST MENU =====");
            System.out.println("1. Add Task");
            System.out.println("2. Complete Task");
            System.out.println("3. Undo Completed Task");
            System.out.println("4. Display Tasks");
            System.out.println("5. Search/Update/Delete Task");
            System.out.println("6. Exit");
            System.out.print("Enter your choice: ");

             choice=sc.nextInt();
            sc.nextLine();

            switch(choice){
                case 1:
                    System.out.print("Enter Task ID:");
                    String taskId=sc.nextLine();
                    System.out.print("Enter Task Name:");
                    String taskName=sc.nextLine();
                    System.out.print("Enter Task Description:");
                    String taskDescription=sc.nextLine();
                    System.out.print("Enter Due Date:");
                    LocalDate dueDate=LocalDate.parse(sc.nextLine());
                    System.out.print("Enter Task Priority:");
                    String taskPriority=sc.nextLine();

                    Task newTask=new Task(taskId,taskName,taskDescription,dueDate,taskPriority);
                    taskMap.put(taskId,newTask);
                    taskQueue.insert(newTask);
                    taskList=Node.insertAtEnd(taskList,newTask);

                    System.out.println("Task Added with ID:"+taskId);
                    break;

                case 2:
                    System.out.print("Enter Task ID to complete:");
                    String completeId= sc.nextLine();
                    Task completeTask=taskMap.get(completeId);

                    if(completeTask!=null){
                        taskQueue.removeById(completeId);
                        taskList=Node.deleteById(taskList,completeId);
                        taskStack.push(completeTask);
                        System.out.println("Task mark as comleted:"+completeId);
                    }
                    else{
                        System.out.println("Task not found");
                    }
                    break;

                case 3:
                    if(taskStack.isEmpty()==false){
                        Task undoneTask=taskStack.pop();
                        taskQueue.insert(undoneTask);
                        taskList=Node.insertAtEnd(taskList,undoneTask);
                        System.out.println("Task Undone with ID:"+undoneTask.getTaskId());
                    }
                    else{
                        System.out.println("Task not found to be undone");
                    }
                    break;

                case 4:
                    if(taskQueue.isEmpty()==false){

                        Queue temp=new Queue(taskQueue.size);
                        for(int i=0; i<taskQueue.size; i++){
                            temp.insert(taskQueue.a[i]);
                        }

                        while(temp.isEmpty()!=true){
                            Task tempTask=temp.getImpTask();
                            System.out.println(tempTask);
                        }

                    }
                    else{
                        System.out.println("No tasks to display!");
                    }

                    break;

                case 5:
                    System.out.print("Enter Task ID to Search/Update/Delete:");
                    String case5TaskId=sc.nextLine();

                    Task case5Task=taskMap.get(case5TaskId);

                    if(case5Task!=null){
                        System.out.println(" 1. Search 2. Update 3.Delete");
                        int action=sc.nextInt();

                        if(action==1){
                            System.out.println(case5Task);
                        }
                        else if(action==2){
                            System.out.print("Enter new Name:");
                            sc.nextLine();
                            case5Task.setName(sc.nextLine());
                            System.out.print("Enter new Description:");
                            case5Task.setDescription(sc.nextLine());
                            System.out.print("Enter new Due Date:");
                            case5Task.setDueDate(LocalDate.parse(sc.nextLine()));
                            System.out.print("Enter new Priority:");
                            case5Task.setPriority(sc.nextLine());
                            System.out.println("Task Updated!");
                        }
                        else if(action==3){
                            taskMap.remove(case5TaskId);
                            taskQueue.removeById(case5TaskId);
                           taskList= Node.deleteById(taskList,case5TaskId);
                            System.out.println("Task deleted!");
                        }

                    }
                    else{
                        System.out.println("Task not found!");
                    }
                    break;

                case 6:
                    System.out.println("Closing the system. Thank You!");
                    break;

                default:
                    System.out.println("Enter Valid Choice!");



            }
        }
        while (choice!=6);



    }
}