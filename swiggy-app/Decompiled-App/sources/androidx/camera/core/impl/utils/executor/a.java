package androidx.camera.core.impl.utils.executor;

import java.util.concurrent.Executor;

/* JADX INFO: loaded from: classes3.dex */
public final class a implements Executor {
    public static volatile a b;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f1554a;

    @Override // java.util.concurrent.Executor
    public final void execute(Runnable runnable) {
        switch (this.f1554a) {
            case 0:
                runnable.run();
                break;
            default:
                runnable.run();
                break;
        }
    }
}
