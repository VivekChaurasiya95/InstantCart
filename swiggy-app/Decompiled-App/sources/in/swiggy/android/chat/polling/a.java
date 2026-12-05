package in.swiggy.android.chat.polling;

import in.swiggy.android.commons.utils.f;
import in.swiggy.android.commons.utils.p;
import in.swiggy.android.mvvm.home.e1;
import in.swiggy.android.tejas.feature.chathead.polling.b;
import kotlinx.coroutines.c0;
import kotlinx.coroutines.d0;
import kotlinx.coroutines.n;
import kotlinx.coroutines.u1;

/* JADX INFO: loaded from: classes.dex */
public final class a extends in.swiggy.android.mvvm.aarch.a {

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final b f31083d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public u1 f31084e;

    public a(b bVar) {
        this.f31083d = bVar;
    }

    public final void R3(d0 d0Var, in.swiggy.android.tejas.feature.chathead.polling.a aVar, e1 e1Var) {
        d0Var.getClass();
        p.c(this.f31084e);
        u1 u1VarW = n.w(d0Var, new c0("ChatVmTrack").plus(f.b().L1()), null, new ChatPollingViewModel$invoke$1(this, aVar, e1Var, null), 2);
        this.f31084e = u1VarW;
        u1VarW.E(new in.swiggy.android.analytics.thirdparty.moengage.a(e1Var));
    }
}
