package androidx.fragment.app;

/* JADX INFO: loaded from: classes.dex */
public final class t0 extends i0 {
    public final /* synthetic */ FragmentManager b;

    public t0(FragmentManager fragmentManager) {
        this.b = fragmentManager;
    }

    @Override // androidx.fragment.app.i0
    public final Fragment a(String str) {
        FragmentManager fragmentManager = this.b;
        j0 host = fragmentManager.getHost();
        FragmentActivity fragmentActivity = fragmentManager.getHost().b;
        host.getClass();
        return Fragment.instantiate(fragmentActivity, str, null);
    }
}
