package in.swiggy.android.dagger;

import in.swiggy.android.fragments.DeleteVDConfirmationDialogFragment;
import in.swiggy.android.fragments.DirectionsToReachBottomDialogFragment;
import in.swiggy.android.mxn.feature.instamart.TooltipHighlightFragment;
import in.swiggy.android.track.addressUpdate.TrackAddressHalfCardFragment;
import in.swiggy.android.track.addressUpdate.handlers.AddressChangeConfirmDialogFragment;
import in.swiggy.android.track.addressUpdate.handlers.AddressChangeDeclineBottomFragment;
import in.swiggy.android.track.deliveryInstructions.DeliveryInstructionsFragment;
import in.swiggy.android.track.relay.TrackRelayInfoBottomFragment;
import in.swiggy.android.track.remindNudge.RemindNudgeBottomSheetFragment;
import in.swiggy.android.track.v4.fragment.OrderItemSummaryHalfCardFragment;
import in.swiggy.android.track.v4.fragment.RatingHalfCardFragment;
import in.swiggy.android.track.v4.fragment.TrackActionsFragment;
import in.swiggy.android.track.v4.fragment.TrackOrderFragmentV4;
import in.swiggy.android.track.v4.fragment.TrackQuickActionHalfCardFragment;

/* JADX INFO: loaded from: classes4.dex */
public final class t implements dagger.android.a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f40299a;
    public final w1 b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final g6 f40300c;

    public /* synthetic */ t(w1 w1Var, g6 g6Var, int i2) {
        this.f40299a = i2;
        this.b = w1Var;
        this.f40300c = g6Var;
    }

    @Override // dagger.android.a
    public final dagger.android.b a(Object obj) {
        int i2 = this.f40299a;
        g6 g6Var = this.f40300c;
        w1 w1Var = this.b;
        switch (i2) {
            case 0:
                ((AddressChangeConfirmDialogFragment) obj).getClass();
                return new r(w1Var, g6Var);
            case 1:
                ((DeliveryInstructionsFragment) obj).getClass();
                return new c1(w1Var, g6Var);
            case 2:
                ((OrderItemSummaryHalfCardFragment) obj).getClass();
                return new k4(w1Var, g6Var, 4);
            case 3:
                ((RatingHalfCardFragment) obj).getClass();
                return new k4(w1Var, g6Var, 15);
            case 4:
                ((RemindNudgeBottomSheetFragment) obj).getClass();
                return new s(w1Var, g6Var);
            case 5:
                ((AddressChangeDeclineBottomFragment) obj).getClass();
                return new m5(w1Var, g6Var, 8);
            case 6:
                ((DirectionsToReachBottomDialogFragment) obj).getClass();
                return new e6(w1Var, g6Var, 1);
            case 7:
                ((DeleteVDConfirmationDialogFragment) obj).getClass();
                return new j5(w1Var, g6Var, 3);
            case 8:
                ((TrackAddressHalfCardFragment) obj).getClass();
                return new m5(w1Var, g6Var, 9);
            case 9:
                ((TooltipHighlightFragment) obj).getClass();
                return new e6(w1Var, g6Var, 0);
            case 10:
                TrackActionsFragment trackActionsFragment = (TrackActionsFragment) obj;
                trackActionsFragment.getClass();
                return new f6(w1Var, g6Var, trackActionsFragment);
            case 11:
                TrackOrderFragmentV4 trackOrderFragmentV4 = (TrackOrderFragmentV4) obj;
                trackOrderFragmentV4.getClass();
                return new h6(w1Var, g6Var, trackOrderFragmentV4);
            case 12:
                TrackQuickActionHalfCardFragment trackQuickActionHalfCardFragment = (TrackQuickActionHalfCardFragment) obj;
                trackQuickActionHalfCardFragment.getClass();
                return new i6(w1Var, g6Var, trackQuickActionHalfCardFragment);
            default:
                ((TrackRelayInfoBottomFragment) obj).getClass();
                return new j5(w1Var, g6Var, 5);
        }
    }
}
