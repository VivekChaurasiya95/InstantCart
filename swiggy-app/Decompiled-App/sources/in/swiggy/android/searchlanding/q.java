package in.swiggy.android.searchlanding;

import java.util.Map;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes7.dex */
public final class q extends in.swiggy.android.logging.listing.a {

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public in.swiggy.android.analytics.interfaces.a f63713d;

    public final void f(boolean z, int i2, Integer num, Map map) {
        in.swiggy.android.analytics.interfaces.a aVar = this.f63713d;
        if (aVar == null) {
            Intrinsics.l("eventHandler");
            throw null;
        }
        in.swiggy.android.analytics.gtm.c cVarS = aVar.s("explore", "impression-recents-widget", String.valueOf(i2), num != null ? num.intValue() : 9999, String.valueOf(z), map);
        in.swiggy.android.analytics.interfaces.a aVar2 = this.f63713d;
        if (aVar2 != null) {
            aVar2.a(cVarS);
        } else {
            Intrinsics.l("eventHandler");
            throw null;
        }
    }
}
