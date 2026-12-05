package androidx.compose.material.ripple;

import androidx.appcompat.widget.a1;

/* JADX INFO: loaded from: classes3.dex */
public final class b {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final float f5944a;
    public final float b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final float f5945c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final float f5946d;

    public b(float f2, float f3, float f4, float f5) {
        this.f5944a = f2;
        this.b = f3;
        this.f5945c = f4;
        this.f5946d = f5;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof b)) {
            return false;
        }
        b bVar = (b) obj;
        return this.f5944a == bVar.f5944a && this.b == bVar.b && this.f5945c == bVar.f5945c && this.f5946d == bVar.f5946d;
    }

    public final int hashCode() {
        return Float.hashCode(this.f5946d) + a1.c(this.f5945c, a1.c(this.b, Float.hashCode(this.f5944a) * 31, 31), 31);
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("RippleAlpha(draggedAlpha=");
        sb.append(this.f5944a);
        sb.append(", focusedAlpha=");
        sb.append(this.b);
        sb.append(", hoveredAlpha=");
        sb.append(this.f5945c);
        sb.append(", pressedAlpha=");
        return a1.k(sb, this.f5946d, ')');
    }
}
