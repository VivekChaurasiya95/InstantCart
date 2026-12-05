package in.swiggy.android.network.interceptors;

import android.content.SharedPreferences;
import com.newrelic.agent.android.instrumentation.okhttp3.OkHttp3Instrumentation;
import java.util.Locale;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.jvm.functions.Function0;
import kotlin.text.StringsKt;
import okhttp3.HttpUrl;
import okhttp3.Interceptor;
import okhttp3.Request;
import okhttp3.Response;

/* JADX INFO: loaded from: classes.dex */
public final class h implements Interceptor {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final SharedPreferences f60230a;
    public final Lazy b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final Lazy f60231c;

    public h(SharedPreferences sharedPreferences) {
        sharedPreferences.getClass();
        this.f60230a = sharedPreferences;
        final int i2 = 0;
        this.b = LazyKt.lazy(new Function0(this) { // from class: in.swiggy.android.network.interceptors.g
            public final /* synthetic */ h b;

            {
                this.b = this;
            }

            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                int i3 = i2;
                h hVar = this.b;
                switch (i3) {
                    case 0:
                        return in.swiggy.android.apputils.r.b(hVar.f60230a);
                    default:
                        String string = hVar.f60230a.getString("media_migration_kill_switch_images_v2", in.swiggy.android.tejas.feature.listing.v.DISABLE_PARALLEL_TRANSFORMATION_DEFAULT);
                        if (string == null) {
                            string = "";
                        }
                        return Boolean.valueOf(!com.facebook.appevents.j.O(string, false));
                }
            }
        });
        final int i3 = 1;
        this.f60231c = LazyKt.lazy(new Function0(this) { // from class: in.swiggy.android.network.interceptors.g
            public final /* synthetic */ h b;

            {
                this.b = this;
            }

            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                int i4 = i3;
                h hVar = this.b;
                switch (i4) {
                    case 0:
                        return in.swiggy.android.apputils.r.b(hVar.f60230a);
                    default:
                        String string = hVar.f60230a.getString("media_migration_kill_switch_images_v2", in.swiggy.android.tejas.feature.listing.v.DISABLE_PARALLEL_TRANSFORMATION_DEFAULT);
                        if (string == null) {
                            string = "";
                        }
                        return Boolean.valueOf(!com.facebook.appevents.j.O(string, false));
                }
            }
        });
    }

    public final boolean a(Request request) {
        String host;
        request.getClass();
        HttpUrl url = request.getUrl();
        if (url == null || (host = url.getHost()) == null) {
            host = "";
        }
        if (!((Boolean) this.f60231c.getF87262a()).booleanValue()) {
            return false;
        }
        Lazy lazy = this.b;
        String str = (String) lazy.getF87262a();
        if (str == null || StringsKt.T(str)) {
            return false;
        }
        Locale locale = Locale.ROOT;
        locale.getClass();
        String lowerCase = host.toLowerCase(locale);
        lowerCase.getClass();
        return lowerCase.equals("res.cloudinary.com") && !host.equalsIgnoreCase((String) lazy.getF87262a());
    }

    @Override // okhttp3.Interceptor
    public final Response intercept(Interceptor.Chain chain) {
        String name;
        chain.getClass();
        Request request = chain.request();
        try {
            if (a(request)) {
                Request.Builder builderUrl = request.newBuilder().url(request.getUrl().newBuilder().host(String.valueOf((String) this.b.getF87262a())).build());
                return chain.proceed(builderUrl == null ? builderUrl.build() : OkHttp3Instrumentation.build(builderUrl));
            }
        } catch (Exception e2) {
            if (h.class.isAnonymousClass()) {
                name = h.class.getName();
                if (name.length() > 23) {
                    name = name.substring(name.length() - 23, name.length());
                }
            } else {
                name = h.class.getSimpleName();
                if (name.length() > 23) {
                    name = name.substring(0, 23);
                }
            }
            in.swiggy.android.commons.utils.w.l(name, e2);
        }
        return chain.proceed(request);
    }
}
