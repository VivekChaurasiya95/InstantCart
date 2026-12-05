package com.bumptech.glide.manager;

import android.content.Context;
import android.net.ConnectivityManager;
import androidx.compose.runtime.t0;
import java.util.HashSet;

/* JADX INFO: loaded from: classes.dex */
public final class d implements c {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final Context f15498a;
    public final com.bumptech.glide.n b;

    public d(Context context, com.bumptech.glide.n nVar) {
        this.f15498a = context.getApplicationContext();
        this.b = nVar;
    }

    @Override // com.bumptech.glide.manager.i
    public final void b() {
        q qVarB = q.b(this.f15498a);
        com.bumptech.glide.n nVar = this.b;
        synchronized (qVarB) {
            ((HashSet) qVarB.f15518d).remove(nVar);
            if (qVarB.b && ((HashSet) qVarB.f15518d).isEmpty()) {
                t0 t0Var = (t0) qVarB.f15517c;
                ((ConnectivityManager) ((com.bumptech.glide.load.engine.p) t0Var.f6799c).get()).unregisterNetworkCallback((androidx.work.impl.constraints.trackers.g) t0Var.f6800d);
                qVarB.b = false;
            }
        }
    }

    @Override // com.bumptech.glide.manager.i
    public final void onDestroy() {
    }

    @Override // com.bumptech.glide.manager.i
    public final void onStart() {
        q qVarB = q.b(this.f15498a);
        com.bumptech.glide.n nVar = this.b;
        synchronized (qVarB) {
            ((HashSet) qVarB.f15518d).add(nVar);
            qVarB.e();
        }
    }
}
