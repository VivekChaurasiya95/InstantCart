package in.swiggy.android.dagger;

import in.swiggy.android.couponlessoffers.ui.CouponLessOfferSuccessFragment;
import in.swiggy.android.imCart.customisation.ui.InstamartVariantSelectionFragment;
import in.swiggy.android.imCart.halfcard.flashSale.ItemQuantityHalfCardBottomSheet;
import in.swiggy.android.imPdp.giftcard.GiftCardCustomizationHybridFragment;
import in.swiggy.android.imPdp.views.IMPdpFragment;
import in.swiggy.android.instamartcommons.fragments.splitPageOverlay.SplitPageOverlayFragment;
import in.swiggy.android.mxn.instamart.grid.viewModel.marker.GridMarkerBottomSheet;

/* JADX INFO: loaded from: classes4.dex */
public final class a3 implements dagger.android.a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f39307a;
    public final w1 b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final s3 f39308c;

    public /* synthetic */ a3(w1 w1Var, s3 s3Var, int i2) {
        this.f39307a = i2;
        this.b = w1Var;
        this.f39308c = s3Var;
    }

    @Override // dagger.android.a
    public final dagger.android.b a(Object obj) {
        int i2 = this.f39307a;
        s3 s3Var = this.f39308c;
        w1 w1Var = this.b;
        switch (i2) {
            case 0:
                GiftCardCustomizationHybridFragment giftCardCustomizationHybridFragment = (GiftCardCustomizationHybridFragment) obj;
                giftCardCustomizationHybridFragment.getClass();
                return new l(w1Var, s3Var, giftCardCustomizationHybridFragment);
            case 1:
                ((InstamartVariantSelectionFragment) obj).getClass();
                return new o3(w1Var, s3Var, 3);
            case 2:
                ((CouponLessOfferSuccessFragment) obj).getClass();
                return new s(w1Var, s3Var);
            case 3:
                ((GridMarkerBottomSheet) obj).getClass();
                return new a0(w1Var, s3Var);
            case 4:
                ((ItemQuantityHalfCardBottomSheet) obj).getClass();
                return new o3(w1Var, s3Var, 4);
            case 5:
                SplitPageOverlayFragment splitPageOverlayFragment = (SplitPageOverlayFragment) obj;
                splitPageOverlayFragment.getClass();
                return new r3(w1Var, s3Var, splitPageOverlayFragment);
            default:
                IMPdpFragment iMPdpFragment = (IMPdpFragment) obj;
                iMPdpFragment.getClass();
                return new t3(w1Var, s3Var, iMPdpFragment);
        }
    }
}
