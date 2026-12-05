package androidx.databinding;

import java.lang.ref.ReferenceQueue;
import java.lang.ref.WeakReference;

/* JADX INFO: loaded from: classes.dex */
public final class d0 extends WeakReference {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final s f10122a;
    public final int b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public Object f10123c;

    public d0(z zVar, int i2, s sVar, ReferenceQueue referenceQueue) {
        super(zVar, referenceQueue);
        this.b = i2;
        this.f10122a = sVar;
    }

    public final boolean a() {
        boolean z;
        Object obj = this.f10123c;
        if (obj != null) {
            this.f10122a.b(obj);
            z = true;
        } else {
            z = false;
        }
        this.f10123c = null;
        return z;
    }
}
