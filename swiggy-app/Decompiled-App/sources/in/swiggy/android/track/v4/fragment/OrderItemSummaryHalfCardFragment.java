package in.swiggy.android.track.v4.fragment;

import android.content.DialogInterface;
import android.os.Bundle;
import android.view.ContextThemeWrapper;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import in.swiggy.android.commonsui.ui.arch.BaseBottomSheetDialogFragment;
import in.swiggy.android.track.databinding.v;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.q;
import org.bouncycastle.crypto.params.SkeinParameters;

/* JADX INFO: loaded from: classes7.dex */
@Metadata(d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0007\u0018\u00002\u000e\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u00030\u0001B\u0007¢\u0006\u0004\b\u0004\u0010\u0005¨\u0006\u0006"}, d2 = {"Lin/swiggy/android/track/v4/fragment/OrderItemSummaryHalfCardFragment;", "Lin/swiggy/android/commonsui/ui/arch/BaseBottomSheetDialogFragment;", "Lin/swiggy/android/track/v4/viewmodels/a;", "Lin/swiggy/android/track/databinding/v;", "<init>", "()V", "track"}, k = 1, mv = {2, 2, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
public final class OrderItemSummaryHalfCardFragment extends BaseBottomSheetDialogFragment<in.swiggy.android.track.v4.viewmodels.a, v> {
    public static final /* synthetic */ int a2 = 0;
    public in.swiggy.android.track.v4.repository.e Z1;

    public OrderItemSummaryHalfCardFragment() {
        super(in.swiggy.android.track.k.order_item_summary_half_card, q.a(in.swiggy.android.track.v4.viewmodels.a.class));
    }

    @Override // in.swiggy.android.dls.bottomhalfcards.DlsBottomHalfCard, androidx.fragment.app.Fragment
    public final View onCreateView(LayoutInflater layoutInflater, ViewGroup viewGroup, Bundle bundle) {
        layoutInflater.getClass();
        in.swiggy.android.track.v4.repository.e eVar = this.Z1;
        if (eVar == null) {
            Intrinsics.l("trackOrderIdRepository");
            throw null;
        }
        LayoutInflater layoutInflaterCloneInContext = layoutInflater.cloneInContext(new ContextThemeWrapper(getActivity(), androidx.camera.core.impl.utils.executor.i.T(eVar.b, null)));
        layoutInflaterCloneInContext.getClass();
        return super.onCreateView(layoutInflaterCloneInContext, viewGroup, bundle);
    }

    @Override // in.swiggy.android.dls.bottomhalfcards.DlsBottomHalfCard, androidx.fragment.app.DialogFragment, android.content.DialogInterface.OnDismissListener
    public final void onDismiss(DialogInterface dialogInterface) {
        dialogInterface.getClass();
        super.onDismiss(dialogInterface);
        in.swiggy.android.dodineoutwidgets.di.a.L(this);
        in.swiggy.android.track.v4.viewmodels.a aVar = (in.swiggy.android.track.v4.viewmodels.a) E1();
        in.swiggy.android.analytics.interfaces.a aVar2 = aVar.f67454i;
        if (aVar2 == null) {
            Intrinsics.l("swiggyEventHandler");
            throw null;
        }
        String str = aVar.f67453h;
        if (str != null) {
            aVar2.d(aVar2.s(str, "click-item-half-card", aVar.f67450e.f66964a, 9999, in.swiggy.android.feature.egregiouscart.d.f("{}", in.swiggy.android.tejas.commons.feature.listing.analytics.helpers.a.ACTION_TYPE, "Close"), in.swiggy.android.tejas.commons.feature.listing.analytics.helpers.a.f(in.swiggy.android.tejas.commons.feature.listing.analytics.helpers.a.INSTANCE, "-", null, 2)));
        } else {
            Intrinsics.l("screenName");
            throw null;
        }
    }

    @Override // in.swiggy.android.commonsui.ui.arch.BaseBottomSheetDialogFragment, in.swiggy.android.dls.bottomhalfcards.DlsBottomHalfCard, androidx.fragment.app.Fragment
    public final void onViewCreated(View view, Bundle bundle) {
        view.getClass();
        super.onViewCreated(view, bundle);
        ((in.swiggy.android.track.v4.viewmodels.a) E1()).f67455j.f(Integer.valueOf(this.P ? 4 : 0));
        ((v) D1()).w.setOnClickListener(new a(this, 0));
    }

    @Override // in.swiggy.android.dls.bottomhalfcards.DlsBottomHalfCard
    public final Integer x1() {
        return Integer.valueOf(in.swiggy.android.track.g.background_secondary_light);
    }
}
