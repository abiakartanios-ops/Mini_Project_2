package com.example.cardealershipclone2.models;

import javafx.collections.FXCollections;
import javafx.collections.ObservableList;

public class CarDataStore {

    private static CarDataStore instance;
    private final ObservableList<com.example.cardealershipclone2.models.Car> cars;

    private CarDataStore() {
        cars = FXCollections.observableArrayList();
    }


    public static CarDataStore getInstance() {
        if (instance == null) {
            instance = new CarDataStore();
        }
        return instance;
    }


    // Returns the observable list of cars.

    public ObservableList<com.example.cardealershipclone2.models.Car> getCars() {
        return cars;
    }


    // Adds a car to the data store.

    public void addCar(com.example.cardealershipclone2.models.Car car) {
        cars.add(car);
    }


    //Removes a car from the data store.

    public void removeCar(com.example.cardealershipclone2.models.Car car) {
        cars.remove(car);
    }
}