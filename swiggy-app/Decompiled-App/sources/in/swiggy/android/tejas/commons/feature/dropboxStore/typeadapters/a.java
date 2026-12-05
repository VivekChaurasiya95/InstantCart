package in.swiggy.android.tejas.commons.feature.dropboxStore.typeadapters;

import com.google.gson.JsonElement;
import com.google.gson.JsonObject;
import com.google.gson.JsonParseException;
import com.google.gson.JsonPrimitive;
import com.google.gson.TypeAdapter;
import com.google.gson.internal.Streams;
import com.google.gson.stream.JsonReader;
import com.google.gson.stream.JsonWriter;
import java.io.IOException;
import java.util.LinkedHashMap;
import java.util.Map;

/* JADX INFO: loaded from: classes7.dex */
public final class a extends TypeAdapter {
    final /* synthetic */ b this$0;
    final /* synthetic */ Map val$labelToDelegate;
    final /* synthetic */ Map val$subtypeToDelegate;

    public a(b bVar, LinkedHashMap linkedHashMap, LinkedHashMap linkedHashMap2) {
        this.this$0 = bVar;
        this.val$labelToDelegate = linkedHashMap;
        this.val$subtypeToDelegate = linkedHashMap2;
    }

    @Override // com.google.gson.TypeAdapter
    /* JADX INFO: renamed from: read */
    public final Object read2(JsonReader jsonReader) {
        JsonElement jsonElement = Streams.parse(jsonReader);
        JsonElement jsonElementRemove = this.this$0.maintainType ? jsonElement.getAsJsonObject().get(this.this$0.typeFieldName) : jsonElement.getAsJsonObject().remove(this.this$0.typeFieldName);
        if (jsonElementRemove == null) {
            StringBuilder sb = new StringBuilder("cannot deserialize ");
            sb.append(this.this$0.baseType);
            String str = this.this$0.typeFieldName;
            sb.append(" because it does not define a field named ");
            sb.append(str);
            throw new JsonParseException(sb.toString());
        }
        String asString = jsonElementRemove.getAsString();
        TypeAdapter typeAdapter = (TypeAdapter) this.val$labelToDelegate.get(asString);
        if (typeAdapter != null) {
            return typeAdapter.fromJsonTree(jsonElement);
        }
        throw new JsonParseException("cannot deserialize " + this.this$0.baseType + " subtype named " + asString + "; did you forget to register a subtype?");
    }

    @Override // com.google.gson.TypeAdapter
    public final void write(JsonWriter jsonWriter, Object obj) throws IOException {
        Class<?> cls = obj.getClass();
        String str = (String) this.this$0.subtypeToLabel.get(cls);
        TypeAdapter typeAdapter = (TypeAdapter) this.val$subtypeToDelegate.get(cls);
        if (typeAdapter == null) {
            throw new JsonParseException("cannot serialize " + cls.getName() + "; did you forget to register a subtype?");
        }
        JsonObject asJsonObject = typeAdapter.toJsonTree(obj).getAsJsonObject();
        if (this.this$0.maintainType) {
            Streams.write(asJsonObject, jsonWriter);
            return;
        }
        JsonObject jsonObject = new JsonObject();
        if (asJsonObject.has(this.this$0.typeFieldName)) {
            throw new JsonParseException("cannot serialize " + cls.getName() + " because it already defines a field named " + this.this$0.typeFieldName);
        }
        jsonObject.add(this.this$0.typeFieldName, new JsonPrimitive(str));
        for (Map.Entry<String, JsonElement> entry : asJsonObject.entrySet()) {
            jsonObject.add(entry.getKey(), entry.getValue());
        }
        Streams.write(jsonObject, jsonWriter);
    }
}
