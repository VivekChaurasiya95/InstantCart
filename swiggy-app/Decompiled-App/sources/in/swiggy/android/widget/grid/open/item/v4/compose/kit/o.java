package in.swiggy.android.widget.grid.open.item.v4.compose.kit;

import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes8.dex */
public final class o {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final int f72673a;
    public final boolean b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final boolean f72674c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final long f72675d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final String f72676e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final boolean f72677f;

    public o(int i2, boolean z, boolean z2, long j2, String str, boolean z3) {
        this.f72673a = i2;
        this.b = z;
        this.f72674c = z2;
        this.f72675d = j2;
        this.f72676e = str;
        this.f72677f = z3;
    }

    public static o a(o oVar, int i2, long j2, String str, boolean z, int i3) {
        if ((i3 & 1) != 0) {
            i2 = oVar.f72673a;
        }
        int i4 = i2;
        boolean z2 = oVar.b;
        boolean z3 = oVar.f72674c;
        oVar.getClass();
        if ((i3 & 16) != 0) {
            j2 = oVar.f72675d;
        }
        long j3 = j2;
        if ((i3 & 32) != 0) {
            str = oVar.f72676e;
        }
        String str2 = str;
        if ((i3 & 64) != 0) {
            z = oVar.f72677f;
        }
        oVar.getClass();
        str2.getClass();
        return new o(i4, z2, z3, j3, str2, z);
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof o)) {
            return false;
        }
        o oVar = (o) obj;
        return this.f72673a == oVar.f72673a && this.b == oVar.b && this.f72674c == oVar.f72674c && this.f72675d == oVar.f72675d && Intrinsics.e(this.f72676e, oVar.f72676e) && this.f72677f == oVar.f72677f;
    }

    public final int hashCode() {
        return Boolean.hashCode(this.f72677f) + defpackage.w.b(androidx.camera.camera2.internal.l.c(defpackage.w.c(defpackage.w.c(Integer.hashCode(this.f72673a) * 31, 31, this.b), 961, this.f72674c), 31, this.f72675d), 31, this.f72676e);
    }

    public final String toString() {
        return "OpenItemV4CommerceUiModel(quantity=" + this.f72673a + ", isEnabled=" + this.b + ", hasVariants=" + this.f72674c + ", variantsLabel=null, switchAnimationTrigger=" + this.f72675d + ", switchOverlayText=" + this.f72676e + ", isSwitchTooltipVisible=" + this.f72677f + ")";
    }
}
