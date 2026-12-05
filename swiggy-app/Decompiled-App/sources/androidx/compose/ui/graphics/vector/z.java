package androidx.compose.ui.graphics.vector;

/* JADX INFO: loaded from: classes.dex */
public final class z extends a0 {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final float f7429c;

    public z(float f2) {
        super(3);
        this.f7429c = f2;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof z) && Float.compare(this.f7429c, ((z) obj).f7429c) == 0;
    }

    public final int hashCode() {
        return Float.hashCode(this.f7429c);
    }

    public final String toString() {
        return androidx.appcompat.widget.a1.k(new StringBuilder("VerticalTo(y="), this.f7429c, ')');
    }
}
