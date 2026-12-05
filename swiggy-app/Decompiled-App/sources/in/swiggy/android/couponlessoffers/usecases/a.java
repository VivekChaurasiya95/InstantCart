package in.swiggy.android.couponlessoffers.usecases;

import in.swiggy.android.commons.utils.l;
import in.swiggy.android.imCart.y;
import kotlinx.coroutines.d0;
import kotlinx.coroutines.flow.i;
import kotlinx.coroutines.flow.q0;
import kotlinx.coroutines.n;
import kotlinx.coroutines.u1;

/* JADX INFO: loaded from: classes5.dex */
public final class a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final y f39108a;
    public final q0 b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final q0 f39109c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final q0 f39110d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final q0 f39111e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public u1 f39112f;

    public a(y yVar) {
        yVar.getClass();
        this.f39108a = yVar;
        q0 q0VarA = i.a(new l(null));
        this.b = q0VarA;
        this.f39109c = q0VarA;
        q0 q0VarA2 = i.a(new l(null));
        this.f39110d = q0VarA2;
        this.f39111e = q0VarA2;
    }

    public final void a(d0 d0Var) {
        d0Var.getClass();
        u1 u1Var = this.f39112f;
        if (u1Var != null) {
            u1Var.e(null);
        }
        this.f39112f = n.w(d0Var, null, null, new CouponLessNudgeWrapperUseCase$listenForCouponLessOffersUpdates$1(this, null), 3);
    }
}
