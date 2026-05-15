package me.example.yaml.adapter.context.primitive;

import me.example.reflection.TypeToken;
import me.example.yaml.adapter.core.YamlAdapter;
import me.example.yaml.adapter.core.YamlAdapterContext;
import me.example.yaml.exception.YamlDeserializationException;
import me.example.yaml.value.abs.YamlValue;
import me.example.yaml.value.type.YamlBoolean;

public class BooleanPrimitiveAdapter extends YamlAdapter {

    public BooleanPrimitiveAdapter() {
        super(boolean.class);
    }

    @Override
    protected <T> T deserializeVirtual(YamlValue yamlValue, TypeToken<T> token, YamlAdapterContext context) {
        if (!(yamlValue instanceof YamlBoolean yamlBoolean)) {
            throw new YamlDeserializationException(yamlValue, boolean.class);
        }
        return unsafeCast(yamlBoolean.getValue());
    }

    @Override
    public final <T> YamlValue serializeVirtual(Object object, TypeToken<T> token, YamlAdapterContext context) {
        boolean value = (boolean) object;
        return YamlBoolean.of(value);
    }
}
