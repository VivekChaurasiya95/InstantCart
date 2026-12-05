package in.swiggy.android.instamart.repository;

import com.swiggy.instamartgateway.discovery.v1.EvaluatePageResponse;
import in.swiggy.android.tejas.r;
import java.util.HashMap;
import kotlin.Pair;
import kotlin.collections.p0;
import kotlinx.coroutines.flow.n;
import retrofit2.Response;

/* JADX INFO: loaded from: classes6.dex */
public final class f {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final in.swiggy.android.instamart.api.b f54072a;
    public final in.swiggy.android.instamart.transformers.b b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final in.swiggy.android.tejas.api.c f54073c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final in.swiggy.android.instamart.transformers.a f54074d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final in.swiggy.android.dodigitalmenu.transformers.c f54075e;

    public f(in.swiggy.android.instamart.api.b bVar, in.swiggy.android.instamart.transformers.b bVar2, in.swiggy.android.tejas.api.c cVar, in.swiggy.android.instamart.transformers.a aVar, in.swiggy.android.dodigitalmenu.transformers.c cVar2) {
        cVar.getClass();
        this.f54072a = bVar;
        this.b = bVar2;
        this.f54073c = cVar;
        this.f54074d = aVar;
        this.f54075e = cVar2;
        aVar.b = bVar2.f54155c;
    }

    public static n a(f fVar, double d2, double d3, String str, String str2, String str3, String str4, String str5, int i2) {
        String str6 = (i2 & 128) != 0 ? null : str5;
        fVar.getClass();
        in.swiggy.android.instamart.transformers.b bVar = fVar.b;
        str4.getClass();
        kotlinx.coroutines.flow.g<Response<EvaluatePageResponse>> gVarK = fVar.f54072a.k(String.valueOf(d2), String.valueOf(d3), str, str2, str3, str4, "store-item-view-instamart", null, str6);
        bVar.c("im_pdp", "store-item-view-instamart", in.swiggy.android.widget.clustercard.di.a.k(new Pair[]{new Pair("lat", String.valueOf(d2)), new Pair("lng", String.valueOf(d3)), new Pair("pod_id", str), new Pair("sec_pod_id", str2), new Pair("seo_product.spin_id", str4)}, null));
        return r.d(r.INSTANCE, gVarK, fVar.f54073c, bVar, fVar.f54074d, fVar.f54075e, null, 66);
    }

    public static n b(f fVar, double d2, double d3, in.swiggy.android.tejas.im.feature.k kVar, String str, String str2, String str3, String str4, String str5, String str6, HashMap map, int i2) {
        String str7 = (i2 & 128) != 0 ? null : "steal_deal";
        String str8 = (i2 & 256) != 0 ? null : str5;
        String str9 = (i2 & 512) != 0 ? null : str6;
        HashMap map2 = (i2 & 1024) == 0 ? map : null;
        fVar.getClass();
        in.swiggy.android.instamart.transformers.b bVar = fVar.b;
        kVar.getClass();
        str4.getClass();
        kotlinx.coroutines.flow.g<Response<EvaluatePageResponse>> gVarL = fVar.f54072a.l(String.valueOf(d2), String.valueOf(d3), "product", str, str2, str3, str4, str9, "store-item-view-instamart", str7, str8, map2 == null ? p0.c() : map2, kVar);
        bVar.c("im_pdp", "store-item-view-instamart", in.swiggy.android.widget.clustercard.di.a.k(new Pair[]{new Pair("lat", String.valueOf(d2)), new Pair("lng", String.valueOf(d3)), new Pair("pod_id", str), new Pair("sec_pod_id", str2), new Pair("product.product_id", str4), new Pair("page_name", "product"), new Pair("product.parent_product_id", str9)}, map2));
        return r.d(r.INSTANCE, gVarL, fVar.f54073c, bVar, fVar.f54074d, fVar.f54075e, null, 66);
    }
}
