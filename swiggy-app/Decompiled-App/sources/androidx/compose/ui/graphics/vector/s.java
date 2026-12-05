package androidx.compose.ui.graphics.vector;

/* JADX INFO: loaded from: classes.dex */
public final class s extends a0 {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final float f7406c;

    public s(float f2) {
        super(3);
        this.f7406c = f2;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof s) && Float.compare(this.f7406c, ((s) obj).f7406c) == 0;
    }

    public final int hashCode() {
        return Float.hashCode(this.f7406c);
    }

    public final String toString() {
        return androidx.appcompat.widget.a1.k(new StringBuilder("RelativeHorizontalTo(dx="), this.f7406c, ')');
    }
}
