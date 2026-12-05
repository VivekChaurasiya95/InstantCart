package in.swiggy.android.widget.menu.cross.sell.compose.factory;

import androidx.camera.camera2.internal.l;
import defpackage.w;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes8.dex */
public final class h {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final String f75086a;
    public final String b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final String f75087c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final int f75088d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final boolean f75089e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final boolean f75090f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final String f75091g;

    public h(String str, String str2, String str3, boolean z, int i2, String str4, boolean z2) {
        str.getClass();
        str2.getClass();
        this.f75086a = str;
        this.b = str2;
        this.f75087c = str3;
        this.f75088d = i2;
        this.f75089e = z;
        this.f75090f = z2;
        this.f75091g = str4;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof h)) {
            return false;
        }
        h hVar = (h) obj;
        return Intrinsics.e(this.f75086a, hVar.f75086a) && Intrinsics.e(this.b, hVar.b) && Intrinsics.e(this.f75087c, hVar.f75087c) && this.f75088d == hVar.f75088d && this.f75089e == hVar.f75089e && this.f75090f == hVar.f75090f && Intrinsics.e(this.f75091g, hVar.f75091g);
    }

    public final int hashCode() {
        int iB = w.b(this.f75086a.hashCode() * 31, 31, this.b);
        String str = this.f75087c;
        int iC = w.c(w.c(l.b(this.f75088d, (iB + (str == null ? 0 : str.hashCode())) * 31, 31), 31, this.f75089e), 31, this.f75090f);
        String str2 = this.f75091g;
        return iC + (str2 != null ? str2.hashCode() : 0);
    }

    public final String toString() {
        StringBuilder sbW = w.w("PendingActivation(dishId=", this.f75086a, ", anchorPlacementKey=", this.b, ", category=");
        androidx.compose.ui.unit.a.y(sbW, this.f75087c, ", position=", this.f75088d, ", shouldAutoScrollToAnchor=");
        com.airbnb.lottie.compose.a.A(sbW, this.f75089e, ", isReorderWidget=", this.f75090f, ", anchorDishName=");
        return l.v(sbW, this.f75091g, ")");
    }
}
