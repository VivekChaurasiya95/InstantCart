package in.swiggy.android.dish.customisation.fragments;

import android.app.Dialog;
import android.content.Context;
import android.content.DialogInterface;
import android.os.Bundle;
import android.view.ContextThemeWrapper;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewStub;
import android.view.Window;
import android.widget.LinearLayout;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.constraintlayout.widget.e;
import androidx.fragment.app.FragmentActivity;
import androidx.recyclerview.widget.RecyclerView;
import com.google.gson.internal.c;
import in.swiggy.android.commonapp.navigator.d;
import in.swiggy.android.commons.utils.AppType;
import in.swiggy.android.commons.utils.e0;
import in.swiggy.android.commonsui.ui.f;
import in.swiggy.android.dish.customisation.viewmodels.y;
import in.swiggy.android.dish.databinding.z0;
import in.swiggy.android.dish.h;
import in.swiggy.android.dls.bottomhalfcards.UnfoldedHalfCardLayout;
import in.swiggy.android.menucommons.ui.MenuNavEntryBottomSheetDialogFragment;
import in.swiggy.android.menupage.fragment.g;
import in.swiggy.android.repositories.cart.services.ICartService;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.q;
import org.bouncycastle.crypto.params.SkeinParameters;

/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\u0018\u00002\u000e\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u00030\u0001:\u0001\u0006B\u0007¢\u0006\u0004\b\u0004\u0010\u0005¨\u0006\u0007"}, d2 = {"Lin/swiggy/android/dish/customisation/fragments/V2ProgressiveCustomizationFragment;", "Lin/swiggy/android/menucommons/ui/MenuNavEntryBottomSheetDialogFragment;", "Lin/swiggy/android/dish/customisation/viewmodels/y;", "Lin/swiggy/android/dish/databinding/z0;", "<init>", "()V", "in/swiggy/android/commonapp/navigator/d", "dish"}, k = 1, mv = {2, 2, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
public final class V2ProgressiveCustomizationFragment extends MenuNavEntryBottomSheetDialogFragment<y, z0> {
    public static final String g2 = "V2ProgressiveCustomizationFragment.menuItem";
    public static final String h2 = "V2ProgressiveCustomizationFragment.cartMenuItem";
    public static final String i2 = "V2ProgressiveCustomizationFragment.isEditMode";
    public static final String j2 = "V2ProgressiveCustomizationFragment.restaurant";
    public static final String k2 = "V2ProgressiveCustomizationFragment.launchFromCart";
    public static final String l2 = "V2ProgressiveCustomizationFragment.screenName";
    public static final String m2 = "V2ProgressiveCustomizationFragment.restaurantID";
    public static final String n2 = "V2ProgressiveCustomizationFragment.isVegFilterON";
    public Bundle Z1;
    public ICartService a2;
    public in.swiggy.android.commonsFeature.interfaces.a b2;
    public in.swiggy.android.commonsFeature.interfaces.a c2;
    public e0 d2;
    public in.swiggy.android.customisationsheets.utils.b e2;
    public in.swiggy.android.commons.utils.a f2;

    static {
        new d(7);
    }

    public V2ProgressiveCustomizationFragment() {
        super(h.v4_progressive_customization_fragment, q.a(y.class));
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
        int i3;
        layoutInflater.getClass();
        FragmentActivity activity = getActivity();
        in.swiggy.android.commons.utils.a aVar = this.f2;
        if (aVar == null) {
            Intrinsics.l("appBuildDetails");
            throw null;
        }
        AppType appTypeA = ((in.swiggy.android.dependencyconfig.d) aVar).a();
        appTypeA.getClass();
        if (com.bumptech.glide.d.c0(appTypeA)) {
            i3 = in.swiggy.android.dls.q.Theme_Swiggy_Instamart_Light;
        } else {
            i3 = appTypeA == AppType.Toing ? in.swiggy.android.dls.q.Theme_Swiggy_Storefront_Toing : in.swiggy.android.dls.q.Theme_Swiggy_Storefront_Light;
        }
        LayoutInflater layoutInflaterCloneInContext = layoutInflater.cloneInContext(new ContextThemeWrapper(activity, i3));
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
        super.onDismiss(dialogInterface);
    }

    @Override // in.swiggy.android.commonsui.ui.arch.BaseBottomSheetDialogFragment, in.swiggy.android.dls.bottomhalfcards.DlsBottomHalfCard, androidx.fragment.app.Fragment
    public final void onViewCreated(View view, Bundle bundle) {
        V2ProgressiveCustomizationFragment v2ProgressiveCustomizationFragment;
        Dialog dialog;
        Window window;
        ViewStub viewStub;
        view.getClass();
        if (this.Z1 == null) {
            g.i(this, "V2ProgressiveCustomizationFragment");
            return;
        }
        ((y) E1()).j4(this.Z1);
        ((y) E1()).h4().f(Integer.valueOf(this.P ? 4 : 0));
        if (this.a2 != null) {
            y yVar = (y) E1();
            ICartService iCartService = this.a2;
            if (iCartService == null) {
                Intrinsics.l("cartService");
                throw null;
            }
            yVar.k4(iCartService);
            in.swiggy.android.commonsFeature.interfaces.a aVar = this.b2;
            if (aVar == null) {
                Intrinsics.l("cartCommunicationService");
                throw null;
            }
            LinearLayout linearLayout = ((z0) D1()).F;
            linearLayout.getClass();
            v2ProgressiveCustomizationFragment = this;
            new in.swiggy.android.dish.customisation.clicknavigator.a(v2ProgressiveCustomizationFragment, this, aVar, linearLayout, this.c2).a(((y) v2ProgressiveCustomizationFragment.E1()).T.C());
            super.onViewCreated(view, bundle);
            boolean zZ1 = v2ProgressiveCustomizationFragment.z1();
            ((z0) v2ProgressiveCustomizationFragment.D1()).Z(zZ1);
            if (zZ1 && !((z0) v2ProgressiveCustomizationFragment.D1()).I.m() && (viewStub = (ViewStub) ((z0) v2ProgressiveCustomizationFragment.D1()).I.f6552a) != null) {
                viewStub.inflate();
            }
            ((z0) v2ProgressiveCustomizationFragment.D1()).J.setMaxHeight(v2ProgressiveCustomizationFragment.z1() ? Integer.MAX_VALUE : ((y) v2ProgressiveCustomizationFragment.E1()).i4());
            if (v2ProgressiveCustomizationFragment.z1()) {
                ConstraintLayout constraintLayout = ((z0) v2ProgressiveCustomizationFragment.D1()).J;
                constraintLayout.getClass();
                ViewGroup.LayoutParams layoutParams = constraintLayout.getLayoutParams();
                if (layoutParams == null) {
                    c.s("null cannot be cast to non-null type androidx.constraintlayout.widget.ConstraintLayout.LayoutParams");
                    return;
                }
                e eVar = (e) layoutParams;
                ((ViewGroup.MarginLayoutParams) eVar).height = -1;
                eVar.X = false;
                constraintLayout.setLayoutParams(eVar);
                LinearLayout linearLayout2 = ((z0) v2ProgressiveCustomizationFragment.D1()).A;
                linearLayout2.getClass();
                ViewGroup.LayoutParams layoutParams2 = linearLayout2.getLayoutParams();
                if (layoutParams2 == null) {
                    c.s("null cannot be cast to non-null type androidx.constraintlayout.widget.ConstraintLayout.LayoutParams");
                    return;
                }
                e eVar2 = (e) layoutParams2;
                ((ViewGroup.MarginLayoutParams) eVar2).height = -1;
                linearLayout2.setLayoutParams(eVar2);
                LinearLayout linearLayout3 = ((z0) v2ProgressiveCustomizationFragment.D1()).w;
                linearLayout3.getClass();
                ViewGroup.LayoutParams layoutParams3 = linearLayout3.getLayoutParams();
                if (layoutParams3 == null) {
                    c.s("null cannot be cast to non-null type android.widget.LinearLayout.LayoutParams");
                    return;
                }
                LinearLayout.LayoutParams layoutParams4 = (LinearLayout.LayoutParams) layoutParams3;
                layoutParams4.height = 0;
                layoutParams4.weight = 1.0f;
                linearLayout3.setLayoutParams(layoutParams4);
                ((z0) v2ProgressiveCustomizationFragment.D1()).N.setVisibility(8);
                RecyclerView recyclerView = ((z0) v2ProgressiveCustomizationFragment.D1()).G;
                recyclerView.getClass();
                ViewGroup.LayoutParams layoutParams5 = recyclerView.getLayoutParams();
                if (layoutParams5 == null) {
                    c.s("null cannot be cast to non-null type android.widget.LinearLayout.LayoutParams");
                    return;
                }
                LinearLayout.LayoutParams layoutParams6 = (LinearLayout.LayoutParams) layoutParams5;
                layoutParams6.height = 0;
                layoutParams6.weight = 1.0f;
                recyclerView.setLayoutParams(layoutParams6);
            }
            Context f30397e = v2ProgressiveCustomizationFragment.getF30397e();
            FragmentActivity activity = v2ProgressiveCustomizationFragment.getActivity();
            com.facebook.appevents.internal.e.E(f30397e, activity != null ? activity.getCurrentFocus() : null);
            if (!v2ProgressiveCustomizationFragment.z1()) {
                View view2 = ((z0) v2ProgressiveCustomizationFragment.D1()).f10142e;
                view2.getClass();
                in.swiggy.android.widgetlist.menufooter.di.a.h(view2);
            }
        } else {
            v2ProgressiveCustomizationFragment = this;
            v2ProgressiveCustomizationFragment.dismiss();
        }
        Context f30397e2 = v2ProgressiveCustomizationFragment.getF30397e();
        if (f30397e2 != null && (dialog = v2ProgressiveCustomizationFragment.getDialog()) != null && (window = dialog.getWindow()) != null) {
            window.setStatusBarColor(f30397e2.getColor(f.transparent));
        }
        ((y) v2ProgressiveCustomizationFragment.E1()).U = v2ProgressiveCustomizationFragment.e2;
        if (v2ProgressiveCustomizationFragment.P) {
            ((z0) v2ProgressiveCustomizationFragment.D1()).z.setVisibility(4);
        }
    }

    @Override // in.swiggy.android.dls.bottomhalfcards.DlsBottomHalfCard
    public final boolean y1() {
        return z1();
    }
}
