package org.example.project_base_spring_mvc.controller;

import jakarta.validation.Valid;
import org.example.project_base_spring_mvc.model.TaskItem;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.validation.BindingResult;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.ModelAttribute;
import org.springframework.web.bind.annotation.PostMapping;

import java.time.LocalDate;
import java.util.ArrayList;
import java.util.List;
import java.util.UUID;

@Controller
public class TaskController {
    private final List<TaskItem> taskList = new ArrayList<>();

    public TaskController(){
        taskList.add(
                new TaskItem(
                        "001",
                        "Làm bài tập Spring MVC",
                        LocalDate.now().plusDays(3),
                        "HIGH"
                )
        );
        taskList.add(
                new TaskItem(
                        "T002",
                        "Hoàn thành báo cáo",
                        LocalDate.now().plusDays(5),
                        "MEDIUM"
                )
        );

        taskList.add(
                new TaskItem(
                        "T003",
                        "Ôn tập Validation",
                        LocalDate.now().plusDays(2),
                        "LOW"
                )
        );
    }

    // hiển thị danh sách
    @GetMapping("/tasks")
    public String showTask(Model model){
        model.addAttribute("tasks",taskList);
        return "task-list";
    }
    // xử lí submit form
    @GetMapping("/tasks/add")
    public String showForm(Model model){
        model.addAttribute("taskItem",new TaskItem());
        return "task-form";
    }
    // XỬ LÝ SUBMIT FORM
    @PostMapping("/tasks/save")
    public String saveTask(
            @Valid @ModelAttribute("taskItem") TaskItem taskItem,
            BindingResult result
    ) {

        // NẾU VALIDATION LỖI
        if (result.hasErrors()) {
            return "task-form";
        }

        // GÁN ID TỰ ĐỘNG
        taskItem.setId(UUID.randomUUID().toString());

        // THÊM VÀO DANH SÁCH
        taskList.add(taskItem);

        // REDIRECT TRÁNH DUPLICATE KHI F5
        return "redirect:/tasks";
    }
}
