package org.scm.service;

import org.scm.dto.ScmDTO;
import org.scm.entity.Scm;
import org.scm.repository.UserRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestBody;

import java.util.List;

@Service
public class ScmService {

    @Autowired
    private UserRepository userRepository;

    public Scm convertToEntity(ScmDTO scmdto) {
        Scm scm = new Scm();
        scm.setId(scmdto.getId());
        scm.setName(scm.getName());
        scm.setEmail(scm.getEmail());
        scm.setSalary(scm.getSalary());

        return scm;
    }

    public Scm save(Scm scm) {
        return userRepository.save(scm);
    }


    public Scm findById(Long id) {
        return userRepository.findById(id).orElse(null);
    }


    public List<Scm> findByName( String name) {
        return userRepository.findByName(name);
    }


    public List<Scm> findBySalary(Double salary) {
        return userRepository.findBySalary(salary);
    }


    public String deleteById(Long id) {
        userRepository.deleteById(id);
        return "Deleted";
    }


    public List<Scm> getAllScm(){
return userRepository.findAll();
    }


    public Scm updateScm(@PathVariable Long id,@RequestBody Scm scm) {
Scm scm1 = userRepository.findById(id).orElse(null);
if (scm1 != null) {
    scm1.setName(scm.getName());
    scm1.setEmail(scm.getEmail());
    scm1.setSalary(scm.getSalary());
    return userRepository.save(scm1);
}
return null;
    }

}
