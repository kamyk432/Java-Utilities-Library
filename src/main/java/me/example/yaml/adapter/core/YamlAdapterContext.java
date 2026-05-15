package me.example.yaml.adapter.core;

import me.example.reflection.TypeToken;
import me.example.yaml.exception.YamlDeserializationException;
import me.example.yaml.value.abs.YamlValue;

import java.lang.reflect.ParameterizedType;
import java.lang.reflect.Type;
import java.util.Collection;
import java.util.Collections;
import java.util.HashMap;
import java.util.Map;

public class YamlAdapterContext implements YamlAdapterCollection {

    private final Map<Class<?>, YamlAdapter> adapters;

    public YamlAdapterContext() {
        this.adapters = new HashMap<>();
    }

    public void registerAdapters(YamlAdapterCollection... collections) {
        for (YamlAdapterCollection collection : collections) {
            for (YamlAdapter adapter : collection.getAdapters()) {
                this.adapters.put(adapter.getTargetClazz(), adapter);
            }
        }
    }

    public YamlValue serialize(Object object, TypeToken<?> token) {
        Type type = token.getType();
        Class<?> rawClazz;
        if (type instanceof ParameterizedType param) {
            rawClazz = (Class<?>) param.getRawType();
        } else if (type instanceof Class<?> clazz) {
            rawClazz = clazz;
        } else {
            throw new YamlDeserializationException("Invalid TypeToken. Provide a type token containing ParameterizedType or Class<?>");
        }
        YamlAdapter serializer = adapters.get(rawClazz);
        if (serializer == null){
            throw new YamlDeserializationException("Could not find any serializer for class " + rawClazz.getTypeName());            // todo: serialization exception tu ma byc, i te arguemnty nei maja sensu aktualnie
        }
        return serializer.serialize(object, token, this);
    }

    public YamlValue serialize(Object object, Class<?> clazz) {
        YamlAdapter serializer = adapters.get(clazz);
        if (serializer == null){
            throw new YamlDeserializationException("Could not find any serializer for class " + clazz.getTypeName());            // todo: serialization exception tu ma byc, i te arguemnty nei maja sensu aktualnie
        }
        return serializer.serialize(object, TypeToken.ofClazz(clazz), this);
    }

    public <T> T deserialize(YamlValue value, TypeToken<T> token) {
        Type type = token.getType();
        Class<?> rawClazz;
        if (type instanceof ParameterizedType param) {
            rawClazz = (Class<?>) param.getRawType();
        } else if (type instanceof Class<?> clazz) {
            rawClazz = clazz;
        } else {
            throw new YamlDeserializationException("Invalid TypeToken. Provide a type token containing ParameterizedType or Class<?>");
        }
        YamlAdapter deserializer = adapters.get(rawClazz);
        if (deserializer == null) {
            throw new YamlDeserializationException(value, type, new YamlDeserializationException("Could not find deserializer for class " + rawClazz.getTypeName()));
        }
        return deserializer.deserialize(value, token, this);
    }

    public <T> T deserialize(YamlValue value, Class<T> clazz) {
        YamlAdapter deserializer = adapters.get(clazz);
        if (deserializer == null) {
            throw new YamlDeserializationException(value, clazz, new YamlDeserializationException("Could not find deserializer for class " + clazz.getTypeName()));
        }
        return deserializer.deserialize(value, TypeToken.ofClazz(clazz), this);
    }

    // todo: maybe add DeserializeNotNUll? something?




    // helper methods for convenience (arguments swapped)

    public <T> T deserialize(TypeToken<T> token, YamlValue value) {
        return deserialize(value, token);
    }

    public <T> T deserialize(Class<T> clazz, YamlValue value) {
        return deserialize(value, clazz);
    }

    public YamlValue serialize(TypeToken<?> token, Object object) {
        return serialize(object, token);
    }

    public YamlValue serialize(Class<?> clazz, Object object) {
        return serialize(object, clazz);
    }

    @Override
    public final Collection<YamlAdapter> getAdapters() {
        return Collections.unmodifiableCollection(adapters.values());
    }
}
