package in.swiggy.android.docombinedinventory.viewmodels.combinedinventory;

import in.swiggy.android.tejas.commons.listing.analytics.model.AnalyticsData;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes6.dex */
public abstract class a extends in.swiggy.android.landingkit.viewmodels.a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final AnalyticsData f45759a;
    public in.swiggy.android.analytics.interfaces.a b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public in.swiggy.android.analytics.newrelic.b f45760c;

    public a(AnalyticsData analyticsData) {
        this.f45759a = analyticsData;
    }

    public static /* synthetic */ void I0(a aVar, String str, int i2, String str2, String str3, int i3) {
        if ((i3 & 2) != 0) {
            i2 = 9999;
        }
        if ((i3 & 8) != 0) {
            AnalyticsData analyticsData = aVar.f45759a;
            str3 = analyticsData != null ? analyticsData.getImpressionObjectName() : null;
        }
        aVar.F0(i2, str, str2, str3);
    }

    public static void K0(a aVar, String str, int i2, String str2, String str3, int i3) {
        if ((i3 & 2) != 0) {
            i2 = 9999;
        }
        int i4 = i2;
        if ((i3 & 4) != 0) {
            AnalyticsData analyticsData = aVar.f45759a;
            str2 = analyticsData != null ? analyticsData.getValue() : null;
        }
        String str4 = str2;
        if ((i3 & 8) != 0) {
            AnalyticsData analyticsData2 = aVar.f45759a;
            str3 = analyticsData2 != null ? analyticsData2.getClickObjectName() : null;
        }
        String str5 = str3;
        aVar.getClass();
        str.getClass();
        in.swiggy.android.analytics.interfaces.a aVar2 = aVar.b;
        if (aVar2 == null) {
            Intrinsics.l("eventHandler");
            throw null;
        }
        AnalyticsData analyticsData3 = aVar.f45759a;
        in.swiggy.android.analytics.gtm.c cVarS = aVar2.s(analyticsData3 != null ? analyticsData3.getScreenName() : null, str5, str4, i4, str, analyticsData3 != null ? analyticsData3.getExtraData() : null);
        in.swiggy.android.analytics.interfaces.a aVar3 = aVar.b;
        if (aVar3 != null) {
            aVar3.d(cVarS);
        } else {
            Intrinsics.l("eventHandler");
            throw null;
        }
    }

    public final void F0(int i2, String str, String str2, String str3) {
        str.getClass();
        in.swiggy.android.analytics.interfaces.a aVar = this.b;
        if (aVar == null) {
            Intrinsics.l("eventHandler");
            throw null;
        }
        AnalyticsData analyticsData = this.f45759a;
        in.swiggy.android.analytics.gtm.c cVarS = aVar.s(analyticsData != null ? analyticsData.getScreenName() : null, str3, str2, i2, str, analyticsData != null ? analyticsData.getExtraData() : null);
        in.swiggy.android.analytics.interfaces.a aVar2 = this.b;
        if (aVar2 != null) {
            aVar2.a(cVarS);
        } else {
            Intrinsics.l("eventHandler");
            throw null;
        }
    }
}
