package me.example.reflection;

import me.example.optional.Optional;

import java.lang.reflect.ParameterizedType;
import java.lang.reflect.Type;
import java.util.Objects;

public class TypeToken<T> {

    private final Type type;

    /**
     * constructor ONLY for anonymous subclasses
     */
    protected TypeToken() {
        Type superclass = getClass().getGenericSuperclass();
        if (!(superclass instanceof ParameterizedType parameterizedType)) {
            throw new RuntimeException("Missing type parameter.");
        }
        this.type = parameterizedType.getActualTypeArguments()[0];
    }

    /**
     * constructor for the Token which's
     * type parameter is insignificant and inaccessible
     * only {@code this.type} field matters
     */
    private TypeToken(Type type) {
        this.type = type;
    }

    public static TypeToken<?> ofArtificialType(Class<?> clazz, Type... parameters) {
        return new TypeToken<>(new ParameterizedType() {
            @Override
            public Type[] getActualTypeArguments() {
                return parameters;
            }

            @Override
            public Type getRawType() {
                return clazz;
            }

            @Override
            public Type getOwnerType() {
                return null;
            }
        });
    }

    public static TypeToken<?> ofType(Type type) {
        return new TypeToken<>(type);
    }

    public static <C> TypeToken<C> ofClazz(Class<C> clazz) {
        return new TypeToken<>(clazz);
    }

    public Class<?> getRawClazz() {
        if (type instanceof ParameterizedType param) {
            return (Class<?>) param.getRawType();
        }
        if (type instanceof Class<?> clazz) {
            return clazz;
        }
        throw new TypeTokenException("Invalid TypeToken. Provide a type token containing ParameterizedType or Class<?>");//todo moze dac to w konstruktorze od razu
    }

    public Type getType() {
        return type;
    }

    public Type[] getParameters() {
        if (type instanceof ParameterizedType param) {
            return param.getActualTypeArguments();
        }
        return new Type[0];
    }

    public Optional<TypeToken<?>> getParameterType(int index) {
        if (index < 0) {
            throw new RuntimeException("Index");//todo
        }
        Type[] parameters = getParameters();
        if (index < parameters.length) {
            return Optional.present(new TypeToken<>(parameters[index]));
        }
        return Optional.absent();
    }


    public TypeToken<?> getParameterTypeOrObject(int index) {
        return getParameterType(index).getOr(new TypeToken<>(){});
    }

    /**
     * Replace only the raw class of the type
     * @apiNote This method allows to create artificial and normally inaccessible Types like
     * {@code List<Integer>} -> {@code String<Integer>}
     * @return new TypeToken with base class replaced
     */
    public TypeToken<?> withRawClazz(Class<?> rawClazz) {
        return TypeToken.ofArtificialType(rawClazz, this.getParameters());
    }

    @Override
    public String toString() {
        return type.toString();//todo: moze ma to wygladac jak TypeToken(type.tostring), a te yamldeser exception by robily po prsotu token.gettype.tostring
    }

    @Override
    public boolean equals(Object object) {
        if (!(object instanceof TypeToken<?> that)) return false;
        return Objects.equals(this.type, that.type);
    }

    @Override
    public int hashCode() {
        return Objects.hashCode(type);
    }
}
