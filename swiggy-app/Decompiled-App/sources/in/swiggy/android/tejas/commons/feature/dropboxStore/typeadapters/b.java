package in.swiggy.android.tejas.commons.feature.dropboxStore.typeadapters;

import com.google.gson.TypeAdapter;
import com.google.gson.internal.c;
import com.google.gson.reflect.TypeToken;
import in.swiggy.android.tejas.commons.feature.listing.ListingCardEntity;
import java.util.LinkedHashMap;
import java.util.Map;

/* JADX INFO: loaded from: classes.dex */
public final class b extends in.swiggy.android.commons.utils.gson.typeAdaptorFactory.a {
    private final Map<String, Class<?>> labelToSubtype = new LinkedHashMap();
    private final Map<Class<?>, String> subtypeToLabel = new LinkedHashMap();
    private final Class<?> baseType = ListingCardEntity.class;
    private final String typeFieldName = "type";
    private final boolean maintainType = false;

    @Override // in.swiggy.android.commons.utils.gson.typeAdaptorFactory.a
    public final TypeAdapter a(in.swiggy.android.commons.utils.gson.a aVar, TypeToken typeToken) {
        if (typeToken.getRawType() != this.baseType) {
            return null;
        }
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        LinkedHashMap linkedHashMap2 = new LinkedHashMap();
        for (Map.Entry<String, Class<?>> entry : this.labelToSubtype.entrySet()) {
            TypeAdapter delegateAdapter = aVar.f31976a.getDelegateAdapter(this, TypeToken.get((Class) entry.getValue()));
            linkedHashMap.put(entry.getKey(), delegateAdapter);
            linkedHashMap2.put(entry.getValue(), delegateAdapter);
        }
        return new a(this, linkedHashMap, linkedHashMap2).nullSafe();
    }

    public final void f(Class cls) {
        String simpleName = cls.getSimpleName();
        if (this.subtypeToLabel.containsKey(cls) || this.labelToSubtype.containsKey(simpleName)) {
            c.t("types and labels must be unique");
        } else {
            this.labelToSubtype.put(simpleName, cls);
            this.subtypeToLabel.put(cls, simpleName);
        }
    }
}
