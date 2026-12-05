package androidx.activity;

/* JADX INFO: loaded from: classes.dex */
public final class c0 extends androidx.navigationevent.e {

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final d0 f123h;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public c0(d0 d0Var, androidx.navigationevent.g gVar) {
        super(gVar, d0Var.isEnabled(), 0);
        gVar.getClass();
        this.f123h = d0Var;
    }

    @Override // androidx.navigationevent.e
    public final void a() {
        this.f123h.handleOnBackCancelled();
    }

    @Override // androidx.navigationevent.e
    public final void b() {
        this.f123h.handleOnBackPressed();
    }

    @Override // androidx.navigationevent.e
    public final void c(androidx.navigationevent.b bVar) {
        this.f123h.handleOnBackProgressed(new b(bVar));
    }

    @Override // androidx.navigationevent.e
    public final void d(androidx.navigationevent.b bVar) {
        bVar.getClass();
        this.f123h.handleOnBackStarted(new b(bVar));
    }
}
