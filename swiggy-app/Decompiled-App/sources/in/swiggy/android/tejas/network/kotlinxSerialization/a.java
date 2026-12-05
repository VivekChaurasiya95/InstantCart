package in.swiggy.android.tejas.network.kotlinxSerialization;

import com.google.gson.internal.GsonTypes;
import in.swiggy.android.mvvm.home.viewmodel.t;
import java.lang.annotation.Annotation;
import java.lang.reflect.Type;
import kotlinx.serialization.json.s;
import okhttp3.MediaType;
import org.jetbrains.annotations.NotNull;
import retrofit2.Converter;
import retrofit2.Retrofit;

/* JADX INFO: loaded from: classes.dex */
public final class a extends Converter.Factory {

    @NotNull
    public static final C0127a Companion = new C0127a(0);

    @NotNull
    private final kotlinx.serialization.json.b json;

    private a() {
        this.json = s.a(new t(17));
    }

    @Override // retrofit2.Converter.Factory
    public final Converter requestBodyConverter(Type type, Annotation[] annotationArr, Annotation[] annotationArr2, Retrofit retrofit) {
        type.getClass();
        annotationArr.getClass();
        annotationArr2.getClass();
        retrofit.getClass();
        d dVar = new d(this.json);
        return new b(MediaType.INSTANCE.get("application/json; charset=utf-8"), dVar.c(type), dVar);
    }

    @Override // retrofit2.Converter.Factory
    public final Converter responseBodyConverter(Type type, Annotation[] annotationArr, Retrofit retrofit) {
        type.getClass();
        annotationArr.getClass();
        retrofit.getClass();
        d dVar = new d(this.json);
        return new c(dVar.c(type), dVar, GsonTypes.getRawType(type).getName());
    }

    /* JADX INFO: renamed from: in.swiggy.android.tejas.network.kotlinxSerialization.a$a, reason: collision with other inner class name */
    public static final class C0127a {
        public /* synthetic */ C0127a(int i2) {
            this();
        }

        private C0127a() {
        }
    }

    public /* synthetic */ a(int i2) {
        this();
    }
}
