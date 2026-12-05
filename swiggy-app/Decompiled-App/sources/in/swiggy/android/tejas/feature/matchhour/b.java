package in.swiggy.android.tejas.feature.matchhour;

import com.google.common.collect.ImmutableMap;
import dagger.internal.e;
import in.swiggy.android.commons.utils.w;
import in.swiggy.android.mobile_toolkit.c;
import in.swiggy.android.tejas.feature.ipl.IMatchHoursAPI;
import in.swiggy.android.tejas.network.utils.i;
import in.swiggy.android.tejas.network.utils.m;
import okhttp3.Dns;
import okhttp3.Interceptor;
import okhttp3.OkHttpClient;
import retrofit2.Retrofit;

/* JADX INFO: loaded from: classes7.dex */
public abstract class b implements e {
    /* JADX WARN: Multi-variable type inference failed */
    public static IMatchHoursAPI a(OkHttpClient.Builder builder, ImmutableMap immutableMap, Dns dns, in.swiggy.android.tejas.api.a aVar) {
        a aVar2 = a.INSTANCE;
        immutableMap.getClass();
        dns.getClass();
        aVar.getClass();
        builder.retryOnConnectionFailure(false);
        builder.dns(dns);
        m mVar = m.INSTANCE;
        c cVar = new Interceptor[]{immutableMap.get(in.swiggy.android.tejas.network.retrofit.interceptors.c.class)}[0];
        if (cVar != 0) {
            try {
                builder.addInterceptor(cVar);
            } catch (Exception e2) {
                w.l(m.TAG, e2);
            }
        }
        m.INSTANCE.getClass();
        m.a(builder);
        OkHttpClient okHttpClientBuild = builder.build();
        Retrofit.Builder builderM = i.m();
        in.swiggy.android.tejas.network.retrofit.factory.b.Companion.getClass();
        builderM.addConverterFactory(new in.swiggy.android.tejas.network.retrofit.factory.b(0));
        builderM.addConverterFactory(i.f());
        Retrofit.Builder builderClient = builderM.client(okHttpClientBuild);
        ((in.swiggy.android.dependencyconfig.b) aVar).b.getClass();
        builderClient.baseUrl("https://spns.swiggy.com/");
        Object objCreate = builderClient.build().create(IMatchHoursAPI.class);
        objCreate.getClass();
        return (IMatchHoursAPI) objCreate;
    }
}
