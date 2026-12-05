package kotlinx.coroutines.sync;

import java.util.concurrent.atomic.AtomicReferenceArray;
import kotlin.coroutines.CoroutineContext;
import kotlinx.coroutines.internal.r;

/* JADX INFO: loaded from: classes3.dex */
public final class h extends r {

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final /* synthetic */ AtomicReferenceArray f88275e;

    public h(long j2, h hVar, int i2) {
        super(j2, hVar, i2);
        this.f88275e = new AtomicReferenceArray(g.f88274f);
    }

    @Override // kotlinx.coroutines.internal.r
    public final int g() {
        return g.f88274f;
    }

    @Override // kotlinx.coroutines.internal.r
    public final void h(int i2, CoroutineContext coroutineContext) {
        this.f88275e.set(i2, g.f88273e);
        i();
    }

    public final String toString() {
        return "SemaphoreSegment[id=" + this.f88133c + ", hashCode=" + hashCode() + ']';
    }
}
