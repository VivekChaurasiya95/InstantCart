package com.android.volley;

import android.os.Bundle;
import android.text.TextUtils;
import com.google.android.gms.measurement.internal.f1;
import com.google.android.gms.measurement.internal.q2;
import com.google.android.gms.measurement.internal.r2;
import com.google.android.gms.measurement.internal.u2;
import com.google.android.gms.measurement.internal.x1;
import io.reactivex.internal.schedulers.t;

/* JADX INFO: loaded from: classes3.dex */
public final class f implements Runnable {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f14900a;
    public long b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public Object f14901c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public Object f14902d;

    public f(Runnable runnable, t tVar, long j2) {
        this.f14900a = 3;
        this.f14901c = runnable;
        this.f14902d = tVar;
        this.b = j2;
    }

    @Override // java.lang.Runnable
    public final void run() {
        boolean z = false;
        switch (this.f14900a) {
            case 0:
                h hVar = (h) this.f14902d;
                hVar.mEventLog.a(this.b, (String) this.f14901c);
                hVar.mEventLog.b(hVar.toString());
                break;
            case 1:
                x1 x1Var = (x1) this.f14901c;
                Bundle bundle = (Bundle) this.f14902d;
                long j2 = this.b;
                if (!TextUtils.isEmpty(((f1) x1Var.b).j().D())) {
                    x1Var.zzj().f21448l.b("Using developer consent only; google app id found");
                } else {
                    x1Var.E(bundle, 0, j2);
                }
                break;
            case 2:
                q2 q2Var = (q2) this.f14902d;
                q2Var.H((r2) this.f14901c, false, this.b);
                q2Var.f21578f = null;
                u2 u2VarM = ((f1) q2Var.b).m();
                u2VarM.v();
                u2VarM.z();
                u2VarM.E(new androidx.camera.core.impl.utils.futures.j(u2VarM, null, z, 15));
                break;
            default:
                if (!((t) this.f14902d).f86847d) {
                    long jCurrentTimeMillis = System.currentTimeMillis();
                    long j3 = this.b;
                    if (j3 > jCurrentTimeMillis) {
                        try {
                            Thread.sleep(j3 - jCurrentTimeMillis);
                        } catch (InterruptedException e2) {
                            Thread.currentThread().interrupt();
                            com.facebook.appevents.j.G(e2);
                            return;
                        }
                    }
                    if (!((t) this.f14902d).f86847d) {
                        ((Runnable) this.f14901c).run();
                    }
                }
                break;
        }
    }

    public /* synthetic */ f(long j2, Object obj, Object obj2, int i2) {
        this.f14900a = i2;
        this.f14902d = obj;
        this.f14901c = obj2;
        this.b = j2;
    }
}
