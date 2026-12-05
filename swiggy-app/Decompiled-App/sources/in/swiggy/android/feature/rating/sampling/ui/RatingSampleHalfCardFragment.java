package in.swiggy.android.feature.rating.sampling.ui;

import android.R;
import android.animation.ValueAnimator;
import android.app.Dialog;
import android.content.Context;
import android.graphics.drawable.Drawable;
import android.os.Bundle;
import android.view.ContextThemeWrapper;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.view.Window;
import android.widget.FrameLayout;
import com.google.android.material.bottomsheet.BottomSheetBehavior;
import com.google.android.material.bottomsheet.g;
import com.payu.threedsui.constants.UIConstant;
import in.swiggy.android.commonapp.databinding.g6;
import in.swiggy.android.commonapp.i;
import in.swiggy.android.commons.utils.AppType;
import in.swiggy.android.commons.utils.m;
import in.swiggy.android.commonsui.ui.arch.BaseBottomSheetDialogFragment;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.q;
import org.bouncycastle.crypto.params.SkeinParameters;

/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\b\u0007\u0018\u00002\u000e\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u00030\u0001:\u0001\u0006B\u0007¢\u0006\u0004\b\u0004\u0010\u0005¨\u0006\u0007"}, d2 = {"Lin/swiggy/android/feature/rating/sampling/ui/RatingSampleHalfCardFragment;", "Lin/swiggy/android/commonsui/ui/arch/BaseBottomSheetDialogFragment;", "Lin/swiggy/android/feature/rating/sampling/viewmodel/c;", "Lin/swiggy/android/commonapp/databinding/g6;", "<init>", "()V", "in/swiggy/android/widget/multisizemxn/item/n", "commonapp"}, k = 1, mv = {2, 2, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
public final class RatingSampleHalfCardFragment extends BaseBottomSheetDialogFragment<in.swiggy.android.feature.rating.sampling.viewmodel.c, g6> {
    public static final /* synthetic */ int g2 = 0;
    public ValueAnimator Z1;
    public boolean a2;
    public boolean b2;
    public FrameLayout c2;
    public BottomSheetBehavior d2;
    public in.swiggy.dls.componentkit.snackbar.helpers.e e2;
    public final androidx.databinding.b f2;

    public RatingSampleHalfCardFragment() {
        super(i.rating_sample_half_card_layout, q.a(in.swiggy.android.feature.rating.sampling.viewmodel.c.class));
        this.f2 = new androidx.databinding.b(this, 17);
    }

    public final void L1() {
        BottomSheetBehavior bottomSheetBehavior;
        FrameLayout frameLayout = this.c2;
        if (frameLayout == null || (bottomSheetBehavior = this.d2) == null) {
            return;
        }
        ValueAnimator valueAnimator = this.Z1;
        if (valueAnimator != null) {
            valueAnimator.cancel();
        }
        this.a2 = true;
        this.b2 = false;
        ViewGroup.LayoutParams layoutParams = frameLayout.getLayoutParams();
        layoutParams.height = -2;
        frameLayout.setLayoutParams(layoutParams);
        bottomSheetBehavior.E(false);
        bottomSheetBehavior.K();
        bottomSheetBehavior.L(3);
        frameLayout.requestLayout();
    }

    @Override // in.swiggy.android.commonsui.ui.arch.BaseBottomSheetDialogFragment, in.swiggy.android.mvvm.aarch.MvvmBottomSheetDialogFragment, androidx.fragment.app.DialogFragment, androidx.fragment.app.Fragment
    public final void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        setStyle(0, in.swiggy.android.dls.q.DlsBottomHalfCardStyle);
    }

    @Override // in.swiggy.android.commonsui.ui.arch.BaseBottomSheetDialogFragment, in.swiggy.android.dls.bottomhalfcards.DlsBottomHalfCard, com.google.android.material.bottomsheet.BottomSheetDialogFragment, androidx.appcompat.app.AppCompatDialogFragment, androidx.fragment.app.DialogFragment
    public final Dialog onCreateDialog(Bundle bundle) {
        Window.Callback callback;
        Dialog dialogOnCreateDialog = super.onCreateDialog(bundle);
        Window window = dialogOnCreateDialog.getWindow();
        int i2 = 0;
        if (window != null && (callback = window.getCallback()) != null) {
            window.setCallback(new f(callback, (g) dialogOnCreateDialog, this, i2));
        }
        dialogOnCreateDialog.setOnShowListener(new a((g) dialogOnCreateDialog, this, i2));
        return dialogOnCreateDialog;
    }

    @Override // in.swiggy.android.dls.bottomhalfcards.DlsBottomHalfCard, androidx.fragment.app.Fragment
    public final View onCreateView(LayoutInflater layoutInflater, ViewGroup viewGroup, Bundle bundle) {
        layoutInflater.getClass();
        LayoutInflater layoutInflaterCloneInContext = layoutInflater.cloneInContext(new ContextThemeWrapper(getActivity(), in.swiggy.android.apputils.c.i(13, AppType.Instamart, null)));
        this.P = false;
        layoutInflaterCloneInContext.getClass();
        return super.onCreateView(layoutInflaterCloneInContext, viewGroup, bundle);
    }

    @Override // androidx.fragment.app.DialogFragment, androidx.fragment.app.Fragment
    public final void onDestroyView() {
        super.onDestroyView();
        ValueAnimator valueAnimator = this.Z1;
        if (valueAnimator != null) {
            valueAnimator.cancel();
        }
        this.Z1 = null;
        ((in.swiggy.android.feature.rating.sampling.viewmodel.c) E1()).W3().y3(this.f2);
        this.c2 = null;
        this.d2 = null;
        in.swiggy.dls.componentkit.snackbar.helpers.e eVar = this.e2;
        if (eVar != null) {
            eVar.b();
        }
        this.e2 = null;
    }

    @Override // in.swiggy.android.commonsui.ui.arch.BaseBottomSheetDialogFragment, in.swiggy.android.dls.bottomhalfcards.DlsBottomHalfCard, androidx.fragment.app.Fragment
    public final void onViewCreated(View view, Bundle bundle) {
        view.getClass();
        super.onViewCreated(view, bundle);
        final int i2 = 0;
        ((in.swiggy.android.feature.rating.sampling.viewmodel.c) E1()).V3().observe(getViewLifecycleOwner(), new m(new Function1(this) { // from class: in.swiggy.android.feature.rating.sampling.ui.b
            public final /* synthetic */ RatingSampleHalfCardFragment b;

            {
                this.b = this;
            }

            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                View viewRequireView;
                Window window;
                int i3 = i2;
                RatingSampleHalfCardFragment ratingSampleHalfCardFragment = this.b;
                switch (i3) {
                    case 0:
                        boolean zBooleanValue = ((Boolean) obj).booleanValue();
                        int i4 = RatingSampleHalfCardFragment.g2;
                        if (zBooleanValue) {
                            ratingSampleHalfCardFragment.dismiss();
                        }
                        break;
                    default:
                        String str = (String) obj;
                        int i5 = RatingSampleHalfCardFragment.g2;
                        str.getClass();
                        Context f30397e = ratingSampleHalfCardFragment.getF30397e();
                        if (f30397e != null) {
                            Drawable drawable = f30397e.getDrawable(in.swiggy.dls.componentkit.f.dls_ck_error_filled);
                            if (drawable != null) {
                                drawable.setTint(f30397e.getColor(in.swiggy.android.dls.g.soft_linen_white));
                            } else {
                                drawable = null;
                            }
                            in.swiggy.dls.componentkit.snackbar.datamodels.g gVar = new in.swiggy.dls.componentkit.snackbar.datamodels.g(str, (in.swiggy.dls.componentkit.snackbar.datamodels.e) (drawable != null ? new in.swiggy.dls.componentkit.snackbar.datamodels.b(drawable, new c(0)) : null), (in.swiggy.dls.componentkit.snackbar.datamodels.e) null, UIConstant.DOUBLE_CLICK_TIME_INTERVAL, false, (in.swiggy.android.dls.a) null, 84);
                            in.swiggy.dls.componentkit.snackbar.helpers.e eVar = ratingSampleHalfCardFragment.e2;
                            if (eVar != null) {
                                eVar.b();
                            }
                            Dialog dialog = ratingSampleHalfCardFragment.getDialog();
                            if (dialog == null || (window = dialog.getWindow()) == null || (viewRequireView = window.findViewById(R.id.content)) == null) {
                                viewRequireView = ratingSampleHalfCardFragment.requireView();
                            }
                            View view2 = viewRequireView;
                            view2.getClass();
                            in.swiggy.dls.componentkit.snackbar.helpers.e eVarE = in.swiggy.dls.componentkit.snackbar.helpers.c.e(view2, gVar, null, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, false, 28);
                            ratingSampleHalfCardFragment.e2 = eVarE;
                            eVarE.c();
                        }
                        break;
                }
                return Unit.f87273a;
            }
        }));
        final int i3 = 1;
        ((in.swiggy.android.feature.rating.sampling.viewmodel.c) E1()).X3().observe(getViewLifecycleOwner(), new m(new Function1(this) { // from class: in.swiggy.android.feature.rating.sampling.ui.b
            public final /* synthetic */ RatingSampleHalfCardFragment b;

            {
                this.b = this;
            }

            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                View viewRequireView;
                Window window;
                int i4 = i3;
                RatingSampleHalfCardFragment ratingSampleHalfCardFragment = this.b;
                switch (i4) {
                    case 0:
                        boolean zBooleanValue = ((Boolean) obj).booleanValue();
                        int i5 = RatingSampleHalfCardFragment.g2;
                        if (zBooleanValue) {
                            ratingSampleHalfCardFragment.dismiss();
                        }
                        break;
                    default:
                        String str = (String) obj;
                        int i6 = RatingSampleHalfCardFragment.g2;
                        str.getClass();
                        Context f30397e = ratingSampleHalfCardFragment.getF30397e();
                        if (f30397e != null) {
                            Drawable drawable = f30397e.getDrawable(in.swiggy.dls.componentkit.f.dls_ck_error_filled);
                            if (drawable != null) {
                                drawable.setTint(f30397e.getColor(in.swiggy.android.dls.g.soft_linen_white));
                            } else {
                                drawable = null;
                            }
                            in.swiggy.dls.componentkit.snackbar.datamodels.g gVar = new in.swiggy.dls.componentkit.snackbar.datamodels.g(str, (in.swiggy.dls.componentkit.snackbar.datamodels.e) (drawable != null ? new in.swiggy.dls.componentkit.snackbar.datamodels.b(drawable, new c(0)) : null), (in.swiggy.dls.componentkit.snackbar.datamodels.e) null, UIConstant.DOUBLE_CLICK_TIME_INTERVAL, false, (in.swiggy.android.dls.a) null, 84);
                            in.swiggy.dls.componentkit.snackbar.helpers.e eVar = ratingSampleHalfCardFragment.e2;
                            if (eVar != null) {
                                eVar.b();
                            }
                            Dialog dialog = ratingSampleHalfCardFragment.getDialog();
                            if (dialog == null || (window = dialog.getWindow()) == null || (viewRequireView = window.findViewById(R.id.content)) == null) {
                                viewRequireView = ratingSampleHalfCardFragment.requireView();
                            }
                            View view2 = viewRequireView;
                            view2.getClass();
                            in.swiggy.dls.componentkit.snackbar.helpers.e eVarE = in.swiggy.dls.componentkit.snackbar.helpers.c.e(view2, gVar, null, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, false, 28);
                            ratingSampleHalfCardFragment.e2 = eVarE;
                            eVarE.c();
                        }
                        break;
                }
                return Unit.f87273a;
            }
        }));
    }

    @Override // in.swiggy.android.dls.bottomhalfcards.DlsBottomHalfCard
    public final Integer x1() {
        return null;
    }

    @Override // in.swiggy.android.dls.bottomhalfcards.DlsBottomHalfCard
    public final boolean y1() {
        return true;
    }
}
