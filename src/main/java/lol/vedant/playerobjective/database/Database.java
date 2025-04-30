package lol.vedant.playerobjective.database;

import lol.vedant.playerobjective.objective.Objective;

import java.util.UUID;

public interface Database {

    void init();

    boolean exists(UUID uuid);

    void saveData(UUID uuid, Objective objective);

}
