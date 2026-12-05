package androidx.compose.ui;

import androidx.appcompat.widget.a1;
import androidx.compose.ui.unit.LayoutDirection;

/* JADX INFO: loaded from: classes.dex */
public final class e {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final float f6936a;

    public e(float f2) {
        this.f6936a = f2;
    }

    public final int a(int i2, int i3, LayoutDirection layoutDirection) {
        float f2 = (i3 - i2) / 2.0f;
        LayoutDirection layoutDirection2 = LayoutDirection.Ltr;
        float f3 = this.f6936a;
        if (layoutDirection != layoutDirection2) {
            f3 *= -1.0f;
        }
        return Math.round((1.0f + f3) * f2);
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof e) && Float.compare(this.f6936a, ((e) obj).f6936a) == 0;
    }

    public final int hashCode() {
        return Float.hashCode(this.f6936a);
    }

    public final String toString() {
        return a1.k(new StringBuilder("Horizontal(bias="), this.f6936a, ')');
    }
}
