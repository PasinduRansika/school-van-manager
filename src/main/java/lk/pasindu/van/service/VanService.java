package lk.pasindu.van.service;

import lk.pasindu.van.exception.AlreadyOnRouteException;
import lk.pasindu.van.model.Child;
import lk.pasindu.van.model.Route;

import java.util.HashMap;
import java.util.Map;

public class VanService {
    private final Map<Integer, Integer> childToRoute = new HashMap<>();

    public void assignChild(Child child, Route route) {
        if (child == null || route == null) {
            throw new IllegalArgumentException("Child and Route cannot be null");
        }

        Integer currentRouteId = childToRoute.get(child.getId());
        if (currentRouteId != null) {
            if (currentRouteId == route.getId()) {
                throw new AlreadyOnRouteException(child.getName() + " is already on this route");
            }
            throw new AlreadyOnRouteException(child.getName() + " is already on another route");
        }

        route.addChild(child);
        childToRoute.put(child.getId(), route.getId());
    }
}