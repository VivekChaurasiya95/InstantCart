package in.swiggy.android.track.v4.fragment;

import android.content.DialogInterface;
import android.content.res.ColorStateList;
import android.os.Bundle;
import android.view.ContextThemeWrapper;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.RatingBar;
import in.swiggy.android.commonsui.ui.arch.BaseBottomSheetDialogFragment;
import in.swiggy.android.track.databinding.x;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.q;
import org.bouncycastle.crypto.params.SkeinParameters;

/* JADX INFO: loaded from: classes7.dex */
@Metadata(d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0007\u0018\u00002\u000e\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u00030\u0001B\u0007¢\u0006\u0004\b\u0004\u0010\u0005¨\u0006\u0006"}, d2 = {"Lin/swiggy/android/track/v4/fragment/RatingHalfCardFragment;", "Lin/swiggy/android/commonsui/ui/arch/BaseBottomSheetDialogFragment;", "Lin/swiggy/android/track/v4/viewmodels/b;", "Lin/swiggy/android/track/databinding/x;", "<init>", "()V", "track"}, k = 1, mv = {2, 2, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
public final class RatingHalfCardFragment extends BaseBottomSheetDialogFragment<in.swiggy.android.track.v4.viewmodels.b, x> {
    public static final /* synthetic */ int c2 = 0;
    public in.swiggy.android.track.v4.repository.e Z1;
    public in.swiggy.android.track.v4.service.d a2;
    public boolean b2;

    public RatingHalfCardFragment() {
        super(in.swiggy.android.track.k.rating_half_card, q.a(in.swiggy.android.track.v4.viewmodels.b.class));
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
        in.swiggy.android.track.v4.viewmodels.b bVar = (in.swiggy.android.track.v4.viewmodels.b) E1();
        in.swiggy.android.analytics.interfaces.a aVar = bVar.f67459e;
        if (aVar == null) {
            Intrinsics.l("swiggyEventHandler");
            throw null;
        }
        String str = bVar.f67460f;
        if (str == null) {
            Intrinsics.l("screenName");
            throw null;
        }
        String str2 = bVar.f67458d.f66964a;
        in.swiggy.android.tejas.commons.feature.listing.analytics.helpers.a aVar2 = in.swiggy.android.tejas.commons.feature.listing.analytics.helpers.a.INSTANCE;
        String str3 = (String) bVar.f67462h.getValue(bVar, in.swiggy.android.track.v4.viewmodels.b.o[1]);
        if (str3 == null) {
            str3 = "-";
        }
        aVar.d(aVar.s(str, "click-rating-halfcard-dismiss", str2, 9999, "-", in.swiggy.android.tejas.commons.feature.listing.analytics.helpers.a.f(aVar2, str3, null, 2)));
        in.swiggy.android.dodineoutwidgets.di.a.L(this);
    }

    @Override // in.swiggy.android.commonsui.ui.arch.BaseBottomSheetDialogFragment, in.swiggy.android.dls.bottomhalfcards.DlsBottomHalfCard, androidx.fragment.app.Fragment
    public final void onViewCreated(View view, Bundle bundle) {
        view.getClass();
        super.onViewCreated(view, bundle);
        ((x) D1()).w.setLayerType(1, null);
        ((x) D1()).w.setProgressTintList(ColorStateList.valueOf(requireContext().getColor(in.swiggy.dls.componentkit.d.rating_fill_color)));
        ((x) D1()).w.setOnRatingBarChangeListener(new RatingBar.OnRatingBarChangeListener() { // from class: in.swiggy.android.track.v4.fragment.b
            @Override // android.widget.RatingBar.OnRatingBarChangeListener
            public final void onRatingChanged(RatingBar ratingBar, float f2, boolean z) {
                if (!z) {
                    int i2 = RatingHalfCardFragment.c2;
                    return;
                }
                RatingHalfCardFragment ratingHalfCardFragment = this.f66829a;
                if (ratingHalfCardFragment.b2) {
                    return;
                }
                ratingHalfCardFragment.b2 = true;
                ((x) ratingHalfCardFragment.D1()).w.post(new in.swiggy.android.instamartcommons.fragments.splitPageOverlay.c(ratingHalfCardFragment, f2, 1));
            }
        });
        ((in.swiggy.android.track.v4.viewmodels.b) E1()).n.observe(getViewLifecycleOwner(), new in.swiggy.android.imOverlay.ui.c(13, new in.swiggy.android.swiggylynx.webchromeclient.a(this, 15)));
    }

    @Override // in.swiggy.android.dls.bottomhalfcards.DlsBottomHalfCard
    public final Integer x1() {
        return Integer.valueOf(in.swiggy.android.track.g.background_secondary_light);
    }
}
