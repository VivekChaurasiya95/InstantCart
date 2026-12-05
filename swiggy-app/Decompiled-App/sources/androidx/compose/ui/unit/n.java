package androidx.compose.ui.unit;

import androidx.appcompat.widget.a1;

/* JADX INFO: loaded from: classes.dex */
public final class n implements androidx.compose.ui.unit.fontscaling.a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final float f8738a;

    public n(float f2) {
        this.f8738a = f2;
    }

    @Override // androidx.compose.ui.unit.fontscaling.a
    public final float convertDpToSp(float f2) {
        return f2 / this.f8738a;
    }

    @Override // androidx.compose.ui.unit.fontscaling.a
    public final float convertSpToDp(float f2) {
        return f2 * this.f8738a;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof n) && Float.compare(this.f8738a, ((n) obj).f8738a) == 0;
    }

    public final int hashCode() {
        return Float.hashCode(this.f8738a);
    }

    public final String toString() {
        return a1.k(new StringBuilder("LinearFontScaleConverter(fontScale="), this.f8738a, ')');
    }
}
