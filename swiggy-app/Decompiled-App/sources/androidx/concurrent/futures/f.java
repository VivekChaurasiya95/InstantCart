package androidx.concurrent.futures;

/* JADX INFO: loaded from: classes.dex */
public final class f implements Runnable {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final i f8877a;
    public final com.google.common.util.concurrent.j b;

    public f(i iVar, com.google.common.util.concurrent.j jVar) {
        this.f8877a = iVar;
        this.b = jVar;
    }

    @Override // java.lang.Runnable
    public final void run() {
        if (this.f8877a.value != this) {
            return;
        }
        if (i.ATOMIC_HELPER.b(this.f8877a, this, i.getFutureValue(this.b))) {
            i.complete(this.f8877a);
        }
    }
}
