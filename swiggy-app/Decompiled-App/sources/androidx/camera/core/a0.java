package androidx.camera.core;

import android.media.Image;
import java.util.HashSet;
import java.util.Iterator;

/* JADX INFO: loaded from: classes3.dex */
public abstract class a0 implements x0 {
    public final x0 b;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final Object f1294a = new Object();

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final HashSet f1295c = new HashSet();

    public a0(x0 x0Var) {
        this.b = x0Var;
    }

    @Override // androidx.camera.core.x0
    public v0 T0() {
        return this.b.T0();
    }

    public final void a(z zVar) {
        synchronized (this.f1294a) {
            this.f1295c.add(zVar);
        }
    }

    @Override // java.lang.AutoCloseable
    public void close() throws Exception {
        HashSet hashSet;
        this.b.close();
        synchronized (this.f1294a) {
            hashSet = new HashSet(this.f1295c);
        }
        Iterator it = hashSet.iterator();
        while (it.hasNext()) {
            ((z) it.next()).c(this);
        }
    }

    @Override // androidx.camera.core.x0
    public final int getFormat() {
        return this.b.getFormat();
    }

    @Override // androidx.camera.core.x0
    public int getHeight() {
        return this.b.getHeight();
    }

    @Override // androidx.camera.core.x0
    public final Image getImage() {
        return this.b.getImage();
    }

    @Override // androidx.camera.core.x0
    public int getWidth() {
        return this.b.getWidth();
    }

    @Override // androidx.camera.core.x0
    public final f.b[] j0() {
        return this.b.j0();
    }
}
