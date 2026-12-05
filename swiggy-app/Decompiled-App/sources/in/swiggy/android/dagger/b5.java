package in.swiggy.android.dagger;

import in.swiggy.android.feature.rating.sampling.ui.RatingSampleHalfCardFragment;

/* JADX INFO: loaded from: classes4.dex */
public final class b5 implements dagger.android.b {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final RatingSampleHalfCardFragment f39365a;
    public final w1 b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final com.bureau.backendconfig.di.c f39366c;

    public b5(w1 w1Var, RatingSampleHalfCardFragment ratingSampleHalfCardFragment) {
        this.b = w1Var;
        this.f39365a = ratingSampleHalfCardFragment;
        this.f39366c = new com.bureau.backendconfig.di.c(19, w1Var, this);
    }

    @Override // dagger.android.b
    public final void inject(Object obj) {
        RatingSampleHalfCardFragment ratingSampleHalfCardFragment = (RatingSampleHalfCardFragment) obj;
        w1 w1Var = this.b;
        ratingSampleHalfCardFragment.x1 = (dagger.android.c) w1Var.o5.get();
        ratingSampleHalfCardFragment.A1 = this.f39366c;
    }
}
