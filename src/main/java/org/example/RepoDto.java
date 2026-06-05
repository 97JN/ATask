package org.example;

record RepoDto(
        String name,
        Owner owner,
        boolean fork
) {
    record Owner(String login) {
    }
}