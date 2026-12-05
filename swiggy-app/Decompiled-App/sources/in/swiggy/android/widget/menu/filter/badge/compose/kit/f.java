package in.swiggy.android.widget.menu.filter.badge.compose.kit;

import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes8.dex */
public final class f implements in.swiggy.android.widget.compose.kit.b {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final String f75253a;
    public final String b;

    public f(String str, String str2) {
        str.getClass();
        str2.getClass();
        this.f75253a = str;
        this.b = str2;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof f)) {
            return false;
        }
        f fVar = (f) obj;
        return Intrinsics.e(this.f75253a, fVar.f75253a) && Intrinsics.e(this.b, fVar.b);
    }

    public final int hashCode() {
        return this.b.hashCode() + (this.f75253a.hashCode() * 31);
    }

    public final String toString() {
        return androidx.camera.camera2.internal.l.q("RegisterRichTooltip(filterId=", this.f75253a, ", assetId=", this.b, ")");
    }
}
