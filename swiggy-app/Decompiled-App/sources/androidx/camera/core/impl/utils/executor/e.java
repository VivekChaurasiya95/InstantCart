package androidx.camera.core.impl.utils.executor;

import java.util.concurrent.ThreadFactory;

/* JADX INFO: loaded from: classes3.dex */
public final class e implements ThreadFactory {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f1560a;

    @Override // java.util.concurrent.ThreadFactory
    public final Thread newThread(Runnable runnable) {
        switch (this.f1560a) {
            case 0:
                Thread thread = new Thread(runnable);
                thread.setPriority(10);
                thread.setName("CameraX-camerax_high_priority");
                return thread;
            case 1:
                return new androidx.core.provider.i(runnable);
            case 2:
                StringBuilder sb = new StringBuilder("AmazonAuthorzationLibrary#");
                int i2 = j.a.f87218a + 1;
                j.a.f87218a = i2;
                sb.append(i2);
                return new Thread(runnable, sb.toString());
            default:
                throw new AssertionError("No threads allowed.");
        }
    }
}
