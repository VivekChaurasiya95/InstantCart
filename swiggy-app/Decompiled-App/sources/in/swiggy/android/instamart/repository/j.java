package in.swiggy.android.instamart.repository;

import com.swiggy.instamartgateway.discovery.v1.EvaluatePageResponse;
import in.swiggy.android.tejas.r;
import kotlin.Pair;
import kotlinx.coroutines.flow.n;
import retrofit2.Response;

/* JADX INFO: loaded from: classes6.dex */
public final class j {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final in.swiggy.android.instamart.api.b f54088a;
    public final in.swiggy.android.instamart.transformers.b b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final in.swiggy.android.tejas.api.c f54089c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final in.swiggy.android.instamart.transformers.a f54090d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final in.swiggy.android.dodigitalmenu.transformers.c f54091e;

    public j(in.swiggy.android.instamart.api.b bVar, in.swiggy.android.instamart.transformers.b bVar2, in.swiggy.android.tejas.api.c cVar, in.swiggy.android.instamart.transformers.a aVar, in.swiggy.android.dodigitalmenu.transformers.c cVar2) {
        cVar.getClass();
        this.f54088a = bVar;
        this.b = bVar2;
        this.f54089c = cVar;
        this.f54090d = aVar;
        this.f54091e = cVar2;
        aVar.b = bVar2.f54155c;
    }

    public final n a(String str, double d2, double d3, in.swiggy.android.tejas.im.feature.k kVar, String str2, String str3, String str4, String str5, String str6) {
        kotlinx.coroutines.flow.g<Response<EvaluatePageResponse>> gVarM = this.f54088a.m(str, String.valueOf(d2), String.valueOf(d3), str3, str4, str5, str6, str2, kVar);
        String strK = in.swiggy.android.widget.clustercard.di.a.k(new Pair[]{new Pair("lat", String.valueOf(d2)), new Pair("lng", String.valueOf(d3)), new Pair("pod_id", str4), new Pair("sec_pod_id", str5), new Pair("page_name", str3)}, null);
        in.swiggy.android.instamart.transformers.b bVar = this.b;
        bVar.c(str, str2, strK);
        return r.d(r.INSTANCE, gVarM, this.f54089c, bVar, this.f54090d, this.f54091e, null, 66);
    }
}
