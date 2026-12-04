import by.edu.example.taskmanager.service.TaskService;
import by.edu.example.taskmanager.model.*;
import by.edu.example.taskmanager.exception.*;
public class Smoke {
 public static void main(String[] args) {
  var s=new TaskService(); var a=s.create(" Test ",null); assert a.id()==1 && a.title().equals("Test") && a.description().isEmpty() && a.priority()==TaskPriority.NORMAL;
  System.out.println("PASS: create/default/normalization");
  var b=s.create("High","",TaskPriority.HIGH); assert s.findByPriority(TaskPriority.HIGH).equals(java.util.List.of(b)); System.out.println("PASS: filter");
  assert s.changeStatus(b.id(),TaskStatus.DONE).priority()==TaskPriority.HIGH; assert s.changePriority(b.id(),TaskPriority.LOW).status()==TaskStatus.DONE; System.out.println("PASS: status/priority");
  s.delete(b.id()); try {s.findById(b.id()); throw new AssertionError();} catch(TaskNotFoundException e) {} System.out.println("PASS: delete/not found");
  try {s.create("  ","");throw new AssertionError();} catch(IllegalArgumentException e) {} System.out.println("PASS: blank title");
 }
}
