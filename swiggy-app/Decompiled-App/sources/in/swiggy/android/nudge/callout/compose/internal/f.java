package in.swiggy.android.nudge.callout.compose.internal;

import androidx.appcompat.widget.a1;
import androidx.camera.camera2.internal.l;
import androidx.compose.ui.unit.g;
import defpackage.w;

/* JADX INFO: loaded from: classes6.dex */
public final class f {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final float f60493a;
    public final float b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final float f60494c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final float f60495d;

    public f(float f2, float f3, float f4, float f5) {
        this.f60493a = f2;
        this.b = f3;
        this.f60494c = f4;
        this.f60495d = f5;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof f)) {
            return false;
        }
        f fVar = (f) obj;
        return g.c(this.f60493a, fVar.f60493a) && g.c(this.b, fVar.b) && g.c(this.f60494c, fVar.f60494c) && g.c(this.f60495d, fVar.f60495d);
    }

    public final int hashCode() {
        return Float.hashCode(this.f60495d) + a1.c(this.f60494c, a1.c(this.b, Float.hashCode(this.f60493a) * 31, 31), 31);
    }

    public final String toString() {
        String strD = g.d(this.f60493a);
        String strD2 = g.d(this.b);
        return l.w(w.w("NudgeMargins(top=", strD, ", start=", strD2, ", end="), g.d(this.f60494c), ", bottom=", g.d(this.f60495d), ")");
    }
}
