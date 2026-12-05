package androidx.work.impl.utils;

import androidx.work.impl.c0;
import java.util.Set;

/* JADX INFO: loaded from: classes.dex */
public final class o implements Runnable {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final androidx.work.impl.e f12765a;
    public final androidx.work.impl.k b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final boolean f12766c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final int f12767d;

    public o(androidx.work.impl.e eVar, androidx.work.impl.k kVar, boolean z, int i2) {
        eVar.getClass();
        kVar.getClass();
        this.f12765a = eVar;
        this.b = kVar;
        this.f12766c = z;
        this.f12767d = i2;
    }

    @Override // java.lang.Runnable
    public final void run() {
        boolean zD;
        c0 c0VarB;
        boolean z = this.f12766c;
        androidx.work.impl.e eVar = this.f12765a;
        androidx.work.impl.k kVar = this.b;
        if (z) {
            int i2 = this.f12767d;
            eVar.getClass();
            String str = kVar.f12610a.f12632a;
            synchronized (eVar.f12587k) {
                c0VarB = eVar.b(str);
            }
            zD = androidx.work.impl.e.d(str, c0VarB, i2);
        } else {
            int i3 = this.f12767d;
            eVar.getClass();
            String str2 = kVar.f12610a.f12632a;
            synchronized (eVar.f12587k) {
                try {
                    if (eVar.f12582f.get(str2) != null) {
                        androidx.work.r.e().a(androidx.work.impl.e.f12577l, "Ignored stopWork. WorkerWrapper " + str2 + " is in foreground");
                    } else {
                        Set set = (Set) eVar.f12584h.get(str2);
                        if (set != null && set.contains(kVar)) {
                            zD = androidx.work.impl.e.d(str2, eVar.b(str2), i3);
                        }
                    }
                    zD = false;
                } catch (Throwable th) {
                    throw th;
                }
            }
        }
        androidx.work.r.e().a(androidx.work.r.g("StopWorkRunnable"), "StopWorkRunnable for " + this.b.f12610a.f12632a + "; Processor.stopWork = " + zD);
    }
}
