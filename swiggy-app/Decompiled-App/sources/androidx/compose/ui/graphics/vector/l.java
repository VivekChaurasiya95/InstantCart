package androidx.compose.ui.graphics.vector;

/* JADX INFO: loaded from: classes.dex */
public final class l extends a0 {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final float f7363c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final float f7364d;

    public l(float f2, float f3) {
        super(3);
        this.f7363c = f2;
        this.f7364d = f3;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof l)) {
            return false;
        }
        l lVar = (l) obj;
        return Float.compare(this.f7363c, lVar.f7363c) == 0 && Float.compare(this.f7364d, lVar.f7364d) == 0;
    }

    public final int hashCode() {
        return Float.hashCode(this.f7364d) + (Float.hashCode(this.f7363c) * 31);
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("LineTo(x=");
        sb.append(this.f7363c);
        sb.append(", y=");
        return androidx.appcompat.widget.a1.k(sb, this.f7364d, ')');
    }
}
