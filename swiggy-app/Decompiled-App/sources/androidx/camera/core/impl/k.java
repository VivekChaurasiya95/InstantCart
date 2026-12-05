package androidx.camera.core.impl;

import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;

/* JADX INFO: loaded from: classes3.dex */
public final class k extends j {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final ArrayList f1491a = new ArrayList();

    public k(List list) {
        Iterator it = list.iterator();
        while (it.hasNext()) {
            j jVar = (j) it.next();
            if (!(jVar instanceof l)) {
                this.f1491a.add(jVar);
            }
        }
    }

    @Override // androidx.camera.core.impl.j
    public final void a(int i2) {
        Iterator it = this.f1491a.iterator();
        while (it.hasNext()) {
            ((j) it.next()).a(i2);
        }
    }

    @Override // androidx.camera.core.impl.j
    public final void b(int i2, m mVar) {
        Iterator it = this.f1491a.iterator();
        while (it.hasNext()) {
            ((j) it.next()).b(i2, mVar);
        }
    }

    @Override // androidx.camera.core.impl.j
    public final void c(int i2, i.c cVar) {
        Iterator it = this.f1491a.iterator();
        while (it.hasNext()) {
            ((j) it.next()).c(i2, cVar);
        }
    }

    @Override // androidx.camera.core.impl.j
    public final void d(int i2) {
        Iterator it = this.f1491a.iterator();
        while (it.hasNext()) {
            ((j) it.next()).d(i2);
        }
    }
}
