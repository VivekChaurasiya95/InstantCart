package androidx.camera.core;

import java.lang.ref.WeakReference;
import java.util.concurrent.atomic.AtomicBoolean;

/* JADX INFO: loaded from: classes3.dex */
public final class n0 extends a0 {

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final /* synthetic */ int f1725d = 1;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final Object f1726e;

    public n0(x0 x0Var, o0 o0Var) {
        super(x0Var);
        this.f1726e = new WeakReference(o0Var);
        a(new m0(this, 0));
    }

    @Override // androidx.camera.core.a0, java.lang.AutoCloseable
    public void close() throws Exception {
        switch (this.f1725d) {
            case 1:
                if (!((AtomicBoolean) this.f1726e).getAndSet(true)) {
                    super.close();
                }
                break;
            default:
                super.close();
                break;
        }
    }

    public n0(x0 x0Var) {
        super(x0Var);
        this.f1726e = new AtomicBoolean(false);
    }
}
