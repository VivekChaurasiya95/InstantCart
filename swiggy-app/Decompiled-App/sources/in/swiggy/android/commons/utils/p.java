package in.swiggy.android.commons.utils;

import android.os.Handler;
import android.os.Looper;
import in.swiggy.android.commons.featureFlags.IFeatureFlags;
import java.util.concurrent.TimeUnit;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.Result;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.text.StringsKt;
import kotlinx.coroutines.g1;
import okhttp3.OkHttpClient;
import org.npci.upi.security.pinactivitycomponent.CLConstants;

/* JADX INFO: loaded from: classes.dex */
public abstract class p {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final Lazy f32020a = LazyKt.lazy(new in.swiggy.android.cappingsdk.periodic.module.b(29));

    public static final io.reactivex.disposables.b a(androidx.databinding.n nVar, Function1 function1) {
        nVar.getClass();
        o oVar = new o(0, function1);
        nVar.z(oVar);
        return io.reactivex.disposables.c.b(new n(nVar, oVar, 0));
    }

    public static final void b(androidx.databinding.c cVar, Function1 function1) {
        cVar.getClass();
        cVar.z(new o(1, function1));
    }

    public static final void c(g1 g1Var) {
        if (g1Var == null || !g1Var.a()) {
            return;
        }
        g1Var.e(null);
    }

    public static final void d(OkHttpClient.Builder builder) {
        builder.getClass();
        builder.interceptors().clear();
        builder.networkInterceptors().clear();
    }

    public static final OkHttpClient.Builder e(IFeatureFlags iFeatureFlags) {
        iFeatureFlags.getClass();
        OkHttpClient.Builder builderNewBuilder = ((OkHttpClient) f32020a.getF87262a()).newBuilder();
        d(builderNewBuilder);
        boolean z = false;
        boolean zO = com.facebook.appevents.j.O(iFeatureFlags.getValue("okhttp_fast_fallback_enabled"), com.facebook.appevents.j.O(in.swiggy.android.tejas.feature.listing.v.DISABLE_PARALLEL_TRANSFORMATION_DEFAULT, false));
        if (com.facebook.appevents.j.O(iFeatureFlags.getValue("android_okhttp_fast_fallback_enabled"), com.facebook.appevents.j.O(in.swiggy.android.tejas.feature.listing.v.DISABLE_PARALLEL_TRANSFORMATION_DEFAULT, false)) && zO) {
            z = true;
        }
        builderNewBuilder.fastFallback(z);
        return builderNewBuilder;
    }

    public static final String f(String str) {
        if (!com.bumptech.glide.d.e0(str != null ? StringsKt.u0(str).toString() : null) || str == null) {
            return null;
        }
        return StringsKt.u0(str).toString();
    }

    public static final String g() {
        Object failure;
        try {
            kotlin.k kVar = Result.b;
            StackTraceElement stackTraceElement = Thread.currentThread().getStackTrace()[4];
            String className = stackTraceElement.getClassName();
            className.getClass();
            failure = "App# " + StringsKt.l0(className, CLConstants.DOT_SALT_DELIMETER, className) + CLConstants.DOT_SALT_DELIMETER + stackTraceElement.getMethodName() + "(" + stackTraceElement.getFileName() + ":" + stackTraceElement.getLineNumber() + ")";
        } catch (Throwable th) {
            kotlin.k kVar2 = Result.b;
            failure = new Result.Failure(th);
        }
        if (Result.a(failure) != null) {
            failure = "TAG";
        }
        return (String) failure;
    }

    public static void h(long j2, Function0 function0) {
        TimeUnit timeUnit = TimeUnit.MILLISECONDS;
        timeUnit.getClass();
        new Handler(Looper.getMainLooper()).postDelayed(new androidx.compose.foundation.text.contextmenu.internal.c(6, function0), timeUnit.toMillis(j2));
    }
}
