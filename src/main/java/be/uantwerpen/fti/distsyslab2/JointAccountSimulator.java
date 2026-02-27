package be.uantwerpen.fti.distsyslab2;

import java.net.URI;
import java.net.http.HttpClient;
import java.net.http.HttpRequest;
import java.net.http.HttpResponse;

public class JointAccountSimulator {
    public static void main(String[] args) {
        // Create a reusable HTTP Client
        HttpClient client = HttpClient.newHttpClient();

        // Define the task that both family members will do
        Runnable familyMemberTask = () -> {
            try {
                // Try to deposit €50
                HttpRequest request = HttpRequest.newBuilder()
                        .uri(URI.create("http://localhost:8080/api/bank/deposit/50.0"))
                        .POST(HttpRequest.BodyPublishers.noBody())
                        .build();

                HttpResponse<String> response = client.send(request, HttpResponse.BodyHandlers.ofString());
                System.out.println(Thread.currentThread().getName() + " Server says: " + response.body());

            } catch (Exception e) {
                e.printStackTrace();
            }
        };

        // Create 2 Clients (Threads) representing the 2 family members
        Thread member1 = new Thread(familyMemberTask, "Family Member 1");
        Thread member2 = new Thread(familyMemberTask, "Family Member 2");

        // Start them at the exact same time
        System.out.println("Starting simultaneous transactions...");
        member1.start();
        member2.start();
    }
}
