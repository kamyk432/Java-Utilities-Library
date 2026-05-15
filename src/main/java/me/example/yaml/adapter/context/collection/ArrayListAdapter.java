package me.example.yaml.adapter.context.collection;

import me.example.reflection.TypeToken;
import me.example.yaml.adapter.core.YamlAdapter;
import me.example.yaml.adapter.core.YamlAdapterContext;
import me.example.yaml.exception.YamlDeserializationException;
import me.example.yaml.value.abs.YamlValue;
import me.example.yaml.value.type.YamlSequence;

import java.util.ArrayList;
import java.util.List;

public class ArrayListAdapter extends YamlAdapter {

    public ArrayListAdapter() {
        super(ArrayList.class);
    }

    @Override
    protected <T> T deserializeVirtual(YamlValue yamlValue, TypeToken<T> token, YamlAdapterContext context) {
        if (!(yamlValue instanceof YamlSequence sequence)) {
            throw new YamlDeserializationException(yamlValue, token);
        }

        TypeToken<?> elementToken = token.getParameterTypeOrObject(0);
        ArrayList<Object> list = new ArrayList<>();

        for (YamlValue elementRaw : sequence) {
            list.add(context.deserialize(elementRaw, elementToken));
        }
        return unsafeCast(list);
    }

    @Override
    protected <T> YamlValue serializeVirtual(Object object, TypeToken<T> token, YamlAdapterContext context) {
        return context.serialize(object, token.withRawClazz(List.class));
    }
}
