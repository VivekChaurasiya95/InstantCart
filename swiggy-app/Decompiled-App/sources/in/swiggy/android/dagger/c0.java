package in.swiggy.android.dagger;

import in.swiggy.android.feature.kycDownloader.KycDownloaderBottomSheetFragment;
import in.swiggy.android.feature.voiceSearch.VoiceSearchHalfCardFragment;
import in.swiggy.android.fragments.DeleteVDConfirmationDialogFragment;
import in.swiggy.android.fragments.DirectionsToReachBottomDialogFragment;
import in.swiggy.android.fragments.SaveRecipientDetailsBottomDialogFragment;
import in.swiggy.android.track.addressUpdate.TrackAddressHalfCardFragment;
import in.swiggy.android.track.addressUpdate.handlers.AddressChangeDeclineBottomFragment;
import in.swiggy.grouporder.GroupOrderInteractionFragment;

/* JADX INFO: loaded from: classes4.dex */
public final class c0 implements dagger.android.a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f39377a;
    public final w1 b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final y3 f39378c;

    public /* synthetic */ c0(w1 w1Var, y3 y3Var, int i2) {
        this.f39377a = i2;
        this.b = w1Var;
        this.f39378c = y3Var;
    }

    @Override // dagger.android.a
    public final dagger.android.b a(Object obj) {
        int i2 = this.f39377a;
        int i3 = 0;
        y3 y3Var = this.f39378c;
        w1 w1Var = this.b;
        switch (i2) {
            case 0:
                ((AddressChangeDeclineBottomFragment) obj).getClass();
                return new r(w1Var, y3Var, 4, false);
            case 1:
                ((TrackAddressHalfCardFragment) obj).getClass();
                return new r(w1Var, y3Var, 13, false);
            case 2:
                ((KycDownloaderBottomSheetFragment) obj).getClass();
                return new o3(w1Var, y3Var, 8);
            case 3:
                ((GroupOrderInteractionFragment) obj).getClass();
                return new o3(w1Var, y3Var, 12);
            case 4:
                VoiceSearchHalfCardFragment voiceSearchHalfCardFragment = (VoiceSearchHalfCardFragment) obj;
                voiceSearchHalfCardFragment.getClass();
                return new f0(w1Var, y3Var, voiceSearchHalfCardFragment, (byte) 0);
            case 5:
                ((DirectionsToReachBottomDialogFragment) obj).getClass();
                return new p5(w1Var, y3Var, i3);
            case 6:
                ((DeleteVDConfirmationDialogFragment) obj).getClass();
                return new p5(w1Var, y3Var, 1);
            default:
                ((SaveRecipientDetailsBottomDialogFragment) obj).getClass();
                return new p5(w1Var, y3Var, 2);
        }
    }
}
