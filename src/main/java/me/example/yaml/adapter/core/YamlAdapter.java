package me.example.yaml.adapter.core;

import me.example.reflection.TypeToken;
import me.example.yaml.exception.YamlDeserializationException;
import me.example.yaml.exception.YamlSerializationException;
import me.example.yaml.value.abs.YamlValue;
import me.example.yaml.value.type.YamlNull;

import java.util.Collection;
import java.util.List;

public abstract class YamlAdapter implements YamlAdapterCollection {

    protected final Class<?> targetClazz;

    public YamlAdapter(Class<?> targetClazz) {
        this.targetClazz = targetClazz;
    }

    public final Class<?> getTargetClazz() {
        return this.targetClazz;
    }

    public boolean canAdapt(Class<?> clazz) {
        return getTargetClazz() == clazz;
    }

    @SuppressWarnings("unchecked")
    protected final <T> T unsafeCast(Object object) {
        return (T) object;
    }

    @SuppressWarnings("unchecked")
    protected final <T> T unsafeCast(Object object, TypeToken<T> token) {
        return (T) object;
    }

    @Override
    public final Collection<YamlAdapter> getAdapters() {
        return List.of(this);
    }

    /**
     * actual method to override and not expose outside
     * @return deserialized object, {@code null} if the yamlValue is null and {@code targetClazz} is not primitive
     * @throws YamlDeserializationException when the value is unserializable to expected type or the given type is invalid
     * @see #deserialize(YamlValue, TypeToken, YamlAdapterContext)
     */
    protected abstract <T> T deserializeVirtual(YamlValue yamlValue, TypeToken<T> token, YamlAdapterContext context);

    protected abstract <T> YamlValue serializeVirtual(Object object, TypeToken<T> token, YamlAdapterContext context);


    /**
     * the non-virtual method is exposed
     * they handle common scenarios when <ul>
     *     <li>{@code token} is invalid</li>
     *     <li>{@code token}'s raw class does not match the {@code targetClazz}</li>
     *     <li>{@code yamlValue} is {@link me.example.yaml.value.type.YamlNull}</li>
     *     <li>given {@code yamlValue} is null and {@code targetClazz} is primitive</li>
     *   </ul>
     * after the checks, the methods call {@link #deserializeVirtual(YamlValue, TypeToken, YamlAdapterContext)} which is ensured to receive valid input
     * @throws NullPointerException when either {@code yamlValue} or {@code context} is null
     */
    public final <T> T deserialize(YamlValue yamlValue, TypeToken<T> token, YamlAdapterContext context) {
        Class<?> rawClazz = token.getRawClazz();

        if (!this.canAdapt(rawClazz)) {
            throw new YamlDeserializationException("Type mismatch. Cannot deserialize " + token.getType().getTypeName() + " using deserializer of " + this.targetClazz.getTypeName());
        }

        if (yamlValue == null) {
            if (rawClazz.isPrimitive()) {
                throw new YamlDeserializationException(null, rawClazz);
            } else {
                return null;
            }
        }
        return deserializeVirtual(yamlValue, token, context);
    }


    //docs
    public final <T> YamlValue serialize(Object object, TypeToken<T> token, YamlAdapterContext context) {
        Class<?> rawClazz = token.getRawClazz();

        if (!this.canAdapt(rawClazz)) {
            throw new YamlSerializationException("Type mismatch. Cannot serialize " + token.getType().getTypeName() + " using serializer of " + this.targetClazz.getTypeName());
        }

        if (object == null) {
            if (rawClazz.isPrimitive()) {
                throw new YamlSerializationException("Cannot serialize null to " + targetClazz.getTypeName());//todo just pass the "null" and yeah
            } else {
                return YamlNull.NULL;
            }
        }
        return serializeVirtual(object, token, context);//todo: i think i am actually just trusting that the object.getCLass is the same as token.getRawclass
    }
}
