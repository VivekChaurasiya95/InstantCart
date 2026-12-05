package in.swiggy.android.dagger;

import com.google.mlkit.genai.common.GenAiException;
import in.swiggy.android.activities.HomeActivity;
import in.swiggy.android.activities.IMLauncherActivity;
import in.swiggy.android.activities.InstamartProductDescriptionActivity;
import in.swiggy.android.activities.MultiChatActivity;
import in.swiggy.android.activities.PrintActivity;
import in.swiggy.android.activities.QuickOverlayActivity;
import in.swiggy.android.commonsui.ui.view.fullscreenvideo.FullScreenVideoActivityV2;
import in.swiggy.android.compose.screen.host.InstamartPrintComposeHostActivity;
import in.swiggy.android.customisationsheets.sheets.ui.IndividualItemsBottomSheet;
import in.swiggy.android.docamerapaybill.activities.PayBillDineoutActivity;
import in.swiggy.android.feature.address.smartNudges.latLngCorrection.LatLngCorrectionActivity;
import in.swiggy.android.feature.fullscreenvideo.FullScreenVideoActivity;
import in.swiggy.android.feature.landing.LandingCollectionListingActivity;
import in.swiggy.android.feature.rating.ui.InstamartRatingActivity;
import in.swiggy.android.imOverlay.multivariant.MultiVariantItemImageHalfCard;
import in.swiggy.android.imOverlay.ui.MiniOverlayWrapperActivity;
import in.swiggy.android.imPdp.views.IMPdpActivity;
import in.swiggy.android.instamartcommons.blockingloader.ImBlockingLoaderActivity;
import in.swiggy.android.instamartcommons.imReels.activity.ImReelsActivity;
import in.swiggy.android.irctc.activity.IrctcActivity;
import in.swiggy.android.menupage.MenuV2Activity;
import in.swiggy.android.menupage.receiver.MenuSharedReceiver;
import in.swiggy.android.nux.login.LoginActivity;
import in.swiggy.android.nux.login.LoginActivityV2;
import in.swiggy.android.nux.loginlimit.LoginLimitErrorActivity;
import in.swiggy.android.orderdetails.activities.OrderDetailsActivity;
import in.swiggy.android.print.PrintDocumentActivity;
import in.swiggy.android.ratingpage.RatingActivity;
import in.swiggy.android.swiggylynx.ui.LynxActivity;
import in.swiggy.android.swiggylynx.ui.LynxActivityTransparent;
import org.bouncycastle.crypto.params.Argon2Parameters;

/* JADX INFO: loaded from: classes.dex */
public final class q2 implements dagger.android.a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f40189a;
    public final w1 b;

    public /* synthetic */ q2(w1 w1Var, int i2) {
        this.f40189a = i2;
        this.b = w1Var;
    }

    @Override // dagger.android.a
    public final dagger.android.b a(Object obj) {
        int i2 = this.f40189a;
        int i3 = 7;
        w1 w1Var = this.b;
        switch (i2) {
            case 0:
                ((FullScreenVideoActivity) obj).getClass();
                return new c1(w1Var, 17);
            case 1:
                FullScreenVideoActivityV2 fullScreenVideoActivityV2 = (FullScreenVideoActivityV2) obj;
                fullScreenVideoActivityV2.getClass();
                return new f0(w1Var, fullScreenVideoActivityV2);
            case 2:
                HomeActivity homeActivity = (HomeActivity) obj;
                homeActivity.getClass();
                return new m3(w1Var, new com.moengage.core.internal.repository.e(), homeActivity);
            case 3:
                ((IMLauncherActivity) obj).getClass();
                return new l1(w1Var, 3);
            case 4:
                IMPdpActivity iMPdpActivity = (IMPdpActivity) obj;
                iMPdpActivity.getClass();
                return new s3(w1Var, new com.moengage.core.internal.repository.e(), iMPdpActivity);
            case 5:
                ((ImBlockingLoaderActivity) obj).getClass();
                return new o3(w1Var, 6);
            case 6:
                ImReelsActivity imReelsActivity = (ImReelsActivity) obj;
                imReelsActivity.getClass();
                return new w3(w1Var, new com.moengage.core.internal.repository.e(), imReelsActivity);
            case 7:
                ((IndividualItemsBottomSheet) obj).getClass();
                return new s(w1Var, 12);
            case 8:
                InstamartPrintComposeHostActivity instamartPrintComposeHostActivity = (InstamartPrintComposeHostActivity) obj;
                instamartPrintComposeHostActivity.getClass();
                return new y3(w1Var, instamartPrintComposeHostActivity);
            case 9:
                ((InstamartProductDescriptionActivity) obj).getClass();
                return new a0(w1Var, 15);
            case 10:
                InstamartRatingActivity instamartRatingActivity = (InstamartRatingActivity) obj;
                instamartRatingActivity.getClass();
                return new q(w1Var, instamartRatingActivity);
            case 11:
                IrctcActivity irctcActivity = (IrctcActivity) obj;
                irctcActivity.getClass();
                return new z3(w1Var, new com.moengage.core.internal.repository.e(), irctcActivity);
            case 12:
                LandingCollectionListingActivity landingCollectionListingActivity = (LandingCollectionListingActivity) obj;
                landingCollectionListingActivity.getClass();
                return new z3(w1Var, new com.moengage.core.internal.repository.e(), landingCollectionListingActivity);
            case 13:
                LatLngCorrectionActivity latLngCorrectionActivity = (LatLngCorrectionActivity) obj;
                latLngCorrectionActivity.getClass();
                return new a0(w1Var, latLngCorrectionActivity);
            case 14:
                ((LoginActivity) obj).getClass();
                return new l(w1Var, 7);
            case 15:
                ((LoginActivityV2) obj).getClass();
                return new e4(w1Var);
            case 16:
                ((LoginLimitErrorActivity) obj).getClass();
                return new o3(w1Var, 20);
            case 17:
                ((LynxActivity) obj).getClass();
                return new y3(w1Var, 1);
            case 18:
                ((LynxActivityTransparent) obj).getClass();
                return new y3(w1Var, 2);
            case Argon2Parameters.ARGON2_VERSION_13 /* 19 */:
                ((MenuSharedReceiver) obj).getClass();
                return new y(w1Var, i3);
            case 20:
                MenuV2Activity menuV2Activity = (MenuV2Activity) obj;
                menuV2Activity.getClass();
                return new n4(w1Var, new com.moengage.core.internal.repository.e(), menuV2Activity);
            case 21:
                MiniOverlayWrapperActivity miniOverlayWrapperActivity = (MiniOverlayWrapperActivity) obj;
                miniOverlayWrapperActivity.getClass();
                return new w3(w1Var, miniOverlayWrapperActivity);
            case 22:
                ((MultiChatActivity) obj).getClass();
                return new k4(w1Var, 2);
            case 23:
                ((MultiVariantItemImageHalfCard) obj).getClass();
                return new s(w1Var, 22);
            case 24:
                ((OrderDetailsActivity) obj).getClass();
                return new a0(w1Var, 19);
            case 25:
                ((PayBillDineoutActivity) obj).getClass();
                return new f0(w1Var, 28);
            case 26:
                PrintActivity printActivity = (PrintActivity) obj;
                printActivity.getClass();
                return new s0(w1Var, printActivity);
            case GenAiException.ErrorCode.PER_APP_BATTERY_USE_QUOTA_EXCEEDED /* 27 */:
                PrintDocumentActivity printDocumentActivity = (PrintDocumentActivity) obj;
                printDocumentActivity.getClass();
                return new l(w1Var, printDocumentActivity);
            case 28:
                QuickOverlayActivity quickOverlayActivity = (QuickOverlayActivity) obj;
                quickOverlayActivity.getClass();
                return new y4(w1Var, quickOverlayActivity);
            default:
                ((RatingActivity) obj).getClass();
                return new y(w1Var, 8);
        }
    }
}
