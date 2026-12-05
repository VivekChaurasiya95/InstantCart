package kotlinx.coroutines.guava;

import com.google.common.util.concurrent.o;
import java.util.concurrent.CancellationException;
import kotlin.coroutines.CoroutineContext;

/* JADX INFO: loaded from: classes8.dex */
public final class c extends kotlinx.coroutines.a {

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final b f88093d;

    public c(CoroutineContext coroutineContext) {
        super(coroutineContext, true, true);
        this.f88093d = new b(this);
    }

    @Override // kotlinx.coroutines.a
    public final void i0(Throwable th, boolean z) {
        boolean z2 = th instanceof CancellationException;
        b bVar = this.f88093d;
        o oVar = bVar.b;
        if (z2) {
            oVar.r(new a((CancellationException) th));
        } else if (oVar.s(th)) {
            bVar.f88092c = true;
        }
    }

    @Override // kotlinx.coroutines.a
    public final void j0(Object obj) {
        this.f88093d.b.r(obj);
    }
}
