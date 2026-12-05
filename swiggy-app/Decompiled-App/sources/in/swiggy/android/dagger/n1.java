package in.swiggy.android.dagger;

import in.swiggy.android.dinersone.dineoutHalfCard.DineoutHalfCardDialogFragment;
import in.swiggy.android.dodineoutwidgets.viewmodels.offers.details.DineoutOfferDetailsBottomSheetFragment;
import in.swiggy.android.dorestaurantdetail.ui.DineoutRestaurantDetailFragment;
import in.swiggy.android.dovoucher.fragments.VoucherDetailCardFragment;
import in.swiggy.android.fragments.actionButton.ActionButtonDialogFragment;
import in.swiggy.android.fragments.outletTiming.OutletTimingDialogFragment;
import in.swiggy.android.mxn.feature.instamart.TooltipHighlightFragment;

/* JADX INFO: loaded from: classes4.dex */
public final class n1 implements dagger.android.a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f40020a;
    public final w1 b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final n f40021c;

    public /* synthetic */ n1(w1 w1Var, n nVar, int i2) {
        this.f40020a = i2;
        this.b = w1Var;
        this.f40021c = nVar;
    }

    @Override // dagger.android.a
    public final dagger.android.b a(Object obj) {
        int i2 = this.f40020a;
        n nVar = this.f40021c;
        w1 w1Var = this.b;
        switch (i2) {
            case 0:
                ActionButtonDialogFragment actionButtonDialogFragment = (ActionButtonDialogFragment) obj;
                actionButtonDialogFragment.getClass();
                return new w(w1Var, nVar, actionButtonDialogFragment);
            case 1:
                DineoutHalfCardDialogFragment dineoutHalfCardDialogFragment = (DineoutHalfCardDialogFragment) obj;
                dineoutHalfCardDialogFragment.getClass();
                return new f0(w1Var, nVar, dineoutHalfCardDialogFragment);
            case 2:
                DineoutOfferDetailsBottomSheetFragment dineoutOfferDetailsBottomSheetFragment = (DineoutOfferDetailsBottomSheetFragment) obj;
                dineoutOfferDetailsBottomSheetFragment.getClass();
                return new w(w1Var, nVar, dineoutOfferDetailsBottomSheetFragment);
            case 3:
                ((OutletTimingDialogFragment) obj).getClass();
                return new c1(w1Var, nVar);
            case 4:
                ((TooltipHighlightFragment) obj).getClass();
                return new a0(w1Var, nVar);
            case 5:
                VoucherDetailCardFragment voucherDetailCardFragment = (VoucherDetailCardFragment) obj;
                voucherDetailCardFragment.getClass();
                return new x(w1Var, nVar, voucherDetailCardFragment);
            default:
                DineoutRestaurantDetailFragment dineoutRestaurantDetailFragment = (DineoutRestaurantDetailFragment) obj;
                dineoutRestaurantDetailFragment.getClass();
                return new b2(w1Var, nVar, dineoutRestaurantDetailFragment);
        }
    }
}
