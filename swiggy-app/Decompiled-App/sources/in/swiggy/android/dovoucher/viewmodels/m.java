package in.swiggy.android.dovoucher.viewmodels;

import in.swiggy.android.tejas.commons.listing.analytics.model.AnalyticsData;
import java.util.Map;

/* JADX INFO: loaded from: classes6.dex */
public final class m implements in.swiggy.android.commonsui.swipeslider.b {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final in.swiggy.android.analytics.interfaces.a f47545a;
    public final AnalyticsData b;

    public m(in.swiggy.android.analytics.interfaces.a aVar, AnalyticsData analyticsData) {
        this.f47545a = aVar;
        this.b = analyticsData;
    }

    @Override // in.swiggy.android.commonsui.swipeslider.b
    public final void a(String str) {
        str.getClass();
        c(false);
    }

    @Override // in.swiggy.android.commonsui.swipeslider.b
    public final void b(String str) {
        str.getClass();
        c(true);
    }

    /* JADX WARN: Code duplicated, block: B:7:0x000d  */
    public final void c(boolean z) {
        String impressionObjectName;
        String str;
        String screenName;
        Integer position;
        AnalyticsData analyticsData = this.b;
        if (z) {
            if (analyticsData != null) {
                impressionObjectName = analyticsData.getClickObjectName();
                str = impressionObjectName;
            } else {
                str = null;
            }
        } else if (analyticsData != null) {
            impressionObjectName = analyticsData.getImpressionObjectName();
            str = impressionObjectName;
        } else {
            str = null;
        }
        if (analyticsData == null || (screenName = analyticsData.getScreenName()) == null) {
            screenName = "voucher_half_card";
        }
        String str2 = screenName;
        String value = analyticsData != null ? analyticsData.getValue() : null;
        int iIntValue = (analyticsData == null || (position = analyticsData.getPosition()) == null) ? 9999 : position.intValue();
        String context = analyticsData != null ? analyticsData.getContext() : null;
        Map<String, String> extraData = analyticsData != null ? analyticsData.getExtraData() : null;
        in.swiggy.android.analytics.interfaces.a aVar = this.f47545a;
        in.swiggy.android.analytics.gtm.c cVarS = aVar.s(str2, str, value, iIntValue, context, extraData);
        if (z) {
            aVar.d(cVarS);
        } else {
            aVar.a(cVarS);
        }
    }
}
