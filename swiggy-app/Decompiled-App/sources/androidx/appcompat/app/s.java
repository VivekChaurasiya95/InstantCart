package androidx.appcompat.app;

import java.util.concurrent.Executor;

/* JADX INFO: loaded from: classes.dex */
public final class s implements Executor {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f308a;

    @Override // java.util.concurrent.Executor
    public final void execute(Runnable runnable) {
        switch (this.f308a) {
            case 0:
                new Thread(runnable).start();
                break;
            case 1:
                com.bumptech.glide.util.n.f().post(runnable);
                break;
            case 2:
                runnable.run();
                break;
            default:
                runnable.run();
                break;
        }
    }
}
