package com.example.spring1.service;
import com.example.spring1.DTO.CreateCourseRequest;
import com.example.spring1.DTO.Exception.DuplicateCourseException;
import com.example.spring1.entity.Course;
import com.example.spring1.entity.User;
import com.example.spring1.repo.CourseRepo;
import com.example.spring1.util.AuthUtil;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

@Service
@RequiredArgsConstructor
public class AdminService {
    private final CourseRepo courseRepo;
    private final AuthUtil authUtil;

    public Course createCourse(CreateCourseRequest course) throws Exception {

            if (courseRepo.findByName(course.getName()).isPresent()) {
                throw new DuplicateCourseException("Course with name '" + course.getName() + "' already exists!");
            }

            User currentUser = authUtil.getCurrentUser();
            Course createCourse = new Course();
            createCourse.setName(course.getName());
            createCourse.setDescription(course.getDescription());
            createCourse.setThumbnail(course.getThumbnail());
            createCourse.setCreatedBy(currentUser);
            return courseRepo.save(createCourse);

    }

}


