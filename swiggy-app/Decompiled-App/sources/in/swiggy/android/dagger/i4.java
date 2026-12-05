package in.swiggy.android.dagger;

import in.swiggy.android.imCart.halfcard.flashSale.ItemQuantityHalfCardBottomSheet;
import in.swiggy.android.imOverlay.ui.MiniMxnFragment;
import in.swiggy.android.imOverlay.ui.MiniOverlayFragment;
import in.swiggy.android.instamartcommons.fragments.splitPageOverlay.SplitPageOverlayFragment;

/* JADX INFO: loaded from: classes4.dex */
public final class i4 implements dagger.android.a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f39763a;
    public final w1 b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final w3 f39764c;

    public /* synthetic */ i4(w1 w1Var, w3 w3Var, int i2) {
        this.f39763a = i2;
        this.b = w1Var;
        this.f39764c = w3Var;
    }

    @Override // dagger.android.a
    public final dagger.android.b a(Object obj) {
        int i2 = this.f39763a;
        w3 w3Var = this.f39764c;
        w1 w1Var = this.b;
        switch (i2) {
            case 0:
                ((MiniOverlayFragment) obj).getClass();
                return new x0(w1Var, w3Var);
            case 1:
                ((ItemQuantityHalfCardBottomSheet) obj).getClass();
                return new o3(w1Var, w3Var);
            case 2:
                SplitPageOverlayFragment splitPageOverlayFragment = (SplitPageOverlayFragment) obj;
                splitPageOverlayFragment.getClass();
                return new r3(w1Var, w3Var, splitPageOverlayFragment);
            default:
                MiniMxnFragment miniMxnFragment = (MiniMxnFragment) obj;
                miniMxnFragment.getClass();
                return new p4(w1Var, w3Var, miniMxnFragment);
        }
    }
}
