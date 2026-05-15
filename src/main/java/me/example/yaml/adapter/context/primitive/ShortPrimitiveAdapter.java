package me.example.yaml.adapter.context.primitive;

import me.example.reflection.TypeToken;
import me.example.yaml.adapter.core.YamlAdapter;
import me.example.yaml.adapter.core.YamlAdapterContext;
import me.example.yaml.exception.YamlDeserializationException;
import me.example.yaml.value.abs.YamlNumber;
import me.example.yaml.value.abs.YamlValue;
import me.example.yaml.value.type.YamlInteger;

public class ShortPrimitiveAdapter extends YamlAdapter {

    public ShortPrimitiveAdapter() {
        super(short.class);
    }

    @Override
    protected <T> T deserializeVirtual(YamlValue yamlValue, TypeToken<T> token, YamlAdapterContext context) {
        if (!(yamlValue instanceof YamlNumber yamlNumber)) {
            throw new YamlDeserializationException(yamlValue, short.class);
        }
        return unsafeCast(yamlNumber.getValue().shortValue());
    }

    @Override
    public final <T> YamlValue serializeVirtual(Object object, TypeToken<T> token, YamlAdapterContext context) {
        short value = (short) object;
        return YamlInteger.of(value);
    }


}
