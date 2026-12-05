package com.squareup.wire;

import androidx.compose.foundation.gestures.v;
import com.google.gson.TypeAdapter;
import com.google.gson.stream.JsonReader;
import com.google.gson.stream.JsonWriter;
import com.squareup.wire.Message;
import com.squareup.wire.Message.Builder;
import com.squareup.wire.internal.FieldOrOneOfBinding;
import com.squareup.wire.internal.RuntimeMessageAdapter;
import java.io.IOException;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.internal.Intrinsics;
import org.bouncycastle.crypto.params.SkeinParameters;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes4.dex */
@Metadata(d1 = {"\u0000L\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010%\n\u0002\u0010\u000e\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0000\u0018\u0000*\u0014\b\u0000\u0010\u0001*\u000e\u0012\u0004\u0012\u0002H\u0001\u0012\u0004\u0012\u0002H\u00030\u0002*\u0014\b\u0001\u0010\u0003*\u000e\u0012\u0004\u0012\u0002H\u0001\u0012\u0004\u0012\u0002H\u00030\u00042\b\u0012\u0004\u0012\u0002H\u00010\u0005:\u0001\u001bB1\u0012\u0012\u0010\u0006\u001a\u000e\u0012\u0004\u0012\u00028\u0000\u0012\u0004\u0012\u00028\u00010\u0007\u0012\u0014\u0010\b\u001a\u0010\u0012\f\u0012\n\u0012\u0006\u0012\u0004\u0018\u00010\n0\u00050\t¢\u0006\u0004\b\u000b\u0010\fJ\u001f\u0010\u0011\u001a\u00020\u00122\u0006\u0010\u0013\u001a\u00020\u00142\b\u0010\u0015\u001a\u0004\u0018\u00018\u0000H\u0016¢\u0006\u0002\u0010\u0016J\u0015\u0010\u0017\u001a\u00028\u00002\u0006\u0010\u0018\u001a\u00020\u0019H\u0016¢\u0006\u0002\u0010\u001aR\u001a\u0010\u0006\u001a\u000e\u0012\u0004\u0012\u00028\u0000\u0012\u0004\u0012\u00028\u00010\u0007X\u0082\u0004¢\u0006\u0002\n\u0000R\u001c\u0010\b\u001a\u0010\u0012\f\u0012\n\u0012\u0006\u0012\u0004\u0018\u00010\n0\u00050\tX\u0082\u0004¢\u0006\u0002\n\u0000R&\u0010\r\u001a\u001a\u0012\u0004\u0012\u00020\u000f\u0012\u0010\u0012\u000e\u0012\u0004\u0012\u00028\u0000\u0012\u0004\u0012\u00028\u00010\u00100\u000eX\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006\u001c"}, d2 = {"Lcom/squareup/wire/MessageTypeAdapter;", "M", "Lcom/squareup/wire/Message;", "B", "Lcom/squareup/wire/Message$Builder;", "Lcom/google/gson/TypeAdapter;", "messageAdapter", "Lcom/squareup/wire/internal/RuntimeMessageAdapter;", "jsonAdapters", "", "", "<init>", "(Lcom/squareup/wire/internal/RuntimeMessageAdapter;Ljava/util/List;)V", "nameToField", "", "", "Lcom/squareup/wire/MessageTypeAdapter$JsonField;", "write", "", "out", "Lcom/google/gson/stream/JsonWriter;", "message", "(Lcom/google/gson/stream/JsonWriter;Lcom/squareup/wire/Message;)V", "read", "input", "Lcom/google/gson/stream/JsonReader;", "(Lcom/google/gson/stream/JsonReader;)Lcom/squareup/wire/Message;", "JsonField", "wire-gson-support"}, k = 1, mv = {2, 0, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
public final class MessageTypeAdapter<M extends Message<M, B>, B extends Message.Builder<M, B>> extends TypeAdapter<M> {

    @NotNull
    private final List<TypeAdapter<Object>> jsonAdapters;

    @NotNull
    private final RuntimeMessageAdapter<M, B> messageAdapter;

    @NotNull
    private final Map<String, JsonField<M, B>> nameToField;

    @Metadata(d1 = {"\u00008\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\n\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\b\u0086\b\u0018\u0000*\u0014\b\u0002\u0010\u0001*\u000e\u0012\u0004\u0012\u0002H\u0001\u0012\u0004\u0012\u0002H\u00030\u0002*\u0014\b\u0003\u0010\u0003*\u000e\u0012\u0004\u0012\u0002H\u0001\u0012\u0004\u0012\u0002H\u00030\u00042\u00020\u0005B+\u0012\u000e\u0010\u0006\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00050\u0007\u0012\u0012\u0010\b\u001a\u000e\u0012\u0004\u0012\u00028\u0002\u0012\u0004\u0012\u00028\u00030\t¢\u0006\u0004\b\n\u0010\u000bJ\u0011\u0010\u0010\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00050\u0007HÆ\u0003J\u0015\u0010\u0011\u001a\u000e\u0012\u0004\u0012\u00028\u0002\u0012\u0004\u0012\u00028\u00030\tHÆ\u0003J=\u0010\u0012\u001a\u000e\u0012\u0004\u0012\u00028\u0002\u0012\u0004\u0012\u00028\u00030\u00002\u0010\b\u0002\u0010\u0006\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00050\u00072\u0014\b\u0002\u0010\b\u001a\u000e\u0012\u0004\u0012\u00028\u0002\u0012\u0004\u0012\u00028\u00030\tHÆ\u0001J\u0013\u0010\u0013\u001a\u00020\u00142\b\u0010\u0015\u001a\u0004\u0018\u00010\u0005HÖ\u0003J\t\u0010\u0016\u001a\u00020\u0017HÖ\u0001J\t\u0010\u0018\u001a\u00020\u0019HÖ\u0001R\u0019\u0010\u0006\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00050\u0007¢\u0006\b\n\u0000\u001a\u0004\b\f\u0010\rR\u001d\u0010\b\u001a\u000e\u0012\u0004\u0012\u00028\u0002\u0012\u0004\u0012\u00028\u00030\t¢\u0006\b\n\u0000\u001a\u0004\b\u000e\u0010\u000f¨\u0006\u001a"}, d2 = {"Lcom/squareup/wire/MessageTypeAdapter$JsonField;", "M", "Lcom/squareup/wire/Message;", "B", "Lcom/squareup/wire/Message$Builder;", "", "adapter", "Lcom/google/gson/TypeAdapter;", "fieldBinding", "Lcom/squareup/wire/internal/FieldOrOneOfBinding;", "<init>", "(Lcom/google/gson/TypeAdapter;Lcom/squareup/wire/internal/FieldOrOneOfBinding;)V", "getAdapter", "()Lcom/google/gson/TypeAdapter;", "getFieldBinding", "()Lcom/squareup/wire/internal/FieldOrOneOfBinding;", "component1", "component2", "copy", "equals", "", "other", "hashCode", "", "toString", "", "wire-gson-support"}, k = 1, mv = {2, 0, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
    public static final /* data */ class JsonField<M extends Message<M, B>, B extends Message.Builder<M, B>> {

        @NotNull
        private final TypeAdapter<Object> adapter;

        @NotNull
        private final FieldOrOneOfBinding<M, B> fieldBinding;

        public JsonField(@NotNull TypeAdapter<Object> typeAdapter, @NotNull FieldOrOneOfBinding<M, B> fieldOrOneOfBinding) {
            typeAdapter.getClass();
            fieldOrOneOfBinding.getClass();
            this.adapter = typeAdapter;
            this.fieldBinding = fieldOrOneOfBinding;
        }

        /* JADX WARN: Multi-variable type inference failed */
        public static /* synthetic */ JsonField copy$default(JsonField jsonField, TypeAdapter typeAdapter, FieldOrOneOfBinding fieldOrOneOfBinding, int i2, Object obj) {
            if ((i2 & 1) != 0) {
                typeAdapter = jsonField.adapter;
            }
            if ((i2 & 2) != 0) {
                fieldOrOneOfBinding = jsonField.fieldBinding;
            }
            return jsonField.copy(typeAdapter, fieldOrOneOfBinding);
        }

        @NotNull
        public final TypeAdapter<Object> component1() {
            return this.adapter;
        }

        @NotNull
        public final FieldOrOneOfBinding<M, B> component2() {
            return this.fieldBinding;
        }

        @NotNull
        public final JsonField<M, B> copy(@NotNull TypeAdapter<Object> adapter, @NotNull FieldOrOneOfBinding<M, B> fieldBinding) {
            adapter.getClass();
            fieldBinding.getClass();
            return new JsonField<>(adapter, fieldBinding);
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof JsonField)) {
                return false;
            }
            JsonField jsonField = (JsonField) other;
            return Intrinsics.e(this.adapter, jsonField.adapter) && Intrinsics.e(this.fieldBinding, jsonField.fieldBinding);
        }

        @NotNull
        public final TypeAdapter<Object> getAdapter() {
            return this.adapter;
        }

        @NotNull
        public final FieldOrOneOfBinding<M, B> getFieldBinding() {
            return this.fieldBinding;
        }

        public int hashCode() {
            return this.fieldBinding.hashCode() + (this.adapter.hashCode() * 31);
        }

        @NotNull
        public String toString() {
            return "JsonField(adapter=" + this.adapter + ", fieldBinding=" + this.fieldBinding + ')';
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public MessageTypeAdapter(@NotNull RuntimeMessageAdapter<M, B> runtimeMessageAdapter, @NotNull List<? extends TypeAdapter<Object>> list) {
        runtimeMessageAdapter.getClass();
        list.getClass();
        this.messageAdapter = runtimeMessageAdapter;
        this.jsonAdapters = list;
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        int size = list.size();
        for (int i2 = 0; i2 < size; i2++) {
            JsonField jsonField = new JsonField(this.jsonAdapters.get(i2), this.messageAdapter.getFieldBindingsArray()[i2]);
            linkedHashMap.put(this.messageAdapter.getJsonNames().get(i2), jsonField);
            String str = this.messageAdapter.getJsonAlternateNames().get(i2);
            if (str != null) {
                linkedHashMap.put(str, jsonField);
            }
        }
        this.nameToField = linkedHashMap;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit write$lambda$1(JsonWriter jsonWriter, String str, Object obj, TypeAdapter typeAdapter) throws IOException {
        str.getClass();
        typeAdapter.getClass();
        jsonWriter.name(str);
        typeAdapter.write(jsonWriter, obj);
        return Unit.f87273a;
    }

    @Override // com.google.gson.TypeAdapter
    @NotNull
    /* JADX INFO: renamed from: read */
    public M read2(@NotNull JsonReader input) throws IOException {
        input.getClass();
        B bNewBuilder = this.messageAdapter.newBuilder();
        input.beginObject();
        while (input.hasNext()) {
            JsonField<M, B> jsonField = this.nameToField.get(input.nextName());
            if (jsonField == null) {
                input.skipValue();
            } else {
                Object obj = jsonField.getAdapter().read2(input);
                if (obj != null) {
                    jsonField.getFieldBinding().set(bNewBuilder, obj);
                }
            }
        }
        input.endObject();
        return (M) bNewBuilder.build();
    }

    @Override // com.google.gson.TypeAdapter
    public void write(@NotNull JsonWriter out, M message) throws IOException {
        out.getClass();
        out.beginObject();
        this.messageAdapter.writeAllFields(message, this.jsonAdapters, null, new v(out, 7));
        out.endObject();
    }
}
