package in.swiggy.dls.im.componentkit.items.tooltip;

import defpackage.w;

/* JADX INFO: loaded from: classes8.dex */
public final class f {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final float f84158a;
    public final boolean b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final boolean f84159c;

    public f(float f2, boolean z, boolean z2) {
        this.f84158a = f2;
        this.b = z;
        this.f84159c = z2;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof f)) {
            return false;
        }
        f fVar = (f) obj;
        return Float.compare(this.f84158a, fVar.f84158a) == 0 && this.b == fVar.b && this.f84159c == fVar.f84159c;
    }

    public final int hashCode() {
        return Boolean.hashCode(this.f84159c) + w.c(Float.hashCode(this.f84158a) * 31, 31, this.b);
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("TooltipHorizontalPosition(xCoordinate=");
        sb.append(this.f84158a);
        sb.append(", isLeftClamped=");
        sb.append(this.b);
        sb.append(", isRightClamped=");
        return w.q(sb, this.f84159c, ")");
    }
}
