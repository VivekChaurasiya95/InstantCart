package androidx.compose.ui.graphics.vector;

/* JADX INFO: loaded from: classes.dex */
public final class u extends a0 {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final float f7411c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final float f7412d;

    public u(float f2, float f3) {
        super(3);
        this.f7411c = f2;
        this.f7412d = f3;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof u)) {
            return false;
        }
        u uVar = (u) obj;
        return Float.compare(this.f7411c, uVar.f7411c) == 0 && Float.compare(this.f7412d, uVar.f7412d) == 0;
    }

    public final int hashCode() {
        return Float.hashCode(this.f7412d) + (Float.hashCode(this.f7411c) * 31);
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("RelativeMoveTo(dx=");
        sb.append(this.f7411c);
        sb.append(", dy=");
        return androidx.appcompat.widget.a1.k(sb, this.f7412d, ')');
    }
}
