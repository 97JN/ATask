package org.example;

import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Component;
import org.springframework.web.client.HttpClientErrorException;
import org.springframework.web.client.RestTemplate;

import java.util.Arrays;
import java.util.Collections;
import java.util.List;

@Component
class GitClient {
    private final RestTemplate restTemplate = new RestTemplate();
    private final String BASE_URL = "https://api.github.com";

    List<RepoDto> getRepo(String username) {
        try {
            ResponseEntity<RepoDto[]> response = restTemplate.getForEntity(BASE_URL + "/username/" + username + "/repos", RepoDto[].class);
            assert response.getBody() != null;
            return Arrays.asList(response.getBody());
        } catch (HttpClientErrorException.NotFound e) {
            throw new UserNotFoundException();
        }
    }

    List<BranchDto> getBranch(String owner, String repo) {
        ResponseEntity<BranchDto> response = restTemplate.getForEntity(BASE_URL + "/repos/" + owner + "/" + repo + "/branches", BranchDto.class);
        return Collections.singletonList(response.getBody());
    }
}
