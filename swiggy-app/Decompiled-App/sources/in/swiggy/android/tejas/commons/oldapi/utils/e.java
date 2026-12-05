package in.swiggy.android.tejas.commons.oldapi.utils;

import com.google.gson.JsonElement;
import com.google.gson.TypeAdapter;
import com.google.gson.reflect.TypeToken;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes.dex */
public final class e extends in.swiggy.android.commons.utils.gson.typeAdaptorFactory.a {

    @NotNull
    public static final a Companion = new a(0);
    private static final String TAG = e.class.getSimpleName();
    private TypeAdapter<in.swiggy.android.tejas.commons.oldapi.models.listing.cards.a> baseTypeAdapter;
    private TypeAdapter<JsonElement> elementAdapter;
    private TypeAdapter<in.swiggy.android.tejas.commons.oldapi.models.listing.a> hybridWidgetTypeAdapter;
    private TypeAdapter<in.swiggy.android.tejas.commons.oldapi.models.listing.b> normalWidgetTypeAdapter;

    @Override // in.swiggy.android.commons.utils.gson.typeAdaptorFactory.a
    public final TypeAdapter a(in.swiggy.android.commons.utils.gson.a aVar, TypeToken typeToken) {
        typeToken.getClass();
        if (!in.swiggy.android.tejas.commons.oldapi.models.listing.cards.a.class.isAssignableFrom(typeToken.getRawType())) {
            return null;
        }
        this.baseTypeAdapter = aVar.f31976a.getDelegateAdapter(this, TypeToken.get(in.swiggy.android.tejas.commons.oldapi.models.listing.cards.a.class));
        this.normalWidgetTypeAdapter = aVar.f31976a.getDelegateAdapter(this, TypeToken.get(in.swiggy.android.tejas.commons.oldapi.models.listing.b.class));
        this.hybridWidgetTypeAdapter = aVar.f31976a.getDelegateAdapter(this, TypeToken.get(in.swiggy.android.tejas.commons.oldapi.models.listing.a.class));
        this.elementAdapter = aVar.f31976a.getAdapter(JsonElement.class);
        TypeAdapter typeAdapterNullSafe = new f(this).nullSafe();
        typeAdapterNullSafe.getClass();
        return typeAdapterNullSafe;
    }

    public static final class a {
        public /* synthetic */ a(int i2) {
            this();
        }

        private a() {
        }
    }
}
