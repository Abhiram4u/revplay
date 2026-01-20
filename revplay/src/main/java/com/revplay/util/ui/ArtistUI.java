package com.revplay.util.ui;
import java.util.*;

import com.revplay.util.service.FavoriteService;

import com.revplay.util.model.Artist;
import com.revplay.util.service.ArtistService;
import com.revplay.util.service.SongService;

import java.util.Scanner;

public class ArtistUI {

    private static FavoriteService favoriteService = new FavoriteService();
    private static ArtistService artistService = new ArtistService();
    private static SongService songService = new SongService();

    public static void artistMenu() {

        Scanner sc = new Scanner(System.in);

        while (true) {
            System.out.println("\n--- ARTIST MENU ---");
            System.out.println("1. Register");
            System.out.println("2. Login");
            System.out.println("3. Back");
            System.out.print("Choice: ");

            int choice = sc.nextInt();

            switch (choice) {
                case 1:
                    register(sc);
                    break;
                case 2:
                    Artist artist = login(sc);
                    if (artist != null) {
                        artistDashboard(artist, sc);
                    }
                    break;
                case 3:
                    return;
                default:
                    System.out.println("Invalid choice!");
            }
        }
    }

    private static void register(Scanner sc) {
        sc.nextLine();
        System.out.print("Name: ");
        String name = sc.nextLine();
        System.out.print("Email: ");
        String email = sc.nextLine();
        System.out.print("Password: ");
        String password = sc.nextLine();
        System.out.print("Genre: ");
        String genre = sc.nextLine();

        if (artistService.registerArtist(name, email, password, genre)) {
            System.out.println("Artist registered successfully!");
        } else {
            System.out.println("Registration failed!");
        }
    }

    private static Artist login(Scanner sc) {
        sc.nextLine();
        System.out.print("Email: ");
        String email = sc.nextLine();
        System.out.print("Password: ");
        String password = sc.nextLine();

        Artist artist = artistService.loginArtist(email, password);
        if (artist != null) {
            System.out.println("Welcome Artist " + artist.getName());
        } else {
            System.out.println("Invalid credentials!");
        }
        return artist;
    }

    private static void artistDashboard(Artist artist, Scanner sc) {

        while (true) {
            System.out.println("\n--- ARTIST DASHBOARD ---");
            System.out.println("1. Upload Song");
            System.out.println("2. View Users Who Favorited My Song");
            System.out.println("3. Logout");

            System.out.print("Choice: ");

            int choice = sc.nextInt();

            switch (choice) {
                case 1:
                    sc.nextLine();
                    System.out.print("Song Title: ");
                    String title = sc.nextLine();
                    System.out.print("Genre: ");
                    String genre = sc.nextLine();
                    System.out.print("Duration (seconds): ");
                    int duration = sc.nextInt();

                    if (songService.uploadSong(artist.getArtistId(), null, title, genre, duration)) {
                        System.out.println("Song uploaded successfully!");
                    } else {
                        System.out.println("Song upload failed!");
                    }
                    break;
                case 2:
                    System.out.print("Enter your Song ID: ");
                    int songId = sc.nextInt();

                    List<String> users = favoriteService.viewUsersWhoFavoritedSong(songId);

                    if (users.isEmpty()) {
                        System.out.println("No users have favorited this song.");
                    } else {
                        System.out.println("Users who favorited this song:");
                        for (String name : users) {
                            System.out.println("- " + name);
                        }
                    }
                    break;

                case 3:
                    return;

                default:
                    System.out.println("Invalid choice!");
            }
        }
    }
}
