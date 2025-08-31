package com.example;

import java.net.URI;
import java.net.http.HttpClient;
import java.net.http.HttpRequest;
import java.net.http.HttpResponse;
import org.json.JSONArray;
import org.json.JSONObject;
import java.util.*;

public class Exam3 {

    public static void main(String[] args) throws Exception {
        String apiUrl = "https://api.github.com/orgs/SeleniumHQ/repos?per_page=100";

        HttpClient client = HttpClient.newHttpClient();
        HttpRequest request = HttpRequest.newBuilder()
                .uri(URI.create(apiUrl))
                .header("Accept", "application/vnd.github.v3+json")
                .build();

        HttpResponse<String> response = client.send(request, HttpResponse.BodyHandlers.ofString());
        JSONArray reposArray = new JSONArray(response.body());

        int totalOpenIssues = 0;
        String repoMostWatchers = "";
        int maxWatchers = 0;

        List<JSONObject> reposList = new ArrayList<>();
        for (int i = 0; i < reposArray.length(); i++) {
            JSONObject repo = reposArray.getJSONObject(i);
            totalOpenIssues += repo.getInt("open_issues_count");
            int watchers = repo.getInt("watchers_count");
            if (watchers > maxWatchers) {
                maxWatchers = watchers;
                repoMostWatchers = repo.getString("name");
            }
            reposList.add(repo);
        }

        // Sort by updated_at descending
        reposList.sort((a, b) -> b.getString("updated_at").compareTo(a.getString("updated_at")));

        System.out.println("Total open issues: " + totalOpenIssues);
        System.out.println("Repository with most watchers: " + repoMostWatchers + " (" + maxWatchers + ")");
        System.out.println("\nRepositories sorted by last update:");
        for (JSONObject repo : reposList) {
            System.out.println(repo.getString("name") + " - updated at: " + repo.getString("updated_at"));
        }
    }
}