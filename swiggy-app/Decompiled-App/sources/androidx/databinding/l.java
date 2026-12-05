package androidx.databinding;

/* JADX INFO: loaded from: classes.dex */
public final class l extends d {

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public static final androidx.core.util.d f10127f = new androidx.core.util.d(10);

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public static final j f10128g = new j(0);

    public l() {
        super(f10128g);
    }

    public static k i(int i2, int i3) {
        k kVar = (k) f10127f.acquire();
        if (kVar == null) {
            kVar = new k();
        }
        kVar.f10126a = i2;
        kVar.b = i3;
        return kVar;
    }

    @Override // androidx.databinding.d
    public final /* bridge */ /* synthetic */ void c(int i2, Object obj, Object obj2) {
        throw null;
    }

    public final synchronized void j(ObservableArrayList observableArrayList, int i2, k kVar) {
        super.c(i2, observableArrayList, kVar);
        f10127f.a(kVar);
    }
}
