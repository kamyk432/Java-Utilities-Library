package me.example.yaml.adapter.context.collection;

import me.example.reflection.TypeToken;
import me.example.yaml.adapter.core.YamlAdapter;
import me.example.yaml.adapter.core.YamlAdapterContext;
import me.example.yaml.value.abs.YamlValue;
import me.example.yaml.value.type.YamlSequence;

import java.util.ArrayList;
import java.util.List;

public class ListAdapter extends YamlAdapter {

    public ListAdapter() {
        super(List.class);
    }

    @Override
    protected <T> T deserializeVirtual(YamlValue yamlValue, TypeToken<T> token, YamlAdapterContext context) {
        return unsafeCast(context.deserialize(yamlValue, token.withRawClazz(ArrayList.class)));
    }

    @Override
    protected <T> YamlValue serializeVirtual(Object object, TypeToken<T> token, YamlAdapterContext context) {
        TypeToken<?> elementToken = token.getParameterTypeOrObject(0);
        List<Object> list = unsafeCast(object);

        List<YamlValue> yamlList = new ArrayList<>();

        for (Object element : list) {
            yamlList.add(context.serialize(element, elementToken));
        }
        return new YamlSequence(yamlList);
    }
}
