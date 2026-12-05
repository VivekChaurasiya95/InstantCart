package androidx.fragment.app;

/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class p implements Runnable {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ Fragment f10758a;

    public /* synthetic */ p(Fragment fragment) {
        this.f10758a = fragment;
    }

    @Override // java.lang.Runnable
    public final void run() {
        this.f10758a.lambda$performCreateView$0();
    }
}
