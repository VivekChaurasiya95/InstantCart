package androidx.compose.ui.graphics.vector;

/* JADX INFO: loaded from: classes.dex */
public final class t extends a0 {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final float f7408c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final float f7409d;

    public t(float f2, float f3) {
        super(3);
        this.f7408c = f2;
        this.f7409d = f3;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof t)) {
            return false;
        }
        t tVar = (t) obj;
        return Float.compare(this.f7408c, tVar.f7408c) == 0 && Float.compare(this.f7409d, tVar.f7409d) == 0;
    }

    public final int hashCode() {
        return Float.hashCode(this.f7409d) + (Float.hashCode(this.f7408c) * 31);
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("RelativeLineTo(dx=");
        sb.append(this.f7408c);
        sb.append(", dy=");
        return androidx.appcompat.widget.a1.k(sb, this.f7409d, ')');
    }
}
