package defpackage;

import android.view.Surface;
import androidx.camera.camera2.interop.d;
import androidx.camera.core.impl.q0;
import androidx.camera.core.impl.r0;
import androidx.camera.core.m0;
import androidx.camera.core.n0;
import androidx.camera.core.x0;
import java.util.concurrent.Executor;

/* JADX INFO: loaded from: classes3.dex */
public final class b implements r0 {

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public Object f12928d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public Object f12929e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public Object f12930f;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public Object f12927c = new Object();

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public int f12926a = 0;
    public boolean b = false;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public Object f12931g = new m0(this, 1);

    public b(r0 r0Var) {
        this.f12928d = r0Var;
        this.f12929e = r0Var.getSurface();
    }

    @Override // androidx.camera.core.impl.r0
    public x0 a() {
        n0 n0Var;
        synchronized (this.f12927c) {
            x0 x0VarA = ((r0) this.f12928d).a();
            if (x0VarA != null) {
                this.f12926a++;
                n0Var = new n0(x0VarA);
                n0Var.a((m0) this.f12931g);
            } else {
                n0Var = null;
            }
        }
        return n0Var;
    }

    @Override // androidx.camera.core.impl.r0
    public int b() {
        int iB;
        synchronized (this.f12927c) {
            iB = ((r0) this.f12928d).b();
        }
        return iB;
    }

    public void c() {
        synchronized (this.f12927c) {
            try {
                this.b = true;
                ((r0) this.f12928d).d();
                if (this.f12926a == 0) {
                    close();
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    @Override // androidx.camera.core.impl.r0
    public void close() {
        synchronized (this.f12927c) {
            try {
                Surface surface = (Surface) this.f12929e;
                if (surface != null) {
                    surface.release();
                }
                ((r0) this.f12928d).close();
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    @Override // androidx.camera.core.impl.r0
    public void d() {
        synchronized (this.f12927c) {
            ((r0) this.f12928d).d();
        }
    }

    @Override // androidx.camera.core.impl.r0
    public int getHeight() {
        int height;
        synchronized (this.f12927c) {
            height = ((r0) this.f12928d).getHeight();
        }
        return height;
    }

    @Override // androidx.camera.core.impl.r0
    public Surface getSurface() {
        Surface surface;
        synchronized (this.f12927c) {
            surface = ((r0) this.f12928d).getSurface();
        }
        return surface;
    }

    @Override // androidx.camera.core.impl.r0
    public int getWidth() {
        int width;
        synchronized (this.f12927c) {
            width = ((r0) this.f12928d).getWidth();
        }
        return width;
    }

    @Override // androidx.camera.core.impl.r0
    public int l() {
        int iL;
        synchronized (this.f12927c) {
            iL = ((r0) this.f12928d).l();
        }
        return iL;
    }

    @Override // androidx.camera.core.impl.r0
    public void m(q0 q0Var, Executor executor) {
        synchronized (this.f12927c) {
            ((r0) this.f12928d).m(new d(1, this, q0Var), executor);
        }
    }

    @Override // androidx.camera.core.impl.r0
    public x0 o() {
        n0 n0Var;
        synchronized (this.f12927c) {
            x0 x0VarO = ((r0) this.f12928d).o();
            if (x0VarO != null) {
                this.f12926a++;
                n0Var = new n0(x0VarO);
                n0Var.a((m0) this.f12931g);
            } else {
                n0Var = null;
            }
        }
        return n0Var;
    }
}
