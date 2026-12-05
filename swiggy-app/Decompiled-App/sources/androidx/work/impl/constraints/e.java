package androidx.work.impl.constraints;

import android.net.ConnectivityManager;
import androidx.work.impl.model.s;

/* JADX INFO: loaded from: classes.dex */
public final class e implements androidx.work.impl.constraints.controllers.d {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final ConnectivityManager f12541a;

    public e(ConnectivityManager connectivityManager) {
        this.f12541a = connectivityManager;
    }

    @Override // androidx.work.impl.constraints.controllers.d
    public final boolean a(s sVar) {
        if (!c(sVar)) {
            return false;
        }
        defpackage.e.f("isCurrentlyConstrained() must never be called onNetworkRequestConstraintController. isCurrentlyConstrained() is called only on older platforms where NetworkRequest isn't supported");
        return false;
    }

    @Override // androidx.work.impl.constraints.controllers.d
    public final kotlinx.coroutines.flow.a b(androidx.work.e eVar) {
        eVar.getClass();
        return kotlinx.coroutines.flow.i.f(new NetworkRequestConstraintController$track$1(eVar, this, null));
    }

    @Override // androidx.work.impl.constraints.controllers.d
    public final boolean c(s sVar) {
        sVar.getClass();
        return sVar.f12662j.a() != null;
    }
}
