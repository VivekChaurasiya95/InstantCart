package in.swiggy.dls.componentkit.coupons.datamodels;

import androidx.camera.camera2.internal.l;
import com.swiggy.gandalf.widgets.v2.h;
import defpackage.w;
import in.swiggy.android.compose.screen.host.o6;
import in.swiggy.android.dls.imageloading.e;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes8.dex */
public final class a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final String f80293a;
    public final String b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final int f80294c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final boolean f80295d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final boolean f80296e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final String f80297f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final String f80298g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final String f80299h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final e f80300i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public final String f80301j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public final e f80302k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public final e f80303l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public final String f80304m;
    public final String n;

    public a(String str, String str2, int i2, boolean z, boolean z2, String str3, String str4, String str5, e eVar, String str6, e eVar2, e eVar3, String str7, String str8) {
        androidx.compose.ui.unit.a.w(str, str2, str3, str4, str5);
        androidx.compose.ui.unit.a.u(str6, str7, str8);
        this.f80293a = str;
        this.b = str2;
        this.f80294c = i2;
        this.f80295d = z;
        this.f80296e = z2;
        this.f80297f = str3;
        this.f80298g = str4;
        this.f80299h = str5;
        this.f80300i = eVar;
        this.f80301j = str6;
        this.f80302k = eVar2;
        this.f80303l = eVar3;
        this.f80304m = str7;
        this.n = str8;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof a)) {
            return false;
        }
        a aVar = (a) obj;
        return Intrinsics.e(this.f80293a, aVar.f80293a) && Intrinsics.e(this.b, aVar.b) && this.f80294c == aVar.f80294c && this.f80295d == aVar.f80295d && this.f80296e == aVar.f80296e && Intrinsics.e(this.f80297f, aVar.f80297f) && Intrinsics.e(this.f80298g, aVar.f80298g) && Intrinsics.e(this.f80299h, aVar.f80299h) && this.f80300i.equals(aVar.f80300i) && Intrinsics.e(this.f80301j, aVar.f80301j) && this.f80302k.equals(aVar.f80302k) && this.f80303l.equals(aVar.f80303l) && Intrinsics.e(this.f80304m, aVar.f80304m) && Intrinsics.e(this.n, aVar.n);
    }

    public final int hashCode() {
        return this.n.hashCode() + w.b(o6.a(o6.a(w.b(o6.a(w.b(w.b(w.b(w.c(w.c(l.b(this.f80294c, w.b(this.f80293a.hashCode() * 31, 31, this.b), 31), 31, this.f80295d), 31, this.f80296e), 31, this.f80297f), 31, this.f80298g), 31, this.f80299h), 31, this.f80300i), 31, this.f80301j), 31, this.f80302k), 31, this.f80303l), 31, this.f80304m);
    }

    public final String toString() {
        StringBuilder sbW = w.w("CouponCardDataModel(id=", this.f80293a, ", title=", this.b, ", state=");
        h.B(sbW, this.f80294c, ", isBetterLuckCoupon=", this.f80295d, ", isThirdPartyCoupon=");
        androidx.compose.ui.unit.a.B(sbW, this.f80296e, ", couponCode=", this.f80297f, ", ctaLink=");
        androidx.compose.ui.unit.a.z(sbW, this.f80298g, ", ctaText=", this.f80299h, ", logoImage=");
        sbW.append(this.f80300i);
        sbW.append(", logoText=");
        sbW.append(this.f80301j);
        sbW.append(", overlayImage=");
        sbW.append(this.f80302k);
        sbW.append(", backgroundImage=");
        sbW.append(this.f80303l);
        sbW.append(", orderId=");
        return l.w(sbW, this.f80304m, ", rewardCampaignId=", this.n, ")");
    }
}
