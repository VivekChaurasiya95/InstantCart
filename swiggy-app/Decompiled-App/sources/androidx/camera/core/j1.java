package androidx.camera.core;

import android.graphics.Rect;
import android.util.Size;

/* JADX INFO: loaded from: classes3.dex */
public final class j1 extends a0 {

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final Object f1697d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final v0 f1698e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final int f1699f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final int f1700g;

    public j1(x0 x0Var, Size size, v0 v0Var) {
        super(x0Var);
        this.f1697d = new Object();
        if (size == null) {
            this.f1699f = this.b.getWidth();
            this.f1700g = this.b.getHeight();
        } else {
            this.f1699f = size.getWidth();
            this.f1700g = size.getHeight();
        }
        this.f1698e = v0Var;
    }

    @Override // androidx.camera.core.a0, androidx.camera.core.x0
    public final v0 T0() {
        return this.f1698e;
    }

    public final void d(Rect rect) {
        if (rect != null) {
            Rect rect2 = new Rect(rect);
            if (!rect2.intersect(0, 0, this.f1699f, this.f1700g)) {
                rect2.setEmpty();
            }
        }
        synchronized (this.f1697d) {
        }
    }

    @Override // androidx.camera.core.a0, androidx.camera.core.x0
    public final int getHeight() {
        return this.f1700g;
    }

    @Override // androidx.camera.core.a0, androidx.camera.core.x0
    public final int getWidth() {
        return this.f1699f;
    }
}
