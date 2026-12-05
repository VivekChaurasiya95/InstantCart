package androidx.compose.ui;

import androidx.appcompat.widget.a1;

/* JADX INFO: loaded from: classes.dex */
public final class f {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final float f6937a;

    public f(float f2) {
        this.f6937a = f2;
    }

    public final int a(int i2, int i3) {
        return Math.round((1.0f + this.f6937a) * ((i3 - i2) / 2.0f));
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof f) && Float.compare(this.f6937a, ((f) obj).f6937a) == 0;
    }

    public final int hashCode() {
        return Float.hashCode(this.f6937a);
    }

    public final String toString() {
        return a1.k(new StringBuilder("Vertical(bias="), this.f6937a, ')');
    }
}
