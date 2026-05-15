package me.example.yaml.adapter.context.collection;

import me.example.reflection.TypeToken;
import me.example.yaml.adapter.core.YamlAdapter;
import me.example.yaml.adapter.core.YamlAdapterContext;
import me.example.yaml.exception.YamlDeserializationException;
import me.example.yaml.value.abs.YamlValue;
import me.example.yaml.value.type.YamlMapping;
import me.example.yaml.value.type.YamlTuple;

import java.util.HashMap;
import java.util.Map;

public class HashMapAdapter extends YamlAdapter {

    public HashMapAdapter() {
        super(HashMap.class);
    }

    @Override
    protected <T> T deserializeVirtual(YamlValue yamlValue, TypeToken<T> token, YamlAdapterContext context) {

        if (!(yamlValue instanceof YamlMapping mapping)) {
            throw new YamlDeserializationException(yamlValue, token);
        }

        TypeToken<?> keyToken = token.getParameterTypeOrObject(0);
        TypeToken<?> valueToken = token.getParameterTypeOrObject(1);
        HashMap<Object, Object> result = new HashMap<>();

        for (YamlTuple rawTuple : mapping) {
            YamlValue rawKey = rawTuple.getKey();
            YamlValue rawValue = rawTuple.getValue();
            // not putting the value if it is already in the map
            // meaning the first duplicate key is taken into account
            result.putIfAbsent(
                    context.deserialize(rawKey, keyToken),
                    context.deserialize(rawValue, valueToken)
            );
        }
        return unsafeCast(result);
    }

    @Override
    protected <T> YamlValue serializeVirtual(Object object, TypeToken<T> token, YamlAdapterContext context) {
        return context.serialize(object, token.withRawClazz(Map.class));
    }
}
