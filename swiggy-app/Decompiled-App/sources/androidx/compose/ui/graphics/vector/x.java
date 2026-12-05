package androidx.compose.ui.graphics.vector;

/* JADX INFO: loaded from: classes3.dex */
public final class x extends a0 {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final float f7424c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final float f7425d;

    public x(float f2, float f3) {
        super(1);
        this.f7424c = f2;
        this.f7425d = f3;
    }

    public final float a() {
        return this.f7424c;
    }

    public final float b() {
        return this.f7425d;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof x)) {
            return false;
        }
        x xVar = (x) obj;
        return Float.compare(this.f7424c, xVar.f7424c) == 0 && Float.compare(this.f7425d, xVar.f7425d) == 0;
    }

    public final int hashCode() {
        return Float.hashCode(this.f7425d) + (Float.hashCode(this.f7424c) * 31);
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("RelativeReflectiveQuadTo(dx=");
        sb.append(this.f7424c);
        sb.append(", dy=");
        return androidx.appcompat.widget.a1.k(sb, this.f7425d, ')');
    }
}
