package in.swiggy.android.instamart.repository;

import com.swiggy.instamartgateway.discovery.v1.EvaluatePageResponse;
import in.swiggy.android.tejas.r;
import kotlin.Pair;
import kotlinx.coroutines.flow.f0;
import kotlinx.coroutines.flow.n;
import retrofit2.Response;

/* JADX INFO: loaded from: classes6.dex */
public final class h {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final in.swiggy.android.instamart.api.b f54077a;
    public final in.swiggy.android.instamart.api.a b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final in.swiggy.android.instamart.transformers.b f54078c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final in.swiggy.android.tejas.api.c f54079d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final in.swiggy.android.instamart.transformers.a f54080e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final in.swiggy.android.dodigitalmenu.transformers.c f54081f;

    public h(in.swiggy.android.instamart.api.b bVar, in.swiggy.android.instamart.api.a aVar, in.swiggy.android.instamart.transformers.b bVar2, in.swiggy.android.tejas.api.c cVar, in.swiggy.android.instamart.transformers.a aVar2, in.swiggy.android.dodigitalmenu.transformers.c cVar2) {
        cVar.getClass();
        this.f54077a = bVar;
        this.b = aVar;
        this.f54078c = bVar2;
        this.f54079d = cVar;
        this.f54080e = aVar2;
        this.f54081f = cVar2;
        aVar2.b = bVar2.f54155c;
    }

    public final n a(double d2, double d3, String str, String str2, String str3, String str4, String str5, String str6, String str7, String str8) {
        androidx.compose.ui.unit.a.u(str, str5, str6);
        kotlinx.coroutines.flow.g<Response<EvaluatePageResponse>> gVarF = this.f54077a.f(d2, d3, str, str2, str4, str3, str5, str6, str7, str8);
        String strK = in.swiggy.android.widget.clustercard.di.a.k(new Pair[]{new Pair("lat", String.valueOf(d2)), new Pair("lng", String.valueOf(d3)), new Pair("pod_id", str), new Pair("sec_pod_id", str2), new Pair("auto_suggest.contextual_search_metadata", str4), new Pair("auto_suggest.query", str5), new Pair("auto_suggest.tracking_id", str6), new Pair("auto_suggest.page_context", str8)}, null);
        in.swiggy.android.instamart.transformers.b bVar = this.f54078c;
        bVar.c("im_search", str7, strK);
        return r.d(r.INSTANCE, gVarF, this.f54079d, bVar, this.f54080e, this.f54081f, null, 66);
    }

    public final n b(String str, String str2, double d2, double d3, String str3) {
        str.getClass();
        return r.f(r.INSTANCE, new f0(new InstamartSearchRepository$getSearchLoadingAnimations$1(this, str, str2, d2, d3, str3, null)));
    }

    public final n c(double d2, double d3, String str, String str2, String str3, String str4, String str5, in.swiggy.android.tejas.feature.search.request.srp.e eVar) {
        kotlinx.coroutines.flow.g<Response<EvaluatePageResponse>> gVarD = this.f54077a.d("search", String.valueOf(d2), String.valueOf(d3), str, str2, str3, str4, "search", str5, eVar);
        String strK = in.swiggy.android.widget.clustercard.di.a.k(new Pair[]{new Pair("lat", String.valueOf(d2)), new Pair("lng", String.valueOf(d3)), new Pair("offset", str), new Pair("pod_id", str2), new Pair("sec_pod_id", str3), new Pair("page_name", "search")}, null);
        in.swiggy.android.instamart.transformers.b bVar = this.f54078c;
        bVar.c("im_search", str5, strK);
        return r.d(r.INSTANCE, gVarD, this.f54079d, bVar, this.f54080e, this.f54081f, null, 66);
    }
}
