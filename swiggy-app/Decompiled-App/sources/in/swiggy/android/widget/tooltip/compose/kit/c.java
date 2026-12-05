package in.swiggy.android.widget.tooltip.compose.kit;

import androidx.appcompat.widget.a1;
import androidx.camera.camera2.internal.l;
import androidx.compose.ui.graphics.a0;
import androidx.compose.ui.unit.g;
import defpackage.w;
import kotlin.u;
import kotlin.v;

/* JADX INFO: loaded from: classes8.dex */
public final class c implements d {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final long f78920a;
    public final long b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final long f78921c;

    public c(long j2, long j3, long j4) {
        this.f78920a = j2;
        this.b = j3;
        this.f78921c = j4;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof c)) {
            return false;
        }
        c cVar = (c) obj;
        return g.c(114.0f, 114.0f) && g.c(29.0f, 29.0f) && g.c(17.0f, 17.0f) && g.c(12.0f, 12.0f) && a0.d(this.f78920a, cVar.f78920a) && a0.d(this.b, cVar.b) && a0.d(this.f78921c, cVar.f78921c) && g.c(20.0f, 20.0f) && g.c(32.0f, 32.0f);
    }

    public final int hashCode() {
        int iC = a1.c(12.0f, a1.c(17.0f, a1.c(29.0f, Float.hashCode(114.0f) * 31, 31), 31), 31);
        int i2 = a0.f7016l;
        u uVar = v.b;
        return Float.hashCode(32.0f) + a1.c(20.0f, l.c(l.c(l.c(iC, 31, this.f78920a), 31, this.b), 31, this.f78921c), 31);
    }

    public final String toString() {
        String strD = g.d(114.0f);
        String strD2 = g.d(29.0f);
        String strD3 = g.d(17.0f);
        String strD4 = g.d(12.0f);
        String strJ = a0.j(this.f78920a);
        String strJ2 = a0.j(this.b);
        String strJ3 = a0.j(this.f78921c);
        String strD5 = g.d(20.0f);
        String strD6 = g.d(32.0f);
        StringBuilder sbW = w.w("DetachedCurvedWing(bodyHeight=", strD, ", arrowWidth=", strD2, ", arrowHeight=");
        androidx.compose.ui.unit.a.z(sbW, strD3, ", bodyCornerRadius=", strD4, ", leftColor=");
        androidx.compose.ui.unit.a.z(sbW, strJ, ", middleColor=", strJ2, ", rightColor=");
        androidx.compose.ui.unit.a.z(sbW, strJ3, ", horizontalScreenMargin=", strD5, ", edgeArrowInset=");
        return l.v(sbW, strD6, ")");
    }
}
