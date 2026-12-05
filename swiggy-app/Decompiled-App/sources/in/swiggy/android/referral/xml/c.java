package in.swiggy.android.referral.xml;

import android.os.Bundle;
import androidx.lifecycle.LifecycleOwnerKt;
import com.facebook.appevents.iap.t;
import in.juspay.hypersdk.core.PaymentConstants;
import in.swiggy.android.referral.faq.FaqBottomSheetFragment;
import in.swiggy.android.referral.faq.ReferralFaqModel;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes6.dex */
public final /* synthetic */ class c implements Function0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f62683a;
    public final /* synthetic */ ReferralXMLActivity b;

    public /* synthetic */ c(ReferralXMLActivity referralXMLActivity, int i2) {
        this.f62683a = i2;
        this.b = referralXMLActivity;
    }

    @Override // kotlin.jvm.functions.Function0
    public final Object invoke() {
        String string;
        int i2 = this.f62683a;
        FaqBottomSheetFragment faqBottomSheetFragmentM = null;
        ReferralXMLActivity referralXMLActivity = this.b;
        switch (i2) {
            case 0:
                int i3 = ReferralXMLActivity.F;
                ReferralXMLActivity referralXMLActivity2 = this.b;
                return t.s(LifecycleOwnerKt.getLifecycleScope(referralXMLActivity2), new ReferralXMLActivity$openShareDialogDebounced$2$1(1, referralXMLActivity2, ReferralXMLActivity.class, "openShareDialogWithIntent", "openShareDialogWithIntent(Ljava/lang/String;)V", 0));
            case 1:
                int i4 = ReferralXMLActivity.F;
                referralXMLActivity.finish();
                return Unit.f87273a;
            case 2:
                int i5 = ReferralXMLActivity.F;
                referralXMLActivity.finish();
                return Unit.f87273a;
            case 3:
                in.swiggy.android.commons.utils.contextservice.c cVar = referralXMLActivity.f62678m;
                if (cVar != null) {
                    return ((in.swiggy.android.commons.utils.contextservice.b) cVar).u().z();
                }
                Intrinsics.l("contextService");
                throw null;
            case 4:
                int i6 = ReferralXMLActivity.F;
                Bundle extras = referralXMLActivity.getIntent().getExtras();
                return (extras == null || (string = extras.getString(PaymentConstants.URL)) == null) ? "" : string;
            case 5:
                int i7 = ReferralXMLActivity.F;
                referralXMLActivity.finish();
                return Unit.f87273a;
            case 6:
                int i8 = ReferralXMLActivity.F;
                referralXMLActivity.C0().X3();
                ReferralFaqModel referralFaqModel = referralXMLActivity.C0().w;
                if (referralFaqModel != null) {
                    FaqBottomSheetFragment.c2.getClass();
                    faqBottomSheetFragmentM = in.swiggy.android.mxn.feature.floatingwidget.view.a.m(referralFaqModel);
                }
                if (faqBottomSheetFragmentM != null) {
                    in.swiggy.android.dodineoutwidgets.di.a.M(faqBottomSheetFragmentM, referralXMLActivity.getSupportFragmentManager(), "FaqBottomSheetFragment", false);
                }
                return Unit.f87273a;
            case 7:
                int i9 = ReferralXMLActivity.F;
                referralXMLActivity.C0().Y3();
                return Unit.f87273a;
            default:
                return referralXMLActivity.x;
        }
    }
}
