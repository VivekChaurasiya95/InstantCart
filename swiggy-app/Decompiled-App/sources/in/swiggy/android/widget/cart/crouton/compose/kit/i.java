package in.swiggy.android.widget.cart.crouton.compose.kit;

import androidx.appcompat.widget.a1;
import androidx.compose.ui.graphics.a0;
import defpackage.w;
import kotlin.u;
import kotlin.v;

/* JADX INFO: loaded from: classes8.dex */
public final class i {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final int f69184a;
    public final int b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final float f69185c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final float f69186d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final float f69187e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final long f69188f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final long f69189g;

    public i(int i2, int i3, float f2, float f3, float f4, long j2, long j3) {
        this.f69184a = i2;
        this.b = i3;
        this.f69185c = f2;
        this.f69186d = f3;
        this.f69187e = f4;
        this.f69188f = j2;
        this.f69189g = j3;
    }

    public static i a(i iVar, float f2) {
        return new i(iVar.f69184a, iVar.b, f2, iVar.f69186d, iVar.f69187e, iVar.f69188f, iVar.f69189g);
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof i)) {
            return false;
        }
        i iVar = (i) obj;
        return this.f69184a == iVar.f69184a && this.b == iVar.b && Float.compare(this.f69185c, iVar.f69185c) == 0 && Float.compare(this.f69186d, iVar.f69186d) == 0 && Float.compare(this.f69187e, iVar.f69187e) == 0 && a0.d(this.f69188f, iVar.f69188f) && a0.d(this.f69189g, iVar.f69189g);
    }

    public final int hashCode() {
        int iC = a1.c(this.f69187e, a1.c(this.f69186d, a1.c(this.f69185c, androidx.camera.camera2.internal.l.b(this.b, Integer.hashCode(this.f69184a) * 31, 31), 31), 31), 31);
        int i2 = a0.f7016l;
        u uVar = v.b;
        return Long.hashCode(this.f69189g) + androidx.camera.camera2.internal.l.c(iC, 31, this.f69188f);
    }

    public final String toString() {
        String strJ = a0.j(this.f69188f);
        String strJ2 = a0.j(this.f69189g);
        StringBuilder sbU = w.u("CartCroutonProgressBarState(segmentCount=", ", activeIndex=", this.f69184a, this.b, ", activeProgress=");
        com.google.android.gms.internal.ads.a.x(sbU, this.f69185c, ", activeWeight=", this.f69186d, ", inactiveWeight=");
        sbU.append(this.f69187e);
        sbU.append(", progressColor=");
        sbU.append(strJ);
        sbU.append(", completedColor=");
        return androidx.camera.camera2.internal.l.v(sbU, strJ2, ")");
    }
}
