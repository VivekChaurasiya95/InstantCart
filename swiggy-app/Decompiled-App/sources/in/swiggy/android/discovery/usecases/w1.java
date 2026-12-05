package in.swiggy.android.discovery.usecases;

import in.swiggy.android.tejas.feature.home.model.dynamicinfov2.StaggeredRefreshInfo;

/* JADX INFO: loaded from: classes6.dex */
public final class w1 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final o0 f43006a;
    public final kotlinx.coroutines.d0 b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final q f43007c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final long f43008d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final y0 f43009e;

    public w1(o0 o0Var, kotlinx.coroutines.d0 d0Var, q qVar, long j2, y0 y0Var) {
        o0Var.getClass();
        d0Var.getClass();
        qVar.getClass();
        this.f43006a = o0Var;
        this.b = d0Var;
        this.f43007c = qVar;
        this.f43008d = j2;
        this.f43009e = y0Var;
    }

    public final void a(StaggeredRefreshInfo staggeredRefreshInfo) {
        o oVar;
        staggeredRefreshInfo.getClass();
        String lottie = staggeredRefreshInfo.getLottie();
        in.swiggy.android.discovery.pageviewmodels.k kVar = (in.swiggy.android.discovery.pageviewmodels.k) this.f43009e;
        if (lottie != null && lottie.length() != 0 && (oVar = kVar.O3) != null) {
            oVar.e1.f(new in.swiggy.android.lottieloader.j(lottie));
            oVar.c1.f(true);
        }
        if (in.swiggy.android.dish.dishviewmodels.s.O(this.f43007c)) {
            o0.u5(this.f43006a);
        } else {
            kotlinx.coroutines.n.w(this.b, null, null, new StaggeredScreenRefreshUseCase$handleStaggeredScreenRefresh$1(this, staggeredRefreshInfo, null), 3);
        }
    }
}
