package kotlinx.coroutines.sync;

import com.google.android.play.core.appupdate.internal.l;

/* JADX INFO: loaded from: classes3.dex */
public abstract class g {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final int f88270a = kotlinx.coroutines.internal.b.d(100, 12, "kotlinx.coroutines.semaphore.maxSpinCycles");
    public static final l b = new l("PERMIT", 2);

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static final l f88271c = new l("TAKEN", 2);

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public static final l f88272d = new l("BROKEN", 2);

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public static final l f88273e = new l("CANCELLED", 2);

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public static final int f88274f = kotlinx.coroutines.internal.b.d(16, 12, "kotlinx.coroutines.semaphore.segmentSize");

    public static f a(int i2) {
        return new f(i2, 0);
    }
}
