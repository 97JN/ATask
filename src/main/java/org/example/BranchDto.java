package org.example;

record BranchDto(
        String name,
        Commit commit
) {
    record Commit(String sha) {
    }
}