package com.ejercicio.services;

import com.ejercicio.models.VideoGame;

import java.io.*;
import java.util.ArrayList;
import java.util.List;

public class VideoGameService  {

    private List<VideoGame> videoGames;
    private final String filePath;

    public VideoGameService(String filePath) {
        this.videoGames = new ArrayList<>();
        this.filePath = filePath + File.separator + "list.ar";
    }

    private void saveInFile(){
        try(ObjectOutputStream out = new ObjectOutputStream(new FileOutputStream(filePath))){
            out.writeObject(videoGames);
        } catch (IOException e){
            System.out.println("No se pudo guardar la lista: \n " + e.getMessage());
        }
    }

    @SuppressWarnings("Unchecked")
    private List<VideoGame> returnVideoGameList(Object object){
        if(!(object instanceof List<?>)) return  null;
        final List<?> list = (List<?>) object;
        for(Object item : list){
            if(!(item instanceof  VideoGame)) return  null;
        }
        return (List<VideoGame>) list;
    }

    private void loadData(){
        final File file = new File(filePath);
        if(file.exists()){
            try(ObjectInputStream inputStream = new ObjectInputStream(new FileInputStream(file))){
                final Object object = inputStream.readObject();
                final List<VideoGame> list = returnVideoGameList(object);
                if(list == null){
                    System.out.println("No es una lista de videojuegos");
                    return;
                }
                this.videoGames = list;
                System.out.println("Se cargaron los datos correctamente");
            } catch (IOException | ClassNotFoundException e  ) {
                System.out.println("Huno un error al cargar el archivo  " + e.getMessage());
            }
        }
    }

}
