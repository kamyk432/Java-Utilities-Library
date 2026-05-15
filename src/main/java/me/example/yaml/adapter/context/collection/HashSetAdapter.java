package me.example.yaml.adapter.context.collection;

import me.example.reflection.TypeToken;
import me.example.yaml.adapter.core.YamlAdapter;
import me.example.yaml.adapter.core.YamlAdapterContext;
import me.example.yaml.exception.YamlDeserializationException;
import me.example.yaml.value.abs.YamlValue;
import me.example.yaml.value.type.YamlSequence;

import java.util.HashSet;
import java.util.Set;

public class HashSetAdapter extends YamlAdapter {
    public HashSetAdapter() {
        super(HashSet.class);
    }

    @Override
    protected <T> T deserializeVirtual(YamlValue yamlValue, TypeToken<T> token, YamlAdapterContext context) {
        if (!(yamlValue instanceof YamlSequence yamlSequence)) {
            throw new YamlDeserializationException();
        }

        TypeToken<?> elementToken = token.getParameterTypeOrObject(0);
        Set<Object> set = new HashSet<>();

        for (YamlValue yamlElement : yamlSequence) {
            set.add(context.deserialize(yamlElement, elementToken));
        }
        return unsafeCast(set);
    }

    @Override
    protected <T> YamlValue serializeVirtual(Object object, TypeToken<T> token, YamlAdapterContext context) {
        return context.serialize(object, token.withRawClazz(Set.class));
    }
}
