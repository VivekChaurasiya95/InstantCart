package dagger.internal;

/* JADX INFO: loaded from: classes.dex */
public final class a implements e {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public e f27361a;

    public static void a(e eVar, e eVar2) {
        a aVar = (a) eVar;
        if (aVar.f27361a == null) {
            aVar.f27361a = eVar2;
        } else {
            kotlinx.io.a.z();
        }
    }

    @Override // javax.inject.a
    public final Object get() {
        e eVar = this.f27361a;
        if (eVar != null) {
            return eVar.get();
        }
        kotlinx.io.a.z();
        return null;
    }
}
