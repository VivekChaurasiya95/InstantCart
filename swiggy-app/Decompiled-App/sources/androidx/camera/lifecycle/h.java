package androidx.camera.lifecycle;

import android.content.Context;
import android.os.Trace;
import androidx.camera.camera2.internal.f1;
import androidx.camera.camera2.internal.r;
import androidx.camera.core.impl.a0;
import androidx.camera.core.impl.i1;
import androidx.camera.core.impl.k0;
import androidx.camera.core.impl.p;
import androidx.camera.core.impl.u;
import androidx.camera.core.impl.v;
import androidx.camera.core.q;
import androidx.camera.core.s;
import androidx.camera.core.t1;
import androidx.concurrent.futures.m;
import androidx.lifecycle.LifecycleOwner;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collection;
import java.util.Collections;
import java.util.HashMap;
import java.util.List;
import kotlin.collections.EmptyList;
import kotlin.collections.x;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes3.dex */
public final class h {

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public static final h f1969g = new h();
    public m b;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public s f1972d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public Context f1973e;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final Object f1970a = new Object();

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final d f1971c = new d();

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final HashMap f1974f = new HashMap();

    public static final p a(h hVar, q qVar) {
        for (Object obj : qVar.f1852a) {
            obj.getClass();
            androidx.camera.core.impl.d dVar = androidx.camera.core.p.f1731a;
            if (!Intrinsics.e(dVar, dVar)) {
                synchronized (k0.f1492a) {
                }
                hVar.f1973e.getClass();
            }
        }
        return androidx.camera.core.impl.q.f1525a;
    }

    public static final void b(h hVar, int i2) {
        s sVar = hVar.f1972d;
        if (sVar == null) {
            return;
        }
        r rVar = sVar.f1883f;
        if (rVar == null) {
            defpackage.e.f("CameraX not initialized yet.");
            return;
        }
        androidx.camera.camera2.internal.concurrent.a aVar = rVar.b;
        if (i2 != aVar.b) {
            for (a0 a0Var : (ArrayList) aVar.f1041c) {
                int i3 = aVar.b;
                synchronized (a0Var.b) {
                    boolean z = true;
                    a0Var.f1416c = i2 == 2 ? 2 : 1;
                    boolean z2 = i3 != 2 && i2 == 2;
                    if (i3 != 2 || i2 == 2) {
                        z = false;
                    }
                    if (z2 || z) {
                        a0Var.b();
                    }
                }
            }
        }
        if (aVar.b == 2 && i2 != 2) {
            ((ArrayList) aVar.f1042d).clear();
        }
        aVar.b = i2;
    }

    public final b c(LifecycleOwner lifecycleOwner, q qVar, t1... t1VarArr) {
        int i2;
        lifecycleOwner.getClass();
        qVar.getClass();
        Trace.beginSection(com.bumptech.glide.d.E0("CX:bindToLifecycle"));
        try {
            s sVar = this.f1972d;
            if (sVar == null) {
                i2 = 0;
            } else {
                r rVar = sVar.f1883f;
                if (rVar == null) {
                    throw new IllegalStateException("CameraX not initialized yet.");
                }
                i2 = rVar.b.b;
            }
            if (i2 == 2) {
                throw new UnsupportedOperationException("bindToLifecycle for single camera is not supported in concurrent camera mode, call unbindAll() first");
            }
            b(this, 1);
            b bVarD = d(lifecycleOwner, qVar, EmptyList.f87280a, (t1[]) Arrays.copyOf(t1VarArr, t1VarArr.length));
            Trace.endSection();
            return bVarD;
        } catch (Throwable th) {
            Trace.endSection();
            throw th;
        }
    }

    public final b d(LifecycleOwner lifecycleOwner, q qVar, EmptyList emptyList, t1... t1VarArr) {
        b bVarB;
        Collection collectionUnmodifiableCollection;
        boolean zContains;
        lifecycleOwner.getClass();
        qVar.getClass();
        emptyList.getClass();
        Trace.beginSection(com.bumptech.glide.d.E0("CX:bindToLifecycle-internal"));
        try {
            in.swiggy.android.nux.fragments.b.v();
            s sVar = this.f1972d;
            sVar.getClass();
            v vVarC = qVar.c(sVar.f1879a.E());
            vVarC.getClass();
            vVarC.o(true);
            i1 i1VarE = e(qVar);
            d dVar = this.f1971c;
            androidx.camera.core.internal.a aVarT = androidx.camera.core.internal.f.t(i1VarE, null);
            synchronized (dVar.f1963a) {
                bVarB = (b) dVar.b.get(new a(lifecycleOwner, aVarT));
            }
            d dVar2 = this.f1971c;
            synchronized (dVar2.f1963a) {
                collectionUnmodifiableCollection = Collections.unmodifiableCollection(dVar2.b.values());
            }
            for (t1 t1Var : x.v(t1VarArr)) {
                for (Object obj : collectionUnmodifiableCollection) {
                    obj.getClass();
                    b bVar = (b) obj;
                    synchronized (bVar.f1959a) {
                        zContains = ((ArrayList) bVar.f1960c.w()).contains(t1Var);
                    }
                    if (zContains && !bVar.equals(bVarB)) {
                        throw new IllegalStateException(String.format("Use case %s already bound to a different lifecycle.", Arrays.copyOf(new Object[]{t1Var}, 1)));
                    }
                }
            }
            if (bVarB == null) {
                d dVar3 = this.f1971c;
                s sVar2 = this.f1972d;
                sVar2.getClass();
                r rVar = sVar2.f1883f;
                if (rVar == null) {
                    throw new IllegalStateException("CameraX not initialized yet.");
                }
                androidx.camera.camera2.internal.concurrent.a aVar = rVar.b;
                s sVar3 = this.f1972d;
                sVar3.getClass();
                androidx.camera.camera2.internal.e eVar = sVar3.f1884g;
                if (eVar == null) {
                    throw new IllegalStateException("CameraX not initialized yet.");
                }
                s sVar4 = this.f1972d;
                sVar4.getClass();
                f1 f1Var = sVar4.f1885h;
                if (f1Var == null) {
                    throw new IllegalStateException("CameraX not initialized yet.");
                }
                bVarB = dVar3.b(lifecycleOwner, new androidx.camera.core.internal.f(vVarC, null, i1VarE, null, aVar, eVar, f1Var));
            }
            if (t1VarArr.length != 0) {
                d dVar4 = this.f1971c;
                List listJ = kotlin.collections.a0.j(Arrays.copyOf(t1VarArr, t1VarArr.length));
                s sVar5 = this.f1972d;
                sVar5.getClass();
                r rVar2 = sVar5.f1883f;
                if (rVar2 == null) {
                    throw new IllegalStateException("CameraX not initialized yet.");
                }
                dVar4.a(bVarB, emptyList, listJ, rVar2.b);
            }
            Trace.endSection();
            return bVarB;
        } catch (Throwable th) {
            Trace.endSection();
            throw th;
        }
    }

    public final i1 e(q qVar) {
        Object i1Var;
        qVar.getClass();
        Trace.beginSection(com.bumptech.glide.d.E0("CX:getCameraInfo"));
        try {
            s sVar = this.f1972d;
            sVar.getClass();
            u uVarH = qVar.c(sVar.f1879a.E()).h();
            uVarH.getClass();
            p pVarA = a(this, qVar);
            androidx.camera.core.internal.a aVar = new androidx.camera.core.internal.a(uVarH.b(), pVarA.f1524a);
            synchronized (this.f1970a) {
                i1Var = this.f1974f.get(aVar);
                if (i1Var == null) {
                    i1Var = new i1(uVarH, pVarA);
                    this.f1974f.put(aVar, i1Var);
                }
            }
            i1 i1Var2 = (i1) i1Var;
            Trace.endSection();
            return i1Var2;
        } catch (Throwable th) {
            Trace.endSection();
            throw th;
        }
    }

    public final void f(t1... t1VarArr) {
        int i2;
        Trace.beginSection(com.bumptech.glide.d.E0("CX:unbind"));
        try {
            in.swiggy.android.nux.fragments.b.v();
            s sVar = this.f1972d;
            if (sVar == null) {
                i2 = 0;
            } else {
                r rVar = sVar.f1883f;
                if (rVar == null) {
                    throw new IllegalStateException("CameraX not initialized yet.");
                }
                i2 = rVar.b.b;
            }
            if (i2 == 2) {
                throw new UnsupportedOperationException("Unbind usecase is not supported in concurrent camera mode, call unbindAll() first.");
            }
            this.f1971c.i(kotlin.collections.a0.j(Arrays.copyOf(t1VarArr, t1VarArr.length)));
            Trace.endSection();
        } catch (Throwable th) {
            Trace.endSection();
            throw th;
        }
    }

    public final void g() {
        Trace.beginSection(com.bumptech.glide.d.E0("CX:unbindAll"));
        try {
            in.swiggy.android.nux.fragments.b.v();
            b(this, 0);
            this.f1971c.j();
        } finally {
            Trace.endSection();
        }
    }
}
