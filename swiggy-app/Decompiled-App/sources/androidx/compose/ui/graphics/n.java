package androidx.compose.ui.graphics;

import android.graphics.PathMeasure;

/* JADX INFO: loaded from: classes3.dex */
public final class n {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final PathMeasure f7196a;

    public n(PathMeasure pathMeasure) {
        this.f7196a = pathMeasure;
    }

    public final float a() {
        return this.f7196a.getLength();
    }

    public final void b(float f2, float f3, l lVar) {
        if (lVar == null) {
            kotlinx.io.a.y("Unable to obtain android.graphics.Path");
        } else {
            this.f7196a.getSegment(f2, f3, lVar.f7125a, true);
        }
    }

    public final void c(l lVar) {
        this.f7196a.setPath(lVar != null ? lVar.f7125a : null, false);
    }
}
