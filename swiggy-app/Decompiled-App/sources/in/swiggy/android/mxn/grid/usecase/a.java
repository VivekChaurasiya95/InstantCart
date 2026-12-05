package in.swiggy.android.mxn.grid.usecase;

import androidx.appcompat.widget.a1;
import androidx.camera.camera2.internal.l;

/* JADX INFO: loaded from: classes6.dex */
public final class a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final float f59483a;
    public final float b;

    public a(float f2, float f3) {
        this.f59483a = f2;
        this.b = f3;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof a)) {
            return false;
        }
        a aVar = (a) obj;
        return Float.compare(this.f59483a, aVar.f59483a) == 0 && Float.compare(this.b, aVar.b) == 0 && Float.compare(0.65f, 0.65f) == 0 && Float.compare(0.9f, 0.9f) == 0;
    }

    public final int hashCode() {
        return Float.hashCode(0.9f) + a1.c(0.65f, a1.c(this.b, Float.hashCode(this.f59483a) * 31, 31), 31);
    }

    public final String toString() {
        return l.n("GridScrollEffectSpec(maxAlphaDrop=", this.f59483a, ", maxScaleDrop=", this.b, ", minAlpha=0.65, minScale=0.9)");
    }
}
