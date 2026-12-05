package kotlinx.coroutines.sync;

import java.util.concurrent.atomic.AtomicReferenceFieldUpdater;
import kotlin.Unit;
import kotlin.coroutines.CoroutineContext;
import kotlinx.coroutines.e2;
import kotlinx.coroutines.internal.r;
import kotlinx.coroutines.l;
import kotlinx.coroutines.m;

/* JADX INFO: loaded from: classes3.dex */
public final class b implements l, e2 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final m f88261a;
    public final /* synthetic */ c b;

    public b(c cVar, m mVar) {
        this.b = cVar;
        this.f88261a = mVar;
    }

    @Override // kotlinx.coroutines.e2
    public final void a(r rVar, int i2) {
        this.f88261a.a(rVar, i2);
    }

    @Override // kotlinx.coroutines.l
    public final boolean b(Throwable th) {
        return this.f88261a.b(th);
    }

    @Override // kotlinx.coroutines.l
    public final com.google.android.play.core.appupdate.internal.l c(Object obj, kotlin.jvm.functions.c cVar) {
        c cVar2 = this.b;
        androidx.compose.foundation.text.input.internal.f fVar = new androidx.compose.foundation.text.input.internal.f(cVar2, this);
        com.google.android.play.core.appupdate.internal.l lVarG = this.f88261a.G((Unit) obj, fVar);
        if (lVarG != null) {
            c.f88262h.set(cVar2, null);
        }
        return lVarG;
    }

    @Override // kotlinx.coroutines.l
    public final com.google.android.play.core.appupdate.internal.l f(Object obj) {
        return this.f88261a.G((Unit) obj, null);
    }

    @Override // kotlin.coroutines.d
    public final CoroutineContext getContext() {
        return this.f88261a.f88160e;
    }

    @Override // kotlinx.coroutines.l
    public final void m(Object obj, kotlin.jvm.functions.c cVar) {
        AtomicReferenceFieldUpdater atomicReferenceFieldUpdater = c.f88262h;
        c cVar2 = this.b;
        atomicReferenceFieldUpdater.set(cVar2, null);
        in.swiggy.dls.componentkit.orderitemcard.ui.c cVar3 = new in.swiggy.dls.componentkit.orderitemcard.ui.c(cVar2, this, false, 21);
        m mVar = this.f88261a;
        mVar.D((Unit) obj, mVar.f88161c, new in.swiggy.android.dogallery.ui.gallery.tab.a(cVar3, 26));
    }

    @Override // kotlinx.coroutines.l
    public final void o(Object obj) {
        this.f88261a.o(obj);
    }

    @Override // kotlin.coroutines.d
    public final void resumeWith(Object obj) {
        this.f88261a.resumeWith(obj);
    }
}
