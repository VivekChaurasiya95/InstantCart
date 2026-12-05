package androidx.compose.ui;

import androidx.appcompat.widget.a1;
import androidx.compose.ui.unit.LayoutDirection;

/* JADX INFO: loaded from: classes.dex */
public final class g implements c {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final float f6987a;
    public final float b;

    public g(float f2, float f3) {
        this.f6987a = f2;
        this.b = f3;
    }

    @Override // androidx.compose.ui.c
    public final long a(long j2, long j3, LayoutDirection layoutDirection) {
        float f2 = (((int) (j3 >> 32)) - ((int) (j2 >> 32))) / 2.0f;
        float f3 = (((int) (j3 & 4294967295L)) - ((int) (j2 & 4294967295L))) / 2.0f;
        LayoutDirection layoutDirection2 = LayoutDirection.Ltr;
        float f4 = this.f6987a;
        if (layoutDirection != layoutDirection2) {
            f4 *= -1.0f;
        }
        float f5 = (1.0f + this.b) * f3;
        int iRound = Math.round((f4 + 1.0f) * f2);
        return (((long) Math.round(f5)) & 4294967295L) | (((long) iRound) << 32);
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof g)) {
            return false;
        }
        g gVar = (g) obj;
        return Float.compare(this.f6987a, gVar.f6987a) == 0 && Float.compare(this.b, gVar.b) == 0;
    }

    public final int hashCode() {
        return Float.hashCode(this.b) + (Float.hashCode(this.f6987a) * 31);
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("BiasAlignment(horizontalBias=");
        sb.append(this.f6987a);
        sb.append(", verticalBias=");
        return a1.k(sb, this.b, ')');
    }
}
