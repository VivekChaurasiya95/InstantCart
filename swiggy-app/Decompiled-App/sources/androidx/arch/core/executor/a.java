package androidx.arch.core.executor;

import java.util.concurrent.Executor;

/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class a implements Executor {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f865a;

    public /* synthetic */ a(int i2) {
        this.f865a = i2;
    }

    @Override // java.util.concurrent.Executor
    public final void execute(Runnable runnable) {
        switch (this.f865a) {
            case 0:
                b.K0().f868d.f871e.execute(runnable);
                break;
            default:
                runnable.run();
                break;
        }
    }
}
