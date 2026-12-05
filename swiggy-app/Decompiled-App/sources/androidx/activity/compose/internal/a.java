package androidx.activity.compose.internal;

import androidx.activity.compose.f;
import androidx.activity.compose.n;
import androidx.navigationevent.e;

/* JADX INFO: loaded from: classes3.dex */
public final class a extends e {

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final /* synthetic */ n f140h;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public a(n nVar, f fVar) {
        super(fVar, false, 0);
        this.f140h = nVar;
    }

    @Override // androidx.navigationevent.e
    public final void a() {
    }

    @Override // androidx.navigationevent.e
    public final void b() {
        this.f140h.f152c.invoke();
    }

    @Override // androidx.navigationevent.e
    public final void c(androidx.navigationevent.b bVar) {
    }

    @Override // androidx.navigationevent.e
    public final void d(androidx.navigationevent.b bVar) {
        bVar.getClass();
    }
}
