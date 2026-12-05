package androidx.compose.ui.graphics.vector;

/* JADX INFO: loaded from: classes.dex */
public final class y extends a0 {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final float f7427c;

    public y(float f2) {
        super(3);
        this.f7427c = f2;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof y) && Float.compare(this.f7427c, ((y) obj).f7427c) == 0;
    }

    public final int hashCode() {
        return Float.hashCode(this.f7427c);
    }

    public final String toString() {
        return androidx.appcompat.widget.a1.k(new StringBuilder("RelativeVerticalTo(dy="), this.f7427c, ')');
    }
}
