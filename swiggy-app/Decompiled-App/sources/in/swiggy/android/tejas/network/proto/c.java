package in.swiggy.android.tejas.network.proto;

import com.google.gson.JsonElement;
import com.google.gson.TypeAdapter;
import com.google.gson.internal.Streams;
import com.google.gson.stream.JsonReader;
import com.google.gson.stream.JsonWriter;
import java.io.IOException;

/* JADX INFO: loaded from: classes7.dex */
public final class c extends TypeAdapter {
    final /* synthetic */ TypeAdapter<Object> $wireAdapter;
    final /* synthetic */ d this$0;

    public c(TypeAdapter typeAdapter, d dVar) {
        this.$wireAdapter = typeAdapter;
        this.this$0 = dVar;
    }

    @Override // com.google.gson.TypeAdapter
    /* JADX INFO: renamed from: read */
    public final Object read2(JsonReader jsonReader) {
        jsonReader.getClass();
        return this.$wireAdapter.read2(jsonReader);
    }

    @Override // com.google.gson.TypeAdapter
    public final void write(JsonWriter jsonWriter, Object obj) throws IOException {
        jsonWriter.getClass();
        JsonElement jsonTree = this.$wireAdapter.toJsonTree(obj);
        if (obj != null) {
            d dVar = this.this$0;
            jsonTree.getClass();
            dVar.a(obj, jsonTree);
        }
        Streams.write(jsonTree, jsonWriter);
    }
}
