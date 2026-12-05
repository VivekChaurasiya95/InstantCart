package androidx.compose.ui.graphics.vector;

/* JADX INFO: loaded from: classes3.dex */
public final class p extends a0 {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final float f7388c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final float f7389d;

    public p(float f2, float f3) {
        super(1);
        this.f7388c = f2;
        this.f7389d = f3;
    }

    public final float a() {
        return this.f7388c;
    }

    public final float b() {
        return this.f7389d;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof p)) {
            return false;
        }
        p pVar = (p) obj;
        return Float.compare(this.f7388c, pVar.f7388c) == 0 && Float.compare(this.f7389d, pVar.f7389d) == 0;
    }

    public final int hashCode() {
        return Float.hashCode(this.f7389d) + (Float.hashCode(this.f7388c) * 31);
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("ReflectiveQuadTo(x=");
        sb.append(this.f7388c);
        sb.append(", y=");
        return androidx.appcompat.widget.a1.k(sb, this.f7389d, ')');
    }
}
