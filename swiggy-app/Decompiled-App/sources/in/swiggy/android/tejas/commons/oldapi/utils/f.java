package in.swiggy.android.tejas.commons.oldapi.utils;

import com.google.gson.JsonElement;
import com.google.gson.JsonObject;
import com.google.gson.TypeAdapter;
import com.google.gson.stream.JsonReader;
import com.google.gson.stream.JsonWriter;
import java.io.IOException;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes7.dex */
public final class f extends TypeAdapter {
    final /* synthetic */ e this$0;

    public f(e eVar) {
        this.this$0 = eVar;
    }

    @Override // com.google.gson.TypeAdapter
    /* JADX INFO: renamed from: read */
    public final Object read2(JsonReader jsonReader) {
        JsonElement jsonElement;
        jsonReader.getClass();
        TypeAdapter typeAdapter = this.this$0.elementAdapter;
        JsonObject asJsonObject = (typeAdapter == null || (jsonElement = (JsonElement) typeAdapter.read2(jsonReader)) == null) ? null : jsonElement.getAsJsonObject();
        TypeAdapter typeAdapter2 = this.this$0.baseTypeAdapter;
        Boolean boolValueOf = asJsonObject != null ? Boolean.valueOf(asJsonObject.has("data")) : null;
        Boolean bool = Boolean.TRUE;
        if (Intrinsics.e(boolValueOf, bool)) {
            JsonElement jsonElement2 = asJsonObject != null ? asJsonObject.get("data") : null;
            boolean zE = Intrinsics.e(jsonElement2 != null ? Boolean.valueOf(jsonElement2.isJsonArray()) : null, bool);
            e eVar = this.this$0;
            typeAdapter2 = zE ? eVar.hybridWidgetTypeAdapter : eVar.normalWidgetTypeAdapter;
        }
        if (typeAdapter2 != null) {
            return (in.swiggy.android.tejas.commons.oldapi.models.listing.cards.a) typeAdapter2.fromJsonTree(asJsonObject);
        }
        return null;
    }

    @Override // com.google.gson.TypeAdapter
    public final void write(JsonWriter jsonWriter, Object obj) throws IOException {
        in.swiggy.android.tejas.commons.oldapi.models.listing.cards.a aVar = (in.swiggy.android.tejas.commons.oldapi.models.listing.cards.a) obj;
        jsonWriter.getClass();
        aVar.getClass();
        boolean z = aVar instanceof in.swiggy.android.tejas.commons.oldapi.models.listing.b;
        e eVar = this.this$0;
        if (z) {
            TypeAdapter typeAdapter = eVar.normalWidgetTypeAdapter;
            typeAdapter.getClass();
            typeAdapter.write(jsonWriter, aVar);
        } else if (aVar instanceof in.swiggy.android.tejas.commons.oldapi.models.listing.a) {
            TypeAdapter typeAdapter2 = eVar.hybridWidgetTypeAdapter;
            typeAdapter2.getClass();
            typeAdapter2.write(jsonWriter, aVar);
        } else {
            TypeAdapter typeAdapter3 = eVar.baseTypeAdapter;
            typeAdapter3.getClass();
            typeAdapter3.write(jsonWriter, aVar);
        }
    }
}
