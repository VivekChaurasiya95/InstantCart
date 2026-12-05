package in.swiggy.android.widget.menu.cross.sell.compose.factory;

import androidx.camera.camera2.internal.l;
import defpackage.w;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes8.dex */
public final class f {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final String f75081a;
    public final String b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final int f75082c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final boolean f75083d;

    public f(int i2, String str, String str2, boolean z) {
        str.getClass();
        str2.getClass();
        this.f75081a = str;
        this.b = str2;
        this.f75082c = i2;
        this.f75083d = z;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof f)) {
            return false;
        }
        f fVar = (f) obj;
        return Intrinsics.e(this.f75081a, fVar.f75081a) && Intrinsics.e(this.b, fVar.b) && this.f75082c == fVar.f75082c && this.f75083d == fVar.f75083d;
    }

    public final int hashCode() {
        return Boolean.hashCode(this.f75083d) + l.b(this.f75082c, w.b(this.f75081a.hashCode() * 31, 31, this.b), 31);
    }

    public final String toString() {
        StringBuilder sbW = w.w("MenuCrossSellPlacement(anchorDishId=", this.f75081a, ", anchorPlacementKey=", this.b, ", anchorPosition=");
        sbW.append(this.f75082c);
        sbW.append(", shouldAutoScrollToAnchor=");
        sbW.append(this.f75083d);
        sbW.append(")");
        return sbW.toString();
    }
}
