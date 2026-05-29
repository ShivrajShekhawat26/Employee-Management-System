package org.scm.controllers;

import org.scm.entity.Scm;
import org.scm.service.ScmService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
public class ApiController {
    @Autowired
    private ScmService scmService;




    @PostMapping("/add")
    public Scm save(@RequestBody Scm scm) {
        return scmService.save(scm);
    }
    @ResponseBody
    @GetMapping("/all")
    public List<Scm> getAllScm() {
        return scmService.getAllScm();
    }
    @ResponseBody
    @GetMapping("/name/{name}")
    public List<Scm> findByName(@PathVariable String name) {
        return scmService.findByName(name);
    }
    @ResponseBody
    @GetMapping("/salary/{salary}")
    public List<Scm> findBySalary(Double salary) {
        return scmService.findBySalary(salary);
    }
    @ResponseBody
    @PatchMapping("/{id}")
    public Scm updateScm(@PathVariable long id,@RequestBody Scm scm) {
       return scmService.updateScm(id,scm);

    }
    @ResponseBody
    @DeleteMapping("/{id}")
    public String deleteByid(@PathVariable long id) {
return scmService.deleteById(id);
    }
}
