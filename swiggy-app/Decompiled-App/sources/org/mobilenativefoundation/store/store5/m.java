package org.mobilenativefoundation.store.store5;

/* JADX INFO: loaded from: classes8.dex */
public abstract class m {
    public abstract p a();

    public final Object b() throws Throwable {
        if (this instanceof i) {
            return ((i) this).f90518a;
        }
        if (!(this instanceof j)) {
            throw new NullPointerException("there is no data in " + this);
        }
        j jVar = (j) this;
        if (jVar instanceof j) {
            throw jVar.f90620a;
        }
        androidx.work.impl.model.p.j();
        return null;
    }
}
