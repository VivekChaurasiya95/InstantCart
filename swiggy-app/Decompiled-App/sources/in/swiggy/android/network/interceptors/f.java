package in.swiggy.android.network.interceptors;

import com.newrelic.agent.android.instrumentation.okhttp3.OkHttp3Instrumentation;
import java.io.IOException;
import kotlin.jvm.internal.Intrinsics;
import okhttp3.Interceptor;
import okhttp3.Request;
import okhttp3.Response;

/* JADX INFO: loaded from: classes.dex */
public final class f implements Interceptor {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final in.swiggy.android.discovery.pageskeleton.datamanager.b f60228a;
    public final in.swiggy.android.analytics.interfaces.a b;

    public f(in.swiggy.android.discovery.pageskeleton.datamanager.b bVar, in.swiggy.android.analytics.interfaces.a aVar) {
        bVar.getClass();
        aVar.getClass();
        this.f60228a = bVar;
        this.b = aVar;
    }

    public static boolean a(String str) {
        return str.equals(in.swiggy.android.tejas.feature.discovery.food.b.FOOD_DISCOVERY_API_PATH) || str.equals(in.swiggy.android.tejas.feature.discovery.food.b.FOOD_DISCOVERY_API_JSON_PATH) || str.equals(in.swiggy.android.tejas.feature.discovery.food.b.TOING_FOOD_DISCOVERY_API_JSON_PATH) || str.equals(in.swiggy.android.tejas.feature.discovery.food.b.TOING_FOOD_DISCOVERY_API_PATH) || str.equals(in.swiggy.android.tejas.feature.discovery.food.b.FOOD_DISCOVERY_API_PATH_V2) || str.equals(in.swiggy.android.tejas.feature.discovery.food.b.FOOD_DISCOVERY_API_JSON_PATH_V2);
    }

    @Override // okhttp3.Interceptor
    public final Response intercept(Interceptor.Chain chain) throws IOException {
        chain.getClass();
        Request request = chain.request();
        String path = request.getUrl().url().getPath();
        path.getClass();
        boolean z = a(path) && Intrinsics.e(request.getUrl().queryParameter("isFirstCall"), "true");
        Request.Builder builderNewBuilder = request.newBuilder();
        in.swiggy.android.discovery.datamanager.c cVar = (in.swiggy.android.discovery.datamanager.c) this.f60228a;
        if (cVar.f41792i.a().a()) {
            com.bumptech.glide.d.h0(((in.swiggy.android.dependencyconfig.d) cVar.o).a());
        }
        a(path);
        if (a(path)) {
            builderNewBuilder.url(request.getUrl().newBuilder().removeAllQueryParameters("isFirstCall").build());
        }
        if (path.equals(in.swiggy.android.tejas.feature.discovery.food.b.FOOD_DISCOVERY_API_PATH_V2)) {
            builderNewBuilder.url((builderNewBuilder == null ? builderNewBuilder.build() : OkHttp3Instrumentation.build(builderNewBuilder)).getUrl().newBuilder().removeAllQueryParameters("foodPathwaysRequestedTab").build());
        }
        Response responseProceed = chain.proceed(builderNewBuilder == null ? builderNewBuilder.build() : OkHttp3Instrumentation.build(builderNewBuilder));
        if (z) {
            String strValueOf = String.valueOf(responseProceed.getReceivedResponseAtMillis() - responseProceed.getSentRequestAtMillis());
            in.swiggy.android.analytics.interfaces.a aVar = this.b;
            aVar.a(aVar.t("food-page", "food-first-call-response-time", strValueOf, 9999));
        }
        return responseProceed;
    }
}
