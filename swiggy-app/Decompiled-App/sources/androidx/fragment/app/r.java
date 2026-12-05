package androidx.fragment.app;

/* JADX INFO: loaded from: classes.dex */
public final class r implements Runnable {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f10782a;
    public final /* synthetic */ Object b;

    public /* synthetic */ r(Object obj, int i2) {
        this.f10782a = i2;
        this.b = obj;
    }

    @Override // java.lang.Runnable
    public final void run() {
        int i2 = this.f10782a;
        Object obj = this.b;
        switch (i2) {
            case 0:
                ((Fragment) obj).startPostponedEnterTransition();
                break;
            default:
                ((FragmentManager) obj).execPendingActions(true);
                break;
        }
    }
}
