package androidx.camera.core;

import java.util.Iterator;

/* JADX INFO: loaded from: classes3.dex */
public final class a1 extends androidx.camera.core.impl.j {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f1296a;
    public final /* synthetic */ Object b;

    public /* synthetic */ a1(Object obj, int i2) {
        this.f1296a = i2;
        this.b = obj;
    }

    @Override // androidx.camera.core.impl.j
    public void b(int i2, androidx.camera.core.impl.m mVar) {
        switch (this.f1296a) {
            case 0:
                b1 b1Var = (b1) this.b;
                synchronized (b1Var.f1300a) {
                    try {
                        if (b1Var.f1303e) {
                            return;
                        }
                        b1Var.f1307i.put(mVar.getTimestamp(), new androidx.camera.core.internal.c(mVar));
                        b1Var.h();
                        return;
                    } catch (Throwable th) {
                        throw th;
                    }
                }
            case 1:
            default:
                return;
            case 2:
                Iterator it = ((androidx.camera.core.streamsharing.g) this.b).f1906a.iterator();
                while (it.hasNext()) {
                    androidx.camera.core.impl.o1 o1Var = ((t1) it.next()).f1932m;
                    Iterator it2 = o1Var.f1522g.f1433e.iterator();
                    while (it2.hasNext()) {
                        ((androidx.camera.core.impl.j) it2.next()).b(i2, new androidx.camera.core.streamsharing.h(mVar, o1Var.f1522g.f1435g, -1L));
                    }
                }
                return;
        }
    }

    @Override // androidx.camera.core.impl.j
    public void d(int i2) {
        switch (this.f1296a) {
            case 1:
                in.swiggy.android.dodineoutwidgets.di.a.C().execute(new androidx.activity.o(this, 6));
                break;
        }
    }
}
