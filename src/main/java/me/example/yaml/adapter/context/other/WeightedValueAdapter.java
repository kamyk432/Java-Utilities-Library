package me.example.yaml.adapter.context.other;

import me.example.math.WeightedValue;
import me.example.reflection.TypeToken;
import me.example.yaml.adapter.core.YamlAdapter;
import me.example.yaml.adapter.core.YamlAdapterContext;
import me.example.yaml.exception.YamlDeserializationException;
import me.example.yaml.value.abs.YamlValue;
import me.example.yaml.value.type.YamlMapping;
import me.example.yaml.value.type.YamlString;

public class WeightedValueAdapter extends YamlAdapter {

    public WeightedValueAdapter() {
        super(WeightedValue.class);
    }

    private static final YamlValue VALUE = YamlString.of("value");
    private static final YamlValue WEIGHT = YamlString.of("weight");

    @Override
    protected <T> T deserializeVirtual(YamlValue yamlValue, TypeToken<T> token, YamlAdapterContext context) {
        if (!(yamlValue instanceof YamlMapping yamlMapping)) {
            throw new YamlDeserializationException(yamlValue, token);
        }
        TypeToken<?> valueToken = token.getParameterTypeOrObject(0);
        Object value = yamlMapping.getFirst(VALUE)
                .map(yaml -> context.deserialize(yaml, valueToken))
                .getOrThrow(); //todo: te throwy wszędzie
        int weight = yamlMapping.getFirst(WEIGHT)
                .map(yaml -> context.deserialize(yaml, int.class))
                .getOr(1);
        return unsafeCast(new WeightedValue<>(value, weight));
    }

    @Override
    protected <T> YamlValue serializeVirtual(Object object, TypeToken<T> token, YamlAdapterContext context) {
        WeightedValue<?> weightedValue = unsafeCast(object);
        TypeToken<?> valueToken = token.getParameterTypeOrObject(0);

        Object value = weightedValue.value();
        int weight = weightedValue.weight();

        return YamlMapping.builder()
                .add(VALUE, context.serialize(value, valueToken))
                .add(WEIGHT, context.serialize(weight, int.class))
                .build();
    }
}
