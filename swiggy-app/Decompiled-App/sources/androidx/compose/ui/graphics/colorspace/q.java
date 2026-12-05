package androidx.compose.ui.graphics.colorspace;

import androidx.appcompat.widget.a1;

/* JADX INFO: loaded from: classes.dex */
public final class q {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final float f7077a;
    public final float b;

    public q(float f2, float f3) {
        this.f7077a = f2;
        this.b = f3;
    }

    public final float[] a() {
        float f2 = this.f7077a;
        float f3 = this.b;
        return new float[]{f2 / f3, 1.0f, ((1.0f - f2) - f3) / f3};
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof q)) {
            return false;
        }
        q qVar = (q) obj;
        return Float.compare(this.f7077a, qVar.f7077a) == 0 && Float.compare(this.b, qVar.b) == 0;
    }

    public final int hashCode() {
        return Float.hashCode(this.b) + (Float.hashCode(this.f7077a) * 31);
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("WhitePoint(x=");
        sb.append(this.f7077a);
        sb.append(", y=");
        return a1.k(sb, this.b, ')');
    }
}
