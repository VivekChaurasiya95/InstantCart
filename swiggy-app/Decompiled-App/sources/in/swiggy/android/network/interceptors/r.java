package in.swiggy.android.network.interceptors;

import android.content.SharedPreferences;
import com.newrelic.agent.android.instrumentation.okhttp3.OkHttp3Instrumentation;
import java.io.IOException;
import kotlin.Pair;
import kotlin.collections.p0;
import kotlin.text.StringsKt;
import okhttp3.Interceptor;
import okhttp3.Request;
import okhttp3.Response;

/* JADX INFO: loaded from: classes.dex */
public final class r implements Interceptor {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final in.swiggy.android.analytics.newrelic.b f60243a;
    public final SharedPreferences b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final in.swiggy.android.tejas.api.a f60244c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final in.swiggy.android.commons.utils.a f60245d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public long f60246e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public long f60247f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public long f60248g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public long f60249h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public long f60250i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public long f60251j;

    public r(in.swiggy.android.analytics.newrelic.b bVar, SharedPreferences sharedPreferences, in.swiggy.android.tejas.api.a aVar, in.swiggy.android.commons.utils.a aVar2) {
        bVar.getClass();
        sharedPreferences.getClass();
        aVar.getClass();
        aVar2.getClass();
        this.f60243a = bVar;
        this.b = sharedPreferences;
        this.f60244c = aVar;
        this.f60245d = aVar2;
    }

    @Override // okhttp3.Interceptor
    public final Response intercept(Interceptor.Chain chain) throws IOException {
        Response response;
        Request request;
        long j2;
        String strHeader;
        in.swiggy.android.analytics.newrelic.b bVar = this.f60243a;
        chain.getClass();
        Request request2 = chain.request();
        Request.Builder builderNewBuilder = request2.newBuilder();
        Request request3 = chain.request();
        in.swiggy.android.tejas.api.a aVar = this.f60244c;
        aVar.getClass();
        request3.getClass();
        try {
            ((in.swiggy.android.dependencyconfig.b) aVar).a();
            boolean zK = StringsKt.K(in.swiggy.android.tejas.network.retrofit.utils.d.DISCOVERY_API_URL_DEFAULT, request3.getUrl().getHost(), false);
            String path = request3.getUrl().url().getPath();
            path.getClass();
            boolean zK2 = StringsKt.K(path, "api/v1/account/orders", false);
            if (zK && zK2 && (strHeader = chain.request().header("Accept")) != null) {
                bVar.a("header_logger", p0.e(new Pair("Accept", strHeader), new Pair("is_protobuf_enabled", Boolean.valueOf(((in.swiggy.android.dependencyconfig.d) this.f60245d).g()))));
            }
        } catch (Exception e2) {
            in.swiggy.android.commons.utils.w.l("NEW_RELIC_LOGGER_INTERCEPTOR", e2);
        }
        Response responseProceed = chain.proceed(builderNewBuilder == null ? builderNewBuilder.build() : OkHttp3Instrumentation.build(builderNewBuilder));
        String url = request2.getUrl().getUrl();
        long receivedResponseAtMillis = responseProceed.getReceivedResponseAtMillis() - responseProceed.getSentRequestAtMillis();
        long receivedResponseAtMillis2 = responseProceed.getReceivedResponseAtMillis();
        if (responseProceed.getCode() == 200 && "true".equals(this.b.getString("ozone_relative_sequence_logging_flag", in.swiggy.android.tejas.feature.listing.v.DISABLE_PARALLEL_TRANSFORMATION_DEFAULT))) {
            response = responseProceed;
            request = request2;
            if (StringsKt.K(url, "api/v1/unified-entity", false)) {
                j2 = 0;
            } else if (StringsKt.K(url, "api/v1/json/unified-entity", false)) {
                j2 = 0;
            } else if (StringsKt.K(url, "v1/accounts/signInWithTID", false)) {
                this.f60248g = receivedResponseAtMillis2;
                this.f60249h = receivedResponseAtMillis;
                if (this.f60250i != 0) {
                    bVar.a("page_skeleton_ozone_ordering", p0.e(new Pair("page_skeleton_reponse_time", Long.valueOf(this.f60251j)), new Pair("signinwithtid_api_reponse_time", Long.valueOf(this.f60249h)), new Pair("page_skeleton_received_time", Long.valueOf(this.f60250i)), new Pair("signinwithtid_api_received_time", Long.valueOf(this.f60248g)), new Pair("api_sequence", 3L)));
                    this.f60248g = 0L;
                    this.f60249h = 0L;
                    this.f60250i = 0L;
                    this.f60251j = 0L;
                }
            } else if (StringsKt.K(url, "v1/token/refresh", false)) {
                this.f60246e = receivedResponseAtMillis2;
                this.f60247f = receivedResponseAtMillis;
                if (this.f60250i != 0) {
                    bVar.a("page_skeleton_ozone_ordering", p0.e(new Pair("page_skeleton_reponse_time", Long.valueOf(this.f60251j)), new Pair("refresh_api_reponse_time", Long.valueOf(this.f60247f)), new Pair("page_skeleton_received_time", Long.valueOf(this.f60250i)), new Pair("refresh_api_received_time", Long.valueOf(this.f60246e)), new Pair("api_sequence", 4L)));
                    this.f60246e = 0L;
                    this.f60247f = 0L;
                    this.f60250i = 0L;
                    this.f60251j = 0L;
                }
            }
            this.f60250i = receivedResponseAtMillis2;
            this.f60251j = receivedResponseAtMillis;
            if (this.f60248g != j2) {
                bVar.a("page_skeleton_ozone_ordering", p0.e(new Pair("page_skeleton_reponse_time", Long.valueOf(receivedResponseAtMillis)), new Pair("signinwithtid_api_reponse_time", Long.valueOf(this.f60249h)), new Pair("page_skeleton_received_time", Long.valueOf(this.f60250i)), new Pair("signinwithtid_api_received_time", Long.valueOf(this.f60248g)), new Pair("api_sequence", 1L)));
                this.f60248g = 0L;
                this.f60249h = 0L;
                this.f60250i = 0L;
                this.f60251j = 0L;
            } else if (this.f60246e != 0) {
                bVar.a("page_skeleton_ozone_ordering", p0.e(new Pair("page_skeleton_reponse_time", Long.valueOf(receivedResponseAtMillis)), new Pair("refresh_api_reponse_time", Long.valueOf(this.f60247f)), new Pair("page_skeleton_received_time", Long.valueOf(this.f60250i)), new Pair("refresh_api_received_time", Long.valueOf(this.f60246e)), new Pair("api_sequence", 2L)));
                this.f60246e = 0L;
                this.f60247f = 0L;
                this.f60250i = 0L;
                this.f60251j = 0L;
            }
        } else {
            response = responseProceed;
            request = request2;
        }
        String url2 = request.getUrl().getUrl();
        String str = request.getHeaders().get("screen-name");
        if (str != null) {
            bVar.b("query_logs", p0.i(new Pair("screen_name", str), new Pair("query_params", StringsKt.i0('?', url2, url2))));
        }
        return response;
    }
}
