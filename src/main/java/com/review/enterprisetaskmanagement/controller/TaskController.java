package com.review.enterprisetaskmanagement.controller;

import com.review.enterprisetaskmanagement.dto.response.ResponseDTO;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;

@Controller
@RequestMapping("/api")
public class TaskController {

//    @GetMapping("/tasks")
//    public ResponseEntity<ResponseDTO> getTasks(){
////        ResponseDTO response=taskService;
//        return ResponseEntity.status(HttpStatus.OK).body(response);
//    }
}
