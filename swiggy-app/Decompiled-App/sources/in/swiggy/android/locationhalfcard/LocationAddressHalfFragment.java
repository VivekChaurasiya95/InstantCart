package in.swiggy.android.locationhalfcard;

import android.app.Dialog;
import android.content.Context;
import android.graphics.drawable.Drawable;
import android.graphics.drawable.GradientDrawable;
import android.os.Bundle;
import android.view.ContextThemeWrapper;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.view.Window;
import androidx.lifecycle.LifecycleOwner;
import in.swiggy.android.apputils.d0;
import in.swiggy.android.commonapp.databinding.y1;
import in.swiggy.android.commons.utils.imageutil.BusinessLine;
import in.swiggy.android.commonsui.ui.arch.BaseBottomSheetDialogFragment;
import in.swiggy.android.discovery.services.b0;
import in.swiggy.android.overlay.data.OverlayRemovalState;
import in.swiggy.android.overlay.data.OverlayType;
import in.swiggy.android.screenshotcapture.kit.c0;
import java.io.Serializable;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.q;
import org.bouncycastle.crypto.params.SkeinParameters;

/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0007\u0018\u00002\u000e\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u00030\u0001B\u0007¢\u0006\u0004\b\u0004\u0010\u0005¨\u0006\u0006"}, d2 = {"Lin/swiggy/android/locationhalfcard/LocationAddressHalfFragment;", "Lin/swiggy/android/commonsui/ui/arch/BaseBottomSheetDialogFragment;", "Lin/swiggy/android/locationhalfcard/pageviewmodels/c;", "Lin/swiggy/android/commonapp/databinding/y1;", "<init>", "()V", "commonapp"}, k = 1, mv = {2, 2, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
public final class LocationAddressHalfFragment extends BaseBottomSheetDialogFragment<in.swiggy.android.locationhalfcard.pageviewmodels.c, y1> {
    public in.swiggy.android.overlay.handler.b Z1;
    public in.swiggy.android.commons.utils.a a2;
    public d0 b2;
    public a c2;
    public in.swiggy.android.swiggylocation.utils.locationRefreshUtils.a d2;

    public LocationAddressHalfFragment() {
        super(in.swiggy.android.commonapp.i.fragment_location_half_card, q.a(in.swiggy.android.locationhalfcard.pageviewmodels.c.class));
    }

    @Override // in.swiggy.android.mvvm.aarch.MvvmBottomSheetDialogFragment
    public final void F1() {
        Integer numV;
        Dialog dialog;
        Window window;
        super.F1();
        Context contextRequireContext = requireContext();
        contextRequireContext.getClass();
        if (!com.facebook.appevents.c.E(contextRequireContext) || (numV = b0.V(requireContext().getResources().getDisplayMetrics().widthPixels)) == null || (dialog = getDialog()) == null || (window = dialog.getWindow()) == null) {
            return;
        }
        window.setLayout(numV.intValue(), -1);
    }

    public final boolean L1() {
        in.swiggy.android.commons.utils.a aVar = this.a2;
        if (aVar == null) {
            Intrinsics.l("appBuildDetails");
            throw null;
        }
        if (com.bumptech.glide.d.Z(((in.swiggy.android.dependencyconfig.d) aVar).a())) {
            return true;
        }
        Bundle arguments = getArguments();
        Serializable serializable = arguments != null ? arguments.getSerializable("extra_business_line") : null;
        return (serializable instanceof BusinessLine ? (BusinessLine) serializable : null) == BusinessLine.Dineout;
    }

    @Override // com.google.android.material.bottomsheet.BottomSheetDialogFragment, androidx.fragment.app.DialogFragment
    public final void dismiss() {
        super.dismiss();
        in.swiggy.android.overlay.handler.b bVar = this.Z1;
        if (bVar == null) {
            return;
        }
        if (bVar == null) {
            Intrinsics.l("overlayUseCase");
            throw null;
        }
        in.swiggy.android.overlay.data.g gVar = new in.swiggy.android.overlay.data.g(OverlayType.LOCATION_HALF_CARD, OverlayRemovalState.ALL_SCREENS);
        String str = in.swiggy.android.overlay.handler.b.f61314k;
        bVar.a(gVar, false);
    }

    @Override // in.swiggy.android.commonsui.ui.arch.BaseBottomSheetDialogFragment, in.swiggy.android.mvvm.aarch.MvvmBottomSheetDialogFragment, androidx.fragment.app.DialogFragment, androidx.fragment.app.Fragment
    public final void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        setCancelable(false);
        setStyle(0, in.swiggy.android.dls.q.DlsBottomHalfCardStyle);
    }

    @Override // in.swiggy.android.dls.bottomhalfcards.DlsBottomHalfCard, androidx.fragment.app.Fragment
    public final View onCreateView(LayoutInflater layoutInflater, ViewGroup viewGroup, Bundle bundle) {
        int i2;
        layoutInflater.getClass();
        Bundle arguments = getArguments();
        Serializable serializable = arguments != null ? arguments.getSerializable("extra_business_line") : null;
        BusinessLine businessLine = serializable instanceof BusinessLine ? (BusinessLine) serializable : null;
        if (businessLine == null) {
            businessLine = BusinessLine.Food;
        }
        if (L1()) {
            d0 d0Var = this.b2;
            if (d0Var == null) {
                Intrinsics.l("themeManager");
                throw null;
            }
            i2 = d0Var.b();
        } else {
            in.swiggy.android.commons.utils.a aVar = this.a2;
            if (aVar == null) {
                Intrinsics.l("appBuildDetails");
                throw null;
            }
            i2 = in.swiggy.android.apputils.c.i(8, ((in.swiggy.android.dependencyconfig.d) aVar).a(), businessLine);
        }
        LayoutInflater layoutInflaterCloneInContext = layoutInflater.cloneInContext(new ContextThemeWrapper(getActivity(), i2));
        layoutInflaterCloneInContext.getClass();
        return super.onCreateView(layoutInflaterCloneInContext, viewGroup, bundle);
    }

    @Override // in.swiggy.android.commonsui.ui.arch.BaseBottomSheetDialogFragment, in.swiggy.android.dls.bottomhalfcards.DlsBottomHalfCard, androidx.fragment.app.Fragment
    public final void onViewCreated(View view, Bundle bundle) {
        view.getClass();
        super.onViewCreated(view, bundle);
        if (L1()) {
            Context context = ((y1) D1()).w.getContext();
            context.getClass();
            int iL = in.swiggy.android.widget.instamart.grid.di.a.l(context, in.swiggy.android.dls.f.canvasPrimary);
            Drawable drawableMutate = ((y1) D1()).w.getBackground().mutate();
            GradientDrawable gradientDrawable = drawableMutate instanceof GradientDrawable ? (GradientDrawable) drawableMutate : null;
            if (gradientDrawable != null) {
                gradientDrawable.setColor(iL);
            }
        }
        in.swiggy.android.analytics.mixpanel.b.d(view, "location_half_card");
        c0.b(view);
        a aVar = this.c2;
        if (aVar == null) {
            Intrinsics.l("locationAddressHalfFragmentService");
            throw null;
        }
        in.swiggy.android.swiggylocation.utils.locationRefreshUtils.a aVar2 = this.d2;
        if (aVar2 == null) {
            Intrinsics.l("locationRefreshUtils");
            throw null;
        }
        LifecycleOwner viewLifecycleOwner = getViewLifecycleOwner();
        viewLifecycleOwner.getClass();
        new k(aVar, aVar2, viewLifecycleOwner, this).a(((in.swiggy.android.locationhalfcard.pageviewmodels.c) E1()).X3());
    }

    @Override // in.swiggy.android.dls.bottomhalfcards.DlsBottomHalfCard
    public final boolean w1() {
        return false;
    }

    @Override // in.swiggy.android.dls.bottomhalfcards.DlsBottomHalfCard
    public final Integer x1() {
        return null;
    }
}
