package in.swiggy.android.imCart.operations;

import defpackage.w;
import in.swiggy.android.imCart.data.l;
import in.swiggy.android.instamart_base.product.LpgCallout;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes6.dex */
public final class f extends i {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final String f52421a;
    public final l b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final int f52422c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final String f52423d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final boolean f52424e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final boolean f52425f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final String f52426g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final boolean f52427h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final boolean f52428i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public final LpgCallout f52429j;

    public /* synthetic */ f(String str, l lVar, int i2, String str2, boolean z, boolean z2, String str3, boolean z3, boolean z4, LpgCallout lpgCallout, int i3) {
        this(str, lVar, (i3 & 4) != 0 ? 1 : i2, (i3 & 8) != 0 ? null : str2, (i3 & 16) != 0 ? true : z, (i3 & 32) != 0 ? false : z2, (i3 & 64) != 0 ? null : str3, (i3 & 128) != 0 ? false : z3, (i3 & 512) != 0 ? false : z4, (i3 & 1024) != 0 ? null : lpgCallout);
    }

    public static f a(f fVar) {
        String str = fVar.f52421a;
        l lVar = fVar.b;
        int i2 = fVar.f52422c;
        String str2 = fVar.f52423d;
        boolean z = fVar.f52424e;
        String str3 = fVar.f52426g;
        boolean z2 = fVar.f52427h;
        fVar.getClass();
        boolean z3 = fVar.f52428i;
        LpgCallout lpgCallout = fVar.f52429j;
        fVar.getClass();
        str.getClass();
        lVar.getClass();
        return new f(str, lVar, i2, str2, z, true, str3, z2, z3, lpgCallout);
    }

    public final l b() {
        return this.b;
    }

    public final int c() {
        return this.f52422c;
    }

    public final String d() {
        return this.f52423d;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof f)) {
            return false;
        }
        f fVar = (f) obj;
        return Intrinsics.e(this.f52421a, fVar.f52421a) && Intrinsics.e(this.b, fVar.b) && this.f52422c == fVar.f52422c && Intrinsics.e(this.f52423d, fVar.f52423d) && this.f52424e == fVar.f52424e && this.f52425f == fVar.f52425f && Intrinsics.e(this.f52426g, fVar.f52426g) && this.f52427h == fVar.f52427h && this.f52428i == fVar.f52428i && Intrinsics.e(this.f52429j, fVar.f52429j);
    }

    public final int hashCode() {
        int iB = androidx.camera.camera2.internal.l.b(this.f52422c, (this.b.hashCode() + (this.f52421a.hashCode() * 31)) * 31, 31);
        String str = this.f52423d;
        int iC = w.c(w.c((iB + (str == null ? 0 : str.hashCode())) * 31, 31, this.f52424e), 31, this.f52425f);
        String str2 = this.f52426g;
        int iC2 = w.c(w.c(w.c((iC + (str2 == null ? 0 : str2.hashCode())) * 31, 31, this.f52427h), 31, false), 31, this.f52428i);
        LpgCallout lpgCallout = this.f52429j;
        return iC2 + (lpgCallout != null ? lpgCallout.hashCode() : 0);
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("Increment(productId=");
        sb.append(this.f52421a);
        sb.append(", cartItem=");
        sb.append(this.b);
        sb.append(", incrementBy=");
        androidx.compose.ui.unit.a.x(sb, this.f52422c, ", screenName=", this.f52423d, ", showCrossSell=");
        com.airbnb.lottie.compose.a.A(sb, this.f52424e, ", isFromWebView=", this.f52425f, ", uniqueItemId=");
        androidx.compose.ui.unit.a.A(sb, this.f52426g, ", showAddAnimation=", this.f52427h, ", flashSaleRedemptionAcknowledged=false, isAutoAddedFrontVariant=");
        sb.append(this.f52428i);
        sb.append(", lpgCallout=");
        sb.append(this.f52429j);
        sb.append(")");
        return sb.toString();
    }

    public f(String str, l lVar, int i2, String str2, boolean z, boolean z2, String str3, boolean z3, boolean z4, LpgCallout lpgCallout) {
        str.getClass();
        lVar.getClass();
        this.f52421a = str;
        this.b = lVar;
        this.f52422c = i2;
        this.f52423d = str2;
        this.f52424e = z;
        this.f52425f = z2;
        this.f52426g = str3;
        this.f52427h = z3;
        this.f52428i = z4;
        this.f52429j = lpgCallout;
    }
}
