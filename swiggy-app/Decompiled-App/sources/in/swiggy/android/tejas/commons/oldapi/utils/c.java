package in.swiggy.android.tejas.commons.oldapi.utils;

import com.google.gson.JsonElement;
import com.google.gson.JsonObject;
import com.google.gson.TypeAdapter;
import com.google.gson.stream.JsonReader;
import com.google.gson.stream.JsonWriter;
import in.swiggy.android.commons.utils.w;
import in.swiggy.android.tejas.commons.feature.listing.base.BaseCard;
import java.io.IOException;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Ref$ObjectRef;

/* JADX INFO: loaded from: classes7.dex */
public final class c extends TypeAdapter {
    final /* synthetic */ d this$0;

    public c(d dVar) {
        this.this$0 = dVar;
    }

    /* JADX WARN: Code duplicated, block: B:44:0x0095  */
    @Override // com.google.gson.TypeAdapter
    /* JADX INFO: renamed from: read */
    public final Object read2(JsonReader jsonReader) {
        String strL;
        Boolean boolValueOf;
        String str;
        TypeAdapter typeAdapter;
        JsonElement jsonElement;
        jsonReader.getClass();
        TypeAdapter typeAdapter2 = this.this$0.elementAdapter;
        JsonObject asJsonObject = (typeAdapter2 == null || (jsonElement = (JsonElement) typeAdapter2.read2(jsonReader)) == null) ? null : jsonElement.getAsJsonObject();
        TypeAdapter typeAdapter3 = this.this$0.cardTypeAdapter;
        if (typeAdapter3 != null) {
            strL = (String) typeAdapter3.fromJsonTree(asJsonObject != null ? asJsonObject.get("type") : null);
        } else {
            strL = null;
        }
        if (asJsonObject != null) {
            try {
                boolValueOf = Boolean.valueOf(asJsonObject.has("subtype"));
            } catch (Throwable th) {
                w.l(d.TAG, th);
            }
        } else {
            boolValueOf = null;
        }
        Boolean bool = Boolean.TRUE;
        if (Intrinsics.e(boolValueOf, bool)) {
            TypeAdapter typeAdapter4 = this.this$0.cardTypeAdapter;
            if (typeAdapter4 != null) {
                str = (String) typeAdapter4.fromJsonTree(asJsonObject != null ? asJsonObject.get("subtype") : null);
            } else {
                str = null;
            }
        } else {
            if (!Intrinsics.e(asJsonObject != null ? Boolean.valueOf(asJsonObject.has(d.POP_SUBTYPE)) : null, bool) || (typeAdapter = this.this$0.cardTypeAdapter) == null) {
                str = null;
            } else {
                str = (String) typeAdapter.fromJsonTree(asJsonObject != null ? asJsonObject.get(d.POP_SUBTYPE) : null);
            }
        }
        if (str != null) {
            strL = com.airbnb.lottie.compose.a.l(strL, str);
        }
        TypeAdapter typeAdapter5 = (strL == null || this.this$0.adapters.get(strL) == null) ? this.this$0.baseTypeAdapter : (TypeAdapter) this.this$0.adapters.get(strL);
        if (typeAdapter5 != null) {
            return (BaseCard) typeAdapter5.fromJsonTree(asJsonObject);
        }
        return null;
    }

    @Override // com.google.gson.TypeAdapter
    public final void write(JsonWriter jsonWriter, Object obj) throws IOException {
        BaseCard baseCard = (BaseCard) obj;
        jsonWriter.getClass();
        baseCard.getClass();
        Ref$ObjectRef ref$ObjectRef = new Ref$ObjectRef();
        ref$ObjectRef.f87429a = baseCard.getType();
        String subtype = baseCard.getSubtype();
        if (subtype != null && com.google.android.play.core.appupdate.b.v0(subtype)) {
            ref$ObjectRef.f87429a = ref$ObjectRef.f87429a + subtype;
        }
        boolean zT0 = com.google.android.play.core.appupdate.b.t0((String) ref$ObjectRef.f87429a);
        d dVar = this.this$0;
        TypeAdapter typeAdapter = zT0 ? dVar.baseTypeAdapter : (TypeAdapter) dVar.adapters.get(ref$ObjectRef.f87429a);
        Class cls = (Class) this.this$0.cardTypeSubtypeMap.get(ref$ObjectRef.f87429a);
        if (Intrinsics.e(cls != null ? Boolean.valueOf(cls.equals(baseCard.getClass())) : null, Boolean.TRUE)) {
            typeAdapter.getClass();
            typeAdapter.write(jsonWriter, baseCard);
        }
    }
}
