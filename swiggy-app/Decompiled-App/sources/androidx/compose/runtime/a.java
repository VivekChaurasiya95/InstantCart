package androidx.compose.runtime;

import java.util.ArrayList;
import java.util.concurrent.Executor;
import java.util.concurrent.atomic.AtomicBoolean;
import kotlin.Lazy;
import kotlin.LazyKt;

/* JADX INFO: loaded from: classes.dex */
public abstract class a implements b {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final Object f6272a;
    public Object b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final Object f6273c;

    public a(androidx.room.u uVar) {
        uVar.getClass();
        this.f6272a = uVar;
        this.b = new AtomicBoolean(false);
        this.f6273c = LazyKt.lazy(new androidx.compose.foundation.relocation.b(this, 18));
    }

    @Override // androidx.compose.runtime.b
    public Object f() {
        return this.b;
    }

    public androidx.sqlite.db.framework.h g() {
        androidx.room.u uVar = (androidx.room.u) this.f6272a;
        uVar.a();
        if (((AtomicBoolean) this.b).compareAndSet(false, true)) {
            return (androidx.sqlite.db.framework.h) ((Lazy) this.f6273c).getF87262a();
        }
        String strM = m();
        uVar.getClass();
        uVar.a();
        uVar.b();
        return uVar.k().I0().e(strM);
    }

    @Override // androidx.compose.runtime.b
    public void i(Object obj) {
        ((ArrayList) this.f6273c).add(this.b);
        this.b = obj;
    }

    public void k() {
        ((ArrayList) this.f6273c).clear();
        this.b = this.f6272a;
        o();
    }

    @Override // androidx.compose.runtime.b
    public void l() {
        ArrayList arrayList = (ArrayList) this.f6273c;
        this.b = arrayList.remove(arrayList.size() - 1);
    }

    public abstract String m();

    public void n() {
        ((com.google.common.util.concurrent.j) this.f6273c).addListener(new androidx.work.multiprocess.h(this), (Executor) this.f6272a);
    }

    public abstract void o();

    public void p(androidx.sqlite.db.framework.h hVar) {
        hVar.getClass();
        if (hVar == ((androidx.sqlite.db.framework.h) ((Lazy) this.f6273c).getF87262a())) {
            ((AtomicBoolean) this.b).set(false);
        }
    }

    public abstract byte[] q(Object obj);

    public a(Executor executor, androidx.work.multiprocess.g gVar, com.google.common.util.concurrent.j jVar) {
        this.f6272a = executor;
        this.b = gVar;
        this.f6273c = jVar;
    }

    public a(Object obj) {
        this.f6272a = obj;
        this.f6273c = new ArrayList();
        this.b = obj;
    }
}
