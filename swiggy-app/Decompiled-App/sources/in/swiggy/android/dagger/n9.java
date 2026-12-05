package in.swiggy.android.dagger;

import com.google.common.collect.ImmutableMap;
import okhttp3.Dns;
import okhttp3.Interceptor;
import okhttp3.OkHttpClient;

/* JADX INFO: loaded from: classes4.dex */
public abstract class n9 implements dagger.internal.e {
    /* JADX WARN: Multi-variable type inference failed */
    public static OkHttpClient a(Dns dns, OkHttpClient.Builder builder, in.swiggy.android.commoninterfaces.d dVar, ImmutableMap immutableMap) {
        dns.getClass();
        dVar.getClass();
        immutableMap.getClass();
        in.swiggy.android.commons.utils.p.d(builder);
        in.swiggy.android.tejas.network.utils.m mVar = in.swiggy.android.tejas.network.utils.m.INSTANCE;
        Interceptor[] interceptorArr = {in.swiggy.android.tejas.network.utils.i.l(), immutableMap.get(in.swiggy.android.network.interceptors.y.class), immutableMap.get(in.swiggy.android.network.interceptors.p.class), immutableMap.get(in.swiggy.android.tejas.network.retrofit.interceptors.g.class), immutableMap.get(in.swiggy.android.tejas.network.retrofit.interceptors.k.class), immutableMap.get(in.swiggy.android.tejas.network.retrofit.interceptors.i.class), immutableMap.get(in.swiggy.android.network.interceptors.c.class), immutableMap.get(in.swiggy.android.tejas.network.retrofit.interceptors.s.class), immutableMap.get(in.swiggy.android.network.interceptors.s.class), immutableMap.get(in.swiggy.android.feature.cache.d.class), immutableMap.get(in.swiggy.android.network.interceptors.f.class), immutableMap.get(in.swiggy.android.network.interceptors.z.class), immutableMap.get(in.swiggy.android.network.interceptors.o.class), immutableMap.get(in.swiggy.android.tejas.network.retrofit.interceptors.a.class), immutableMap.get(in.swiggy.android.network.interceptors.r.class), immutableMap.get(in.swiggy.android.network.interceptors.l.class), immutableMap.get(in.swiggy.android.network.interceptors.u.class), immutableMap.get(in.swiggy.android.feature.network.a.class), immutableMap.get(in.swiggy.android.tejas.network.retrofit.interceptors.l.class)};
        for (int i2 = 0; i2 < 19; i2++) {
            in.swiggy.android.mobile_toolkit.c cVar = interceptorArr[i2];
            in.swiggy.android.tejas.network.utils.m mVar2 = in.swiggy.android.tejas.network.utils.m.INSTANCE;
            if (cVar != 0) {
                try {
                    builder.addInterceptor(cVar);
                } catch (Exception e2) {
                    in.swiggy.android.commons.utils.w.l(in.swiggy.android.tejas.network.utils.m.TAG, e2);
                }
            }
        }
        builder.networkInterceptors().add(in.swiggy.android.tejas.network.utils.i.s(false));
        builder.dns(dns);
        in.swiggy.android.tejas.network.utils.m.INSTANCE.getClass();
        in.swiggy.android.tejas.network.utils.m.a(builder);
        OkHttpClient okHttpClientBuild = builder.build();
        com.facebook.appevents.internal.e.i(okHttpClientBuild);
        return okHttpClientBuild;
    }
}
