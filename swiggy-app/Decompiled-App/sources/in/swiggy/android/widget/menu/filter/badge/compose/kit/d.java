package in.swiggy.android.widget.menu.filter.badge.compose.kit;

import defpackage.w;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes8.dex */
public final class d implements in.swiggy.android.widget.compose.kit.b {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final String f75250a;
    public final boolean b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final String f75251c;

    public d(String str, boolean z, String str2) {
        str.getClass();
        this.f75250a = str;
        this.b = z;
        this.f75251c = str2;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof d)) {
            return false;
        }
        d dVar = (d) obj;
        return Intrinsics.e(this.f75250a, dVar.f75250a) && this.b == dVar.b && Intrinsics.e(this.f75251c, dVar.f75251c);
    }

    public final int hashCode() {
        int iC = w.c(this.f75250a.hashCode() * 31, 31, this.b);
        String str = this.f75251c;
        return iC + (str == null ? 0 : str.hashCode());
    }

    public final String toString() {
        return androidx.camera.camera2.internal.l.v(com.airbnb.lottie.compose.a.r("FilterTap(filterId=", this.f75250a, ", isSelected=", this.b, ", replacementFilterId="), this.f75251c, ")");
    }
}
