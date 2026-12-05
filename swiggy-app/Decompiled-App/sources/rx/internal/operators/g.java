package rx.internal.operators;

import in.swiggy.android.mndutils.n;

/* JADX INFO: loaded from: classes8.dex */
public final class g implements rx.functions.a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ long f91007a;
    public final /* synthetic */ n b;

    public g(n nVar, long j2) {
        this.b = nVar;
        this.f91007a = j2;
    }

    @Override // rx.functions.a
    public final void call() {
        ((rx.f) this.b.b).request(this.f91007a);
    }
}
