package in.swiggy.android.dish.customisation.fragments;

import android.app.Dialog;
import android.content.Context;
import android.content.DialogInterface;
import android.os.Build;
import android.os.Bundle;
import android.view.ContextThemeWrapper;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewStub;
import android.view.Window;
import android.widget.LinearLayout;
import androidx.appcompat.app.v;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.core.view.l2;
import androidx.core.view.m2;
import androidx.core.view.n2;
import androidx.core.view.o0;
import androidx.core.view.o2;
import androidx.core.view.x0;
import androidx.core.widget.NestedScrollView;
import androidx.databinding.ObservableBoolean;
import androidx.fragment.app.FragmentActivity;
import com.bumptech.glide.d;
import com.facebook.appevents.j;
import in.swiggy.android.commonapp.navigator.e;
import in.swiggy.android.commons.featureFlags.IFeatureFlags;
import in.swiggy.android.commons.utils.e0;
import in.swiggy.android.commonsui.ui.f;
import in.swiggy.android.dataencryption.c;
import in.swiggy.android.dish.customisation.viewmodels.f0;
import in.swiggy.android.dish.databinding.t0;
import in.swiggy.android.dish.h;
import in.swiggy.android.dls.bottomhalfcards.UnfoldedHalfCardLayout;
import in.swiggy.android.dls.theme.ThemeType;
import in.swiggy.android.menucommons.ui.MenuNavEntryBottomSheetDialogFragment;
import in.swiggy.android.menupage.fragment.g;
import in.swiggy.android.repositories.cart.services.ICartService;
import java.util.WeakHashMap;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.q;
import kotlin.jvm.internal.u;
import org.bouncycastle.crypto.params.SkeinParameters;

/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\u0018\u00002\u000e\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u00030\u0001:\u0001\u0006B\u0007¢\u0006\u0004\b\u0004\u0010\u0005¨\u0006\u0007"}, d2 = {"Lin/swiggy/android/dish/customisation/fragments/SingleStepCustomizationFragment;", "Lin/swiggy/android/menucommons/ui/MenuNavEntryBottomSheetDialogFragment;", "Lin/swiggy/android/dish/customisation/viewmodels/f0;", "Lin/swiggy/android/dish/databinding/t0;", "<init>", "()V", "in/swiggy/android/commonapp/navigator/e", "dish"}, k = 1, mv = {2, 2, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
public final class SingleStepCustomizationFragment extends MenuNavEntryBottomSheetDialogFragment<f0, t0> {
    public static final String i2 = "SingleStepCustomizationFragment.menuItem";
    public static final String j2 = "SingleStepCustomizationFragment.cartMenuItem";
    public static final String k2 = "SingleStepCustomizationFragment.isEditMode";
    public static final String l2 = "SingleStepCustomizationFragment.restaurant";
    public static final String m2 = "SingleStepCustomizationFragment.launchFromCart";
    public static final String n2 = "SingleStepCustomizationFragment.screenName";
    public static final String o2 = "SingleStepCustomizationFragment.restaurantID";
    public static final String p2 = "SingleStepCustomizationFragment.isVegFilterON";
    public static final String q2 = "SingleStepCustomizationFragment.isNewCustomizationFromCheckout";
    public static final String r2 = "SingleStepCustomizationFragment.resThemeId";
    public Bundle Z1;
    public ICartService a2;
    public in.swiggy.android.commonsFeature.interfaces.a b2;
    public in.swiggy.android.commonsFeature.interfaces.a c2;
    public e0 d2;
    public IFeatureFlags e2;
    public in.swiggy.android.customisationsheets.utils.b f2;
    public final Lazy g2;
    public in.swiggy.android.commons.utils.a h2;

    static {
        new e(6);
    }

    public SingleStepCustomizationFragment() {
        super(h.single_step_customisation_half_fragment, q.a(f0.class));
        this.g2 = LazyKt.lazy(new c(this, 12));
    }

    @Override // in.swiggy.android.mvvm.aarch.MvvmBottomSheetDialogFragment
    public final void F1() {
        Dialog dialog;
        Window window;
        Window window2;
        com.facebook.appevents.cloudbridge.c m2Var;
        super.F1();
        Lazy lazy = this.g2;
        ThemeType themeType = (ThemeType) lazy.getF87262a();
        int[] iArr = a.f43393a;
        int i3 = iArr[themeType.ordinal()];
        if (i3 == 1 || i3 == 2 || i3 == 3) {
            Dialog dialog2 = getDialog();
            if (dialog2 != null && (window2 = dialog2.getWindow()) != null) {
                window2.setNavigationBarColor(-16777216);
                if (Build.VERSION.SDK_INT >= 28) {
                    window2.setNavigationBarDividerColor(0);
                }
                v vVar = new v(window2.getDecorView());
                int i4 = Build.VERSION.SDK_INT;
                if (i4 >= 35) {
                    m2Var = new o2(window2, vVar);
                } else if (i4 >= 30) {
                    m2Var = new n2(window2, vVar);
                } else {
                    m2Var = i4 >= 26 ? new m2(window2, vVar) : new l2(window2, vVar);
                }
                m2Var.Z(false);
                m2Var.Y(false);
            }
            int i5 = iArr[((ThemeType) lazy.getF87262a()).ordinal()];
            if ((i5 != 1 && i5 != 2 && i5 != 3) || (dialog = getDialog()) == null || (window = dialog.getWindow()) == null) {
                return;
            }
            View decorView = window.getDecorView();
            ViewGroup viewGroup = decorView instanceof ViewGroup ? (ViewGroup) decorView : null;
            if (viewGroup == null) {
                return;
            }
            com.squareup.wire.a aVar = new com.squareup.wire.a(27);
            WeakHashMap weakHashMap = x0.f10008a;
            o0.m(viewGroup, aVar);
            viewGroup.requestApplyInsets();
        }
    }

    @Override // in.swiggy.android.mvvm.aarch.MvvmBottomSheetDialogFragment, androidx.fragment.app.DialogFragment, androidx.fragment.app.Fragment
    public final void onAttach(Context context) {
        context.getClass();
        super.onAttach(context);
        UnfoldedHalfCardLayout unfoldedHalfCardLayout = this.R ? UnfoldedHalfCardLayout.RIGHT_PANE : UnfoldedHalfCardLayout.CENTERED;
        unfoldedHalfCardLayout.getClass();
        this.S = unfoldedHalfCardLayout;
    }

    @Override // in.swiggy.android.dls.bottomhalfcards.DlsBottomHalfCard, androidx.fragment.app.Fragment
    public final View onCreateView(LayoutInflater layoutInflater, ViewGroup viewGroup, Bundle bundle) {
        layoutInflater.getClass();
        f0 f0Var = (f0) E1();
        Lazy lazy = this.g2;
        f0Var.o4((ThemeType) lazy.getF87262a());
        LayoutInflater layoutInflaterCloneInContext = layoutInflater.cloneInContext(new ContextThemeWrapper(getActivity(), u.j0((ThemeType) lazy.getF87262a())));
        layoutInflaterCloneInContext.getClass();
        return super.onCreateView(layoutInflaterCloneInContext, viewGroup, bundle);
    }

    @Override // in.swiggy.android.dls.bottomhalfcards.DlsBottomHalfCard, androidx.fragment.app.DialogFragment, android.content.DialogInterface.OnDismissListener
    public final void onDismiss(DialogInterface dialogInterface) {
        dialogInterface.getClass();
        e0 e0Var = this.d2;
        if (e0Var != null) {
            e0Var.run();
        }
        ((f0) E1()).l4();
        super.onDismiss(dialogInterface);
    }

    @Override // in.swiggy.android.commonsui.ui.arch.BaseBottomSheetDialogFragment, in.swiggy.android.dls.bottomhalfcards.DlsBottomHalfCard, androidx.fragment.app.Fragment
    public final void onViewCreated(View view, Bundle bundle) {
        SingleStepCustomizationFragment singleStepCustomizationFragment;
        Dialog dialog;
        Window window;
        ViewStub viewStub;
        view.getClass();
        if (this.Z1 == null) {
            g.i(this, "SingleStepCustomizationFragment");
            return;
        }
        ((f0) E1()).n4(this.Z1);
        IFeatureFlags iFeatureFlags = this.e2;
        if (iFeatureFlags == null) {
            Intrinsics.l("featureFlags");
            throw null;
        }
        ObservableBoolean observableBoolean = new ObservableBoolean(false);
        String value = iFeatureFlags.getValue("single_step_item_customization_v2");
        if (value == null) {
            value = "true";
        }
        if (j.O(value, false)) {
            String value2 = iFeatureFlags.getValue("item_customization_preselect_socialmarker");
            if (value2 == null) {
                value2 = "test";
            }
            observableBoolean.f(!value2.equals("control"));
        } else {
            observableBoolean.f(false);
        }
        IFeatureFlags iFeatureFlags2 = this.e2;
        if (iFeatureFlags2 == null) {
            Intrinsics.l("featureFlags");
            throw null;
        }
        in.swiggy.android.commons.utils.a aVar = this.h2;
        if (aVar == null) {
            Intrinsics.l("appBuildDetails");
            throw null;
        }
        String value3 = iFeatureFlags2.getValue(in.swiggy.android.widget_grid_dinersone_restaurant.items.view.di.a.t(d.h0(((in.swiggy.android.dependencyconfig.d) aVar).a())));
        if (value3 != null) {
            value3.length();
        }
        if (this.a2 != null) {
            f0 f0Var = (f0) E1();
            ICartService iCartService = this.a2;
            if (iCartService == null) {
                Intrinsics.l("cartService");
                throw null;
            }
            f0Var.r4(iCartService);
            in.swiggy.android.commonsFeature.interfaces.a aVar2 = this.b2;
            if (aVar2 == null) {
                Intrinsics.l("cartCommunicationService");
                throw null;
            }
            LinearLayout linearLayout = ((t0) D1()).G;
            linearLayout.getClass();
            singleStepCustomizationFragment = this;
            new in.swiggy.android.dish.customisation.clicknavigator.a(singleStepCustomizationFragment, this, aVar2, linearLayout, this.c2).a(((f0) singleStepCustomizationFragment.E1()).X3().C());
            super.onViewCreated(view, bundle);
            boolean zZ1 = singleStepCustomizationFragment.z1();
            ((t0) singleStepCustomizationFragment.D1()).Z(zZ1);
            if (zZ1 && !((t0) singleStepCustomizationFragment.D1()).N.m() && (viewStub = (ViewStub) ((t0) singleStepCustomizationFragment.D1()).N.f6552a) != null) {
                viewStub.inflate();
            }
            ((t0) singleStepCustomizationFragment.D1()).O.setMaxHeight(singleStepCustomizationFragment.z1() ? Integer.MAX_VALUE : ((f0) singleStepCustomizationFragment.E1()).Y3());
            if (singleStepCustomizationFragment.z1()) {
                ConstraintLayout constraintLayout = ((t0) singleStepCustomizationFragment.D1()).O;
                constraintLayout.getClass();
                ViewGroup.LayoutParams layoutParams = constraintLayout.getLayoutParams();
                if (layoutParams == null) {
                    com.google.gson.internal.c.s("null cannot be cast to non-null type androidx.constraintlayout.widget.ConstraintLayout.LayoutParams");
                    return;
                }
                androidx.constraintlayout.widget.e eVar = (androidx.constraintlayout.widget.e) layoutParams;
                ((ViewGroup.MarginLayoutParams) eVar).height = -1;
                eVar.X = false;
                constraintLayout.setLayoutParams(eVar);
                LinearLayout linearLayout2 = ((t0) singleStepCustomizationFragment.D1()).D;
                linearLayout2.getClass();
                ViewGroup.LayoutParams layoutParams2 = linearLayout2.getLayoutParams();
                if (layoutParams2 == null) {
                    com.google.gson.internal.c.s("null cannot be cast to non-null type androidx.constraintlayout.widget.ConstraintLayout.LayoutParams");
                    return;
                }
                androidx.constraintlayout.widget.e eVar2 = (androidx.constraintlayout.widget.e) layoutParams2;
                ((ViewGroup.MarginLayoutParams) eVar2).height = -1;
                linearLayout2.setLayoutParams(eVar2);
                LinearLayout linearLayout3 = ((t0) singleStepCustomizationFragment.D1()).w;
                linearLayout3.getClass();
                ViewGroup.LayoutParams layoutParams3 = linearLayout3.getLayoutParams();
                if (layoutParams3 == null) {
                    com.google.gson.internal.c.s("null cannot be cast to non-null type android.widget.LinearLayout.LayoutParams");
                    return;
                }
                LinearLayout.LayoutParams layoutParams4 = (LinearLayout.LayoutParams) layoutParams3;
                layoutParams4.height = 0;
                layoutParams4.weight = 1.0f;
                linearLayout3.setLayoutParams(layoutParams4);
                ((t0) singleStepCustomizationFragment.D1()).R.setVisibility(8);
                ConstraintLayout constraintLayout2 = ((t0) singleStepCustomizationFragment.D1()).H;
                constraintLayout2.getClass();
                ViewGroup.LayoutParams layoutParams5 = constraintLayout2.getLayoutParams();
                if (layoutParams5 == null) {
                    com.google.gson.internal.c.s("null cannot be cast to non-null type android.view.ViewGroup.LayoutParams");
                    return;
                }
                layoutParams5.height = -1;
                constraintLayout2.setLayoutParams(layoutParams5);
                NestedScrollView nestedScrollView = ((t0) singleStepCustomizationFragment.D1()).L;
                nestedScrollView.getClass();
                ViewGroup.LayoutParams layoutParams6 = nestedScrollView.getLayoutParams();
                if (layoutParams6 == null) {
                    com.google.gson.internal.c.s("null cannot be cast to non-null type android.view.ViewGroup.LayoutParams");
                    return;
                } else {
                    layoutParams6.height = -1;
                    nestedScrollView.setLayoutParams(layoutParams6);
                }
            }
            Context f30397e = singleStepCustomizationFragment.getF30397e();
            FragmentActivity activity = singleStepCustomizationFragment.getActivity();
            com.facebook.appevents.internal.e.E(f30397e, activity != null ? activity.getCurrentFocus() : null);
            if (!singleStepCustomizationFragment.z1()) {
                View view2 = ((t0) singleStepCustomizationFragment.D1()).f10142e;
                view2.getClass();
                in.swiggy.android.widgetlist.menufooter.di.a.h(view2);
            }
        } else {
            singleStepCustomizationFragment = this;
            singleStepCustomizationFragment.dismiss();
        }
        Context f30397e2 = singleStepCustomizationFragment.getF30397e();
        if (f30397e2 != null && (dialog = singleStepCustomizationFragment.getDialog()) != null && (window = dialog.getWindow()) != null) {
            window.setStatusBarColor(f30397e2.getColor(f.transparent));
        }
        ((f0) singleStepCustomizationFragment.E1()).b4().z(new androidx.databinding.b(singleStepCustomizationFragment, 10));
        if (singleStepCustomizationFragment.P) {
            ((t0) singleStepCustomizationFragment.D1()).C.setVisibility(4);
            ((t0) singleStepCustomizationFragment.D1()).E.setBackgroundResource(in.swiggy.android.dish.f.rect_sharp_white_cornor);
        }
        ((f0) singleStepCustomizationFragment.E1()).m4(singleStepCustomizationFragment.f2);
    }

    @Override // in.swiggy.android.dls.bottomhalfcards.DlsBottomHalfCard
    public final boolean y1() {
        return true;
    }
}
