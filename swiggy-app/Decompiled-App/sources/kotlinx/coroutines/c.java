package kotlinx.coroutines;

import java.util.ArrayList;
import java.util.concurrent.atomic.AtomicIntegerFieldUpdater;
import java.util.concurrent.atomic.AtomicReferenceFieldUpdater;
import kotlin.Result;

/* JADX INFO: loaded from: classes8.dex */
public final class c extends i1 {

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public static final /* synthetic */ AtomicReferenceFieldUpdater f87719h = AtomicReferenceFieldUpdater.newUpdater(c.class, Object.class, "_disposer$volatile");
    private volatile /* synthetic */ Object _disposer$volatile;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final m f87720e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public q0 f87721f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final /* synthetic */ e f87722g;

    public c(e eVar, m mVar) {
        this.f87722g = eVar;
        this.f87720e = mVar;
    }

    @Override // kotlinx.coroutines.i1
    public final boolean j() {
        return false;
    }

    @Override // kotlinx.coroutines.i1
    public final void k(Throwable th) {
        m mVar = this.f87720e;
        if (th != null) {
            com.google.android.play.core.appupdate.internal.l lVarG = mVar.G(new v(th, false), null);
            if (lVarG != null) {
                mVar.o(lVarG);
                d dVar = (d) f87719h.get(this);
                if (dVar != null) {
                    dVar.a();
                    return;
                }
                return;
            }
            return;
        }
        AtomicIntegerFieldUpdater atomicIntegerFieldUpdater = e.b;
        e eVar = this.f87722g;
        if (atomicIntegerFieldUpdater.decrementAndGet(eVar) == 0) {
            i0[] i0VarArr = eVar.f87771a;
            ArrayList arrayList = new ArrayList(i0VarArr.length);
            for (i0 i0Var : i0VarArr) {
                arrayList.add(i0Var.k());
            }
            kotlin.k kVar = Result.b;
            mVar.resumeWith(arrayList);
        }
    }
}
