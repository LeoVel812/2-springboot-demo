package com.springboot.lv;

import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import java.util.List;

@RestController
public class CourseController {

    @RequestMapping("/courses")
    public List<Course> retrieveAllCourses() {
        return List.of(
                new Course(1, "Learn AWS", "AWS author"),
                new Course(2, "Learn DevOps", "DevOps author"),
                new Course(3, "Learn Azure", "Azure author"),
                new Course(4, "Learn GCP", "gcp author")
        );
    }

}
