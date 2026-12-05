package androidx.camera.lifecycle;

import androidx.camera.core.internal.CameraUseCaseAdapter$CameraException;
import androidx.lifecycle.Lifecycle;
import androidx.lifecycle.LifecycleOwner;
import java.util.ArrayDeque;
import java.util.ArrayList;
import java.util.Collection;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;
import java.util.Set;

/* JADX INFO: loaded from: classes3.dex */
public final class d {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final Object f1963a = new Object();
    public final HashMap b = new HashMap();

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final HashMap f1964c = new HashMap();

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final ArrayDeque f1965d = new ArrayDeque();

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public androidx.camera.camera2.internal.concurrent.a f1966e;

    public final void a(b bVar, List list, Collection collection, androidx.camera.camera2.internal.concurrent.a aVar) {
        synchronized (this.f1963a) {
            try {
                in.swiggy.android.feature.logout.a.i(!collection.isEmpty());
                this.f1966e = aVar;
                LifecycleOwner lifecycleOwnerC = bVar.c();
                c cVarC = c(lifecycleOwnerC);
                if (cVarC == null) {
                    return;
                }
                Set set = (Set) this.f1964c.get(cVarC);
                androidx.camera.camera2.internal.concurrent.a aVar2 = this.f1966e;
                if (aVar2 == null || aVar2.b != 2) {
                    Iterator it = set.iterator();
                    while (it.hasNext()) {
                        b bVar2 = (b) this.b.get((a) it.next());
                        bVar2.getClass();
                        if (!bVar2.equals(bVar) && !bVar2.d().isEmpty()) {
                            throw new IllegalArgumentException("Multiple LifecycleCameras with use cases are registered to the same LifecycleOwner.");
                        }
                    }
                }
                try {
                    synchronized (bVar.f1960c.f1670k) {
                    }
                    androidx.camera.core.internal.f fVar = bVar.f1960c;
                    synchronized (fVar.f1670k) {
                        fVar.f1668i = list;
                    }
                    synchronized (bVar.f1959a) {
                        bVar.f1960c.c(collection);
                    }
                    if (lifecycleOwnerC.getLifecycle().getState().isAtLeast(Lifecycle.State.STARTED)) {
                        f(lifecycleOwnerC);
                    }
                } catch (CameraUseCaseAdapter$CameraException e2) {
                    throw new IllegalArgumentException(e2);
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    public final b b(LifecycleOwner lifecycleOwner, androidx.camera.core.internal.f fVar) {
        synchronized (this.f1963a) {
            try {
                in.swiggy.android.feature.logout.a.j(this.b.get(new a(lifecycleOwner, fVar.f1664e)) == null, "LifecycleCamera already exists for the given LifecycleOwner and set of cameras");
                b bVar = new b(lifecycleOwner, fVar);
                if (((ArrayList) fVar.w()).isEmpty()) {
                    bVar.j();
                }
                if (lifecycleOwner.getLifecycle().getState() == Lifecycle.State.DESTROYED) {
                    return bVar;
                }
                e(bVar);
                return bVar;
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    public final c c(LifecycleOwner lifecycleOwner) {
        synchronized (this.f1963a) {
            try {
                for (c cVar : this.f1964c.keySet()) {
                    if (lifecycleOwner.equals(cVar.b)) {
                        return cVar;
                    }
                }
                return null;
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    public final boolean d(LifecycleOwner lifecycleOwner) {
        synchronized (this.f1963a) {
            try {
                c cVarC = c(lifecycleOwner);
                if (cVarC == null) {
                    return false;
                }
                Iterator it = ((Set) this.f1964c.get(cVarC)).iterator();
                while (it.hasNext()) {
                    b bVar = (b) this.b.get((a) it.next());
                    bVar.getClass();
                    if (!bVar.d().isEmpty()) {
                        return true;
                    }
                }
                return false;
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    public final void e(b bVar) {
        synchronized (this.f1963a) {
            try {
                LifecycleOwner lifecycleOwnerC = bVar.c();
                androidx.camera.core.internal.f fVar = bVar.f1960c;
                a aVar = new a(lifecycleOwnerC, androidx.camera.core.internal.f.t(fVar.q, fVar.r));
                c cVarC = c(lifecycleOwnerC);
                Set hashSet = cVarC != null ? (Set) this.f1964c.get(cVarC) : new HashSet();
                hashSet.add(aVar);
                this.b.put(aVar, bVar);
                if (cVarC == null) {
                    c cVar = new c(lifecycleOwnerC, this);
                    this.f1964c.put(cVar, hashSet);
                    lifecycleOwnerC.getLifecycle().addObserver(cVar);
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    public final void f(LifecycleOwner lifecycleOwner) {
        synchronized (this.f1963a) {
            try {
                if (d(lifecycleOwner)) {
                    if (this.f1965d.isEmpty()) {
                        this.f1965d.push(lifecycleOwner);
                    } else {
                        androidx.camera.camera2.internal.concurrent.a aVar = this.f1966e;
                        if (aVar == null || aVar.b != 2) {
                            LifecycleOwner lifecycleOwner2 = (LifecycleOwner) this.f1965d.peek();
                            if (!lifecycleOwner.equals(lifecycleOwner2)) {
                                h(lifecycleOwner2);
                                this.f1965d.remove(lifecycleOwner);
                                this.f1965d.push(lifecycleOwner);
                            }
                        }
                    }
                    k(lifecycleOwner);
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    public final void g(LifecycleOwner lifecycleOwner) {
        synchronized (this.f1963a) {
            try {
                this.f1965d.remove(lifecycleOwner);
                h(lifecycleOwner);
                if (!this.f1965d.isEmpty()) {
                    k((LifecycleOwner) this.f1965d.peek());
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    public final void h(LifecycleOwner lifecycleOwner) {
        synchronized (this.f1963a) {
            try {
                c cVarC = c(lifecycleOwner);
                if (cVarC == null) {
                    return;
                }
                Iterator it = ((Set) this.f1964c.get(cVarC)).iterator();
                while (it.hasNext()) {
                    b bVar = (b) this.b.get((a) it.next());
                    bVar.getClass();
                    bVar.j();
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    public final void i(Collection collection) {
        synchronized (this.f1963a) {
            try {
                Iterator it = this.b.keySet().iterator();
                while (it.hasNext()) {
                    b bVar = (b) this.b.get((a) it.next());
                    boolean zIsEmpty = bVar.d().isEmpty();
                    synchronized (bVar.f1959a) {
                        ArrayList arrayList = new ArrayList(collection);
                        arrayList.retainAll(bVar.f1960c.w());
                        bVar.f1960c.z(arrayList);
                    }
                    if (!zIsEmpty && bVar.d().isEmpty()) {
                        g(bVar.c());
                    }
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    public final void j() {
        synchronized (this.f1963a) {
            Iterator it = this.b.keySet().iterator();
            while (it.hasNext()) {
                b bVar = (b) this.b.get((a) it.next());
                synchronized (bVar.f1959a) {
                    androidx.camera.core.internal.f fVar = bVar.f1960c;
                    fVar.z((ArrayList) fVar.w());
                }
                g(bVar.c());
            }
        }
    }

    public final void k(LifecycleOwner lifecycleOwner) {
        synchronized (this.f1963a) {
            try {
                Iterator it = ((Set) this.f1964c.get(c(lifecycleOwner))).iterator();
                while (it.hasNext()) {
                    b bVar = (b) this.b.get((a) it.next());
                    bVar.getClass();
                    if (!bVar.d().isEmpty()) {
                        bVar.p();
                    }
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }
}
