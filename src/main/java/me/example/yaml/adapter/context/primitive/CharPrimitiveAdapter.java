package me.example.yaml.adapter.context.primitive;

import me.example.reflection.TypeToken;
import me.example.yaml.adapter.core.YamlAdapter;
import me.example.yaml.adapter.core.YamlAdapterContext;
import me.example.yaml.exception.YamlDeserializationException;
import me.example.yaml.value.abs.YamlValue;
import me.example.yaml.value.type.YamlString;

public class CharPrimitiveAdapter extends YamlAdapter {

    public CharPrimitiveAdapter() {
        super(char.class);
    }

    @Override
    protected <T> T deserializeVirtual(YamlValue yamlValue, TypeToken<T> token, YamlAdapterContext context) {
        if (yamlValue instanceof YamlString yamlString) {
            String string = yamlString.getValue();
            if (string.length() == 1) {
                return unsafeCast(string.charAt(0));
            }
        }
        throw new YamlDeserializationException(yamlValue, char.class);
    }

    @Override
    public final <T> YamlValue serializeVirtual(Object object, TypeToken<T> token, YamlAdapterContext context) {
        char value = (char) object;
        return new YamlString(String.valueOf(value));
    }
}
