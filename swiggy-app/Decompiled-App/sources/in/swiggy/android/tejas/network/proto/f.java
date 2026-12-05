package in.swiggy.android.tejas.network.proto;

import com.google.gson.TypeAdapter;
import com.google.gson.internal.GsonTypes;
import com.google.gson.reflect.TypeToken;
import com.squareup.wire.Message;
import com.squareup.wire.ProtoAdapter;
import java.lang.annotation.Annotation;
import java.lang.reflect.Type;
import org.jetbrains.annotations.NotNull;
import retrofit2.Converter;
import retrofit2.Retrofit;

/* JADX INFO: loaded from: classes.dex */
public final class f extends Converter.Factory {

    @NotNull
    public static final e Companion = new e(0);
    private final boolean streaming = false;

    @NotNull
    private final in.swiggy.android.commons.utils.gson.d gson = in.swiggy.android.tejas.commons.utils.a.a();

    @Override // retrofit2.Converter.Factory
    public final Converter requestBodyConverter(Type type, Annotation[] annotationArr, Annotation[] annotationArr2, Retrofit retrofit) {
        type.getClass();
        annotationArr.getClass();
        annotationArr2.getClass();
        retrofit.getClass();
        if (!(type instanceof Class)) {
            return null;
        }
        Class cls = (Class) type;
        if (Message.class.isAssignableFrom(cls)) {
            return new l(ProtoAdapter.INSTANCE.get(cls), this.streaming);
        }
        TypeAdapter adapter = this.gson.f31976a.getAdapter(TypeToken.get(cls));
        in.swiggy.android.commons.utils.gson.d dVar = this.gson;
        adapter.getClass();
        return new in.swiggy.android.tejas.network.gson.c(dVar, adapter);
    }

    @Override // retrofit2.Converter.Factory
    public final Converter responseBodyConverter(Type type, Annotation[] annotationArr, Retrofit retrofit) {
        type.getClass();
        annotationArr.getClass();
        retrofit.getClass();
        if (!(type instanceof Class)) {
            return null;
        }
        Class cls = (Class) type;
        if (Message.class.isAssignableFrom(cls)) {
            return new m(ProtoAdapter.INSTANCE.get(cls), GsonTypes.getRawType(type).getName());
        }
        return null;
    }
}
