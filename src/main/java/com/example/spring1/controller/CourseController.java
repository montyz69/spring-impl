package com.example.spring1.controller;

import com.example.spring1.DTO.Course.GetAllCourseResponse;
import com.example.spring1.DTO.Update.UpdateCourseRequest;
import com.example.spring1.DTO.Update.UpdateCourseResponse;
import com.example.spring1.entity.Course;
import com.example.spring1.entity.User;
import com.example.spring1.service.CourseService;
import com.example.spring1.util.AuthUtil;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.Optional;

@RestController
@RequestMapping("/api/courses")
@RequiredArgsConstructor
public class CourseController {

    private final CourseService courseService;
    private final AuthUtil authUtil;

    @GetMapping
    public ResponseEntity<List<GetAllCourseResponse>> getAllCourses(){
        List<GetAllCourseResponse> list = courseService.getAllCourses();
        return new ResponseEntity<>(list,HttpStatus.OK);
    }

    @GetMapping("{id}")
    public ResponseEntity<Optional<Course>> getCourseById(@PathVariable Long id) {
        return new ResponseEntity<>(courseService.findById(id),HttpStatus.OK);
    }

    @PutMapping
    public ResponseEntity<UpdateCourseResponse> updateCourse(
                                               @RequestBody UpdateCourseRequest updateCourseRequest){
        courseService.updateCourse(updateCourseRequest);
        UpdateCourseResponse updateCourseResponse = new UpdateCourseResponse();
        updateCourseResponse.setMessage(
                "Course Number " + updateCourseRequest.getCourseId() + " Updated Successfully"
        );
        updateCourseResponse.setCourseId(updateCourseRequest.getCourseId());
        updateCourseResponse.setName(updateCourseRequest.getName());
        updateCourseResponse.setDescription(updateCourseRequest.getDescription());
        updateCourseResponse.setThumbnail(updateCourseRequest.getThumbnail());

        return new ResponseEntity<>(updateCourseResponse,HttpStatus.CREATED);
    }




}
