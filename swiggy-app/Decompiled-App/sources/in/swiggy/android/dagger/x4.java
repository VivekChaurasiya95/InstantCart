package in.swiggy.android.dagger;

import in.swiggy.android.couponlessoffers.ui.CouponLessOfferSuccessFragment;
import in.swiggy.android.dish.customisation.fragments.SingleStepCustomizationFragment;
import in.swiggy.android.dish.customisation.fragments.V2CustomizationHalfFragment;
import in.swiggy.android.dish.customisation.fragments.V2ProgressiveCustomizationFragment;
import in.swiggy.android.imCart.customisation.ui.GiftingIMVariantSelectionFragment;
import in.swiggy.android.imCart.customisation.ui.InstamartVariantSelectionFragment;
import in.swiggy.android.imCart.halfcard.flashSale.ItemQuantityHalfCardBottomSheet;
import in.swiggy.android.mxn.instamart.grid.viewModel.marker.GridMarkerBottomSheet;

/* JADX INFO: loaded from: classes4.dex */
public final class x4 implements dagger.android.a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f40564a;
    public final w1 b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final y4 f40565c;

    public /* synthetic */ x4(w1 w1Var, y4 y4Var, int i2) {
        this.f40564a = i2;
        this.b = w1Var;
        this.f40565c = y4Var;
    }

    @Override // dagger.android.a
    public final dagger.android.b a(Object obj) {
        switch (this.f40564a) {
            case 0:
                ((GiftingIMVariantSelectionFragment) obj).getClass();
                return new s(this.b, this.f40565c, 23);
            case 1:
                ((V2CustomizationHalfFragment) obj).getClass();
                return new k4(this.b, this.f40565c, 6);
            case 2:
                ((InstamartVariantSelectionFragment) obj).getClass();
                return new k4(this.b, this.f40565c, 7);
            case 3:
                ((V2ProgressiveCustomizationFragment) obj).getClass();
                return new k4(this.b, this.f40565c, 8);
            case 4:
                ((CouponLessOfferSuccessFragment) obj).getClass();
                return new s(this.b, this.f40565c, 24);
            case 5:
                ((GridMarkerBottomSheet) obj).getClass();
                return new k4(this.b, this.f40565c, 9);
            case 6:
                ((ItemQuantityHalfCardBottomSheet) obj).getClass();
                return new k4(this.b, this.f40565c, 10);
            default:
                ((SingleStepCustomizationFragment) obj).getClass();
                return new k4(this.b, this.f40565c, 11);
        }
    }
}
