package ru.syskov.myuirestdbservice.controller;

import lombok.extern.slf4j.Slf4j;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.servlet.ModelAndView;
import org.springframework.web.servlet.view.RedirectView;
import ru.syskov.myuirestdbservice.dao.StudyGroupRepository;
import ru.syskov.myuirestdbservice.entity.StudyGroup;

import java.util.Optional;

@Slf4j
@RestController
@RequestMapping("/groups")
public class StudyGroupController {
    private final StudyGroupRepository studyGroupRepository;

    @Autowired
    public StudyGroupController(StudyGroupRepository studyGroupRepository) {
        this.studyGroupRepository = studyGroupRepository;
    }

    @GetMapping("/list")
    public ModelAndView getAllGroups() {
        ModelAndView mav = new ModelAndView("list-groups");
        mav.addObject("groups", studyGroupRepository.findAll());
        return mav;
    }

    @GetMapping("/addGroupForm")
    public ModelAndView addGroupForm() {
        ModelAndView mav = new ModelAndView("add-group-form");
        StudyGroup studyGroup = new StudyGroup();
        mav.addObject("studyGroup", studyGroup);
        return mav;
    }

    @PostMapping("/saveGroup")
    public RedirectView saveGroup(@ModelAttribute StudyGroup studyGroup) {
        studyGroupRepository.save(studyGroup);
        return new RedirectView("list");
    }

    @GetMapping("/showUpdateForm")
    public ModelAndView showUpdateForm(@RequestParam Integer groupId) {
        ModelAndView mav = new ModelAndView("add-group-form");
        Optional<StudyGroup> optionalGroup = studyGroupRepository.findById(groupId);
        StudyGroup studyGroup = new StudyGroup();
        if (optionalGroup.isPresent()) {
            studyGroup = optionalGroup.get();
        }
        mav.addObject("studyGroup", studyGroup);
        return mav;
    }

    @GetMapping("/deleteGroup")
    public RedirectView deleteGroup(@RequestParam Integer groupId) {
        studyGroupRepository.deleteById(groupId);
        return new RedirectView("list");
    }
}
