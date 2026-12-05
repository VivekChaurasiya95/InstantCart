package in.swiggy.android.dagger;

import in.swiggy.android.dish.pdp.fragment.MenuComboPdpFragment;
import in.swiggy.android.feature.voiceSearch.VoiceSearchHalfCardFragment;
import in.swiggy.android.menupage.subpages.badgeinfo.fragment.MenuBadgeInfoBottomSheetFragment;
import in.swiggy.android.menupage.subpages.couponcard.fragment.MenuV4CouponCardBottomSheetFragment;
import in.swiggy.android.menupage.subpages.exclusivitycomms.fragment.ExclusivityCommsBottomSheetFragment;
import in.swiggy.android.menupage.subpages.fasteroutletnudge.fragment.MenuFasterOutletNudgeFragment;
import in.swiggy.android.menupage.subpages.outletselector.fragment.MenuOutletSelectorFragment;
import in.swiggy.android.menupage.subpages.pockethero.PocketHeroOfferPopUpFragment;
import in.swiggy.android.menupage.subpages.progressiveprofiling.fragment.ProgressiveProfilingMenuBottomSheetFragment;
import in.swiggy.android.mxn.feature.instamart.TooltipHighlightFragment;
import in.swiggy.grouporder.GroupOrderInteractionFragment;

/* JADX INFO: loaded from: classes4.dex */
public final class f4 implements dagger.android.a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f39595a;
    public final w1 b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final j1 f39596c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final v2 f39597d;

    public /* synthetic */ f4(w1 w1Var, j1 j1Var, v2 v2Var, int i2) {
        this.f39595a = i2;
        this.b = w1Var;
        this.f39596c = j1Var;
        this.f39597d = v2Var;
    }

    @Override // dagger.android.a
    public final dagger.android.b a(Object obj) {
        int i2 = this.f39595a;
        v2 v2Var = this.f39597d;
        j1 j1Var = this.f39596c;
        w1 w1Var = this.b;
        switch (i2) {
            case 0:
                ExclusivityCommsBottomSheetFragment exclusivityCommsBottomSheetFragment = (ExclusivityCommsBottomSheetFragment) obj;
                exclusivityCommsBottomSheetFragment.getClass();
                return new f0(w1Var, j1Var, v2Var, exclusivityCommsBottomSheetFragment);
            case 1:
                ((GroupOrderInteractionFragment) obj).getClass();
                return new s(w1Var, j1Var, v2Var, 15);
            case 2:
                ((MenuBadgeInfoBottomSheetFragment) obj).getClass();
                return new s(w1Var, j1Var, v2Var, 16);
            case 3:
                ((MenuV4CouponCardBottomSheetFragment) obj).getClass();
                return new o3(w1Var, j1Var, v2Var, 21);
            case 4:
                ((MenuComboPdpFragment) obj).getClass();
                return new f0(w1Var, j1Var, v2Var);
            case 5:
                MenuFasterOutletNudgeFragment menuFasterOutletNudgeFragment = (MenuFasterOutletNudgeFragment) obj;
                menuFasterOutletNudgeFragment.getClass();
                return new f0(w1Var, j1Var, v2Var, menuFasterOutletNudgeFragment);
            case 6:
                MenuOutletSelectorFragment menuOutletSelectorFragment = (MenuOutletSelectorFragment) obj;
                menuOutletSelectorFragment.getClass();
                return new w(w1Var, j1Var, v2Var, menuOutletSelectorFragment);
            case 7:
                ((PocketHeroOfferPopUpFragment) obj).getClass();
                return new o3(w1Var, j1Var, v2Var, 22);
            case 8:
                ((ProgressiveProfilingMenuBottomSheetFragment) obj).getClass();
                return new o3(w1Var, j1Var, v2Var, 23);
            case 9:
                ((TooltipHighlightFragment) obj).getClass();
                return new s(w1Var, j1Var, v2Var, 17);
            default:
                VoiceSearchHalfCardFragment voiceSearchHalfCardFragment = (VoiceSearchHalfCardFragment) obj;
                voiceSearchHalfCardFragment.getClass();
                return new f0(w1Var, j1Var, v2Var, voiceSearchHalfCardFragment);
        }
    }
}
