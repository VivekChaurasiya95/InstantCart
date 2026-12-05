package androidx.camera.core;

import android.graphics.Matrix;
import android.media.Image;

/* JADX INFO: loaded from: classes3.dex */
public final class a implements x0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final Image f1292a;
    public final f.b[] b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final f f1293c;

    public a(Image image) {
        this.f1292a = image;
        Image.Plane[] planes = image.getPlanes();
        if (planes != null) {
            this.b = new f.b[planes.length];
            for (int i2 = 0; i2 < planes.length; i2++) {
                this.b[i2] = new f.b(planes[i2]);
            }
        } else {
            this.b = new f.b[0];
        }
        this.f1293c = new f(androidx.camera.core.impl.s1.b, image.getTimestamp(), 0, new Matrix());
    }

    @Override // androidx.camera.core.x0
    public final v0 T0() {
        return this.f1293c;
    }

    @Override // java.lang.AutoCloseable
    public final void close() {
        this.f1292a.close();
    }

    @Override // androidx.camera.core.x0
    public final int getFormat() {
        return this.f1292a.getFormat();
    }

    @Override // androidx.camera.core.x0
    public final int getHeight() {
        return this.f1292a.getHeight();
    }

    @Override // androidx.camera.core.x0
    public final Image getImage() {
        return this.f1292a;
    }

    @Override // androidx.camera.core.x0
    public final int getWidth() {
        return this.f1292a.getWidth();
    }

    @Override // androidx.camera.core.x0
    public final f.b[] j0() {
        return this.b;
    }
}
