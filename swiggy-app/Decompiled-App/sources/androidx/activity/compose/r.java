package androidx.activity.compose;

/* JADX INFO: loaded from: classes3.dex */
public final class r extends androidx.activity.result.b {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final a f156a;

    public r(a aVar) {
        this.f156a = aVar;
    }

    @Override // androidx.activity.result.b
    public final void a(Object obj) throws Exception {
        androidx.activity.result.f fVar = this.f156a.f124a;
        if (fVar != null) {
            fVar.a(obj);
        } else {
            defpackage.e.f("Launcher has not been initialized");
        }
    }

    @Override // androidx.activity.result.b
    public final void b() {
        throw new UnsupportedOperationException("Registration is automatically handled by rememberLauncherForActivityResult");
    }
}
