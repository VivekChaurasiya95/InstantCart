package in.swiggy.android.widget.tooltip.compose;

import defpackage.w;

/* JADX INFO: loaded from: classes8.dex */
public final class q {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final float f78942a;
    public final boolean b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final boolean f78943c;

    public q(float f2, boolean z, boolean z2) {
        this.f78942a = f2;
        this.b = z;
        this.f78943c = z2;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof q)) {
            return false;
        }
        q qVar = (q) obj;
        return Float.compare(this.f78942a, qVar.f78942a) == 0 && this.b == qVar.b && this.f78943c == qVar.f78943c;
    }

    public final int hashCode() {
        return Boolean.hashCode(this.f78943c) + w.c(Float.hashCode(this.f78942a) * 31, 31, this.b);
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("TooltipHorizontalPosition(xCoordinate=");
        sb.append(this.f78942a);
        sb.append(", isLeftClamped=");
        sb.append(this.b);
        sb.append(", isRightClamped=");
        return w.q(sb, this.f78943c, ")");
    }
}
