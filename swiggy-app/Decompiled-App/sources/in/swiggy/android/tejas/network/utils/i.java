package in.swiggy.android.tejas.network.utils;

import android.app.Activity;
import android.content.ActivityNotFoundException;
import android.content.Context;
import android.content.Intent;
import android.net.ConnectivityManager;
import android.net.Network;
import android.net.NetworkCapabilities;
import android.net.Uri;
import androidx.compose.foundation.text.w;
import com.bumptech.glide.manager.q;
import com.facebook.network.connectionclass.ConnectionQuality;
import in.swiggy.android.tejas.network.retrofit.interceptors.o;
import in.swiggy.android.tejas.network.retrofit.interceptors.t;
import j$.util.DesugarTimeZone;
import java.lang.reflect.Method;
import java.text.SimpleDateFormat;
import java.util.Calendar;
import java.util.LinkedList;
import javax.net.ssl.SSLContext;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.collections.a0;
import okhttp3.Interceptor;
import okhttp3.Request;
import okhttp3.Response;
import okhttp3.logging.HttpLoggingInterceptor;
import org.jetbrains.annotations.NotNull;
import retrofit2.Invocation;
import retrofit2.Retrofit;
import retrofit2.adapter.rxjava2.RxJava2CallAdapterFactory;
import retrofit2.converter.gson.GsonConverterFactory;

/* JADX INFO: loaded from: classes.dex */
public final class i {
    private static final int ERROR_DATA_SIZE = 10;

    @NotNull
    public static final i INSTANCE = new i();

    @NotNull
    private static final String TAG_INVALID_HEADER = "NetworkUtils_InvalidHeader";

    @NotNull
    private static final String TLSV12 = "TLSv1.2";

    @NotNull
    private static final ThreadLocal<String> currentRequestPath;

    @NotNull
    private static final Lazy geekStatsErrorList$delegate;

    @NotNull
    private static final Lazy gsonConverterFactory$delegate;

    @NotNull
    private static final Lazy gsonNonSerializerConverterFactory$delegate;

    @NotNull
    private static final Lazy htmlSafeGsonConverterFactory$delegate;
    public static volatile boolean imCardRecoveryEnabled;

    @NotNull
    private static final Lazy jsonContentHeaderInterceptor$delegate;

    @NotNull
    private static final Lazy loggingInterceptor$delegate;

    @NotNull
    public static volatile kotlin.jvm.functions.c parseErrorReporter;

    @NotNull
    private static final Lazy protoConverterFactory$delegate;

    @NotNull
    private static final Lazy protoJsonConverterFactory$delegate;

    @NotNull
    private static final Lazy requestPathInterceptor$delegate;

    @NotNull
    private static final Lazy rxJava2CallAdapterFactory$delegate;

    @NotNull
    private static final SSLContext sc;

    @NotNull
    private static final Lazy userAgentInterceptor$delegate;

    static {
        SSLContext sSLContext = SSLContext.getInstance("TLSv1.2");
        sSLContext.getClass();
        sc = sSLContext;
        sSLContext.init(null, null, null);
        geekStatsErrorList$delegate = LazyKt.lazy(new in.swiggy.android.nux.feature.fraudDetection.a(29));
        rxJava2CallAdapterFactory$delegate = LazyKt.lazy(new g(4));
        currentRequestPath = new ThreadLocal<>();
        requestPathInterceptor$delegate = LazyKt.lazy(new g(5));
        parseErrorReporter = new w(4);
        gsonConverterFactory$delegate = LazyKt.lazy(new g(6));
        gsonNonSerializerConverterFactory$delegate = LazyKt.lazy(new g(7));
        protoConverterFactory$delegate = LazyKt.lazy(new g(8));
        protoJsonConverterFactory$delegate = LazyKt.lazy(new g(9));
        htmlSafeGsonConverterFactory$delegate = LazyKt.lazy(new g(0));
        userAgentInterceptor$delegate = LazyKt.lazy(new g(1));
        jsonContentHeaderInterceptor$delegate = LazyKt.lazy(new g(2));
        loggingInterceptor$delegate = LazyKt.lazy(new g(3));
    }

    private i() {
    }

    public static Response a(Interceptor.Chain chain) {
        chain.getClass();
        i iVar = INSTANCE;
        String strEncodedPath = chain.request().getUrl().encodedPath();
        iVar.getClass();
        strEncodedPath.getClass();
        currentRequestPath.set(strEncodedPath);
        return chain.proceed(chain.request());
    }

    public static final void b(b bVar) {
        String name;
        try {
            Lazy lazy = geekStatsErrorList$delegate;
            LinkedList linkedList = (LinkedList) lazy.getF87262a();
            if (linkedList != null) {
                linkedList.add(0, bVar);
            }
            if (10 < ((LinkedList) lazy.getF87262a()).size()) {
                ((LinkedList) lazy.getF87262a()).remove(a0.i((LinkedList) lazy.getF87262a()));
            }
        } catch (Exception e2) {
            if (INSTANCE.getClass().isAnonymousClass()) {
                name = i.class.getName();
                if (name.length() > 23) {
                    name = name.substring(name.length() - 23, name.length());
                }
            } else {
                name = i.class.getSimpleName();
                if (name.length() > 23) {
                    name = name.substring(0, 23);
                }
            }
            in.swiggy.android.commons.utils.w.i(name, "Error while Creating geekStatsErrorList", e2);
        }
    }

    public static final void c(String str, Exception exc, Context context) {
        str.getClass();
        context.getClass();
        ConnectionQuality connectionQualityC = q.d().c(context.getApplicationContext());
        String strValueOf = String.valueOf(exc);
        if (connectionQualityC != null) {
            strValueOf = strValueOf + " \n\n Connectivity: " + connectionQualityC;
        }
        b(new b(str, "", strValueOf, e()));
    }

    public static String d() {
        ThreadLocal<String> threadLocal = currentRequestPath;
        String str = threadLocal.get();
        if (str == null) {
            str = "";
        }
        threadLocal.remove();
        return str;
    }

    public static final String e() {
        SimpleDateFormat simpleDateFormat = new SimpleDateFormat("dd/MM/yyyy HH:mm:ss");
        simpleDateFormat.setTimeZone(DesugarTimeZone.getTimeZone(in.swiggy.android.tejas.utils.d.TIME_ZONE_ASIA_KOLKATA));
        String str = simpleDateFormat.format(Calendar.getInstance().getTime());
        str.getClass();
        return str;
    }

    public static final in.swiggy.android.tejas.network.gson.b f() {
        return (in.swiggy.android.tejas.network.gson.b) gsonConverterFactory$delegate.getF87262a();
    }

    public static final Retrofit.Builder g() {
        Retrofit.Builder builderAddConverterFactory = n().addConverterFactory((in.swiggy.android.tejas.network.gson.b) htmlSafeGsonConverterFactory$delegate.getF87262a());
        builderAddConverterFactory.getClass();
        return builderAddConverterFactory;
    }

    public static final o h() {
        return (o) jsonContentHeaderInterceptor$delegate.getF87262a();
    }

    public static final Retrofit.Builder i() {
        Retrofit.Builder builderAddConverterFactory = n().addConverterFactory((GsonConverterFactory) gsonNonSerializerConverterFactory$delegate.getF87262a());
        builderAddConverterFactory.getClass();
        return builderAddConverterFactory;
    }

    public static final in.swiggy.android.tejas.network.proto.f j() {
        return (in.swiggy.android.tejas.network.proto.f) protoConverterFactory$delegate.getF87262a();
    }

    public static final in.swiggy.android.tejas.network.proto.g k() {
        return (in.swiggy.android.tejas.network.proto.g) protoJsonConverterFactory$delegate.getF87262a();
    }

    public static final Interceptor l() {
        return (Interceptor) requestPathInterceptor$delegate.getF87262a();
    }

    public static final Retrofit.Builder m() {
        Retrofit.Builder builderAddConverterFactory = n().addConverterFactory(f());
        builderAddConverterFactory.getClass();
        return builderAddConverterFactory;
    }

    public static final Retrofit.Builder n() {
        Retrofit.Builder builder = new Retrofit.Builder();
        builder.addCallAdapterFactory((RxJava2CallAdapterFactory) rxJava2CallAdapterFactory$delegate.getF87262a());
        in.swiggy.android.tejas.network.retrofit.calladapterfactory.a.Companion.getClass();
        Retrofit.Builder builderAddCallAdapterFactory = builder.addCallAdapterFactory((in.swiggy.android.tejas.network.retrofit.calladapterfactory.a) in.swiggy.android.tejas.network.retrofit.calladapterfactory.a.flowCallAdapterFactory$delegate.getF87262a());
        builderAddCallAdapterFactory.getClass();
        return builderAddCallAdapterFactory;
    }

    public static final t o() {
        return (t) userAgentInterceptor$delegate.getF87262a();
    }

    public static final boolean p(Context context) {
        String name;
        NetworkCapabilities networkCapabilities;
        context.getClass();
        try {
            Object systemService = context.getApplicationContext().getSystemService("connectivity");
            systemService.getClass();
            ConnectivityManager connectivityManager = (ConnectivityManager) systemService;
            Network activeNetwork = connectivityManager.getActiveNetwork();
            if (activeNetwork == null || (networkCapabilities = connectivityManager.getNetworkCapabilities(activeNetwork)) == null) {
                return false;
            }
            return networkCapabilities.hasTransport(1) || networkCapabilities.hasTransport(0) || networkCapabilities.hasTransport(3) || networkCapabilities.hasTransport(4);
        } catch (Exception e2) {
            if (INSTANCE.getClass().isAnonymousClass()) {
                name = i.class.getName();
                if (name.length() > 23) {
                    name = name.substring(name.length() - 23, name.length());
                }
            } else {
                name = i.class.getSimpleName();
                if (name.length() > 23) {
                    name = name.substring(0, 23);
                }
            }
            in.swiggy.android.commons.utils.w.l(name, e2);
            return false;
        }
    }

    public static final boolean q(Request request, Class... clsArr) {
        Method method;
        request.getClass();
        Invocation invocation = (Invocation) request.tag(Invocation.class);
        for (Class cls : clsArr) {
            if (((invocation == null || (method = invocation.method()) == null) ? null : method.getAnnotation(cls)) != null) {
                return true;
            }
        }
        return false;
    }

    public static final void r(Activity activity) {
        activity.getClass();
        String packageName = activity.getPackageName();
        try {
            activity.startActivity(new Intent("android.intent.action.VIEW", Uri.parse("market://details?id=" + packageName)));
        } catch (ActivityNotFoundException unused) {
            activity.startActivity(new Intent("android.intent.action.VIEW", Uri.parse("https://play.google.com/store/apps/details?id=" + packageName)));
        }
    }

    public static final HttpLoggingInterceptor s(boolean z) {
        INSTANCE.getClass();
        HttpLoggingInterceptor httpLoggingInterceptor = (HttpLoggingInterceptor) loggingInterceptor$delegate.getF87262a();
        httpLoggingInterceptor.level(z ? HttpLoggingInterceptor.Level.BODY : HttpLoggingInterceptor.Level.NONE);
        return httpLoggingInterceptor;
    }

    public static void t(Request.Builder builder, String str, String str2) {
        builder.getClass();
        str2.getClass();
        builder.removeHeader(str);
        INSTANCE.getClass();
        int length = str2.length();
        for (int i2 = 0; i2 < length; i2++) {
            char cCharAt = str2.charAt(i2);
            if (com.facebook.appevents.j.C(Boolean.valueOf(cCharAt == '\t' || (' ' <= cCharAt && cCharAt < 127)))) {
                in.swiggy.android.commons.utils.w.l(TAG_INVALID_HEADER, new Exception(defpackage.w.n("Received invalid header key: ", str, " value: ", str2)));
                return;
            }
        }
        builder.addHeader(str, str2);
    }
}
