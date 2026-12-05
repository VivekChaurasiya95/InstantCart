package in.swiggy.android.referral.faq;

import android.os.Bundle;
import android.view.View;
import androidx.compose.ui.platform.ComposeView;
import in.swiggy.android.commonsui.ui.arch.BaseBottomSheetDialogFragment;
import in.swiggy.android.crosspollination.feature.productexpiryalert.analytics.b;
import in.swiggy.android.referral.databinding.c;
import in.swiggy.android.referral.e;
import in.swiggy.android.referral.f;
import in.swiggy.android.tejas.commons.oldapi.models.listing.cards.CTAData;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.MutablePropertyReference1Impl;
import kotlin.jvm.internal.q;
import kotlin.reflect.k;
import org.bouncycastle.crypto.params.SkeinParameters;

/* JADX INFO: loaded from: classes6.dex */
@Metadata(d1 = {"\u0000\u001c\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\b\u0007\u0018\u00002\u000e\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u00030\u0001:\u0001\u0006B\u0007¢\u0006\u0004\b\u0004\u0010\u0005¨\u0006\t²\u0006\u000e\u0010\b\u001a\u0004\u0018\u00010\u00078\nX\u008a\u0084\u0002"}, d2 = {"Lin/swiggy/android/referral/faq/FaqBottomSheetFragment;", "Lin/swiggy/android/commonsui/ui/arch/BaseBottomSheetDialogFragment;", "Lin/swiggy/android/referral/faq/a;", "Lin/swiggy/android/referral/databinding/c;", "<init>", "()V", "in/swiggy/android/mxn/feature/floatingwidget/view/a", "Lin/swiggy/android/composer/feature/referral/data/w;", "faqState", CTAData.TYPE_REFERRAL}, k = 1, mv = {2, 2, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
public final class FaqBottomSheetFragment extends BaseBottomSheetDialogFragment<a, c> {
    public static final in.swiggy.android.mxn.feature.floatingwidget.view.a c2;
    public static final /* synthetic */ k[] d2;
    public a Z1;
    public in.swiggy.android.analytics.interfaces.a a2;
    public final in.swiggy.android.commonapp.navigator.a b2;

    static {
        MutablePropertyReference1Impl mutablePropertyReference1Impl = new MutablePropertyReference1Impl(FaqBottomSheetFragment.class, "referralFaqModel", "getReferralFaqModel()Lin/swiggy/android/referral/faq/ReferralFaqModel;", 0);
        q.f87457a.getClass();
        d2 = new k[]{mutablePropertyReference1Impl};
        c2 = new in.swiggy.android.mxn.feature.floatingwidget.view.a(3);
    }

    public FaqBottomSheetFragment() {
        super(f.faq_bottom_sheet, q.a(a.class));
        this.b2 = new in.swiggy.android.commonapp.navigator.a(28);
    }

    @Override // in.swiggy.android.commonsui.ui.arch.BaseBottomSheetDialogFragment, in.swiggy.android.dls.bottomhalfcards.DlsBottomHalfCard, androidx.fragment.app.Fragment
    public final void onViewCreated(View view, Bundle bundle) {
        view.getClass();
        super.onViewCreated(view, bundle);
        a aVar = this.Z1;
        if (aVar == null) {
            Intrinsics.l("faqViewModel");
            throw null;
        }
        aVar.f57508a = getArguments();
        a aVar2 = this.Z1;
        if (aVar2 == null) {
            Intrinsics.l("faqViewModel");
            throw null;
        }
        in.swiggy.android.analytics.interfaces.a aVar3 = this.a2;
        if (aVar3 == null) {
            Intrinsics.l("mSwiggyEventHandler");
            throw null;
        }
        b bVar = aVar2.f62602d;
        bVar.getClass();
        bVar.f39164a = aVar3;
        a aVar4 = this.Z1;
        if (aVar4 == null) {
            Intrinsics.l("faqViewModel");
            throw null;
        }
        aVar4.init();
        ((ComposeView) view.findViewById(e.composeView)).setContent(new androidx.compose.runtime.internal.f(new in.swiggy.android.mvvm.viewmodels.address.e(this, 12), true, 1451820756));
    }
}
