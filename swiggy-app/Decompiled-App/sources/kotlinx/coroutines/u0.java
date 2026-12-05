package kotlinx.coroutines;

import kotlin.Unit;

/* JADX INFO: loaded from: classes3.dex */
public final class u0 extends w0 {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final m f88284c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final /* synthetic */ y0 f88285d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public u0(y0 y0Var, long j2, m mVar) {
        super(j2);
        this.f88285d = y0Var;
        this.f88284c = mVar;
    }

    @Override // java.lang.Runnable
    public final void run() {
        this.f88284c.E(this.f88285d, Unit.f87273a);
    }

    @Override // kotlinx.coroutines.w0
    public final String toString() {
        return super.toString() + this.f88284c;
    }
}
