package in.swiggy.android.mxn_common.helpers;

import com.google.android.material.snackbar.e;
import in.swiggy.android.commons.utils.f;
import in.swiggy.android.tejas.feature.listing.doubleverifytracker.interfaces.IThirdPartyAdsTrackerApi;
import kotlin.text.StringsKt;
import kotlinx.coroutines.flow.i;
import kotlinx.coroutines.flow.n;
import kotlinx.coroutines.flow.q;

/* JADX INFO: loaded from: classes6.dex */
public final class d {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final IThirdPartyAdsTrackerApi f60168a;
    public final e b;

    public d(IThirdPartyAdsTrackerApi iThirdPartyAdsTrackerApi, e eVar) {
        this.f60168a = iThirdPartyAdsTrackerApi;
        this.b = eVar;
    }

    public final void a(String str, String str2, String str3, ThirdPartyAdsTrackerEventType thirdPartyAdsTrackerEventType) {
        i.o(new n(new q(i.n(this.f60168a.fireTrackPixelUrl(str), f.b().R0()), new ThirdPartyAdsTrackerManager$fireAndTrack$1(this, str2, str, str3, thirdPartyAdsTrackerEventType, null), 3), new ThirdPartyAdsTrackerManager$fireAndTrack$2(this, str2, str, str3, thirdPartyAdsTrackerEventType, null), 1), f.a());
    }

    public final void b(String str, String str2, String str3) {
        if (StringsKt.T(str)) {
            return;
        }
        a(str, str2, str3, ThirdPartyAdsTrackerEventType.CLICK);
    }

    public final void c(String str, String str2, String str3) {
        if (StringsKt.T(str)) {
            return;
        }
        a(str, str2, str3, ThirdPartyAdsTrackerEventType.IMPRESSION);
    }
}
