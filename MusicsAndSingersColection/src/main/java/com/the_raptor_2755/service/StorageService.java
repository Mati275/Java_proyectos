package com.the_raptor_2755.service;

import com.the_raptor_2755.model.Singer;
import com.the_raptor_2755.model.SingerCollecter;
import com.the_raptor_2755.model.Song;
import com.the_raptor_2755.model.SongCollecter;

public class StorageService {

    // ATTRIBUTES
    private SingerCollecter singerCollecter;
    private SongCollecter songCollecter;

    // CONSTRUCTORS
    public StorageService(){

        singerCollecter = new SingerCollecter();
        songCollecter = new SongCollecter();

    }


    // **************
    // OTHER METHODS
    // **************


    // SINGERS
    public void addSinger(Singer singer){
        singerCollecter.add(singer);
    }

    public void deleteSinger(Singer singer){
        singerCollecter.delete(singer);
    }

    public Singer getSingerByPos(int pos){
        return singerCollecter.getByPos(pos);
    }

    public boolean singersIsVoid(){
        return singerCollecter.isVoid();
    }

    public void removeAllSingers(){
        singerCollecter.removeAllSingers();
    }

    public int numSingers(){
        return singerCollecter.numSingers();
    }



    // SONGS

    public void addSong(Song song){
        songCollecter.add(song);
    }

    public void deleteSong(Song song){
        songCollecter.delete(song);
    }

    public Song getSongByPos(int pos){
        return songCollecter.getByPos(pos);
    }

    public boolean songsIsVoid(){
        return songCollecter.isVoid();
    }

    public void removeAllSongs(){
        songCollecter.removeAllSongs();
    }

    public int numSongs(){
        return songCollecter.numSongs();
    }



}
