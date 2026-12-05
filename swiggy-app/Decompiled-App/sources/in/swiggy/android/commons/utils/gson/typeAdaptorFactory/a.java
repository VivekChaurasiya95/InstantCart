package in.swiggy.android.commons.utils.gson.typeAdaptorFactory;

import com.google.gson.Gson;
import com.google.gson.TypeAdapter;
import com.google.gson.TypeAdapterFactory;
import com.google.gson.reflect.TypeToken;

/* JADX INFO: loaded from: classes.dex */
public abstract class a implements TypeAdapterFactory {
    public abstract TypeAdapter a(in.swiggy.android.commons.utils.gson.a aVar, TypeToken typeToken);

    @Override // com.google.gson.TypeAdapterFactory
    public final TypeAdapter create(Gson gson, TypeToken typeToken) {
        gson.getClass();
        in.swiggy.android.commons.utils.gson.a aVar = new in.swiggy.android.commons.utils.gson.a();
        aVar.f31976a = gson;
        return a(aVar, typeToken);
    }
}
