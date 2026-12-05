package in.swiggy.android.searchresults.instamart.ui;

import android.os.Bundle;
import android.view.View;
import androidx.lifecycle.ViewModelKt;
import in.swiggy.android.commonapp.navigator.a;
import in.swiggy.android.commonsui.ui.arch.BaseBottomSheetDialogFragment;
import in.swiggy.android.food.databinding.i;
import in.swiggy.android.mxn.feature.dineout.entityTile.ui.f;
import in.swiggy.android.searchresults.instamartfeedback.d;
import kotlin.Metadata;
import kotlin.jvm.internal.MutablePropertyReference1Impl;
import kotlin.jvm.internal.q;
import kotlin.reflect.k;
import kotlinx.coroutines.n;
import org.bouncycastle.crypto.params.SkeinParameters;

/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\u0018\u00002\u000e\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u00030\u0001:\u0001\u0006B\u0007¢\u0006\u0004\b\u0004\u0010\u0005¨\u0006\u0007"}, d2 = {"Lin/swiggy/android/searchresults/instamart/ui/IMFeedbackFragment;", "Lin/swiggy/android/commonsui/ui/arch/BaseBottomSheetDialogFragment;", "Lin/swiggy/android/searchresults/instamartfeedback/d;", "Lin/swiggy/android/food/databinding/i;", "<init>", "()V", "in/swiggy/android/mxn/feature/dineout/entityTile/ui/f", "searchresults"}, k = 1, mv = {2, 2, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
public final class IMFeedbackFragment extends BaseBottomSheetDialogFragment<d, i> {
    public static final f a2;
    public static final /* synthetic */ k[] b2;
    public static final String c2;
    public final a Z1;

    static {
        MutablePropertyReference1Impl mutablePropertyReference1Impl = new MutablePropertyReference1Impl(IMFeedbackFragment.class, "bundle", "getBundle()Landroid/os/Bundle;", 0);
        q.f87457a.getClass();
        b2 = new k[]{mutablePropertyReference1Impl};
        a2 = new f(5);
        c2 = "IMFeedbackFragment";
    }

    public IMFeedbackFragment() {
        super(in.swiggy.android.searchresults.k.im_feedback_halfcard, q.a(d.class));
        this.Z1 = in.swiggy.android.instamart_widgets.di.a.g(this);
    }

    @Override // in.swiggy.android.commonsui.ui.arch.BaseBottomSheetDialogFragment, in.swiggy.android.dls.bottomhalfcards.DlsBottomHalfCard, androidx.fragment.app.Fragment
    public final void onViewCreated(View view, Bundle bundle) {
        view.getClass();
        super.onViewCreated(view, bundle);
        n.w(ViewModelKt.getViewModelScope(E1()), com.google.android.gms.internal.mlkit_genai_prompt.a.q(in.swiggy.android.commons.utils.f.c()), null, new IMFeedbackFragment$onViewCreated$$inlined$launch$1(null, this), 2);
    }
}
