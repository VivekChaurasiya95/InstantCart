package in.swiggy.android.widget.dynamic.widget.compose.factory;

import in.swiggy.android.tejas.feature.listing.doubleverifytracker.interfaces.IThirdPartyAdsTrackerApi;
import in.swiggy.android.tejas.feature.listing.v;
import kotlin.Pair;
import kotlin.collections.p0;
import kotlin.text.StringsKt;
import kotlinx.coroutines.flow.n;
import kotlinx.coroutines.flow.q;

/* JADX INFO: loaded from: classes8.dex */
public final class b {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final IThirdPartyAdsTrackerApi f71182a;
    public final dagger.a b;

    public b(IThirdPartyAdsTrackerApi iThirdPartyAdsTrackerApi, dagger.a aVar) {
        aVar.getClass();
        this.f71182a = iThirdPartyAdsTrackerApi;
        this.b = aVar;
    }

    public static final void a(b bVar, String str, String str2, String str3, String str4, boolean z, Integer num, boolean z2) {
        dagger.a aVar = bVar.b;
        if (str4 == null || StringsKt.T(str4)) {
            return;
        }
        Pair pair = new Pair("banner_id", str2 == null ? "" : str2);
        Pair pair2 = new Pair("tracker_url", str3);
        Pair pair3 = new Pair("is_success", z ? "true" : v.DISABLE_PARALLEL_TRANSFORMATION_DEFAULT);
        String strValueOf = num != null ? String.valueOf(num.intValue()) : null;
        if (strValueOf == null) {
            strValueOf = "";
        }
        in.swiggy.android.analytics.gtm.c cVarS = ((in.swiggy.android.analytics.interfaces.a) aVar.get()).s(str4, str, str2 == null ? "" : str2, 0, "", p0.g(pair, pair2, pair3, new Pair("status_code", strValueOf)));
        cVarS.f30019e = str;
        if (z2) {
            ((in.swiggy.android.analytics.interfaces.a) aVar.get()).a(cVarS);
        } else {
            ((in.swiggy.android.analytics.interfaces.a) aVar.get()).d(cVarS);
        }
    }

    public final void b(String str, String str2, String str3, boolean z, String str4) {
        kotlinx.coroutines.flow.i.o(new n(new q(kotlinx.coroutines.flow.i.n(this.f71182a.fireTrackPixelUrl(str), in.swiggy.android.commons.utils.f.b().R0()), new DWThirdPartyAdsTracker$fireAndTrack$1(this, str4, str2, str, str3, z, null), 3), new DWThirdPartyAdsTracker$fireAndTrack$2(this, str4, str2, str, str3, z, null), 1), in.swiggy.android.commons.utils.f.a());
    }
}
