package com.squareup.wire;

import com.google.gson.Gson;
import com.google.gson.JsonSyntaxException;
import com.google.gson.TypeAdapter;
import com.google.gson.reflect.TypeToken;
import com.google.gson.stream.JsonReader;
import com.google.gson.stream.JsonWriter;
import com.squareup.wire.internal.JsonFormatter;
import com.squareup.wire.internal.JsonIntegration;
import defpackage.w;
import java.io.IOException;
import java.lang.reflect.Type;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import kotlin.Metadata;
import org.bouncycastle.crypto.params.SkeinParameters;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes4.dex */
@Metadata(d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\n\bÀ\u0002\u0018\u00002\u0016\u0012\u0004\u0012\u00020\u0002\u0012\f\u0012\n\u0012\u0006\u0012\u0004\u0018\u00010\u00040\u00030\u0001:\u0003\u0016\u0017\u0018B\t\b\u0002¢\u0006\u0004\b\u0005\u0010\u0006J \u0010\u0007\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00040\u00032\u0006\u0010\b\u001a\u00020\u00022\u0006\u0010\t\u001a\u00020\nH\u0016J \u0010\u000b\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00040\u00032\u000e\u0010\f\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00040\u0003H\u0016J4\u0010\r\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00040\u00032\u0006\u0010\b\u001a\u00020\u00022\n\u0010\u000e\u001a\u0006\u0012\u0002\b\u00030\u000f2\u000e\u0010\u0010\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00040\u0003H\u0016J\u001c\u0010\u0011\u001a\b\u0012\u0004\u0012\u0002H\u00120\u0003\"\u0004\b\u0000\u0010\u0012*\b\u0012\u0004\u0012\u0002H\u00120\u0003J\u0018\u0010\u0013\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00040\u00032\u0006\u0010\b\u001a\u00020\u0002H\u0016J\u001c\u0010\u0014\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00040\u00032\n\u0010\u0015\u001a\u0006\u0012\u0002\b\u00030\u000fH\u0016¨\u0006\u0019"}, d2 = {"Lcom/squareup/wire/GsonJsonIntegration;", "Lcom/squareup/wire/internal/JsonIntegration;", "Lcom/google/gson/Gson;", "Lcom/google/gson/TypeAdapter;", "", "<init>", "()V", "frameworkAdapter", "framework", "type", "Ljava/lang/reflect/Type;", "listAdapter", "elementAdapter", "mapAdapter", "keyFormatter", "Lcom/squareup/wire/internal/JsonFormatter;", "valueAdapter", "serializeNulls", "T", "structAdapter", "formatterAdapter", "jsonStringAdapter", "FormatterJsonAdapter", "ListJsonAdapter", "MapJsonAdapter", "wire-gson-support"}, k = 1, mv = {2, 0, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
public final class GsonJsonIntegration extends JsonIntegration<Gson, TypeAdapter<Object>> {

    @NotNull
    public static final GsonJsonIntegration INSTANCE = new GsonJsonIntegration();

    @Metadata(d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0002\b\u0002\u0018\u0000*\b\b\u0000\u0010\u0001*\u00020\u00022\b\u0012\u0004\u0012\u0002H\u00010\u0003B\u0015\u0012\f\u0010\u0004\u001a\b\u0012\u0004\u0012\u00028\u00000\u0005¢\u0006\u0004\b\u0006\u0010\u0007J\u001d\u0010\b\u001a\u00020\t2\u0006\u0010\n\u001a\u00020\u000b2\u0006\u0010\f\u001a\u00028\u0000H\u0016¢\u0006\u0002\u0010\rJ\u0017\u0010\u000e\u001a\u0004\u0018\u00018\u00002\u0006\u0010\u000f\u001a\u00020\u0010H\u0016¢\u0006\u0002\u0010\u0011R\u0014\u0010\u0004\u001a\b\u0012\u0004\u0012\u00028\u00000\u0005X\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006\u0012"}, d2 = {"Lcom/squareup/wire/GsonJsonIntegration$FormatterJsonAdapter;", "T", "", "Lcom/google/gson/TypeAdapter;", "formatter", "Lcom/squareup/wire/internal/JsonFormatter;", "<init>", "(Lcom/squareup/wire/internal/JsonFormatter;)V", "write", "", "writer", "Lcom/google/gson/stream/JsonWriter;", "value", "(Lcom/google/gson/stream/JsonWriter;Ljava/lang/Object;)V", "read", "reader", "Lcom/google/gson/stream/JsonReader;", "(Lcom/google/gson/stream/JsonReader;)Ljava/lang/Object;", "wire-gson-support"}, k = 1, mv = {2, 0, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
    public static final class FormatterJsonAdapter<T> extends TypeAdapter<T> {

        @NotNull
        private final JsonFormatter<T> formatter;

        public FormatterJsonAdapter(@NotNull JsonFormatter<T> jsonFormatter) {
            jsonFormatter.getClass();
            this.formatter = jsonFormatter;
        }

        @Override // com.google.gson.TypeAdapter
        /* JADX INFO: renamed from: read */
        public T read2(@NotNull JsonReader reader) throws IOException {
            reader.getClass();
            String strNextString = reader.nextString();
            try {
                JsonFormatter<T> jsonFormatter = this.formatter;
                strNextString.getClass();
                return jsonFormatter.fromString(strNextString);
            } catch (RuntimeException unused) {
                StringBuilder sbV = w.v("decode failed: ", strNextString, " at path ");
                sbV.append(reader.getPath());
                throw new JsonSyntaxException(sbV.toString());
            }
        }

        @Override // com.google.gson.TypeAdapter
        public void write(@NotNull JsonWriter writer, @NotNull T value) throws IOException {
            writer.getClass();
            value.getClass();
            Object stringOrNumber = this.formatter.toStringOrNumber(value);
            if (stringOrNumber instanceof Number) {
                writer.value((Number) stringOrNumber);
            } else {
                stringOrNumber.getClass();
                writer.value((String) stringOrNumber);
            }
        }
    }

    @Metadata(d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010 \n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\b\u0002\u0018\u0000*\u0004\b\u0000\u0010\u00012\u0010\u0012\f\u0012\n\u0012\u0006\u0012\u0004\u0018\u0001H\u00010\u00030\u0002B\u0015\u0012\f\u0010\u0004\u001a\b\u0012\u0004\u0012\u00028\u00000\u0002¢\u0006\u0004\b\u0005\u0010\u0006J\u0018\u0010\u0007\u001a\n\u0012\u0006\u0012\u0004\u0018\u00018\u00000\u00032\u0006\u0010\b\u001a\u00020\tH\u0016J\"\u0010\n\u001a\u00020\u000b2\u0006\u0010\f\u001a\u00020\r2\u0010\u0010\u000e\u001a\f\u0012\u0006\u0012\u0004\u0018\u00018\u0000\u0018\u00010\u0003H\u0016R\u0014\u0010\u0004\u001a\b\u0012\u0004\u0012\u00028\u00000\u0002X\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006\u000f"}, d2 = {"Lcom/squareup/wire/GsonJsonIntegration$ListJsonAdapter;", "T", "Lcom/google/gson/TypeAdapter;", "", "single", "<init>", "(Lcom/google/gson/TypeAdapter;)V", "read", "reader", "Lcom/google/gson/stream/JsonReader;", "write", "", "writer", "Lcom/google/gson/stream/JsonWriter;", "value", "wire-gson-support"}, k = 1, mv = {2, 0, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
    public static final class ListJsonAdapter<T> extends TypeAdapter<List<? extends T>> {

        @NotNull
        private final TypeAdapter<T> single;

        public ListJsonAdapter(@NotNull TypeAdapter<T> typeAdapter) {
            typeAdapter.getClass();
            this.single = typeAdapter;
        }

        @Override // com.google.gson.TypeAdapter
        @NotNull
        /* JADX INFO: renamed from: read */
        public List<T> read2(@NotNull JsonReader reader) throws IOException {
            reader.getClass();
            ArrayList arrayList = new ArrayList();
            reader.beginArray();
            while (reader.hasNext()) {
                arrayList.add(this.single.read2(reader));
            }
            reader.endArray();
            return arrayList;
        }

        @Override // com.google.gson.TypeAdapter
        public void write(@NotNull JsonWriter writer, List<? extends T> value) throws IOException {
            writer.getClass();
            writer.beginArray();
            value.getClass();
            Iterator<? extends T> it = value.iterator();
            while (it.hasNext()) {
                this.single.write(writer, it.next());
            }
            writer.endArray();
        }
    }

    @Metadata(d1 = {"\u00002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010$\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\b\u0002\u0018\u0000*\b\b\u0000\u0010\u0001*\u00020\u0002*\u0004\b\u0001\u0010\u00032\u0014\u0012\u0010\u0012\u000e\u0012\u0004\u0012\u0002H\u0001\u0012\u0004\u0012\u0002H\u00030\u00050\u0004B#\u0012\f\u0010\u0006\u001a\b\u0012\u0004\u0012\u00028\u00000\u0007\u0012\f\u0010\b\u001a\b\u0012\u0004\u0012\u00028\u00010\u0004¢\u0006\u0004\b\t\u0010\nJ\u001c\u0010\u000b\u001a\u000e\u0012\u0004\u0012\u00028\u0000\u0012\u0004\u0012\u00028\u00010\u00052\u0006\u0010\f\u001a\u00020\rH\u0016J&\u0010\u000e\u001a\u00020\u000f2\u0006\u0010\u0010\u001a\u00020\u00112\u0014\u0010\u0012\u001a\u0010\u0012\u0004\u0012\u00028\u0000\u0012\u0004\u0012\u00028\u0001\u0018\u00010\u0005H\u0016R\u0014\u0010\u0006\u001a\b\u0012\u0004\u0012\u00028\u00000\u0007X\u0082\u0004¢\u0006\u0002\n\u0000R\u0014\u0010\b\u001a\b\u0012\u0004\u0012\u00028\u00010\u0004X\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006\u0013"}, d2 = {"Lcom/squareup/wire/GsonJsonIntegration$MapJsonAdapter;", "K", "", "V", "Lcom/google/gson/TypeAdapter;", "", "keyFormatter", "Lcom/squareup/wire/internal/JsonFormatter;", "valueAdapter", "<init>", "(Lcom/squareup/wire/internal/JsonFormatter;Lcom/google/gson/TypeAdapter;)V", "read", "reader", "Lcom/google/gson/stream/JsonReader;", "write", "", "writer", "Lcom/google/gson/stream/JsonWriter;", "value", "wire-gson-support"}, k = 1, mv = {2, 0, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
    public static final class MapJsonAdapter<K, V> extends TypeAdapter<Map<K, ? extends V>> {

        @NotNull
        private final JsonFormatter<K> keyFormatter;

        @NotNull
        private final TypeAdapter<V> valueAdapter;

        public MapJsonAdapter(@NotNull JsonFormatter<K> jsonFormatter, @NotNull TypeAdapter<V> typeAdapter) {
            jsonFormatter.getClass();
            typeAdapter.getClass();
            this.keyFormatter = jsonFormatter;
            this.valueAdapter = typeAdapter;
        }

        @Override // com.google.gson.TypeAdapter
        @NotNull
        /* JADX INFO: renamed from: read */
        public Map<K, V> read2(@NotNull JsonReader reader) throws IOException {
            reader.getClass();
            LinkedHashMap linkedHashMap = new LinkedHashMap();
            reader.beginObject();
            while (reader.hasNext()) {
                String strNextName = reader.nextName();
                JsonFormatter<K> jsonFormatter = this.keyFormatter;
                strNextName.getClass();
                K kFromString = jsonFormatter.fromString(strNextName);
                kFromString.getClass();
                V v = this.valueAdapter.read2(reader);
                v.getClass();
                linkedHashMap.put(kFromString, v);
            }
            reader.endObject();
            return linkedHashMap;
        }

        @Override // com.google.gson.TypeAdapter
        public void write(@NotNull JsonWriter writer, Map<K, ? extends V> value) throws IOException {
            writer.getClass();
            writer.beginObject();
            value.getClass();
            for (Map.Entry<K, ? extends V> entry : value.entrySet()) {
                K key = entry.getKey();
                V value2 = entry.getValue();
                writer.name(this.keyFormatter.toStringOrNumber(key).toString());
                this.valueAdapter.write(writer, value2);
            }
            writer.endObject();
        }
    }

    private GsonJsonIntegration() {
    }

    /* JADX WARN: Can't rename method to resolve collision */
    @Override // com.squareup.wire.internal.JsonIntegration
    @NotNull
    public TypeAdapter<Object> formatterAdapter(@NotNull JsonFormatter<?> jsonStringAdapter) {
        jsonStringAdapter.getClass();
        TypeAdapter<T> typeAdapterNullSafe = new FormatterJsonAdapter(jsonStringAdapter).nullSafe();
        typeAdapterNullSafe.getClass();
        return typeAdapterNullSafe;
    }

    @Override // com.squareup.wire.internal.JsonIntegration
    @NotNull
    public TypeAdapter<Object> frameworkAdapter(@NotNull Gson framework, @NotNull Type type) {
        framework.getClass();
        type.getClass();
        TypeAdapter<Object> typeAdapterNullSafe = framework.getAdapter(TypeToken.get(type)).nullSafe();
        typeAdapterNullSafe.getClass();
        return typeAdapterNullSafe;
    }

    @Override // com.squareup.wire.internal.JsonIntegration
    @NotNull
    public TypeAdapter<Object> listAdapter(@NotNull TypeAdapter<Object> elementAdapter) {
        elementAdapter.getClass();
        TypeAdapter<List<? extends T>> typeAdapterNullSafe = new ListJsonAdapter(elementAdapter).nullSafe();
        typeAdapterNullSafe.getClass();
        return typeAdapterNullSafe;
    }

    @NotNull
    /* JADX INFO: renamed from: mapAdapter, reason: avoid collision after fix types in other method */
    public TypeAdapter<Object> mapAdapter2(@NotNull Gson framework, @NotNull JsonFormatter<?> keyFormatter, @NotNull TypeAdapter<Object> valueAdapter) {
        framework.getClass();
        keyFormatter.getClass();
        valueAdapter.getClass();
        TypeAdapter<Map<K, ? extends V>> typeAdapterNullSafe = new MapJsonAdapter(keyFormatter, valueAdapter).nullSafe();
        typeAdapterNullSafe.getClass();
        return typeAdapterNullSafe;
    }

    @NotNull
    public final <T> TypeAdapter<T> serializeNulls(@NotNull final TypeAdapter<T> typeAdapter) {
        typeAdapter.getClass();
        return new TypeAdapter<T>() { // from class: com.squareup.wire.GsonJsonIntegration.serializeNulls.1
            @Override // com.google.gson.TypeAdapter
            /* JADX INFO: renamed from: read */
            public T read2(JsonReader reader) {
                reader.getClass();
                return typeAdapter.read2(reader);
            }

            @Override // com.google.gson.TypeAdapter
            public void write(JsonWriter writer, T value) {
                writer.getClass();
                boolean serializeNulls = writer.getSerializeNulls();
                writer.setSerializeNulls(true);
                try {
                    typeAdapter.write(writer, value);
                } finally {
                    writer.setSerializeNulls(serializeNulls);
                }
            }
        };
    }

    @Override // com.squareup.wire.internal.JsonIntegration
    @NotNull
    public TypeAdapter<Object> structAdapter(@NotNull Gson framework) {
        framework.getClass();
        TypeAdapter adapter = framework.getAdapter(Object.class);
        adapter.getClass();
        TypeAdapter<Object> typeAdapterNullSafe = serializeNulls(adapter).nullSafe();
        typeAdapterNullSafe.getClass();
        return typeAdapterNullSafe;
    }

    @Override // com.squareup.wire.internal.JsonIntegration
    public /* bridge */ /* synthetic */ TypeAdapter<Object> formatterAdapter(JsonFormatter jsonFormatter) {
        return formatterAdapter((JsonFormatter<?>) jsonFormatter);
    }

    @Override // com.squareup.wire.internal.JsonIntegration
    public /* bridge */ /* synthetic */ TypeAdapter<Object> mapAdapter(Gson gson, JsonFormatter jsonFormatter, TypeAdapter<Object> typeAdapter) {
        return mapAdapter2(gson, (JsonFormatter<?>) jsonFormatter, typeAdapter);
    }
}
