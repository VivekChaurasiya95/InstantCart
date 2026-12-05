package in.swiggy.android.widget.compose.kit;

import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes8.dex */
public final class x1 extends a2 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final String f69997a;
    public final boolean b;

    public x1(String str, boolean z) {
        str.getClass();
        this.f69997a = str;
        this.b = z;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof x1)) {
            return false;
        }
        x1 x1Var = (x1) obj;
        return Intrinsics.e(this.f69997a, x1Var.f69997a) && this.b == x1Var.b;
    }

    public final int hashCode() {
        return Boolean.hashCode(this.b) + (this.f69997a.hashCode() * 31);
    }

    public final String toString() {
        return com.google.android.gms.internal.ads.a.g("SwitchTooltipVisibilityChanged(itemId=", this.f69997a, ", isVisible=", this.b, ")");
    }
}
