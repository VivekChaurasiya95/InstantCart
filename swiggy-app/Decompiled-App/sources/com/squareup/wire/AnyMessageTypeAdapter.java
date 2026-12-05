package com.squareup.wire;

import com.facebook.appevents.internal.e;
import com.google.gson.Gson;
import com.google.gson.JsonElement;
import com.google.gson.TypeAdapter;
import com.google.gson.stream.JsonReader;
import com.google.gson.stream.JsonToken;
import com.google.gson.stream.JsonWriter;
import defpackage.w;
import java.io.IOException;
import java.util.Map;
import kotlin.Metadata;
import kotlin.reflect.c;
import org.bouncycastle.crypto.params.SkeinParameters;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes4.dex */
@Metadata(d1 = {"\u0000>\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010$\n\u0002\u0010\u000e\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B'\u0012\u0006\u0010\u0003\u001a\u00020\u0004\u0012\u0016\u0010\u0005\u001a\u0012\u0012\u0004\u0012\u00020\u0007\u0012\b\u0012\u0006\u0012\u0002\b\u00030\b0\u0006¢\u0006\u0004\b\t\u0010\nJ\u001a\u0010\r\u001a\u00020\u000e2\u0006\u0010\u000f\u001a\u00020\u00102\b\u0010\u0011\u001a\u0004\u0018\u00010\u0002H\u0016J\u0012\u0010\u0012\u001a\u0004\u0018\u00010\u00022\u0006\u0010\u0013\u001a\u00020\u0014H\u0016R\u000e\u0010\u0003\u001a\u00020\u0004X\u0082\u0004¢\u0006\u0002\n\u0000R\u001e\u0010\u0005\u001a\u0012\u0012\u0004\u0012\u00020\u0007\u0012\b\u0012\u0006\u0012\u0002\b\u00030\b0\u0006X\u0082\u0004¢\u0006\u0002\n\u0000R\u0014\u0010\u000b\u001a\b\u0012\u0004\u0012\u00020\f0\u0001X\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006\u0015"}, d2 = {"Lcom/squareup/wire/AnyMessageTypeAdapter;", "Lcom/google/gson/TypeAdapter;", "Lcom/squareup/wire/AnyMessage;", "gson", "Lcom/google/gson/Gson;", "typeUrlToAdapter", "", "", "Lcom/squareup/wire/ProtoAdapter;", "<init>", "(Lcom/google/gson/Gson;Ljava/util/Map;)V", "elementAdapter", "Lcom/google/gson/JsonElement;", "write", "", "writer", "Lcom/google/gson/stream/JsonWriter;", "value", "read", "reader", "Lcom/google/gson/stream/JsonReader;", "wire-gson-support"}, k = 1, mv = {2, 0, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
public final class AnyMessageTypeAdapter extends TypeAdapter<AnyMessage> {

    @NotNull
    private final TypeAdapter<JsonElement> elementAdapter;

    @NotNull
    private final Gson gson;

    @NotNull
    private final Map<String, ProtoAdapter<?>> typeUrlToAdapter;

    /* JADX WARN: Multi-variable type inference failed */
    public AnyMessageTypeAdapter(@NotNull Gson gson, @NotNull Map<String, ? extends ProtoAdapter<?>> map) {
        gson.getClass();
        map.getClass();
        this.gson = gson;
        this.typeUrlToAdapter = map;
        TypeAdapter<JsonElement> adapter = gson.getAdapter(JsonElement.class);
        adapter.getClass();
        this.elementAdapter = adapter;
    }

    /* JADX WARN: Can't rename method to resolve collision */
    @Override // com.google.gson.TypeAdapter
    /* JADX INFO: renamed from: read */
    public AnyMessage read2(@NotNull JsonReader reader) throws IOException {
        reader.getClass();
        if (reader.peek() == JsonToken.NULL) {
            reader.nextNull();
            return null;
        }
        JsonElement jsonElement = this.elementAdapter.read2(reader);
        JsonElement jsonElement2 = jsonElement.getAsJsonObject().get("@type");
        if (jsonElement2 == null) {
            kotlinx.io.a.r(reader.getPath(), "expected @type in ");
            return null;
        }
        String asString = jsonElement2.getAsString();
        ProtoAdapter<?> protoAdapter = this.typeUrlToAdapter.get(asString);
        if (protoAdapter == null) {
            StringBuilder sbV = w.v("Cannot resolve type: ", asString, " in ");
            sbV.append(reader.getPath());
            throw new IOException(sbV.toString());
        }
        Gson gson = this.gson;
        c type = protoAdapter.getType();
        type.getClass();
        TypeAdapter adapter = gson.getAdapter(e.u(type));
        adapter.getClass();
        Message<?, ?> message = (Message) adapter.fromJsonTree(jsonElement);
        AnyMessage.Companion companion = AnyMessage.INSTANCE;
        message.getClass();
        return companion.pack(message);
    }

    @Override // com.google.gson.TypeAdapter
    public void write(@NotNull JsonWriter writer, AnyMessage value) throws IOException {
        writer.getClass();
        if (value == null) {
            writer.nullValue();
            return;
        }
        writer.beginObject();
        writer.name("@type");
        writer.value(value.getTypeUrl());
        ProtoAdapter<?> protoAdapter = this.typeUrlToAdapter.get(value.getTypeUrl());
        if (protoAdapter == null) {
            kotlinx.io.a.r(value.getTypeUrl(), "Cannot find type for url: ");
            return;
        }
        Gson gson = this.gson;
        c type = protoAdapter.getType();
        type.getClass();
        TypeAdapter adapter = gson.getAdapter(e.u(type));
        adapter.getClass();
        Object objUnpack = value.unpack(protoAdapter);
        objUnpack.getClass();
        for (Map.Entry<String, JsonElement> entry : adapter.toJsonTree((Message) objUnpack).getAsJsonObject().entrySet()) {
            entry.getClass();
            String key = entry.getKey();
            key.getClass();
            JsonElement value2 = entry.getValue();
            value2.getClass();
            writer.name(key);
            this.elementAdapter.write(writer, value2);
        }
        writer.endObject();
    }
}
