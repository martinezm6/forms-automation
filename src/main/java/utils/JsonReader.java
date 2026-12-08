package utils;

import com.google.gson.Gson;
import com.google.gson.reflect.TypeToken;
import models.RespuestaForm;

import java.io.FileInputStream;
import java.io.InputStreamReader;
import java.lang.reflect.Type;
import java.nio.charset.StandardCharsets;
import java.util.List;

public class JsonReader {
    public static List<RespuestaForm> cargarRespuestas(String path) throws Exception {
        Gson gson = new Gson();
        Type listType = new TypeToken<List<RespuestaForm>>() {}.getType();
        try (InputStreamReader reader = new InputStreamReader(new FileInputStream(path), StandardCharsets.UTF_8)) {
            return gson.fromJson(reader, listType);
        }
    }
}
