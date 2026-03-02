package Searching;
import InformationMovies.InformationsMovies;
import InformationMovies.TitlesOmdb;
import com.google.gson.FieldNamingPolicy;
import com.google.gson.Gson;
import com.google.gson.GsonBuilder;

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
        try {
            HttpClient client = HttpClient.newHttpClient();

            HttpRequest request = HttpRequest.newBuilder()
                    .uri(URI.create(address))
                    .build();
            HttpResponse<String> response = client
                    .send(request, HttpResponse.BodyHandlers.ofString());

            // Transform the (response.body) in a String variable
            String json = response.body();

            // Print the (json) that represents the (response.body) as a variable of the type String
            System.out.println(json);



            // This instancy type, make the variable not upper case, allowing to read every type of Json file.
            Gson gson = new GsonBuilder().setFieldNamingPolicy(FieldNamingPolicy.UPPER_CAMEL_CASE).create();

            // Transform the (json // response.body) into an object on the (TitlesOmdb) class
            TitlesOmdb moviesInformation = gson.fromJson(json, TitlesOmdb.class);
            System.out.println(moviesInformation);


            InformationsMovies information = new InformationsMovies(moviesInformation);
        } catch(NumberFormatException e){

            System.out.println("There's something wrong (error)");
            System.out.println(e.getMessage());

        }

        System.out.println("The program has ben ended");

    }
}
