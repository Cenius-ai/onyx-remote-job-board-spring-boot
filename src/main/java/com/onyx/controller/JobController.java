package com.onyx.controller;

import com.onyx.model.Job;
import com.onyx.service.JobService;
import org.springframework.data.domain.Page;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestParam;

import java.util.List;

@Controller
public class JobController {

    private final JobService jobService;

    public JobController(JobService jobService) {
        this.jobService = jobService;
    }

    @GetMapping("/")
    public String index() {
        return "redirect:/jobs";
    }

    @GetMapping("/jobs")
    public String list(@RequestParam(required = false) String search,
                       @RequestParam(required = false) String skill,
                       @RequestParam(required = false) Boolean remoteOnly,
                       @RequestParam(defaultValue = "0") int page,
                       Model model) {

        int pageSize = 12;
        Page<Job> jobPage = jobService.findJobs(search, skill, remoteOnly, page, pageSize);
        List<String> allSkills = jobService.getAllDistinctSkills();

        model.addAttribute("pageTitle", "Remote Tech Jobs");
        model.addAttribute("pageActive", "jobs");
        model.addAttribute("jobs", jobPage.getContent());
        model.addAttribute("currentPage", page);
        model.addAttribute("totalPages", jobPage.getTotalPages());
        model.addAttribute("totalJobs", jobPage.getTotalElements());
        model.addAttribute("search", search);
        model.addAttribute("selectedSkill", skill);
        model.addAttribute("remoteOnly", remoteOnly != null && remoteOnly);
        model.addAttribute("allSkills", allSkills);
        model.addAttribute("pageSize", pageSize);

        return "jobs/list";
    }

    @GetMapping("/jobs/{id}")
    public String detail(@PathVariable Long id, Model model) {
        Job job = jobService.findById(id)
                .orElseThrow(() -> new com.onyx.exception.JobNotFoundException(id));
        model.addAttribute("pageTitle", job.getTitle());
        model.addAttribute("pageActive", "jobs");
        model.addAttribute("job", job);
        return "jobs/detail";
    }
}
