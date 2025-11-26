package tech.mhuang.pacebox.json;

import tech.mhuang.pacebox.core.dict.BasicDict;

import java.io.Reader;
import java.util.List;
import java.util.Map;

public interface BaseJsonService {

    <T> String toString(T data);

    <T> Map toMap(T data);

    <T> BasicDict toDict(T data);

    <T> T toData(String data, Class<T> clazz);

    <T> T toData(Map map, Class<T> clazz);

    <T> List<T> toList(String data, Class<T> clazz);

    <T> List<Map> toListMap(List<T> data);

    byte[] toMapByte(Map map);

    <T> T readToData(byte[] data, Class<T> clazz);

    <T> T readToData(Reader reader, Class<T> clazz);
}
