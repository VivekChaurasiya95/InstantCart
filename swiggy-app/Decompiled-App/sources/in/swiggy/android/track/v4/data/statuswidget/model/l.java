package in.swiggy.android.track.v4.data.statuswidget.model;

import defpackage.w;
import in.swiggy.android.tejas.commons.listing.analytics.model.AnalyticsData;
import in.swiggy.android.tejas.commons.listing.cta.model.CTA;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes7.dex */
public final class l {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final String f66640a;
    public final String b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final String f66641c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final CTA f66642d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final AnalyticsData f66643e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final List f66644f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final String f66645g;

    public l(String str, String str2, String str3, CTA cta, AnalyticsData analyticsData, List list, String str4) {
        androidx.compose.ui.unit.a.u(str, str2, str3);
        this.f66640a = str;
        this.b = str2;
        this.f66641c = str3;
        this.f66642d = cta;
        this.f66643e = analyticsData;
        this.f66644f = list;
        this.f66645g = str4;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof l)) {
            return false;
        }
        l lVar = (l) obj;
        return Intrinsics.e(this.f66640a, lVar.f66640a) && Intrinsics.e(this.b, lVar.b) && Intrinsics.e(this.f66641c, lVar.f66641c) && Intrinsics.e(this.f66642d, lVar.f66642d) && Intrinsics.e(this.f66643e, lVar.f66643e) && Intrinsics.e(this.f66644f, lVar.f66644f) && Intrinsics.e(this.f66645g, lVar.f66645g);
    }

    public final int hashCode() {
        int iB = w.b(w.b(this.f66640a.hashCode() * 31, 31, this.b), 31, this.f66641c);
        CTA cta = this.f66642d;
        int iHashCode = (iB + (cta == null ? 0 : cta.hashCode())) * 31;
        AnalyticsData analyticsData = this.f66643e;
        int iHashCode2 = (iHashCode + (analyticsData == null ? 0 : analyticsData.hashCode())) * 31;
        List list = this.f66644f;
        int iHashCode3 = (iHashCode2 + (list == null ? 0 : list.hashCode())) * 31;
        String str = this.f66645g;
        return iHashCode3 + (str != null ? str.hashCode() : 0);
    }

    public final String toString() {
        StringBuilder sbW = w.w("StatusTwoCTACard(primaryCTAEndImageId=", this.f66640a, ", primaryCTATitle=", this.b, ", primaryCTASubTitle=");
        sbW.append(this.f66641c);
        sbW.append(", primaryCTA=");
        sbW.append(this.f66642d);
        sbW.append(", primaryCTAAnalyticsData=");
        sbW.append(this.f66643e);
        sbW.append(", pillItems=");
        sbW.append(this.f66644f);
        sbW.append(", primaryCTAColor=");
        return androidx.camera.camera2.internal.l.v(sbW, this.f66645g, ")");
    }
}
