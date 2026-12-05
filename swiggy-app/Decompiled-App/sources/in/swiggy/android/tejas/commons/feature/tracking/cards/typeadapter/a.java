package in.swiggy.android.tejas.commons.feature.tracking.cards.typeadapter;

import androidx.camera.camera2.internal.l;
import com.google.gson.JsonElement;
import com.google.gson.JsonParseException;
import com.google.gson.TypeAdapter;
import com.google.gson.internal.Streams;
import com.google.gson.stream.JsonReader;
import com.google.gson.stream.JsonWriter;
import in.swiggy.android.tejas.commons.feature.tracking.cards.model.Card;
import in.swiggy.android.tejas.commons.feature.tracking.cards.model.CardContainer;

/* JADX INFO: loaded from: classes7.dex */
public final class a extends TypeAdapter {
    final /* synthetic */ b this$0;

    public a(b bVar) {
        this.this$0 = bVar;
    }

    @Override // com.google.gson.TypeAdapter
    /* JADX INFO: renamed from: read */
    public final Object read2(JsonReader jsonReader) {
        JsonElement jsonElement = Streams.parse(jsonReader);
        JsonElement jsonElement2 = jsonElement.getAsJsonObject().get("type");
        if (jsonElement2 == null) {
            throw new JsonParseException(l.l(this.this$0.baseType, "cannot deserialize ", " because it does not define a field named type"));
        }
        JsonElement jsonElement3 = jsonElement.getAsJsonObject().get("subtype");
        if (jsonElement3 == null) {
            throw new JsonParseException(l.l(this.this$0.baseType, "cannot deserialize ", " because it does not define a field named subtype"));
        }
        String asString = jsonElement2.getAsString();
        String asString2 = jsonElement3.getAsString();
        JsonElement jsonElement4 = jsonElement.getAsJsonObject().get("data");
        Card card = null;
        if (jsonElement4 != null) {
            TypeAdapter typeAdapter = (TypeAdapter) this.this$0.adapters.get(asString + asString2);
            if (typeAdapter != null) {
                card = (Card) typeAdapter.fromJsonTree(jsonElement4);
            }
        }
        CardContainer cardContainer = new CardContainer(null, null, null, 7, null);
        cardContainer.setType(asString);
        cardContainer.setCard(card);
        return cardContainer;
    }

    @Override // com.google.gson.TypeAdapter
    public final /* bridge */ /* synthetic */ void write(JsonWriter jsonWriter, Object obj) {
    }
}
