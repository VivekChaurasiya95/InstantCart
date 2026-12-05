package androidx.fragment.app;

/* JADX INFO: loaded from: classes.dex */
public final class v0 implements k1 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ Fragment f10804a;

    public v0(Fragment fragment) {
        this.f10804a = fragment;
    }

    @Override // androidx.fragment.app.k1
    public final void a(FragmentManager fragmentManager, Fragment fragment) {
        this.f10804a.onAttachFragment(fragment);
    }
}
