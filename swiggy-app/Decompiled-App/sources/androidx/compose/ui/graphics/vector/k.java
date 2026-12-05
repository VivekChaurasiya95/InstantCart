package androidx.compose.ui.graphics.vector;

/* JADX INFO: loaded from: classes.dex */
public final class k extends a0 {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final float f7355c;

    public k(float f2) {
        super(3);
        this.f7355c = f2;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof k) && Float.compare(this.f7355c, ((k) obj).f7355c) == 0;
    }

    public final int hashCode() {
        return Float.hashCode(this.f7355c);
    }

    public final String toString() {
        return androidx.appcompat.widget.a1.k(new StringBuilder("HorizontalTo(x="), this.f7355c, ')');
    }
}
