package me.example.yaml.adapter.context.wrapper;

import me.example.reflection.TypeToken;
import me.example.yaml.adapter.core.YamlAdapter;
import me.example.yaml.adapter.core.YamlAdapterContext;
import me.example.yaml.value.abs.YamlValue;

public class ByteAdapter extends YamlAdapter {

    protected ByteAdapter() {
        super(Byte.class);
    }

    @Override
    protected <T> T deserializeVirtual(YamlValue yamlValue, TypeToken<T> token, YamlAdapterContext context) {
        return unsafeCast(context.deserialize(yamlValue, byte.class));
    }

    @Override
    protected <T> YamlValue serializeVirtual(Object object, TypeToken<T> token, YamlAdapterContext context) {
        return context.serialize(object, byte.class);
    }
}
