package in.swiggy.android.tejas.network.gson;

import com.google.gson.TypeAdapter;
import com.google.gson.internal.GsonTypes;
import com.google.gson.reflect.TypeToken;
import java.lang.annotation.Annotation;
import java.lang.reflect.Type;
import org.jetbrains.annotations.NotNull;
import retrofit2.Converter;
import retrofit2.Retrofit;

/* JADX INFO: loaded from: classes.dex */
public final class b extends Converter.Factory {

    @NotNull
    public static final a Companion = new a(0);

    @NotNull
    private final in.swiggy.android.commons.utils.gson.c gsonWrapper;

    public b(in.swiggy.android.commons.utils.gson.d dVar) {
        this.gsonWrapper = dVar;
    }

    @Override // retrofit2.Converter.Factory
    public final Converter requestBodyConverter(Type type, Annotation[] annotationArr, Annotation[] annotationArr2, Retrofit retrofit) {
        type.getClass();
        annotationArr.getClass();
        annotationArr2.getClass();
        retrofit.getClass();
        TypeAdapter adapter = this.gsonWrapper.f31976a.getAdapter(TypeToken.get(type));
        in.swiggy.android.commons.utils.gson.c cVar = this.gsonWrapper;
        adapter.getClass();
        return new c(cVar, adapter);
    }

    @Override // retrofit2.Converter.Factory
    public final Converter responseBodyConverter(Type type, Annotation[] annotationArr, Retrofit retrofit) {
        type.getClass();
        annotationArr.getClass();
        retrofit.getClass();
        TypeAdapter adapter = this.gsonWrapper.f31976a.getAdapter(TypeToken.get(type));
        in.swiggy.android.commons.utils.gson.c cVar = this.gsonWrapper;
        adapter.getClass();
        return new d(cVar, adapter, GsonTypes.getRawType(type).getName());
    }
}
