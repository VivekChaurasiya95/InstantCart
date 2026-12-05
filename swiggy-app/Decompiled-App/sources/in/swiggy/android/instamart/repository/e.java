package in.swiggy.android.instamart.repository;

import com.swiggy.instamartgateway.discovery.v1.EvaluatePageResponse;
import in.swiggy.android.commons.featureFlags.IFeatureFlags;
import in.swiggy.android.tejas.commons.cache.CacheEvaluateResponseInfo;
import in.swiggy.android.tejas.feature.listing.splitcard.request.SplitCardRequestData;
import in.swiggy.android.tejas.r;
import java.util.Map;
import java.util.concurrent.atomic.AtomicBoolean;
import kotlin.Pair;
import kotlin.collections.p0;
import kotlin.text.StringsKt;
import kotlinx.coroutines.flow.f0;
import kotlinx.coroutines.flow.n;
import retrofit2.Response;

/* JADX INFO: loaded from: classes6.dex */
public final class e {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final in.swiggy.android.instamart.api.b f54067a;
    public final in.swiggy.android.instamart.transformers.b b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final in.swiggy.android.tejas.api.c f54068c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final in.swiggy.android.instamart.transformers.a f54069d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final in.swiggy.android.dodigitalmenu.transformers.c f54070e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final IFeatureFlags f54071f;

    public e(in.swiggy.android.instamart.api.b bVar, in.swiggy.android.instamart.transformers.b bVar2, in.swiggy.android.tejas.api.c cVar, in.swiggy.android.instamart.transformers.a aVar, in.swiggy.android.dodigitalmenu.transformers.c cVar2, IFeatureFlags iFeatureFlags) {
        cVar.getClass();
        iFeatureFlags.getClass();
        this.f54067a = bVar;
        this.b = bVar2;
        this.f54068c = cVar;
        this.f54069d = aVar;
        this.f54070e = cVar2;
        this.f54071f = iFeatureFlags;
        aVar.b = bVar2.f54155c;
    }

    public static String b(double d2, double d3, String str, String str2, String str3, String str4, Map map, String str5) {
        return in.swiggy.android.widget.clustercard.di.a.k(new Pair[]{new Pair("lat", String.valueOf(d2)), new Pair("lng", String.valueOf(d3)), new Pair("offset", str), new Pair("pod_id", str2), new Pair("sec_pod_id", str3), new Pair("layout_id", str4), new Pair("page_name", str5)}, map != null ? p0.h("metainfo", map) : null);
    }

    public static /* synthetic */ n d(e eVar, String str, double d2, double d3, in.swiggy.android.tejas.feature.restaurant.model.d dVar, String str2, String str3, String str4, in.swiggy.android.instamart.models.d dVar2, Map map, int i2) {
        if ((i2 & 8) != 0) {
            dVar = null;
        }
        if ((i2 & 16) != 0) {
            str2 = null;
        }
        if ((i2 & 32) != 0) {
            str3 = null;
        }
        return eVar.c(str, d2, d3, dVar, str2, str3, str4, dVar2, map, null);
    }

    public final n a(byte[] bArr) {
        return r.d(r.INSTANCE, new f0(new InstamartMndRepository$buildCachedResponseForEvaluatePage$response$1(bArr, null)), this.f54068c, this.b, this.f54069d, this.f54070e, null, 2);
    }

    /* JADX WARN: Code duplicated, block: B:39:0x0081  */
    public final n c(String str, double d2, double d3, in.swiggy.android.tejas.feature.restaurant.model.d dVar, String str2, String str3, String str4, in.swiggy.android.instamart.models.d dVar2, Map map, CacheEvaluateResponseInfo cacheEvaluateResponseInfo) {
        String str5;
        String str6;
        String str7;
        Map mapF;
        Map mapF2;
        Map mapF3;
        Map mapF4;
        str.getClass();
        if (str2 == null) {
            str5 = (dVar == null || (mapF4 = dVar.getMetaMap()) == null) ? null : (String) mapF4.get("pod_id");
        } else {
            str5 = str2;
        }
        String str8 = (dVar == null || (mapF3 = dVar.getMetaMap()) == null) ? null : (String) mapF3.get("sec_pod_id");
        AtomicBoolean atomicBoolean = in.swiggy.android.apputils.network.f.f30374a;
        if (in.swiggy.android.apputils.network.f.d(this.f54071f) && (in.swiggy.android.apputils.network.f.b() instanceof in.swiggy.android.apputils.network.b)) {
            return f();
        }
        String strG = dVar != null ? dVar.getNextOffset() : null;
        if (dVar != null && (mapF2 = dVar.getMetaMap()) != null && (str = (String) mapF2.get("metainfo")) != null) {
            str6 = str;
        } else if (map != null) {
            String str9 = (String) map.get("metainfo");
            str6 = str9;
        } else {
            str6 = null;
        }
        if (map != null && map.containsKey("layout_id")) {
            str7 = null;
        } else if (str3 != null) {
            str7 = str3;
        } else if (dVar == null || (mapF = dVar.getMetaMap()) == null) {
            str7 = null;
        } else {
            str7 = (String) mapF.get("layout_id");
        }
        kotlinx.coroutines.flow.g<Response<EvaluatePageResponse>> gVarG = this.f54067a.g(str, String.valueOf(d2), String.valueOf(d3), strG, str5, str8, str6, str7, str4, dVar2 != null ? dVar2.f53979a : null, dVar2 != null ? dVar2.b : null, dVar2 != null ? dVar2.f53980c : null, dVar2 != null ? dVar2.f53981d : null, dVar2 != null ? dVar2.f53982e : null, map != null ? p0.h("metainfo", map) : null);
        String str10 = str4 == null ? "" : str4;
        String strB = b(d2, d3, strG, str5, str8, str7, map, null);
        in.swiggy.android.instamart.transformers.b bVar = this.b;
        bVar.c(str, str10, strB);
        return r.d(r.INSTANCE, gVarG, this.f54068c, bVar, this.f54069d, this.f54070e, cacheEvaluateResponseInfo, 2);
    }

    public final n e(String str, String str2, SplitCardRequestData splitCardRequestData, String str3) {
        str.getClass();
        in.swiggy.android.instamart.api.b bVar = this.f54067a;
        kotlinx.coroutines.flow.g<Response<EvaluatePageResponse>> gVarI = splitCardRequestData == null ? bVar.i(str, str2, str3) : bVar.e(str, str2, splitCardRequestData, str3);
        int iQ = StringsKt.Q(str, '?', 0, 6);
        String strSubstring = iQ == -1 ? "" : str.substring(0, iQ);
        if (str2 == null) {
            str2 = "";
        }
        String strI0 = StringsKt.i0('?', str, "");
        in.swiggy.android.instamart.transformers.b bVar2 = this.b;
        bVar2.c(strSubstring, str2, strI0);
        return r.d(r.INSTANCE, gVarI, this.f54068c, bVar2, this.f54069d, this.f54070e, null, 66);
    }

    public final n f() {
        return r.d(r.INSTANCE, new f0(new InstamartMndRepository$networkGuardFlow$1(2, null)), this.f54068c, this.b, this.f54069d, this.f54070e, null, 66);
    }
}
