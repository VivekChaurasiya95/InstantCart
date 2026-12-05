package in.swiggy.android.searchpagecommons.filterpopup;

import in.swiggy.android.tejas.commons.listing.analytics.model.AnalyticsData;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes7.dex */
public final class c implements in.swiggy.android.mvvm.base.a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final String f63830a;
    public final AnalyticsData b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final Function0 f63831c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public in.swiggy.android.analytics.interfaces.a f63832d;

    public c(String str, AnalyticsData analyticsData, Function0 function0) {
        this.f63830a = str;
        this.b = analyticsData;
        this.f63831c = function0;
    }

    public final void a() {
        in.swiggy.android.analytics.interfaces.a aVar = this.f63832d;
        if (aVar == null) {
            Intrinsics.l("eventHandler");
            throw null;
        }
        in.swiggy.android.analytics.gtm.c cVarF = aVar.f(9999, this.b.getScreenName(), "click-one-benefit-tool-tip-close", "-", "-");
        in.swiggy.android.analytics.interfaces.a aVar2 = this.f63832d;
        if (aVar2 == null) {
            Intrinsics.l("eventHandler");
            throw null;
        }
        aVar2.d(cVarF);
        this.f63831c.invoke();
    }

    @Override // in.swiggy.android.mvvm.base.a
    public final void init() {
        in.swiggy.android.analytics.interfaces.a aVar = this.f63832d;
        if (aVar == null) {
            Intrinsics.l("eventHandler");
            throw null;
        }
        in.swiggy.android.analytics.gtm.c cVarF = aVar.f(9999, this.b.getScreenName(), "impression-one-benefit-tool-tip", "-", this.f63830a);
        in.swiggy.android.analytics.interfaces.a aVar2 = this.f63832d;
        if (aVar2 != null) {
            aVar2.a(cVarF);
        } else {
            Intrinsics.l("eventHandler");
            throw null;
        }
    }
}
