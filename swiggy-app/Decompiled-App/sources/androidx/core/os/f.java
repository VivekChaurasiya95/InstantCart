package androidx.core.os;

/* JADX INFO: loaded from: classes.dex */
public final class f {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public boolean f9801a;
    public e b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public boolean f9802c;

    public final void a(e eVar) {
        synchronized (this) {
            while (this.f9802c) {
                try {
                    try {
                        wait();
                    } catch (InterruptedException unused) {
                    }
                } catch (Throwable th) {
                    throw th;
                }
            }
            if (this.b == eVar) {
                return;
            }
            this.b = eVar;
            if (this.f9801a) {
                eVar.onCancel();
            }
        }
    }
}
