package in.swiggy.android.referral;

import android.os.Bundle;
import androidx.compose.runtime.w2;
import in.juspay.hypersdk.core.PaymentConstants;
import in.swiggy.android.referral.faq.FaqBottomSheetFragment;
import in.swiggy.android.referral.faq.ReferralFaqModel;
import java.util.List;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes6.dex */
public final /* synthetic */ class h implements Function0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f62608a;
    public final /* synthetic */ ReferralActivity b;

    public /* synthetic */ h(ReferralActivity referralActivity, int i2) {
        this.f62608a = i2;
        this.b = referralActivity;
    }

    @Override // kotlin.jvm.functions.Function0
    public final Object invoke() {
        String string;
        int i2 = this.f62608a;
        FaqBottomSheetFragment faqBottomSheetFragmentM = null;
        ReferralActivity referralActivity = this.b;
        switch (i2) {
            case 0:
                in.swiggy.android.commons.utils.contextservice.c cVar = referralActivity.n;
                if (cVar != null) {
                    return ((in.swiggy.android.commons.utils.contextservice.b) cVar).u().z();
                }
                Intrinsics.l("contextService");
                throw null;
            case 1:
                referralActivity.x = true;
                in.swiggy.android.permission.b bVar = referralActivity.w;
                if (referralActivity.f62520l == null) {
                    Intrinsics.l("buildConfigDataProvider");
                    throw null;
                }
                bVar.getClass();
                referralActivity.f62519k.c(referralActivity, bVar);
                if (!bVar.a()) {
                    referralActivity.C0().u4();
                }
                return Unit.f87273a;
            case 2:
                referralActivity.B.invoke(Boolean.FALSE);
                return Unit.f87273a;
            case 3:
                int i3 = ReferralActivity.I;
                referralActivity.C0().X3();
                ReferralFaqModel referralFaqModel = referralActivity.C0().w;
                if (referralFaqModel != null) {
                    FaqBottomSheetFragment.c2.getClass();
                    faqBottomSheetFragmentM = in.swiggy.android.mxn.feature.floatingwidget.view.a.m(referralFaqModel);
                }
                if (faqBottomSheetFragmentM != null) {
                    in.swiggy.android.dodineoutwidgets.di.a.M(faqBottomSheetFragmentM, referralActivity.getSupportFragmentManager(), "FaqBottomSheetFragment", false);
                }
                return Unit.f87273a;
            case 4:
                int i4 = ReferralActivity.I;
                referralActivity.C0().Y3();
                return Unit.f87273a;
            case 5:
                int i5 = ReferralActivity.I;
                referralActivity.finish();
                return Unit.f87273a;
            case 6:
                int i6 = ReferralActivity.I;
                Bundle extras = referralActivity.getIntent().getExtras();
                return (extras == null || (string = extras.getString(PaymentConstants.URL)) == null) ? "" : string;
            default:
                int i7 = ReferralActivity.I;
                a0 a0VarC0 = referralActivity.C0();
                o oVar = a0VarC0.b;
                oVar.f62639f = 0;
                oVar.f62640g = 0;
                oVar.f62637d.clear();
                List list = oVar.f62636c;
                oVar.f62638e = list != null ? list.size() / 50 : 0;
                ((w2) a0VarC0.f62573g).setValue(in.swiggy.android.composer.feature.referral.data.d.f38179a);
                a0VarC0.w4();
                return Unit.f87273a;
        }
    }
}
