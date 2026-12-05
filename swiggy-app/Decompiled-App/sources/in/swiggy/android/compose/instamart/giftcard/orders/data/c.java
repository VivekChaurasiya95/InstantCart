package in.swiggy.android.compose.instamart.giftcard.orders.data;

import androidx.camera.camera2.internal.l;
import defpackage.w;
import in.swiggy.android.tejas.commons.listing.analytics.model.AnalyticsData;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes5.dex */
public final class c {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final String f33382a;
    public final String b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final String f33383c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final List f33384d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final List f33385e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final i f33386f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final AnalyticsData f33387g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final int f33388h;

    public c(String str, String str2, String str3, List list, List list2, i iVar, AnalyticsData analyticsData, int i2) {
        this.f33382a = str;
        this.b = str2;
        this.f33383c = str3;
        this.f33384d = list;
        this.f33385e = list2;
        this.f33386f = iVar;
        this.f33387g = analyticsData;
        this.f33388h = i2;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof c)) {
            return false;
        }
        c cVar = (c) obj;
        return this.f33382a.equals(cVar.f33382a) && this.b.equals(cVar.b) && this.f33383c.equals(cVar.f33383c) && this.f33384d.equals(cVar.f33384d) && this.f33385e.equals(cVar.f33385e) && this.f33386f.equals(cVar.f33386f) && Intrinsics.e(this.f33387g, cVar.f33387g) && this.f33388h == cVar.f33388h;
    }

    public final int hashCode() {
        int iHashCode = (this.f33386f.hashCode() + l.d(l.d(w.b(w.b(this.f33382a.hashCode() * 31, 31, this.b), 31, this.f33383c), 31, this.f33384d), 31, this.f33385e)) * 31;
        AnalyticsData analyticsData = this.f33387g;
        return Integer.hashCode(this.f33388h) + ((iHashCode + (analyticsData == null ? 0 : analyticsData.hashCode())) * 31);
    }

    public final String toString() {
        StringBuilder sbW = w.w("GiftCardOrderCard(title=", this.f33382a, ", subtitle=", this.b, ", imageUrl=");
        androidx.activity.a.A(sbW, this.f33383c, ", details=", this.f33384d, ", actions=");
        sbW.append(this.f33385e);
        sbW.append(", containerPadding=");
        sbW.append(this.f33386f);
        sbW.append(", analyticsData=");
        sbW.append(this.f33387g);
        sbW.append(", position=");
        sbW.append(this.f33388h);
        sbW.append(")");
        return sbW.toString();
    }
}
