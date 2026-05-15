package me.example.yaml.value;

import me.example.exception.runtime.UnsupportedSubclassException;
import me.example.optional.Nullable;
import me.example.yaml.exception.YamlInterpreterException;
import me.example.yaml.value.abs.YamlScalar;
import me.example.yaml.value.abs.YamlValue;
import me.example.yaml.value.type.*;
import org.jetbrains.annotations.Contract;
import org.snakeyaml.engine.v2.common.ScalarStyle;
import org.snakeyaml.engine.v2.nodes.*;

import java.math.BigDecimal;
import java.math.BigInteger;
import java.util.ArrayList;
import java.util.List;

import static org.snakeyaml.engine.v2.common.FlowStyle.AUTO;
import static org.snakeyaml.engine.v2.common.ScalarStyle.DOUBLE_QUOTED;
import static org.snakeyaml.engine.v2.common.ScalarStyle.PLAIN;
import static org.snakeyaml.engine.v2.nodes.Tag.*;

public class YamlConverter {

    private final boolean allowPlainStrings;

    public YamlConverter() {
        this(true);
    }

    public YamlConverter(boolean allowPlainStrings) {
        this.allowPlainStrings = allowPlainStrings;
    }

    @Contract("null -> null")
    public YamlValue interpret(Node node) {
        if (node == null) {
            return null;
        }
        return switch (node) {
            case ScalarNode scalar -> this.interpretScalar(scalar);
            case SequenceNode sequence -> this.interpretSequence(sequence);
            case MappingNode mapping -> this.interpretMapping(mapping);
            default -> throw new UnsupportedSubclassException(node.getClass());
        };
    }

    @Contract("null -> null")
    public Node emit(YamlValue yamlValue) {
        if (yamlValue == null) {
            return null;
        }
        return switch (yamlValue) {
            case YamlNull ignored -> new ScalarNode(NULL, "null", PLAIN);
            case YamlBoolean yaml -> new ScalarNode(BOOL, String.valueOf(yaml.getValue()), PLAIN);
            case YamlInteger yaml -> new ScalarNode(INT, String.valueOf(yaml.getValue()), PLAIN);
            case YamlFloat yaml -> new ScalarNode(FLOAT, String.valueOf(yaml.getValue()), PLAIN);
            case YamlString yaml -> {
                if (!allowPlainStrings) {
                    // this check is logically unnecessary due to the fact that when
                    // !allowPlainStrings then the try-catch statement will always throw
                    // it's there for a faster elimination
                    yield new ScalarNode(STR, yaml.getValue(), DOUBLE_QUOTED);
                }

                try {
                    YamlScalar potential = this.interpretScalar(yaml.getValue(), PLAIN);
                    if (potential instanceof YamlString) {
                        yield new ScalarNode(STR, yaml.getValue(), PLAIN);
                    }
                } catch (YamlInterpreterException ignored) {}
                // if the interpreter won't interpret the PLAIN value as YamlString due to
                // a) interpreting it as another type
                // b) throwing YamlInterpreterException (only happens when !allowPlainStrings)
                // then return DOUBLE_QUOTED string
                yield new ScalarNode(STR, yaml.getValue(), DOUBLE_QUOTED);
            }
            case YamlSequence yaml -> {
                List<Node> elements = new ArrayList<>();
                for (YamlValue yamlElement : yaml.getElements()) {
                    elements.add(emit(yamlElement));
                }
                yield new SequenceNode(SEQ, elements, AUTO);
            }
            case YamlMapping yaml -> {
                List<NodeTuple> elements = new ArrayList<>();
                for (YamlTuple yamlTuple : yaml.getElements()) {
                    elements.add(new NodeTuple(
                            this.emit(yamlTuple.getKey()),
                            this.emit(yamlTuple.getValue())));
                }
                yield new MappingNode(MAP, elements, AUTO);
            }
            default -> throw new UnsupportedSubclassException(yamlValue.getClass());
        };
    }

    private YamlSequence interpretSequence(SequenceNode sequence) {
        List<YamlValue> elements = new ArrayList<>();
        for (Node raw : sequence.getValue() ) {
            elements.add(interpret(raw));
        }
        return new YamlSequence(elements);
    }

    private YamlMapping interpretMapping(MappingNode mapping) {
        List<YamlTuple> entries = new ArrayList<>();
        for (NodeTuple raw : mapping.getValue()) {
            Node key = raw.getKeyNode();
            Node value = raw.getValueNode();
            entries.add(new YamlTuple(interpret(key), interpret(value)));
        }
        return new YamlMapping(entries);
    }

    private YamlScalar interpretScalar(String value, ScalarStyle style) {
        Nullable.notNull(value);

        // String
        if (Nullable.notNull(style) != PLAIN) {
            return new YamlString(value);
        }

        String simplified = value.strip().toLowerCase();

        // keywords
        switch (simplified) {
            case "null", "none" -> {
                return YamlNull.NULL;
            }
            case "true" -> {
                return YamlBoolean.TRUE;
            }
            case "false" -> {
                return YamlBoolean.FALSE;
            }
            case "infinity", "+infinity" -> {
                return new YamlFloat(Double.POSITIVE_INFINITY);
            }
            case "-infinity" -> {
                return new YamlFloat(Double.NEGATIVE_INFINITY);
            }
            case "nan" -> {
                return new YamlFloat(Double.NaN);
            }
        }

        //  INTEGER NUMBERS
        // integer
        try {
            return YamlInteger.of(Integer.parseInt(simplified));
        } catch (NumberFormatException ignored) {}

        // long
        try {
            return YamlInteger.of(Long.parseLong(simplified));
        } catch (NumberFormatException ignored) {}

        // big int
        try {
            return YamlInteger.of(new BigInteger(simplified));
        } catch (NumberFormatException ignored) {}

        //  FLOATING NUMBERS
        // double
        try {
            return new YamlFloat(Double.parseDouble(simplified));
        } catch (NumberFormatException ignored) {}

        // big decimal
        try {
            return new YamlFloat(new BigDecimal(simplified));
        } catch (NumberFormatException ignored) {}

        if (allowPlainStrings) {
            return new YamlString(value);
        } else {
            throw new YamlInterpreterException("Couldn't interpret " + value + " as any of the possible types: String, Number, Boolean or Null");
        }
    }

    private YamlScalar interpretScalar(ScalarNode scalar) {
        return interpretScalar(scalar.getValue(), scalar.getScalarStyle());
    }
}
