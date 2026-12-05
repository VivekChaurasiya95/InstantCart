package com.android.volley;

import android.os.SystemClock;
import java.util.ArrayList;

/* JADX INFO: loaded from: classes3.dex */
public final class o {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static final boolean f14918c = p.f14920a;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final ArrayList f14919a = new ArrayList();
    public boolean b = false;

    public final synchronized void a(long j2, String str) {
        if (this.b) {
            throw new IllegalStateException("Marker added to finished log");
        }
        this.f14919a.add(new n(str, j2, SystemClock.elapsedRealtime()));
    }

    public final synchronized void b(String str) {
        long j2;
        this.b = true;
        ArrayList arrayList = this.f14919a;
        if (arrayList.size() == 0) {
            j2 = 0;
        } else {
            j2 = ((n) arrayList.get(arrayList.size() - 1)).f14917c - ((n) arrayList.get(0)).f14917c;
        }
        if (j2 <= 0) {
            return;
        }
        long j3 = ((n) this.f14919a.get(0)).f14917c;
        p.b("(%-4d ms) %s", Long.valueOf(j2), str);
        for (n nVar : this.f14919a) {
            long j4 = nVar.f14917c;
            p.b("(+%-4d) [%2d] %s", Long.valueOf(j4 - j3), Long.valueOf(nVar.b), nVar.f14916a);
            j3 = j4;
        }
    }

    public final void finalize() {
        if (this.b) {
            return;
        }
        b("Request on the loose");
        p.c("Marker log finalized without finish() - uncaught exit point for request", new Object[0]);
    }
}
