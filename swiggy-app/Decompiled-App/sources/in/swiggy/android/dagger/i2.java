package in.swiggy.android.dagger;

import in.swiggy.android.dinersone.dineoutHalfCard.DineoutHalfCardDialogFragment;
import in.swiggy.android.dodineoutwidgets.viewmodels.offers.details.DineoutOfferDetailsBottomSheetFragment;
import in.swiggy.android.doeventdetail.ui.EventsDetailFragment;
import in.swiggy.android.fragments.actionButton.ActionButtonDialogFragment;
import in.swiggy.android.fragments.outletTiming.OutletTimingDialogFragment;

/* JADX INFO: loaded from: classes4.dex */
public final class i2 implements dagger.android.a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f39749a;
    public final w1 b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final l2 f39750c;

    public /* synthetic */ i2(w1 w1Var, l2 l2Var, int i2) {
        this.f39749a = i2;
        this.b = w1Var;
        this.f39750c = l2Var;
    }

    @Override // dagger.android.a
    public final dagger.android.b a(Object obj) {
        int i2 = this.f39749a;
        l2 l2Var = this.f39750c;
        w1 w1Var = this.b;
        switch (i2) {
            case 0:
                ActionButtonDialogFragment actionButtonDialogFragment = (ActionButtonDialogFragment) obj;
                actionButtonDialogFragment.getClass();
                return new w(w1Var, l2Var, actionButtonDialogFragment);
            case 1:
                DineoutHalfCardDialogFragment dineoutHalfCardDialogFragment = (DineoutHalfCardDialogFragment) obj;
                dineoutHalfCardDialogFragment.getClass();
                return new f0(w1Var, l2Var, dineoutHalfCardDialogFragment);
            case 2:
                DineoutOfferDetailsBottomSheetFragment dineoutOfferDetailsBottomSheetFragment = (DineoutOfferDetailsBottomSheetFragment) obj;
                dineoutOfferDetailsBottomSheetFragment.getClass();
                return new w(w1Var, l2Var, dineoutOfferDetailsBottomSheetFragment);
            case 3:
                ((OutletTimingDialogFragment) obj).getClass();
                return new c1(w1Var, l2Var);
            default:
                EventsDetailFragment eventsDetailFragment = (EventsDetailFragment) obj;
                eventsDetailFragment.getClass();
                return new m2(w1Var, l2Var, eventsDetailFragment);
        }
    }
}
