package in.swiggy.android.dagger;

import in.swiggy.android.feature.menuv2.fragment.MenuItemDetailsBottomSheetFragmentV2;
import in.swiggy.android.feature.voiceSearch.VoiceSearchHalfCardFragment;
import in.swiggy.android.menupage.fragment.MenuFragmentV4;
import in.swiggy.android.menupage.subpages.badgeinfo.fragment.MenuBadgeInfoBottomSheetFragment;
import in.swiggy.android.menupage.subpages.egrigiouscart.EgregiousCartHalfCardFragment;
import in.swiggy.android.menupage.subpages.exclusivitycomms.fragment.ExclusivityCommsBottomSheetFragment;
import in.swiggy.android.menupage.subpages.pockethero.PocketHeroOfferPopUpFragment;
import in.swiggy.android.menupage.subpages.progressiveprofiling.fragment.ProgressiveProfilingMenuBottomSheetFragment;
import in.swiggy.android.mxn.feature.instamart.TooltipHighlightFragment;
import in.swiggy.grouporder.GroupOrderInteractionFragment;

/* JADX INFO: loaded from: classes4.dex */
public final class j2 implements dagger.android.a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f39795a;
    public final w1 b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final n4 f39796c;

    public /* synthetic */ j2(w1 w1Var, n4 n4Var, int i2) {
        this.f39795a = i2;
        this.b = w1Var;
        this.f39796c = n4Var;
    }

    @Override // dagger.android.a
    public final dagger.android.b a(Object obj) {
        int i2 = this.f39795a;
        n4 n4Var = this.f39796c;
        w1 w1Var = this.b;
        switch (i2) {
            case 0:
                ((EgregiousCartHalfCardFragment) obj).getClass();
                return new c1(w1Var, n4Var);
            case 1:
                ((MenuItemDetailsBottomSheetFragmentV2) obj).getClass();
                return new s(w1Var, (dagger.android.b) n4Var, 18);
            case 2:
                ExclusivityCommsBottomSheetFragment exclusivityCommsBottomSheetFragment = (ExclusivityCommsBottomSheetFragment) obj;
                exclusivityCommsBottomSheetFragment.getClass();
                return new f0(w1Var, n4Var, exclusivityCommsBottomSheetFragment);
            case 3:
                ((MenuBadgeInfoBottomSheetFragment) obj).getClass();
                return new s(w1Var, n4Var, 19);
            case 4:
                ((GroupOrderInteractionFragment) obj).getClass();
                return new o3(w1Var, n4Var);
            case 5:
                ((PocketHeroOfferPopUpFragment) obj).getClass();
                return new k4(w1Var, n4Var, 0);
            case 6:
                ((ProgressiveProfilingMenuBottomSheetFragment) obj).getClass();
                return new k4(w1Var, n4Var, 1);
            case 7:
                ((TooltipHighlightFragment) obj).getClass();
                return new s(w1Var, n4Var, 20);
            case 8:
                VoiceSearchHalfCardFragment voiceSearchHalfCardFragment = (VoiceSearchHalfCardFragment) obj;
                voiceSearchHalfCardFragment.getClass();
                return new f0(w1Var, n4Var, voiceSearchHalfCardFragment);
            default:
                MenuFragmentV4 menuFragmentV4 = (MenuFragmentV4) obj;
                menuFragmentV4.getClass();
                return new l4(w1Var, n4Var, menuFragmentV4);
        }
    }
}
