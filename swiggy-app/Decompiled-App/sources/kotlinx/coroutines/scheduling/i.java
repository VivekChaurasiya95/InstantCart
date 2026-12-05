package kotlinx.coroutines.scheduling;

import kotlinx.coroutines.f0;

/* JADX INFO: loaded from: classes3.dex */
public final class i extends h {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final Runnable f88229c;

    public i(Runnable runnable, long j2, boolean z) {
        super(j2, z);
        this.f88229c = runnable;
    }

    @Override // java.lang.Runnable
    public final void run() {
        this.f88229c.run();
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("Task[");
        Runnable runnable = this.f88229c;
        sb.append(runnable.getClass().getSimpleName());
        sb.append('@');
        sb.append(f0.a(runnable));
        sb.append(", ");
        sb.append(this.f88228a);
        sb.append(", ");
        return androidx.camera.camera2.internal.l.t(sb, this.b ? "Blocking" : "Non-blocking", ']');
    }
}
