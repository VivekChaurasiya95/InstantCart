package in.swiggy.android.track.v4.data.statuswidget.model;

import defpackage.w;
import in.swiggy.android.tejas.commons.listing.analytics.model.AnalyticsData;
import in.swiggy.android.tejas.commons.listing.cta.model.CTA;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes7.dex */
public final class e {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final String f66606a;
    public final String b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final String f66607c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final String f66608d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final String f66609e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final String f66610f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final CTA f66611g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final AnalyticsData f66612h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final String f66613i;

    public e(String str, String str2, String str3, String str4, String str5, String str6, CTA cta, AnalyticsData analyticsData, String str7) {
        androidx.compose.ui.unit.a.u(str, str4, str5);
        this.f66606a = str;
        this.b = str2;
        this.f66607c = str3;
        this.f66608d = str4;
        this.f66609e = str5;
        this.f66610f = str6;
        this.f66611g = cta;
        this.f66612h = analyticsData;
        this.f66613i = str7;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof e)) {
            return false;
        }
        e eVar = (e) obj;
        return Intrinsics.e(this.f66606a, eVar.f66606a) && Intrinsics.e(this.b, eVar.b) && Intrinsics.e(this.f66607c, eVar.f66607c) && Intrinsics.e(this.f66608d, eVar.f66608d) && Intrinsics.e(this.f66609e, eVar.f66609e) && Intrinsics.e(this.f66610f, eVar.f66610f) && Intrinsics.e(this.f66611g, eVar.f66611g) && Intrinsics.e(this.f66612h, eVar.f66612h) && Intrinsics.e(this.f66613i, eVar.f66613i);
    }

    public final int hashCode() {
        int iHashCode = this.f66606a.hashCode() * 31;
        String str = this.b;
        int iHashCode2 = (iHashCode + (str == null ? 0 : str.hashCode())) * 31;
        String str2 = this.f66607c;
        int iB = w.b(w.b((iHashCode2 + (str2 == null ? 0 : str2.hashCode())) * 31, 31, this.f66608d), 31, this.f66609e);
        String str3 = this.f66610f;
        int iHashCode3 = (iB + (str3 == null ? 0 : str3.hashCode())) * 31;
        CTA cta = this.f66611g;
        int iHashCode4 = (iHashCode3 + (cta == null ? 0 : cta.hashCode())) * 31;
        AnalyticsData analyticsData = this.f66612h;
        int iHashCode5 = (iHashCode4 + (analyticsData == null ? 0 : analyticsData.hashCode())) * 31;
        String str4 = this.f66613i;
        return iHashCode5 + (str4 != null ? str4.hashCode() : 0);
    }

    public final String toString() {
        StringBuilder sbW = w.w("StatusBodyMessage(bodyTextMessage=", this.f66606a, ", highlightedPreString=", this.b, ", highlightedPostString=");
        androidx.compose.ui.unit.a.z(sbW, this.f66607c, ", highlightedTextColor=", this.f66608d, ", normalTextColor=");
        androidx.compose.ui.unit.a.z(sbW, this.f66609e, ", endImageId=", this.f66610f, ", cta=");
        sbW.append(this.f66611g);
        sbW.append(", ctaAnalyticsData=");
        sbW.append(this.f66612h);
        sbW.append(", startImageId=");
        return androidx.camera.camera2.internal.l.v(sbW, this.f66613i, ")");
    }
}
