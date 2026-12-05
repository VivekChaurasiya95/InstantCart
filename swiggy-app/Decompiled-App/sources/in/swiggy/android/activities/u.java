package in.swiggy.android.activities;

import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes3.dex */
public final /* synthetic */ class u implements Function0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f29874a;
    public final /* synthetic */ HomeActivity b;

    public /* synthetic */ u(HomeActivity homeActivity, int i2) {
        this.f29874a = i2;
        this.b = homeActivity;
    }

    @Override // kotlin.jvm.functions.Function0
    public final Object invoke() {
        int i2 = this.f29874a;
        HomeActivity homeActivity = this.b;
        switch (i2) {
            case 0:
                int i3 = HomeActivity.r2;
                kotlinx.coroutines.n.w(in.swiggy.android.commons.utils.f.a(), null, null, new HomeActivity$initAdsSdk$1$1(homeActivity, null), 3);
                return Unit.f87273a;
            case 1:
                int i4 = HomeActivity.r2;
                dagger.a aVar = homeActivity.T;
                if (aVar != null) {
                    return Boolean.valueOf(((in.swiggy.android.apputils.d0) aVar.get()).i());
                }
                Intrinsics.l("themeManager");
                throw null;
            default:
                int i5 = HomeActivity.r2;
                in.swiggy.android.feature.landing.viewmodel.k0.H(homeActivity.v1().v5(), false);
                return Unit.f87273a;
        }
    }
}
