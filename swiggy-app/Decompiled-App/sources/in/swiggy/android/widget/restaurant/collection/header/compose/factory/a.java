package in.swiggy.android.widget.restaurant.collection.header.compose.factory;

import in.swiggy.android.tejas.commons.listing.analytics.model.AnalyticsData;
import in.swiggy.android.widget.restaurant.collection.header.compose.kit.f;
import java.util.Map;
import kotlin.collections.p0;
import kotlinx.coroutines.flow.e0;
import kotlinx.coroutines.flow.i;

/* JADX INFO: loaded from: classes8.dex */
public final class a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final AnalyticsData f77161a;
    public final in.swiggy.android.analytics.interfaces.a b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final e0 f77162c;

    public a(f fVar, AnalyticsData analyticsData, in.swiggy.android.analytics.interfaces.a aVar) {
        aVar.getClass();
        this.f77161a = analyticsData;
        this.b = aVar;
        this.f77162c = i.d(i.a(fVar));
    }

    public final void a(String str, boolean z) {
        String screenName;
        AnalyticsData analyticsData = this.f77161a;
        if (analyticsData == null || (screenName = analyticsData.getScreenName()) == null || str == null) {
            return;
        }
        String value = analyticsData.getValue();
        String str2 = value == null ? "-" : value;
        Integer position = analyticsData.getPosition();
        int iIntValue = position != null ? position.intValue() : 9999;
        String context = analyticsData.getContext();
        String str3 = context == null ? "-" : context;
        Map<String, String> extraData = analyticsData.getExtraData();
        if (extraData == null) {
            extraData = p0.c();
        }
        in.swiggy.android.analytics.gtm.c cVarS = this.b.s(screenName, str, str2, iIntValue, str3, extraData);
        in.swiggy.android.analytics.interfaces.a aVar = this.b;
        if (z) {
            aVar.a(cVarS);
        } else {
            aVar.d(cVarS);
        }
    }
}
