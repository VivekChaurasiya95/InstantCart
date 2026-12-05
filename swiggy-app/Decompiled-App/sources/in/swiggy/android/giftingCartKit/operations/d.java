package in.swiggy.android.giftingCartKit.operations;

import defpackage.w;
import in.swiggy.android.imCart.data.l;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes6.dex */
public final class d extends f {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final String f51695a;
    public final l b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final int f51696c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final String f51697d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final boolean f51698e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final boolean f51699f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final String f51700g;

    public d(String str, l lVar, int i2, String str2, boolean z, boolean z2, String str3) {
        str.getClass();
        lVar.getClass();
        this.f51695a = str;
        this.b = lVar;
        this.f51696c = i2;
        this.f51697d = str2;
        this.f51698e = z;
        this.f51699f = z2;
        this.f51700g = str3;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof d)) {
            return false;
        }
        d dVar = (d) obj;
        return Intrinsics.e(this.f51695a, dVar.f51695a) && Intrinsics.e(this.b, dVar.b) && this.f51696c == dVar.f51696c && Intrinsics.e(this.f51697d, dVar.f51697d) && this.f51698e == dVar.f51698e && this.f51699f == dVar.f51699f && Intrinsics.e(this.f51700g, dVar.f51700g);
    }

    public final int hashCode() {
        int iB = androidx.camera.camera2.internal.l.b(this.f51696c, (this.b.hashCode() + (this.f51695a.hashCode() * 31)) * 31, 31);
        String str = this.f51697d;
        int iC = w.c(w.c((iB + (str == null ? 0 : str.hashCode())) * 31, 31, this.f51698e), 31, this.f51699f);
        String str2 = this.f51700g;
        return Boolean.hashCode(false) + ((iC + (str2 == null ? 0 : str2.hashCode())) * 31);
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("IncrementIMItem(productId=");
        sb.append(this.f51695a);
        sb.append(", cartItem=");
        sb.append(this.b);
        sb.append(", incrementBy=");
        androidx.compose.ui.unit.a.x(sb, this.f51696c, ", screenName=", this.f51697d, ", showCrossSell=");
        com.airbnb.lottie.compose.a.A(sb, this.f51698e, ", isFromWebView=", this.f51699f, ", uniqueItemId=");
        return androidx.camera.camera2.internal.l.v(sb, this.f51700g, ", flashSaleRedemptionAcknowledged=false)");
    }

    public /* synthetic */ d(String str, l lVar, String str2, String str3) {
        this(str, lVar, 1, str2, false, false, str3);
    }
}
