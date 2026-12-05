package in.swiggy.dls.componentkit.menuitem;

import android.text.Spanned;
import android.text.SpannedString;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes8.dex */
public final class y {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final Spanned f81173a;
    public final Spanned b;

    public y(SpannedString spannedString, Spanned spanned) {
        this.f81173a = spannedString;
        this.b = spanned;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof y)) {
            return false;
        }
        y yVar = (y) obj;
        return Intrinsics.e(this.f81173a, yVar.f81173a) && Intrinsics.e(this.b, yVar.b);
    }

    public final int hashCode() {
        Spanned spanned = this.f81173a;
        int iHashCode = (spanned == null ? 0 : spanned.hashCode()) * 31;
        Spanned spanned2 = this.b;
        return iHashCode + (spanned2 != null ? spanned2.hashCode() : 0);
    }

    public final String toString() {
        return "PriceUpdate(struckthroughPrice=" + ((Object) this.f81173a) + ", price=" + ((Object) this.b) + ")";
    }
}
