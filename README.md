# Github Repo API

## RUN
./gradlew bootRun

## Endpoint
GET /users/{username}/repos

## INFO
Returns repos for given user without forks

## EXAMPLE
[
  {
    "repositoryName": "repo1",
    "ownerLogin": "test",
    "branches": [
      {
        "name": "main",
        "lastCommitSha": "abc"
      }
    ]
  }
]

## 404 ERROR
{
  "status": 404,
  "message": "User not found"
}
