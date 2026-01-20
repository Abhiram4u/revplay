package com.revplay.util.service;



import com.revplay.util.dao.SongDAO;
import com.revplay.util.model.Song;

import java.util.List;

public class SongService {

    private SongDAO songDAO = new SongDAO();

    public boolean uploadSong(int artistId, Integer albumId, String title, String genre, int duration) {

        if (title.isEmpty()) {
            System.out.println("Song title required");
            return false;
        }

        Song song = new Song(artistId, albumId, title, genre, duration);
        return songDAO.addSong(song);
    }

    public List<Song> viewAllSongs() {
        return songDAO.getAllSongs();
    }
}

