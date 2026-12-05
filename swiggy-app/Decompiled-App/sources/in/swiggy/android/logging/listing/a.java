package in.swiggy.android.logging.listing;

import in.swiggy.android.commons.utils.contextservice.c;
import in.swiggy.android.tejas.commons.error.g;
import in.swiggy.android.tejas.commons.error.j;
import in.swiggy.android.tejas.commons.error.o;
import in.swiggy.android.tejas.commons.error.q;
import in.swiggy.android.tejas.commons.error.s;
import in.swiggy.android.tejas.commons.oldapi.models.listing.cards.CTAData;
import in.swiggy.android.tejas.feature.swiggygoogle.swiggyplacesearch.b;
import in.swiggy.koordinates.core.e;
import java.util.HashMap;
import java.util.Map;
import kotlin.Pair;
import kotlin.collections.p0;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes.dex */
public class a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public String f55574a;
    public dagger.a b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public c f55575c;

    public static /* synthetic */ void e(a aVar, boolean z, String str, String str2, Map map, int i2) {
        if ((i2 & 4) != 0) {
            str2 = null;
        }
        String str3 = str2;
        if ((i2 & 16) != 0) {
            map = new HashMap();
        }
        aVar.d(str, str3, null, z, map);
    }

    public final void a(boolean z, e eVar, String str, String str2) {
        eVar.getClass();
        d("server", "empty response", str, z, p0.g(new Pair(b.LATITUDE, Double.valueOf(eVar.f85061a)), new Pair(b.LONGITUDE, Double.valueOf(eVar.b)), new Pair("collectionId", str2)));
    }

    public final void b(boolean z, s sVar, Map map) {
        sVar.getClass();
        if (sVar instanceof in.swiggy.android.tejas.commons.error.b) {
            in.swiggy.android.tejas.commons.error.b bVar = (in.swiggy.android.tejas.commons.error.b) sVar;
            d("blackzone", bVar.b(), bVar.a(), z, map);
            return;
        }
        if (sVar instanceof in.swiggy.android.tejas.commons.error.c) {
            in.swiggy.android.tejas.commons.error.c cVar = (in.swiggy.android.tejas.commons.error.c) sVar;
            d("descriptive", cVar.b(), String.valueOf(cVar.a()), z, map);
            return;
        }
        if (sVar instanceof g) {
            e(this, z, CTAData.TYPE_INTERNAL, null, map, 12);
            return;
        }
        if (sVar instanceof j) {
            e(this, z, "serviceability", null, map, 12);
            return;
        }
        if (sVar instanceof o) {
            e(this, z, "throttle", null, map, 12);
            return;
        }
        if (sVar instanceof in.swiggy.android.tejas.commons.error.e) {
            e(this, z, "faulty", null, map, 12);
            return;
        }
        if (sVar instanceof q) {
            c cVar2 = this.f55575c;
            if (cVar2 == null) {
                Intrinsics.l("contextService");
                throw null;
            }
            if (((in.swiggy.android.commons.utils.contextservice.b) cVar2).J()) {
                e(this, z, "server", ((q) sVar).a(), map, 8);
            } else {
                d("client", "no internet", ((q) sVar).a(), z, map);
            }
        }
    }

    public final void d(String str, String str2, String str3, boolean z, Map map) {
        map.getClass();
        HashMap map2 = new HashMap(map);
        map2.put("paginated_request", Boolean.valueOf(z));
        map2.put("error_type", str);
        if (str2 != null) {
            map2.put("error_message", str2);
        }
        if (str3 != null) {
            map2.put("error_sub_message", str3);
        }
        dagger.a aVar = this.b;
        if (aVar != null) {
            ((in.swiggy.android.analytics.newrelic.b) aVar.get()).a(this.f55574a, map2);
        } else {
            Intrinsics.l("newRelicPerformanceUtils");
            throw null;
        }
    }
}
