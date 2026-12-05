package androidx.fragment.app;

import android.os.Handler;

/* JADX INFO: loaded from: classes.dex */
public abstract class j0 extends g0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final FragmentActivity f10730a;
    public final FragmentActivity b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final Handler f10731c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final g1 f10732d;

    public j0(FragmentActivity fragmentActivity) {
        Handler handler = new Handler();
        this.f10732d = new g1();
        this.f10730a = fragmentActivity;
        this.b = fragmentActivity;
        this.f10731c = handler;
    }
}
