
package com.bugtracking.web.service;

import com.bugtracking.web.model.Bug;
import com.bugtracking.web.repository.BugRepository;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class BugService {

    private final BugRepository bugRepository;

    public BugService(BugRepository bugRepository) {
        this.bugRepository = bugRepository;
    }

    public List<Bug> getAllBugs() {
        return bugRepository.findAll();
    }

    public Bug addBug(Bug bug) {
        return bugRepository.save(bug);
    }

    public void deleteBug(Integer id) {
        bugRepository.deleteById(id);
    }


    public Bug getBugById(Integer id) {
        return bugRepository.findById(id)
            .orElseThrow(() -> new RuntimeException("Bug not found"));
    }

    public Bug updateBug(Bug bug) {
        return bugRepository.save(bug);
    }


    public List<Bug> searchBugs(String title) {
        return bugRepository.findByTitleContainingIgnoreCase(title);
    }


    public List<Bug> filterBugs(String severity, String status) {
        return bugRepository.filterBugs(severity, status);
    }


    public long getTotalBugs() {
        return bugRepository.count();
    }

    public long getOpenBugs() {
        return bugRepository.countByStatus("Open");
    }

    public long getInProgressBugs() {
        return bugRepository.countByStatus("In Progress");
    }

    public long getResolvedBugs() {
        return bugRepository.countByStatus("Resolved");
    }

}
