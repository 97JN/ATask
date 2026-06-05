package org.example;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import java.util.List;

@RestController
@RequestMapping("/users")

 class Controller {
    private final GitService service;

    Controller(GitService service){
        this.service = service;
    }

    @GetMapping("/{username}/repos")
    List<RepoResponse> getRepo(@PathVariable String username){
        return service.getRepo(username);
    }



}
