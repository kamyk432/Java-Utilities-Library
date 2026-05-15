package me.example.yaml.adapter.context.collection;

import me.example.reflection.TypeToken;
import me.example.yaml.adapter.core.YamlAdapter;
import me.example.yaml.adapter.core.YamlAdapterContext;
import me.example.yaml.value.abs.YamlValue;
import me.example.yaml.value.type.YamlMapping;
import me.example.yaml.value.type.YamlTuple;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

public class MapAdapter extends YamlAdapter {

    public MapAdapter() {
        super(Map.class);
    }

    @Override
    protected <T> T deserializeVirtual(YamlValue yamlValue, TypeToken<T> token, YamlAdapterContext context) {
        return unsafeCast(context.deserialize(yamlValue, token.withRawClazz(HashMap.class)));
    }

    @Override
    protected <T> YamlValue serializeVirtual(Object object, TypeToken<T> token, YamlAdapterContext context) {
        TypeToken<?> keyToken = token.getParameterTypeOrObject(0);
        TypeToken<?> valueToken = token.getParameterTypeOrObject(1);

        Map<?, ?> map = unsafeCast(object);
        List<YamlTuple> yamlTuples = new ArrayList<>();

        for (Map.Entry<?, ?> entry : map.entrySet()) {
            YamlValue yamlKey = context.serialize(entry.getKey(), keyToken);
            YamlValue yamlValue = context.serialize(entry.getValue(), valueToken);
            yamlTuples.add(new YamlTuple(yamlKey, yamlValue));
        }
        return new YamlMapping(yamlTuples);
    }
}
