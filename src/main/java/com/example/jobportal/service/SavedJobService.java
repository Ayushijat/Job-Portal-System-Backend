
package com.example.jobportal.service;

import com.example.jobportal.model.SavedJob;

import java.util.List;

public interface SavedJobService {

    SavedJob saveJob(String jobId, String userEmail);

    List<SavedJob> getSavedJobs(String userEmail);

    void removeSavedJob(String jobId, String userEmail);
}
