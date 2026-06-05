package org.example;

import org.springframework.stereotype.Service;

import java.util.List;

@Service
class GitService {
    private final GitClient client;

    GitService(GitClient client) {
        this.client = client;
    }

    List<RepoResponse> getRepo(String username) {
        List<RepoDto> repos = client.getRepo(username);

        return repos.stream().filter(repo -> !repo.fork()).map(
                repo -> {
                    var branches = client.getBranch(repo.owner().login(), repo.name());

                    return new RepoResponse(repo.name(), repo.owner().login(), branches.stream().map(
                            b -> new BranchResponse(b.name(), b.commit().sha())).toList());
                }).toList();

    }
}
