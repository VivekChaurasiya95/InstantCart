package in.swiggy.dls.im.componentkit.items;

import in.swiggy.android.dls.textview.TextColor;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes8.dex */
public final class z0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final String f84204a;
    public final String b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final Integer f84205c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final boolean f84206d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final TextColor f84207e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final int f84208f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final int f84209g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final u0 f84210h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final boolean f84211i;

    public z0(String str, String str2, Integer num, boolean z, TextColor textColor, int i2, int i3, u0 u0Var, boolean z2) {
        str.getClass();
        textColor.getClass();
        this.f84204a = str;
        this.b = str2;
        this.f84205c = num;
        this.f84206d = z;
        this.f84207e = textColor;
        this.f84208f = i2;
        this.f84209g = i3;
        this.f84210h = u0Var;
        this.f84211i = z2;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof z0)) {
            return false;
        }
        z0 z0Var = (z0) obj;
        return Intrinsics.e(this.f84204a, z0Var.f84204a) && Intrinsics.e(this.b, z0Var.b) && Intrinsics.e(this.f84205c, z0Var.f84205c) && this.f84206d == z0Var.f84206d && this.f84207e == z0Var.f84207e && this.f84208f == z0Var.f84208f && this.f84209g == z0Var.f84209g && Intrinsics.e(this.f84210h, z0Var.f84210h) && this.f84211i == z0Var.f84211i;
    }

    public final int hashCode() {
        int iHashCode = this.f84204a.hashCode() * 31;
        String str = this.b;
        int iHashCode2 = (iHashCode + (str == null ? 0 : str.hashCode())) * 31;
        Integer num = this.f84205c;
        int iB = androidx.camera.camera2.internal.l.b(this.f84209g, androidx.camera.camera2.internal.l.b(this.f84208f, com.swiggy.assure.v1.x0.c(this.f84207e, defpackage.w.c((iHashCode2 + (num == null ? 0 : num.hashCode())) * 31, 31, this.f84206d), 31), 31), 31);
        u0 u0Var = this.f84210h;
        return Boolean.hashCode(this.f84211i) + ((iB + (u0Var != null ? u0Var.hashCode() : 0)) * 31);
    }

    public final String toString() {
        StringBuilder sbW = defpackage.w.w("StealDealPriceDataModel(iconId=", this.f84204a, ", text=", this.b, ", progressBarValue=");
        sbW.append(this.f84205c);
        sbW.append(", claimable=");
        sbW.append(this.f84206d);
        sbW.append(", textColor=");
        sbW.append(this.f84207e);
        sbW.append(", progressBarColor=");
        sbW.append(this.f84208f);
        sbW.append(", progressBarTrackColor=");
        sbW.append(this.f84209g);
        sbW.append(", rsxStoreDataModel=");
        sbW.append(this.f84210h);
        sbW.append(", rnrThresholdNotCrossed=");
        return defpackage.w.q(sbW, this.f84211i, ")");
    }
}
