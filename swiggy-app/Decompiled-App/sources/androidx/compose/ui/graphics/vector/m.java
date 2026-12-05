package androidx.compose.ui.graphics.vector;

/* JADX INFO: loaded from: classes.dex */
public final class m extends a0 {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final float f7365c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final float f7366d;

    public m(float f2, float f3) {
        super(3);
        this.f7365c = f2;
        this.f7366d = f3;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof m)) {
            return false;
        }
        m mVar = (m) obj;
        return Float.compare(this.f7365c, mVar.f7365c) == 0 && Float.compare(this.f7366d, mVar.f7366d) == 0;
    }

    public final int hashCode() {
        return Float.hashCode(this.f7366d) + (Float.hashCode(this.f7365c) * 31);
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("MoveTo(x=");
        sb.append(this.f7365c);
        sb.append(", y=");
        return androidx.appcompat.widget.a1.k(sb, this.f7366d, ')');
    }
}
