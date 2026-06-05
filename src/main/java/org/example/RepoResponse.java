package org.example;

import java.util.List;

record RepoResponse(String repoName,
                    String ownerName,
                    List<BranchResponse> branch
) {
}