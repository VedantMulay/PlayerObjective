package lol.vedant.playerobjective.database;

import java.util.UUID;

public interface Database {

    void init();

    boolean exists(UUID uuid);

    void saveData();

}
