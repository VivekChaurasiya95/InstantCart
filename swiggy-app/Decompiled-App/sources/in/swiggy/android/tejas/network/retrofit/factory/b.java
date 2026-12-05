package in.swiggy.android.tejas.network.retrofit.factory;

import java.lang.annotation.Annotation;
import java.lang.reflect.Type;
import okhttp3.ResponseBody;
import org.jetbrains.annotations.NotNull;
import retrofit2.Converter;
import retrofit2.Retrofit;

/* JADX INFO: loaded from: classes.dex */
public final class b extends Converter.Factory {

    @NotNull
    public static final a Companion = new a(0);

    public /* synthetic */ b(int i2) {
        this();
    }

    @Override // retrofit2.Converter.Factory
    public final Converter requestBodyConverter(Type type, Annotation[] annotationArr, Annotation[] annotationArr2, Retrofit retrofit) {
        type.getClass();
        annotationArr.getClass();
        annotationArr2.getClass();
        retrofit.getClass();
        return null;
    }

    @Override // retrofit2.Converter.Factory
    public final Converter responseBodyConverter(Type type, Annotation[] annotationArr, Retrofit retrofit) {
        type.getClass();
        annotationArr.getClass();
        retrofit.getClass();
        if (String.class.equals(type)) {
            return new Converter() { // from class: in.swiggy.android.tejas.network.retrofit.factory.a
                @Override // retrofit2.Converter
                public final Object convert(Object obj) {
                    b.a aVar = b.Companion;
                    return ((ResponseBody) obj).string();
                }
            };
        }
        return null;
    }

    public static final class a {
        public /* synthetic */ a(int i2) {
            this();
        }

        private a() {
        }
    }

    private b() {
    }
}
