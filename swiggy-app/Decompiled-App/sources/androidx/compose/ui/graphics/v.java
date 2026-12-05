package androidx.compose.ui.graphics;

import android.graphics.RenderEffect;

/* JADX INFO: loaded from: classes3.dex */
public final class v {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public RenderEffect f7224a;
    public final float b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final float f7225c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final int f7226d;

    public v(float f2, float f3, int i2) {
        this.b = f2;
        this.f7225c = f3;
        this.f7226d = i2;
    }

    public final RenderEffect a() {
        RenderEffect renderEffect = this.f7224a;
        if (renderEffect != null) {
            return renderEffect;
        }
        RenderEffect renderEffectF = v0.f(this.b, this.f7225c, this.f7226d);
        this.f7224a = renderEffectF;
        return renderEffectF;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof v)) {
            return false;
        }
        v vVar = (v) obj;
        return this.b == vVar.b && this.f7225c == vVar.f7225c && this.f7226d == vVar.f7226d;
    }

    public final int hashCode() {
        return Integer.hashCode(this.f7226d) + androidx.appcompat.widget.a1.c(this.f7225c, Float.hashCode(this.b) * 31, 31);
    }

    public final String toString() {
        return "BlurEffect(renderEffect=null, radiusX=" + this.b + ", radiusY=" + this.f7225c + ", edgeTreatment=" + ((Object) in.swiggy.android.dodineoutwidgets.di.a.T(this.f7226d)) + ')';
    }
}
