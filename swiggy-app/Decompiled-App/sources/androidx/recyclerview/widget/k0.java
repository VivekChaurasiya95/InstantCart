package androidx.recyclerview.widget;

import java.util.concurrent.Executors;

/* JADX INFO: loaded from: classes3.dex */
public abstract class k0 extends v0 {

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final d f11495d;

    public k0(b bVar) {
        j0 j0Var = new j0(this);
        in.swiggy.android.mvvm.home.e1 e1Var = new in.swiggy.android.mvvm.home.e1(this);
        synchronized (b.f11386a) {
            try {
                if (b.b == null) {
                    b.b = Executors.newFixedThreadPool(2);
                }
            } catch (Throwable th) {
                throw th;
            }
        }
        d dVar = new d(e1Var, new f2(b.b, bVar));
        this.f11495d = dVar;
        dVar.f11411d.add(j0Var);
    }

    @Override // androidx.recyclerview.widget.v0
    public final int e() {
        return this.f11495d.f11413f.size();
    }

    public final Object w(int i2) {
        return this.f11495d.f11413f.get(i2);
    }
}
