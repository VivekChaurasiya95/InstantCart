package in.swiggy.android.widget.label.compose.factory;

import in.swiggy.android.tejas.commons.listing.analytics.model.AnalyticsData;
import in.swiggy.android.widget.compose.kit.b2;
import in.swiggy.android.widget.compose.kit.h1;
import in.swiggy.android.widget.compose.kit.o;
import in.swiggy.android.widget.label.compose.f;
import in.swiggy.android.widget.label.compose.g;
import java.util.Map;
import kotlinx.coroutines.flow.e0;
import kotlinx.coroutines.flow.i;
import kotlinx.coroutines.flow.p0;

/* JADX INFO: loaded from: classes8.dex */
public final class a extends o {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final AnalyticsData f74578a;
    public final in.swiggy.android.analytics.attribution.b b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final String f74579c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final String f74580d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final in.swiggy.android.analytics.interfaces.a f74581e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final b2 f74582f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final e0 f74583g;

    public a(f fVar, AnalyticsData analyticsData, in.swiggy.android.analytics.attribution.b bVar, String str, String str2, in.swiggy.android.analytics.interfaces.a aVar, b2 b2Var) {
        aVar.getClass();
        b2Var.getClass();
        this.f74578a = analyticsData;
        this.b = bVar;
        this.f74579c = str;
        this.f74580d = str2;
        this.f74581e = aVar;
        this.f74582f = b2Var;
        this.f74583g = i.d(i.a(fVar));
    }

    @Override // in.swiggy.android.widget.compose.kit.o
    public final p0 b() {
        return this.f74583g;
    }

    @Override // in.swiggy.android.widget.compose.kit.o
    public final void c(in.swiggy.android.widget.compose.kit.b bVar) {
        String str;
        bVar.getClass();
        if (bVar.equals(g.f74587a)) {
            AnalyticsData analyticsData = this.f74578a;
            g(analyticsData != null ? analyticsData.getClickObjectName() : null, false);
            in.swiggy.android.analytics.attribution.b bVar2 = this.b;
            if (bVar2 != null) {
                this.f74581e.k(bVar2);
            }
            String str2 = this.f74579c;
            if (str2 == null || (str = this.f74580d) == null) {
                return;
            }
            this.f74582f.f69854a.a(new h1(str2, str, null, null, null, null, null, null, 252));
        }
    }

    public final void g(String str, boolean z) {
        AnalyticsData analyticsData = this.f74578a;
        if (analyticsData == null || str == null) {
            return;
        }
        String screenName = analyticsData.getScreenName();
        String value = analyticsData.getValue();
        String str2 = value == null ? "-" : value;
        Integer position = analyticsData.getPosition();
        int iIntValue = position != null ? position.intValue() : 9999;
        String context = analyticsData.getContext();
        String str3 = context == null ? "-" : context;
        Map<String, String> extraData = analyticsData.getExtraData();
        if (extraData == null) {
            extraData = kotlin.collections.p0.c();
        }
        in.swiggy.android.analytics.gtm.c cVarS = this.f74581e.s(screenName, str, str2, iIntValue, str3, extraData);
        in.swiggy.android.analytics.interfaces.a aVar = this.f74581e;
        if (z) {
            aVar.a(cVarS);
        } else {
            aVar.d(cVarS);
        }
    }

    @Override // in.swiggy.android.widget.compose.kit.o
    public final void n() {
        AnalyticsData analyticsData = this.f74578a;
        g(analyticsData != null ? analyticsData.getImpressionObjectName() : null, true);
    }
}
