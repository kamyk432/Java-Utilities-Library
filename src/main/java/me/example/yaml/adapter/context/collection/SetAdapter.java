package me.example.yaml.adapter.context.collection;

import me.example.reflection.TypeToken;
import me.example.yaml.adapter.core.YamlAdapter;
import me.example.yaml.adapter.core.YamlAdapterContext;
import me.example.yaml.value.abs.YamlValue;
import me.example.yaml.value.type.YamlSequence;

import java.util.ArrayList;
import java.util.HashSet;
import java.util.List;
import java.util.Set;

public class SetAdapter extends YamlAdapter {

    public SetAdapter() {
        super(Set.class);
    }

    @Override
    protected <T> T deserializeVirtual(YamlValue yamlValue, TypeToken<T> token, YamlAdapterContext context) {
        return unsafeCast(context.deserialize(yamlValue, token.withRawClazz(HashSet.class)));
    }

    @Override
    protected <T> YamlValue serializeVirtual(Object object, TypeToken<T> token, YamlAdapterContext context) {
        TypeToken<?> elementToken = token.getParameterTypeOrObject(0);
        Set<Object> set = unsafeCast(object);

        List<YamlValue> yamlList = new ArrayList<>();

        for (Object element : set) {
            yamlList.add(context.serialize(element, elementToken));
        }
        return new YamlSequence(yamlList);    }
}
