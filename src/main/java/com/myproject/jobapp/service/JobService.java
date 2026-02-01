package com.myproject.jobapp.service;

import com.myproject.jobapp.model.JobPost;
import com.myproject.jobapp.repo.JobRepo;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class JobService {
    @Autowired
    private JobRepo repo;

    //method to return all JobPost
    public List<JobPost> returnAllJobPosts(){
        return repo.returnAllJobPosts();
    }

    //method to add jobPost
    public void addJobPost(JobPost jobPost) {
        repo.addJobPost(jobPost);
    }
}
