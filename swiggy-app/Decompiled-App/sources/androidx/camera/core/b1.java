package androidx.camera.core;

import android.media.ImageReader;
import android.util.Log;
import android.util.LongSparseArray;
import android.view.Surface;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.concurrent.Executor;

/* JADX INFO: loaded from: classes3.dex */
public final class b1 implements androidx.camera.core.impl.r0, z {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final Object f1300a;
    public final a1 b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public int f1301c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final b0 f1302d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public boolean f1303e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final androidx.camera.camera2.internal.u1 f1304f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public androidx.camera.core.impl.q0 f1305g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public Executor f1306h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final LongSparseArray f1307i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public final LongSparseArray f1308j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public int f1309k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public final ArrayList f1310l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public final ArrayList f1311m;

    public b1(int i2, int i3, int i4, int i5) {
        androidx.camera.camera2.internal.u1 u1Var = new androidx.camera.camera2.internal.u1(ImageReader.newInstance(i2, i3, i4, i5));
        this.f1300a = new Object();
        this.b = new a1(this, 0);
        this.f1301c = 0;
        this.f1302d = new b0(this, 2);
        this.f1303e = false;
        this.f1307i = new LongSparseArray();
        this.f1308j = new LongSparseArray();
        this.f1311m = new ArrayList();
        this.f1304f = u1Var;
        this.f1309k = 0;
        this.f1310l = new ArrayList(l());
    }

    @Override // androidx.camera.core.impl.r0
    public final x0 a() {
        synchronized (this.f1300a) {
            try {
                if (this.f1310l.isEmpty()) {
                    return null;
                }
                if (this.f1309k >= this.f1310l.size()) {
                    throw new IllegalStateException("Maximum image number reached.");
                }
                ArrayList arrayList = new ArrayList();
                for (int i2 = 0; i2 < this.f1310l.size() - 1; i2++) {
                    if (!this.f1311m.contains(this.f1310l.get(i2))) {
                        arrayList.add((x0) this.f1310l.get(i2));
                    }
                }
                Iterator it = arrayList.iterator();
                while (it.hasNext()) {
                    ((x0) it.next()).close();
                }
                int size = this.f1310l.size();
                ArrayList arrayList2 = this.f1310l;
                this.f1309k = size;
                x0 x0Var = (x0) arrayList2.get(size - 1);
                this.f1311m.add(x0Var);
                return x0Var;
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    @Override // androidx.camera.core.impl.r0
    public final int b() {
        int iB;
        synchronized (this.f1300a) {
            iB = this.f1304f.b();
        }
        return iB;
    }

    @Override // androidx.camera.core.z
    public final void c(a0 a0Var) {
        synchronized (this.f1300a) {
            e(a0Var);
        }
    }

    @Override // androidx.camera.core.impl.r0
    public final void close() {
        synchronized (this.f1300a) {
            try {
                if (this.f1303e) {
                    return;
                }
                Iterator it = new ArrayList(this.f1310l).iterator();
                while (it.hasNext()) {
                    ((x0) it.next()).close();
                }
                this.f1310l.clear();
                this.f1304f.close();
                this.f1303e = true;
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    @Override // androidx.camera.core.impl.r0
    public final void d() {
        synchronized (this.f1300a) {
            this.f1304f.d();
            this.f1305g = null;
            this.f1306h = null;
            this.f1301c = 0;
        }
    }

    public final void e(a0 a0Var) {
        synchronized (this.f1300a) {
            try {
                int iIndexOf = this.f1310l.indexOf(a0Var);
                if (iIndexOf >= 0) {
                    this.f1310l.remove(iIndexOf);
                    int i2 = this.f1309k;
                    if (iIndexOf <= i2) {
                        this.f1309k = i2 - 1;
                    }
                }
                this.f1311m.remove(a0Var);
                if (this.f1301c > 0) {
                    g(this.f1304f);
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    public final void f(j1 j1Var) {
        androidx.camera.core.impl.q0 q0Var;
        Executor executor;
        synchronized (this.f1300a) {
            try {
                if (this.f1310l.size() < l()) {
                    j1Var.a(this);
                    this.f1310l.add(j1Var);
                    q0Var = this.f1305g;
                    executor = this.f1306h;
                } else {
                    in.swiggy.android.instamart_widgets.di.b.s("TAG", "Maximum image number reached.");
                    j1Var.close();
                    q0Var = null;
                    executor = null;
                }
            } catch (Throwable th) {
                throw th;
            }
        }
        if (q0Var != null) {
            if (executor != null) {
                executor.execute(new androidx.appcompat.app.q(3, this, q0Var));
            } else {
                q0Var.d(this);
            }
        }
    }

    public final void g(androidx.camera.core.impl.r0 r0Var) {
        x0 x0VarO;
        synchronized (this.f1300a) {
            try {
                if (this.f1303e) {
                    return;
                }
                int size = this.f1308j.size() + this.f1310l.size();
                if (size >= r0Var.l()) {
                    in.swiggy.android.instamart_widgets.di.b.s("MetadataImageReader", "Skip to acquire the next image because the acquired image count has reached the max images count.");
                    return;
                }
                do {
                    try {
                        x0VarO = r0Var.o();
                        if (x0VarO != null) {
                            this.f1301c--;
                            size++;
                            this.f1308j.put(x0VarO.T0().getTimestamp(), x0VarO);
                            h();
                        }
                    } catch (IllegalStateException e2) {
                        String strF0 = in.swiggy.android.instamart_widgets.di.b.f0("MetadataImageReader");
                        if (in.swiggy.android.instamart_widgets.di.b.O(3, strF0)) {
                            Log.d(strF0, "Failed to acquire next image.", e2);
                        }
                        x0VarO = null;
                    }
                    if (x0VarO == null || this.f1301c <= 0) {
                        break;
                    }
                } while (size < r0Var.l());
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    @Override // androidx.camera.core.impl.r0
    public final int getHeight() {
        int height;
        synchronized (this.f1300a) {
            height = this.f1304f.getHeight();
        }
        return height;
    }

    @Override // androidx.camera.core.impl.r0
    public final Surface getSurface() {
        Surface surface;
        synchronized (this.f1300a) {
            surface = this.f1304f.getSurface();
        }
        return surface;
    }

    @Override // androidx.camera.core.impl.r0
    public final int getWidth() {
        int width;
        synchronized (this.f1300a) {
            width = this.f1304f.getWidth();
        }
        return width;
    }

    public final void h() {
        synchronized (this.f1300a) {
            try {
                for (int size = this.f1307i.size() - 1; size >= 0; size--) {
                    v0 v0Var = (v0) this.f1307i.valueAt(size);
                    long timestamp = v0Var.getTimestamp();
                    x0 x0Var = (x0) this.f1308j.get(timestamp);
                    if (x0Var != null) {
                        this.f1308j.remove(timestamp);
                        this.f1307i.removeAt(size);
                        f(new j1(x0Var, null, v0Var));
                    }
                }
                i();
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    public final void i() {
        synchronized (this.f1300a) {
            try {
                if (this.f1308j.size() != 0 && this.f1307i.size() != 0) {
                    long jKeyAt = this.f1308j.keyAt(0);
                    Long lValueOf = Long.valueOf(jKeyAt);
                    long jKeyAt2 = this.f1307i.keyAt(0);
                    in.swiggy.android.feature.logout.a.i(!Long.valueOf(jKeyAt2).equals(lValueOf));
                    if (jKeyAt2 > jKeyAt) {
                        for (int size = this.f1308j.size() - 1; size >= 0; size--) {
                            if (this.f1308j.keyAt(size) < jKeyAt2) {
                                ((x0) this.f1308j.valueAt(size)).close();
                                this.f1308j.removeAt(size);
                            }
                        }
                    } else {
                        for (int size2 = this.f1307i.size() - 1; size2 >= 0; size2--) {
                            if (this.f1307i.keyAt(size2) < jKeyAt) {
                                this.f1307i.removeAt(size2);
                            }
                        }
                    }
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    @Override // androidx.camera.core.impl.r0
    public final int l() {
        int iL;
        synchronized (this.f1300a) {
            iL = this.f1304f.l();
        }
        return iL;
    }

    @Override // androidx.camera.core.impl.r0
    public final void m(androidx.camera.core.impl.q0 q0Var, Executor executor) {
        synchronized (this.f1300a) {
            q0Var.getClass();
            this.f1305g = q0Var;
            executor.getClass();
            this.f1306h = executor;
            this.f1304f.m(this.f1302d, executor);
        }
    }

    @Override // androidx.camera.core.impl.r0
    public final x0 o() {
        synchronized (this.f1300a) {
            try {
                if (this.f1310l.isEmpty()) {
                    return null;
                }
                if (this.f1309k >= this.f1310l.size()) {
                    throw new IllegalStateException("Maximum image number reached.");
                }
                ArrayList arrayList = this.f1310l;
                int i2 = this.f1309k;
                this.f1309k = i2 + 1;
                x0 x0Var = (x0) arrayList.get(i2);
                this.f1311m.add(x0Var);
                return x0Var;
            } catch (Throwable th) {
                throw th;
            }
        }
    }
}
