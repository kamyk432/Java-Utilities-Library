package me.example.yaml.adapter.context.other;

import me.example.math.infinity.Infinumber;
import me.example.math.operation.DoubleOperations;
import me.example.math.operation.IntegerOperations;
import me.example.math.operation.NumberOperations;
import me.example.reflection.TypeToken;
import me.example.yaml.adapter.core.YamlAdapter;
import me.example.yaml.adapter.core.YamlAdapterContext;
import me.example.yaml.exception.YamlDeserializationException;
import me.example.yaml.value.abs.YamlValue;
import me.example.yaml.value.type.YamlString;

import java.util.HashMap;
import java.util.Map;

public class InfinumberAdapter extends YamlAdapter  {

    private final Map<Class<?>, NumberOperations<?>> supportedClasses;

    public InfinumberAdapter() {
        super(InfinumberAdapter.class);
        this.supportedClasses = new HashMap<>();
        supportNumberClass(Integer.class, IntegerOperations.INSTANCE);
        supportNumberClass(Double.class, DoubleOperations.INSTANCE);
    }

    public <N extends Number & Comparable<N>> void supportNumberClass(Class<N> clazz, NumberOperations<N> operations) {
        supportedClasses.put(clazz, operations);
    }

//    @SuppressWarnings("unchecked")
    private <N> NumberOperations<?> getOperations(Class<N> clazz) {
        return supportedClasses.get(clazz);
    }

    @Override
    protected <T> T deserializeVirtual(YamlValue yamlValue, TypeToken<T> token, YamlAdapterContext context) {

        TypeToken<?> numberToken = token.getParameterTypeOrObject(0);
        Class<?> numberClazz = numberToken.getRawClazz();

        NumberOperations<?> operations = supportedClasses.get(numberClazz);
        if (operations == null) {
            throw new YamlDeserializationException("Unsupported number class: " + numberClazz);
        }

        if (yamlValue instanceof YamlString yamlString) {
            String string = yamlString.getValue().toLowerCase();
            if (string.equals("infinity") || string.equals("+infinity")) {
                return unsafeCast(Infinumber.infinity());
            }
            if (string.equals("-infinity")) {
                return unsafeCast(Infinumber.negativeInfinity());
            }
        }

        NumberOperations<?> operations1 = getOperations(numberClazz);

        return null;//todo
//        return unsafeCast(Infinumber.finite(numberClazz, operations1));
    }

    @Override
    protected <T> YamlValue serializeVirtual(Object object, TypeToken<T> token, YamlAdapterContext context) {
        Infinumber<?> infinumber = unsafeCast(object);
        if (infinumber.isPositiveInfinity()) {
            return YamlString.of("infinity");
        }
        if (infinumber.isNegativeInfinity()) {
            return YamlString.of("-infinity");
        }

        TypeToken<?> numberToken = token.getParameterTypeOrObject(0);

        return context.serialize(numberToken, infinumber.getRawNumber().getOrThrow());
    }
}
