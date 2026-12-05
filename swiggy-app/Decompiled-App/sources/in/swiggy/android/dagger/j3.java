package in.swiggy.android.dagger;

import in.swiggy.android.discovery.fragment.HomeDiscoveryFragment;
import in.swiggy.android.discovery.sheets.LiteModeHalfCardFragment;
import in.swiggy.android.dish.customisation.fragments.SingleStepCustomizationFragment;
import in.swiggy.android.dovoucher.fragments.VoucherDetailCardFragment;
import in.swiggy.android.feature.address.smartNudges.SmartNudgeLoudFragment;
import in.swiggy.android.feature.kycDownloader.KycDownloaderBottomSheetFragment;
import in.swiggy.android.feature.rating.ui.RatingBottomSheetDialogFragment;
import in.swiggy.android.feature.voiceSearch.VoiceSearchHalfCardFragment;
import in.swiggy.android.fragments.DeleteVDConfirmationDialogFragment;
import in.swiggy.android.fragments.DirectionsToReachBottomDialogFragment;
import in.swiggy.android.fragments.OFOEntryPointBottomDialogFragment;
import in.swiggy.android.fragments.SaveRecipientDetailsBottomDialogFragment;
import in.swiggy.android.fragments.SplashGenericFragment;
import in.swiggy.android.fragments.locationgps.LocationGPSHalfcardFragment;
import in.swiggy.android.fragments.scenesOnboarding.ScenesOnboardingDialogFragment;
import in.swiggy.android.imshoppinglist.fragments.ShoppingListHalfCardFragment;
import in.swiggy.android.mxn.feature.instamart.TooltipHighlightFragment;
import in.swiggy.android.reels.fragment.ReelsFragment;
import in.swiggy.android.splashold.fragment.SplashLocationFragment;
import in.swiggy.android.splashrevamped.fragment.SplashLocationFragmentRevamped;
import in.swiggy.android.swiggylynx.ui.fragment.LynxFragment;
import org.bouncycastle.crypto.params.Argon2Parameters;

/* JADX INFO: loaded from: classes.dex */
public final class j3 implements dagger.android.a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f39797a;
    public final w1 b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final m3 f39798c;

    public /* synthetic */ j3(w1 w1Var, m3 m3Var, int i2) {
        this.f39797a = i2;
        this.b = w1Var;
        this.f39798c = m3Var;
    }

    @Override // dagger.android.a
    public final dagger.android.b a(Object obj) {
        int i2 = this.f39797a;
        int i3 = 3;
        int i4 = 5;
        m3 m3Var = this.f39798c;
        w1 w1Var = this.b;
        switch (i2) {
            case 0:
                ScenesOnboardingDialogFragment scenesOnboardingDialogFragment = (ScenesOnboardingDialogFragment) obj;
                scenesOnboardingDialogFragment.getClass();
                return new k3(w1Var, m3Var, scenesOnboardingDialogFragment);
            case 1:
                ((SingleStepCustomizationFragment) obj).getClass();
                return new c1(w1Var, m3Var, 27);
            case 2:
                ((TooltipHighlightFragment) obj).getClass();
                return new s(w1Var, m3Var, 8);
            case 3:
                VoiceSearchHalfCardFragment voiceSearchHalfCardFragment = (VoiceSearchHalfCardFragment) obj;
                voiceSearchHalfCardFragment.getClass();
                return new f0(w1Var, m3Var, voiceSearchHalfCardFragment);
            case 4:
                VoucherDetailCardFragment voucherDetailCardFragment = (VoucherDetailCardFragment) obj;
                voucherDetailCardFragment.getClass();
                return new q(w1Var, m3Var, voucherDetailCardFragment);
            case 5:
                HomeDiscoveryFragment homeDiscoveryFragment = (HomeDiscoveryFragment) obj;
                homeDiscoveryFragment.getClass();
                return new e3(w1Var, m3Var, homeDiscoveryFragment);
            case 6:
                ((KycDownloaderBottomSheetFragment) obj).getClass();
                return new o3(w1Var, m3Var, 10);
            case 7:
                ((LynxFragment) obj).getClass();
                return new o3(w1Var, m3Var, 17);
            case 8:
                ((LiteModeHalfCardFragment) obj).getClass();
                return new o3(w1Var, m3Var, 19);
            case 9:
                ((LocationGPSHalfcardFragment) obj).getClass();
                return new s(w1Var, m3Var, 14);
            case 10:
                ((OFOEntryPointBottomDialogFragment) obj).getClass();
                return new o2(w1Var, m3Var, 2);
            case 11:
                ReelsFragment reelsFragment = (ReelsFragment) obj;
                reelsFragment.getClass();
                return new q0(w1Var, m3Var, reelsFragment);
            case 12:
                ((RatingBottomSheetDialogFragment) obj).getClass();
                return new a0(w1Var, m3Var, 21);
            case 13:
                ((DirectionsToReachBottomDialogFragment) obj).getClass();
                return new o2(w1Var, m3Var, i3);
            case 14:
                ((DeleteVDConfirmationDialogFragment) obj).getClass();
                return new o2(w1Var, m3Var, 4);
            case 15:
                ((SaveRecipientDetailsBottomDialogFragment) obj).getClass();
                return new o2(w1Var, m3Var, i4);
            case 16:
                ((ShoppingListHalfCardFragment) obj).getClass();
                return new m5(w1Var, m3Var, 3);
            case 17:
                ((SmartNudgeLoudFragment) obj).getClass();
                return new m5(w1Var, m3Var, 5);
            case 18:
                ((SplashGenericFragment) obj).getClass();
                return new c5(w1Var, m3Var, 7);
            case Argon2Parameters.ARGON2_VERSION_13 /* 19 */:
                ((SplashLocationFragmentRevamped) obj).getClass();
                return new c5(w1Var, m3Var, 8);
            default:
                ((SplashLocationFragment) obj).getClass();
                return new c5(w1Var, m3Var, 9);
        }
    }
}
