package in.swiggy.android.tejas.commons.utils;

import com.google.gson.Gson;
import com.google.gson.TypeAdapter;
import com.google.gson.TypeAdapterFactory;
import com.google.gson.reflect.TypeToken;
import com.squareup.wire.WireEnum;

/* JADX INFO: loaded from: classes.dex */
public final class d implements TypeAdapterFactory {
    @Override // com.google.gson.TypeAdapterFactory
    public final TypeAdapter create(Gson gson, TypeToken typeToken) {
        gson.getClass();
        typeToken.getClass();
        if (WireEnum.class.isAssignableFrom(typeToken.getRawType())) {
            return new c(typeToken);
        }
        return null;
    }
}
