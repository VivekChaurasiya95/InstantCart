package in.swiggy.android.feature.vegmode;

import android.app.Dialog;
import android.content.Context;
import android.graphics.drawable.ColorDrawable;
import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.view.Window;
import androidx.compose.ui.platform.ComposeView;
import androidx.compose.ui.platform.n2;
import androidx.lifecycle.LifecycleOwnerKt;
import dagger.android.support.DaggerDialogFragment;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.LazyThreadSafetyMode;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import org.bouncycastle.crypto.params.SkeinParameters;

/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0007\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, d2 = {"Lin/swiggy/android/feature/vegmode/VegPopupSelectionFragment;", "Ldagger/android/support/DaggerDialogFragment;", "<init>", "()V", "commonapp"}, k = 1, mv = {2, 2, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
public final class VegPopupSelectionFragment extends DaggerDialogFragment {
    public boolean O;
    public javax.inject.a P;
    public final Lazy Q;
    public in.swiggy.android.commons.utils.a R;

    public VegPopupSelectionFragment() {
        v vVar = new v(this, kotlin.jvm.internal.q.a(u.class), this);
        Lazy lazy = in.swiggy.android.commons.utils.p.f32020a;
        this.Q = LazyKt.lazy(LazyThreadSafetyMode.NONE, (Function0) vVar);
    }

    public static Unit u1(VegPopupSelectionFragment vegPopupSelectionFragment) {
        super.onStart();
        return Unit.f87273a;
    }

    @Override // androidx.fragment.app.DialogFragment
    public final void dismiss() {
        dismissAllowingStateLoss();
    }

    @Override // androidx.fragment.app.DialogFragment
    public final void dismissAllowingStateLoss() {
        v1().R3();
        super.dismissAllowingStateLoss();
    }

    @Override // androidx.fragment.app.DialogFragment, androidx.fragment.app.Fragment
    public final void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        setStyle(0, in.swiggy.android.commonapp.n.TransparentDialogStyle);
        setCancelable(true);
        kotlinx.coroutines.n.w(LifecycleOwnerKt.getLifecycleScope(this), null, null, new VegPopupSelectionFragment$observeListeners$1(this, null), 3);
        kotlinx.coroutines.n.w(LifecycleOwnerKt.getLifecycleScope(this), null, null, new VegPopupSelectionFragment$observeListeners$2(this, null), 3);
        v1().O3(getArguments());
    }

    @Override // androidx.fragment.app.Fragment
    public final View onCreateView(LayoutInflater layoutInflater, ViewGroup viewGroup, Bundle bundle) {
        Window window;
        layoutInflater.getClass();
        Dialog dialog = getDialog();
        int i2 = 1;
        if (dialog != null) {
            dialog.setCancelable(true);
        }
        Dialog dialog2 = getDialog();
        if (dialog2 != null) {
            dialog2.setCanceledOnTouchOutside(true);
        }
        Dialog dialog3 = getDialog();
        if (dialog3 != null && (window = dialog3.getWindow()) != null) {
            window.setBackgroundDrawable(new ColorDrawable(0));
        }
        Dialog dialog4 = getDialog();
        if (dialog4 != null) {
            dialog4.setOnKeyListener(new in.swiggy.android.commonsui.ui.fragment.d(this, i2));
        }
        Context contextRequireContext = requireContext();
        contextRequireContext.getClass();
        ComposeView composeView = new ComposeView(contextRequireContext, null, 0, 6, null);
        composeView.setViewCompositionStrategy(n2.f8101a);
        composeView.setContent(new androidx.compose.runtime.internal.f(new in.swiggy.android.dls.compose.filterchip.c(this, 16), true, -1066217525));
        return composeView;
    }

    @Override // androidx.fragment.app.DialogFragment, androidx.fragment.app.Fragment
    public final void onStart() {
        in.swiggy.android.dodineoutwidgets.di.a.r(this, new in.swiggy.android.feature.landing.service.a(this, 15));
    }

    public final u v1() {
        return (u) this.Q.getF87262a();
    }
}
