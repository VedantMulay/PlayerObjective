package lol.vedant.playerobjective.database;

import com.google.gson.Gson;

public class DataSerializer {

    private static final Gson GSON = new Gson();

    public static String getJson(Object object) {
        return GSON.toJson(object);
    }

    public static <T> T fromJson(String json, Class<T> clazz) {
        return GSON.fromJson(json, clazz);
    }

}
