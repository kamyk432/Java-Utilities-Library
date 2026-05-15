package me.example.yaml.adapter.context.other;

//public class EnumAdapter extends YamlAdapter {
// unsure: czy ma sens. mozliwe ze zrobić to jako cos totalnie oddzielnego niz zwykly YamlAdapter. ale raczej bez sensu
//  nie ma sensu adpatera ROZNYCH klas T extends Enum<T>
//
//    public enum abc {
//        a,b,c
//    }
//
//    public EnumAdapter() {
//        super(Enum.class);
//    }
//
//    @Override
//    protected <T> T deserializeVirtual(YamlValue yamlValue, TypeToken<T> token, YamlAdapterContext context) {
//        if (yamlValue instanceof YamlString yamlString) {
//            abc.
//            Class<?> clazz = token.getRawClazz();
//            if (Enum.class.isAssignableFrom(clazz)) {
//                Class<? extends Enum<?>> enumerator = (Class<? extends Enum<?>>) clazz;
//            }
//            abc.values()
//        } else if (yamlValue instanceof YamlInteger yamlInteger) {
//
//        }
//        return throw new YamlDeserializationException(yamlValue, token);
//    }
//
//    @Override
//    protected <T> YamlValue serializeVirtual(Object object, TypeToken<T> token, YamlAdapterContext context) {
//        return null;
//    }
//}
