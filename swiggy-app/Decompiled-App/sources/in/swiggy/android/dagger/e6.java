package in.swiggy.android.dagger;

import in.swiggy.android.fragments.DirectionsToReachBottomDialogFragment;
import in.swiggy.android.mxn.feature.instamart.TooltipHighlightFragment;

/* JADX INFO: loaded from: classes4.dex */
public final class e6 implements dagger.android.b {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f39561a;
    public final w1 b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final Object f39562c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final dagger.internal.e f39563d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final dagger.internal.e f39564e;

    public e6(w1 w1Var, g6 g6Var, int i2) {
        this.f39561a = i2;
        switch (i2) {
            case 1:
                this.b = w1Var;
                this.f39562c = g6Var;
                this.f39563d = dagger.internal.c.a(new in.swiggy.android.feature.themedrop.b(new b6(w1Var, this, 1, 2), w1Var.N, w1Var.o, w1Var.f40459d, w1Var.f40465j, 2));
                this.f39564e = new b6(w1Var, this, 0, 2);
                break;
            default:
                this.b = w1Var;
                this.f39562c = dagger.internal.b.b(new b6(w1Var, this, 2, 3));
                this.f39563d = dagger.internal.b.b(new b6(w1Var, this, 1, 3));
                this.f39564e = new b6(w1Var, this, 0, 3);
                break;
        }
    }

    @Override // dagger.android.b
    public final void inject(Object obj) {
        int i2 = this.f39561a;
        w1 w1Var = this.b;
        dagger.internal.e eVar = this.f39564e;
        switch (i2) {
            case 0:
                TooltipHighlightFragment tooltipHighlightFragment = (TooltipHighlightFragment) obj;
                tooltipHighlightFragment.N = (in.swiggy.android.mvvm.services.k) w1Var.r.get();
                tooltipHighlightFragment.O = (b6) eVar;
                break;
            default:
                DirectionsToReachBottomDialogFragment directionsToReachBottomDialogFragment = (DirectionsToReachBottomDialogFragment) obj;
                directionsToReachBottomDialogFragment.x1 = (dagger.android.c) ((g6) this.f39562c).r.get();
                directionsToReachBottomDialogFragment.A1 = (b6) eVar;
                directionsToReachBottomDialogFragment.f2 = (dagger.b) w1Var.h8.f27364a;
                directionsToReachBottomDialogFragment.g2 = (in.swiggy.android.analytics.newrelic.b) w1Var.f40465j.get();
                break;
        }
    }
}
