package in.swiggy.android.tejas.network.retrofit.calladapterfactory;

import defpackage.e;
import in.swiggy.android.tejas.network.retrofit.calladapter.b;
import in.swiggy.android.tejas.network.retrofit.calladapter.c;
import java.lang.annotation.Annotation;
import java.lang.reflect.ParameterizedType;
import java.lang.reflect.Type;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.flow.g;
import org.jetbrains.annotations.NotNull;
import retrofit2.CallAdapter;
import retrofit2.Response;
import retrofit2.Retrofit;

/* JADX INFO: loaded from: classes.dex */
public final class a extends CallAdapter.Factory {

    @NotNull
    public static final C0128a Companion = new C0128a(0);

    @NotNull
    private static final Lazy<a> flowCallAdapterFactory$delegate = LazyKt.lazy(new in.swiggy.android.nux.feature.fraudDetection.a(28));

    private a() {
    }

    public static a a() {
        return new a();
    }

    @Override // retrofit2.CallAdapter.Factory
    public final CallAdapter get(Type type, Annotation[] annotationArr, Retrofit retrofit) {
        type.getClass();
        annotationArr.getClass();
        retrofit.getClass();
        if (!Intrinsics.e(CallAdapter.Factory.getRawType(type), g.class)) {
            return null;
        }
        if (!(type instanceof ParameterizedType)) {
            e.f("Flow return type must be parameterized as Flow<Foo> or Flow<out Foo>");
            return null;
        }
        Type parameterUpperBound = CallAdapter.Factory.getParameterUpperBound(0, (ParameterizedType) type);
        if (!Intrinsics.e(CallAdapter.Factory.getRawType(parameterUpperBound), Response.class)) {
            parameterUpperBound.getClass();
            return new b(parameterUpperBound);
        }
        if (!(parameterUpperBound instanceof ParameterizedType)) {
            e.f("Response must be parameterized as Response<Foo> or Response<out Foo>");
            return null;
        }
        Type parameterUpperBound2 = CallAdapter.Factory.getParameterUpperBound(0, (ParameterizedType) parameterUpperBound);
        parameterUpperBound2.getClass();
        return new c(parameterUpperBound2);
    }

    /* JADX INFO: renamed from: in.swiggy.android.tejas.network.retrofit.calladapterfactory.a$a, reason: collision with other inner class name */
    public static final class C0128a {
        public /* synthetic */ C0128a(int i2) {
            this();
        }

        private C0128a() {
        }
    }
}
