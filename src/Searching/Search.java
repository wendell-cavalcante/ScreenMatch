package Searching;
import java.io.IOException;
import java.net.URI;
import java.net.http.HttpClient;
import java.net.http.HttpRequest;
import java.net.http.HttpResponse;
import java.util.Scanner;

public class Search {
    public static void main(String[] args) throws IOException, InterruptedException {

        System.out.println("Enter the name of the movie you want to search for: ");
        Scanner searchMovie = new Scanner(System.in);
        var searchResult = searchMovie.nextLine();

        String address = "https://www.omdbapi.com/?t=" + searchResult + "&apikey=a05c91a";

        if(searchResult.contains(" ")){
            address = "https://www.omdbapi.com/?t=" + searchResult.replace(" ", "+") + "&apikey=a05c91a";
        }

        HttpClient client = HttpClient.newHttpClient();

        HttpRequest request = HttpRequest.newBuilder()
                .uri(URI.create(address))
                .build();
        HttpResponse<String> response = client
                .send(request, HttpResponse.BodyHandlers.ofString());
        System.out.println(response.body());


    }
}
