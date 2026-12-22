package lk.pasindu.van.model;

import lk.pasindu.van.exception.RouteFullException;

import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

public class Route {
    private final int id;
    private String name;
    private final int capacity;
    private final List<Child> children;

    public Route(int id, String name, int capacity) {
        validateId(id);
        validateName(name);
        validateCapacity(capacity);

        this.id = id;
        this.name = name;
        this.capacity = capacity;
        children = new ArrayList<>(capacity);
    }

    public void addChild(Child child) {
        validateChild(child);
        if (children.size() >= capacity) {
            throw new RouteFullException("Route " + name + " is full with [" + capacity + "] seats");
        }
        children.add(child);
    }

    private static void validateChild(Child child){
        if (child == null){
            throw new IllegalArgumentException("Child cannot be null");
        }
    }

    private static void validateId(int id) {
        if (id <= 0) {
            throw new IllegalArgumentException("Id must be greater than 0");
        }
    }

    private static void validateName(String name) {
        if (name == null || name.isBlank()) {
            throw new IllegalArgumentException("Name cannot be blank");
        }
    }

    private static void validateCapacity(int capacity){
        if(capacity <= 0){
            throw new IllegalArgumentException("Capacity must be greater than 0");
        }
    }

    public int getId() {
        return id;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        validateName(name);
        this.name = name;
    }

    public int getCapacity() {
        return capacity;
    }

    public List<Child> getChildren() {
        return Collections.unmodifiableList(children);
    }

    @Override
    public String toString() {
        return "Route{" +
                "id=" + id +
                ", name='" + name + '\'' +
                ", capacity=" + capacity +
                ", children=" + children +
                '}';
    }
}