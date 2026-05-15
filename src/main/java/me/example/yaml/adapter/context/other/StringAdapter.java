package me.example.yaml.adapter.context.other;

import me.example.reflection.TypeToken;
import me.example.yaml.adapter.core.YamlAdapter;
import me.example.yaml.adapter.core.YamlAdapterContext;
import me.example.yaml.exception.YamlDeserializationException;
import me.example.yaml.value.abs.YamlValue;
import me.example.yaml.value.type.YamlString;

public class StringAdapter extends YamlAdapter {

    public StringAdapter() {
        super(String.class);
    }

    @Override
    protected <T> T deserializeVirtual(YamlValue yamlValue, TypeToken<T> token, YamlAdapterContext context) {
        if (!(yamlValue instanceof YamlString yamlString)) {
            throw new YamlDeserializationException(yamlValue, String.class);
        }
        return unsafeCast(yamlString.getValue(), token);
    }

    @Override
    protected <T> YamlValue serializeVirtual(Object object, TypeToken<T> token, YamlAdapterContext context) {
        String string = (String) object;
        return new YamlString(string);
    }
}
