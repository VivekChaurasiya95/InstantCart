package in.swiggy.android.track.v4.data.orderitemscallout.model;

import com.swiggy.assure.v1.x0;
import com.swiggy.gandalf.widgets.v2.StylizedText;
import defpackage.w;
import in.swiggy.android.tejas.commons.listing.analytics.model.AnalyticsData;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes7.dex */
public final class b {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final String f66547a;
    public final StylizedText b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final StylizedText f66548c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final String f66549d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final boolean f66550e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final StylizedText f66551f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final AnalyticsData f66552g;

    public b(String str, StylizedText stylizedText, StylizedText stylizedText2, String str2, boolean z, StylizedText stylizedText3, AnalyticsData analyticsData) {
        this.f66547a = str;
        this.b = stylizedText;
        this.f66548c = stylizedText2;
        this.f66549d = str2;
        this.f66550e = z;
        this.f66551f = stylizedText3;
        this.f66552g = analyticsData;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof b)) {
            return false;
        }
        b bVar = (b) obj;
        return this.f66547a.equals(bVar.f66547a) && Intrinsics.e(this.b, bVar.b) && Intrinsics.e(this.f66548c, bVar.f66548c) && Intrinsics.e(this.f66549d, bVar.f66549d) && this.f66550e == bVar.f66550e && Intrinsics.e(this.f66551f, bVar.f66551f) && Intrinsics.e(this.f66552g, bVar.f66552g);
    }

    public final int hashCode() {
        int iHashCode = this.f66547a.hashCode() * 31;
        StylizedText stylizedText = this.b;
        int iHashCode2 = (iHashCode + (stylizedText == null ? 0 : stylizedText.hashCode())) * 31;
        StylizedText stylizedText2 = this.f66548c;
        int iHashCode3 = (iHashCode2 + (stylizedText2 == null ? 0 : stylizedText2.hashCode())) * 31;
        String str = this.f66549d;
        int iC = w.c((iHashCode3 + (str == null ? 0 : str.hashCode())) * 31, 31, this.f66550e);
        StylizedText stylizedText3 = this.f66551f;
        int iHashCode4 = (iC + (stylizedText3 == null ? 0 : stylizedText3.hashCode())) * 31;
        AnalyticsData analyticsData = this.f66552g;
        return iHashCode4 + (analyticsData != null ? analyticsData.hashCode() : 0);
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("OrderItemRowEntityData(quantityBadgeText=");
        sb.append(this.f66547a);
        sb.append(", label=");
        sb.append(this.b);
        sb.append(", trailingText=");
        sb.append(this.f66548c);
        sb.append(", trailingIconId=");
        sb.append(this.f66549d);
        sb.append(", showDivider=");
        sb.append(this.f66550e);
        sb.append(", subtitle=");
        sb.append(this.f66551f);
        sb.append(", analyticsData=");
        return x0.m(sb, this.f66552g, ")");
    }
}
