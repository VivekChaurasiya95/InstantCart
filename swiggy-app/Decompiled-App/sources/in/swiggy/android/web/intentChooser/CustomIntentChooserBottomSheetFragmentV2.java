package in.swiggy.android.web.intentChooser;

import android.app.Dialog;
import android.content.Context;
import android.os.Bundle;
import android.view.ContextThemeWrapper;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.view.Window;
import androidx.databinding.h;
import in.swiggy.android.commons.utils.AppType;
import in.swiggy.android.dls.bottomhalfcards.l;
import in.swiggy.android.dls.q;
import in.swiggy.android.mvvm.view.bottomsheet.CustomBottomSheetDialogFragment;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.bouncycastle.crypto.params.SkeinParameters;

/* JADX INFO: loaded from: classes7.dex */
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\u0018\u00002\u00020\u0001:\u0001\u0004B\u0007¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0005"}, d2 = {"Lin/swiggy/android/web/intentChooser/CustomIntentChooserBottomSheetFragmentV2;", "Lin/swiggy/android/mvvm/view/bottomsheet/CustomBottomSheetDialogFragment;", "<init>", "()V", "in/swiggy/android/widget/grid/rxcards/view/di/b", "web"}, k = 1, mv = {2, 2, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
public final class CustomIntentChooserBottomSheetFragmentV2 extends CustomBottomSheetDialogFragment {
    public static final /* synthetic */ int c0 = 0;
    public in.swiggy.android.web.databinding.b W;
    public String X = "";
    public AppType Y = AppType.Swiggy;
    public d Z;

    @Override // androidx.fragment.app.Fragment
    public final View onCreateView(LayoutInflater layoutInflater, ViewGroup viewGroup, Bundle bundle) {
        layoutInflater.getClass();
        int i2 = (com.bumptech.glide.d.c0(this.Y) || Intrinsics.e(this.X, "im_track_v4")) ? q.Theme_Swiggy_Instamart_Light : q.Theme_Swiggy_Storefront_Light;
        in.swiggy.android.web.databinding.b bVar = (in.swiggy.android.web.databinding.b) h.d(layoutInflater.cloneInContext(new ContextThemeWrapper(requireContext(), i2)), in.swiggy.android.web.f.custom_intent_chooser_bottomsheet_v2, viewGroup, false, null);
        this.W = bVar;
        d dVar = this.Z;
        if (dVar == null) {
            dismissAllowingStateLoss();
        } else if (bVar != null) {
            bVar.Z(dVar);
        }
        in.swiggy.android.web.databinding.b bVar2 = this.W;
        if (bVar2 != null) {
            return bVar2.f10142e;
        }
        return null;
    }

    @Override // androidx.fragment.app.Fragment
    public final void onViewCreated(View view, Bundle bundle) {
        view.getClass();
        super.onViewCreated(view, bundle);
        d dVar = this.Z;
        if (dVar != null) {
            dVar.init();
        }
        in.swiggy.android.tejas.payment.manager.b bVar = new in.swiggy.android.tejas.payment.manager.b(this, 3);
        this.S = bVar;
        in.swiggy.android.mvvm.view.bottomsheet.b bVar2 = this.Q;
        if (bVar2 != null) {
            bVar2.n = bVar;
        }
    }

    @Override // in.swiggy.android.mvvm.view.bottomsheet.CustomBottomSheetDialogFragment
    public final void v1() {
        ViewGroup.LayoutParams layoutParams;
        Window window;
        Context contextRequireContext = requireContext();
        contextRequireContext.getClass();
        if (com.facebook.appevents.c.E(contextRequireContext)) {
            return;
        }
        Context context = getF30397e();
        Object applicationContext = context != null ? context.getApplicationContext() : null;
        if ((applicationContext instanceof l ? (l) applicationContext : null) == null || !in.swiggy.android.discovery.viewmodels.l.z(getResources().getConfiguration().smallestScreenWidthDp)) {
            return;
        }
        Context contextRequireContext2 = requireContext();
        contextRequireContext2.getClass();
        int iQ = com.google.android.play.core.appupdate.b.Q(640.0f, contextRequireContext2);
        Dialog dialog = getDialog();
        if (dialog != null && (window = dialog.getWindow()) != null) {
            window.setLayout(iQ, -1);
        }
        Dialog dialog2 = getDialog();
        View viewFindViewById = dialog2 != null ? dialog2.findViewById(com.google.android.material.f.design_bottom_sheet) : null;
        if (viewFindViewById == null || (layoutParams = viewFindViewById.getLayoutParams()) == null) {
            return;
        }
        layoutParams.width = iQ;
    }

    public final void x1(d dVar) {
        if (this.Z == null) {
            this.Z = dVar;
        }
    }
}
