package in.swiggy.android.dagger;

import in.swiggy.android.couponlessoffers.ui.CouponLessOfferSuccessFragment;

/* JADX INFO: loaded from: classes4.dex */
public final class p3 implements dagger.android.a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f40124a;
    public final w1 b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final dagger.android.b f40125c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final Object f40126d;

    public /* synthetic */ p3(int i2, dagger.android.b bVar, w1 w1Var, Object obj) {
        this.f40124a = i2;
        this.b = w1Var;
        this.f40125c = bVar;
        this.f40126d = obj;
    }

    @Override // dagger.android.a
    public final dagger.android.b a(Object obj) {
        int i2 = this.f40124a;
        Object obj2 = this.f40126d;
        dagger.android.b bVar = this.f40125c;
        w1 w1Var = this.b;
        switch (i2) {
            case 0:
                ((CouponLessOfferSuccessFragment) obj).getClass();
                return new s(w1Var, (j1) bVar, (s2) obj2);
            default:
                ((in.swiggy.android.feature.print.viewmodels.z) obj).getClass();
                return new k4(w1Var, (s0) bVar, (e1) obj2);
        }
    }
}
