package net.impactdev.impactor.api.config;

import net.impactdev.impactor.api.config.adapter.ConfigurationAdapter;
import net.impactdev.impactor.api.config.key.ConfigKey;

import java.lang.reflect.Modifier;
import java.util.Arrays;
import java.util.List;

final class KeyedConfigurationImpl implements KeyedConfiguration {

    private final ConfigurationAdapter adapter;
    private final List<? extends ConfigKey<?>> keys;
    private final ValuesMap values;

    public KeyedConfigurationImpl(ConfigurationAdapter adapter, List<? extends ConfigKey<?>> keys) {
        this.adapter = adapter;
        this.keys = keys;
        this.values = new ValuesMap(keys.size());

        this.load(true);
    }

    @Override
    public <T> T get(ConfigKey<T> key) {
        return this.values.get(key);
    }

    @Override
    public void reload() {
        this.adapter.reload();
        this.load(false);
    }

    private void load(boolean initial) {
        for (ConfigKey<?> key : this.keys) {
            if (initial || key.reloadable()) {
                this.values.put(key, key.get(this.adapter));
            }
        }
    }

    static final class ValuesMap {
        private final Object[] values;

        public ValuesMap(int size) {
            this.values = new Object[size];
        }

        @SuppressWarnings("unchecked")
        public <T> T get(ConfigKey<T> key) {
            return (T) this.values[key.ordinal()];
        }

        public void put(ConfigKey<?> key, Object value) {
            this.values[key.ordinal()] = value;
        }
    }

    static final class KeyedConfigurationBuilder implements Builder {

        private ConfigurationAdapter adapter;
        private List<? extends ConfigKey<?>> keys;

        @Override
        public Builder adapter(ConfigurationAdapter adapter) {
            this.adapter = adapter;
            return this;
        }

        @Override
        public Builder keys(Class<?> provider) {
            this.keys = initialize(provider);
            return this;
        }

        @Override
        public KeyedConfiguration build() {
            return new KeyedConfigurationImpl(this.adapter, this.keys);
        }

        private static List<? extends ConfigKey<?>> initialize(Class<?> provider) {
            var keys = Arrays.stream(provider.getFields())
                    .filter(f -> Modifier.isStatic(f.getModifiers()))
                    .filter(f -> ConfigKey.class.equals(f.getType()))
                    .map(f -> {
                        try {
                            return (ConfigKey<?>) f.get(null);
                        } catch (IllegalAccessException e) {
                            throw new RuntimeException(e);
                        }
                    })
                    .toList();

            for (int i = 0; i < keys.size(); i++) {
                var mutable = (ConfigKey.Mutable) keys.get(i);
                mutable.setOrdinal(i);
            }

            return keys;
        }
    }
}
