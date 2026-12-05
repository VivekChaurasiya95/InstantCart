package in.swiggy.dls.im.componentkit.croutons.cart;

import androidx.appcompat.widget.a1;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes8.dex */
public final class h0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final int f83546a;
    public final int b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final float f83547c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final String f83548d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final String f83549e;

    public h0(int i2, int i3, float f2, String str, String str2) {
        this.f83546a = i2;
        this.b = i3;
        this.f83547c = f2;
        this.f83548d = str;
        this.f83549e = str2;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof h0)) {
            return false;
        }
        h0 h0Var = (h0) obj;
        return this.f83546a == h0Var.f83546a && this.b == h0Var.b && Float.compare(this.f83547c, h0Var.f83547c) == 0 && Intrinsics.e(this.f83548d, h0Var.f83548d) && Intrinsics.e(this.f83549e, h0Var.f83549e);
    }

    public final int hashCode() {
        int iC = a1.c(this.f83547c, androidx.camera.camera2.internal.l.b(this.b, Integer.hashCode(this.f83546a) * 31, 31), 31);
        String str = this.f83548d;
        int iHashCode = (iC + (str == null ? 0 : str.hashCode())) * 31;
        String str2 = this.f83549e;
        return iHashCode + (str2 != null ? str2.hashCode() : 0);
    }

    public final String toString() {
        StringBuilder sbU = defpackage.w.u("ProgressBarConfig(progressBarCount=", ", progressBarPosition=", this.f83546a, this.b, ", barWeight=");
        sbU.append(this.f83547c);
        sbU.append(", progressColor=");
        sbU.append(this.f83548d);
        sbU.append(", completedColor=");
        return androidx.camera.camera2.internal.l.v(sbU, this.f83549e, ")");
    }
}
