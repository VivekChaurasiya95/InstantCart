package in.swiggy.android.track.v4.data.trackactions.model;

import defpackage.w;
import in.swiggy.android.tejas.commons.listing.analytics.model.AnalyticsData;
import java.util.ArrayList;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes7.dex */
public final class e {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final String f66773a;
    public final String b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final String f66774c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final String f66775d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final AnalyticsData f66776e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final ArrayList f66777f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final String f66778g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final a f66779h;

    public e(String str, String str2, String str3, String str4, AnalyticsData analyticsData, ArrayList arrayList, String str5, a aVar) {
        this.f66773a = str;
        this.b = str2;
        this.f66774c = str3;
        this.f66775d = str4;
        this.f66776e = analyticsData;
        this.f66777f = arrayList;
        this.f66778g = str5;
        this.f66779h = aVar;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof e)) {
            return false;
        }
        e eVar = (e) obj;
        return this.f66773a.equals(eVar.f66773a) && this.b.equals(eVar.b) && Intrinsics.e(this.f66774c, eVar.f66774c) && Intrinsics.e(this.f66775d, eVar.f66775d) && Intrinsics.e(this.f66776e, eVar.f66776e) && this.f66777f.equals(eVar.f66777f) && this.f66778g.equals(eVar.f66778g) && Intrinsics.e(this.f66779h, eVar.f66779h);
    }

    public final int hashCode() {
        int iB = w.b(this.f66773a.hashCode() * 31, 31, this.b);
        String str = this.f66774c;
        int iHashCode = (iB + (str == null ? 0 : str.hashCode())) * 31;
        String str2 = this.f66775d;
        int iHashCode2 = (iHashCode + (str2 == null ? 0 : str2.hashCode())) * 31;
        AnalyticsData analyticsData = this.f66776e;
        int iB2 = w.b(androidx.activity.a.c(this.f66777f, (iHashCode2 + (analyticsData == null ? 0 : analyticsData.hashCode())) * 31, 31), 31, this.f66778g);
        a aVar = this.f66779h;
        return iB2 + (aVar != null ? aVar.hashCode() : 0);
    }

    public final String toString() {
        StringBuilder sbW = w.w("OrderDetailsBillingWidgetData(title=", this.f66773a, ", subTitle=", this.b, ", ctaText=");
        androidx.compose.ui.unit.a.z(sbW, this.f66774c, ", ctaLink=", this.f66775d, ", ctaAnalytics=");
        sbW.append(this.f66776e);
        sbW.append(", allItems=");
        sbW.append(this.f66777f);
        sbW.append(", totalBill=");
        sbW.append(this.f66778g);
        sbW.append(", billingDetails=");
        sbW.append(this.f66779h);
        sbW.append(")");
        return sbW.toString();
    }
}
