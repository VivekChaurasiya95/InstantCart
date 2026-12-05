package androidx.concurrent.futures;

/* JADX INFO: loaded from: classes.dex */
public final class h {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static final h f8878c = new h();

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public volatile Thread f8879a;
    public volatile h b;

    public h() {
        i.ATOMIC_HELPER.e(this, Thread.currentThread());
    }
}
