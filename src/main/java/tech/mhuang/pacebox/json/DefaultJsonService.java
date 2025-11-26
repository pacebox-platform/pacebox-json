package tech.mhuang.pacebox.json;

import tech.mhuang.pacebox.core.dict.BasicDict;

import java.io.Reader;
import java.util.List;
import java.util.Map;

public class DefaultJsonService implements BaseJsonService{

    @Override
    public <T> String toString(T data) {
        return "";
    }

    @Override
    public <T> Map toMap(T data) {
        return Map.of();
    }

    @Override
    public <T> BasicDict toDict(T data) {
        return null;
    }

    @Override
    public <T> T toData(String data, Class<T> clazz) {
        return null;
    }

    @Override
    public <T> T toData(Map map, Class<T> clazz) {
        return null;
    }

    @Override
    public <T> List<T> toList(String data, Class<T> clazz) {
        return List.of();
    }

    @Override
    public <T> List<Map> toListMap(List<T> data) {
        return List.of();
    }

    @Override
    public byte[] toMapByte(Map map) {
        return new byte[0];
    }

    @Override
    public <T> T readToData(byte[] data, Class<T> clazz) {
        return null;
    }

    @Override
    public <T> T readToData(Reader reader, Class<T> clazz) {
        return null;
    }
}
