package service;

import model.Task;
//import model.Priority;
import dao.TaskDAO;
import java.util.*;

public class TaskService {
    private TaskDAO taskDAO;

    public TaskService() {
        this.taskDAO = new TaskDAO();
    }

    public void createTask(Task task) {
        try {
            taskDAO.addTask(task);
        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    public void markComplete(int id) {
        try {
            List<Task> tasks = taskDAO.getAllTasks();
            for (Task t : tasks) {
                if (t.getId() == id) {
                    t.markComplete();
                    taskDAO.updateTask(t);
                    break;
                }
            }
        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    public List<Task> getTasks() {
        try {
            return taskDAO.getAllTasks();
        } catch (Exception e) {
            e.printStackTrace();
            return new ArrayList<>();
        }
    }

    public void deleteTask(int id) {
        try {
            taskDAO.deleteTask(id);
        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    public void updateTask(Task task) {
        try {
            taskDAO.updateTask(task);
        } catch (Exception e) {
            e.printStackTrace();
        }
    }
}

/*package service;

import model.Task;
import model.Priority;
import java.util.*;

public class TaskService {
    private List<Task> tasks = new ArrayList<>();

    public void createTask(Task task) {
        tasks.add(task);
    }

    public void markComplete(int id) {
        for (Task t : tasks) {
            if (t.getId() == id) {
                t.markComplete();
                break;
            }
        }
    }

    public List<Task> getTasks() {
        return tasks;
    }

    public void deleteTask(int id) {
        tasks.removeIf(t -> t.getId() == id);
    }

    public void updateTask(int id, String name, Priority priority) {
        for (Task t : tasks) {
            if (t.getId() == id) {
                t.setName(name);
                t.setPriority(priority);
            }
        }
    }
}
*/