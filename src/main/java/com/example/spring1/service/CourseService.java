package com.example.spring1.service;

import com.example.spring1.DTO.Course.GetAllCourseResponse;
import com.example.spring1.DTO.Update.UpdateCourseRequest;
import com.example.spring1.entity.*;
import com.example.spring1.repo.CourseRepo;
import com.example.spring1.util.AuthUtil;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;

@Service
@RequiredArgsConstructor
public class CourseService {
    private final CourseRepo courseRepo;
    private final AuthUtil authUtil;

    public List<GetAllCourseResponse> getAllCourses() {
        return courseRepo.findAll().stream()
                .map(course -> new GetAllCourseResponse(
                        course.getId(),
                        course.getName(),
                        course.getDescription(),
                        course.getThumbnail(),
                        course.getCreatedBy() != null ? course.getCreatedBy().getId() : null,
                        course.getLessons() != null ? course.getLessons().stream().map(Lesson::getId).toList() : List.of(),
                        course.getReviews() != null ? course.getReviews().stream().map(Review::getId).toList() : List.of(),
                        course.getEnrollments() != null ? course.getEnrollments().stream().map(Enrollment::getId).toList() : List.of(),
                        course.getCreatedAt(),
                        course.getUpdatedAt()
                ))
                .toList();
    }


    public Optional<Course> findById(Long courseId){
        return courseRepo.findById(courseId);
    }

    public Course updateCourse(UpdateCourseRequest updateCourseRequest) {
        // 1. Find course by ID
        Course course = courseRepo.findById(updateCourseRequest.getCourseId())
                .orElseThrow(() -> new RuntimeException("Course not found with id " + updateCourseRequest.getCourseId()));

        // 2. Get currently logged-in user
        User currentUser = authUtil.getCurrentUser();

        // 3. Check if current user is the creator
        if (!course.getCreatedBy().getId().equals(currentUser.getId())) {
            throw new RuntimeException("You are not authorized to update this course");
        }

        // 4. Update fields
        course.setName(updateCourseRequest.getName());
        course.setDescription(updateCourseRequest.getDescription());
        course.setThumbnail(updateCourseRequest.getThumbnail());

        // 5. Save and return
        return courseRepo.save(course);
    }

}
