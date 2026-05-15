package me.example.yaml.adapter.context.other;

import me.example.reflection.TypeToken;
import me.example.yaml.adapter.core.YamlAdapter;
import me.example.yaml.adapter.core.YamlAdapterContext;
import me.example.yaml.exception.YamlDeserializationException;
import me.example.yaml.value.abs.YamlValue;
import me.example.yaml.value.type.YamlString;

import java.util.UUID;

public class UUIDAdapter extends YamlAdapter {

    public UUIDAdapter() {
        super(UUID.class);
    }

    @Override
    protected <T> T deserializeVirtual(YamlValue yamlValue, TypeToken<T> token, YamlAdapterContext context) {
        if (yamlValue instanceof YamlString yamlString) {
            return unsafeCast(UUID.fromString(yamlString.getValue()));
        }
        throw new YamlDeserializationException(yamlValue, token);
    }

    @Override
    protected <T> YamlValue serializeVirtual(Object object, TypeToken<T> token, YamlAdapterContext context) {
        UUID uuid = unsafeCast(object);
        return new YamlString(uuid.toString());
    }
}
