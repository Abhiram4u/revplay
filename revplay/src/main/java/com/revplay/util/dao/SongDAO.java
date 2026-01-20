package com.revplay.util.dao;



import com.revplay.util.model.Song;
import com.revplay.util.DBConnection;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.util.ArrayList;
import java.util.List;

public class SongDAO {

    public void incrementPlayCount(int songId) {

        String sql = "UPDATE songs SET play_count = play_count + 1 WHERE song_id = ?";

        try (Connection conn = DBConnection.getConnection();
             PreparedStatement ps = conn.prepareStatement(sql)) {

            ps.setInt(1, songId);
            ps.executeUpdate();

        } catch (Exception e) {
            System.out.println("Failed to update play count");
        }
    }


    // Upload song
    public boolean addSong(Song song) {

        String sql = "INSERT INTO songs(artist_id, album_id, title, genre, duration) VALUES (?, ?, ?, ?, ?)";

        try (Connection conn = DBConnection.getConnection();
             PreparedStatement ps = conn.prepareStatement(sql)) {

            ps.setInt(1, song.getArtistId());
            if (song.getAlbumId() != null)
                ps.setInt(2, song.getAlbumId());
            else
                ps.setNull(2, java.sql.Types.INTEGER);

            ps.setString(3, song.getTitle());
            ps.setString(4, song.getGenre());
            ps.setInt(5, song.getDuration());

            return ps.executeUpdate() > 0;

        } catch (Exception e) {
            System.out.println("Song upload failed: " + e.getMessage());
            return false;
        }
    }

    // View all songs
    public List<Song> getAllSongs() {

        List<Song> songs = new ArrayList<>();
        String sql = "SELECT * FROM songs";

        try (Connection conn = DBConnection.getConnection();
             PreparedStatement ps = conn.prepareStatement(sql);
             ResultSet rs = ps.executeQuery()) {

            while (rs.next()) {
                Song song = new Song();
                song.setSongId(rs.getInt("song_id"));
                song.setTitle(rs.getString("title"));
                song.setGenre(rs.getString("genre"));
                song.setDuration(rs.getInt("duration"));
                song.setPlayCount(rs.getInt("play_count"));
                songs.add(song);
            }

        } catch (Exception e) {
            System.out.println("Fetch songs failed");
        }
        return songs;
    }
}

