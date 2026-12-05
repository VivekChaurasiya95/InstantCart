package in.swiggy.android.dish.customisation.fragments;

import android.content.Context;
import android.os.Bundle;
import android.view.ContextThemeWrapper;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.fragment.app.FragmentActivity;
import in.swiggy.android.commonapp.navigator.d;
import in.swiggy.android.commons.utils.AppType;
import in.swiggy.android.dish.customisation.viewmodels.g;
import in.swiggy.android.dish.h;
import in.swiggy.android.foodcartcommons.services.e;
import in.swiggy.android.menucommons.ui.MenuNavEntryBottomSheetDialogFragment;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.MutablePropertyReference1Impl;
import kotlin.jvm.internal.q;
import kotlin.reflect.k;
import org.bouncycastle.crypto.params.SkeinParameters;

/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\u0018\u00002\u000e\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u00030\u0001:\u0001\u0006B\u0007¢\u0006\u0004\b\u0004\u0010\u0005¨\u0006\u0007"}, d2 = {"Lin/swiggy/android/dish/customisation/fragments/ComboCustomisationBottomSheet;", "Lin/swiggy/android/menucommons/ui/MenuNavEntryBottomSheetDialogFragment;", "Lin/swiggy/android/dish/customisation/viewmodels/g;", "Lin/swiggy/android/dish/databinding/b;", "<init>", "()V", "in/swiggy/android/commonapp/navigator/d", "dish"}, k = 1, mv = {2, 2, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
public final class ComboCustomisationBottomSheet extends MenuNavEntryBottomSheetDialogFragment<g, in.swiggy.android.dish.databinding.b> {
    public static final d d2;
    public static final /* synthetic */ k[] e2;
    public final in.swiggy.android.commonapp.navigator.a Z1;
    public e a2;
    public in.swiggy.android.commonsFeature.interfaces.a b2;
    public in.swiggy.android.commons.utils.a c2;

    static {
        MutablePropertyReference1Impl mutablePropertyReference1Impl = new MutablePropertyReference1Impl(ComboCustomisationBottomSheet.class, "bundle", "getBundle()Landroid/os/Bundle;", 0);
        q.f87457a.getClass();
        e2 = new k[]{mutablePropertyReference1Impl};
        d2 = new d(6);
    }

    public ComboCustomisationBottomSheet() {
        super(h.combo_customisation_bottom_sheet_layout, q.a(g.class));
        this.Z1 = in.swiggy.android.instamart_widgets.di.a.g(this);
    }

    @Override // in.swiggy.android.dls.bottomhalfcards.DlsBottomHalfCard, androidx.fragment.app.Fragment
    public final View onCreateView(LayoutInflater layoutInflater, ViewGroup viewGroup, Bundle bundle) {
        int i2;
        layoutInflater.getClass();
        FragmentActivity activity = getActivity();
        in.swiggy.android.commons.utils.a aVar = this.c2;
        if (aVar == null) {
            Intrinsics.l("appBuildDetails");
            throw null;
        }
        AppType appTypeA = ((in.swiggy.android.dependencyconfig.d) aVar).a();
        appTypeA.getClass();
        if (com.bumptech.glide.d.c0(appTypeA)) {
            i2 = in.swiggy.android.dls.q.Theme_Swiggy_Instamart_Light;
        } else {
            i2 = appTypeA == AppType.Toing ? in.swiggy.android.dls.q.Theme_Swiggy_Storefront_Toing : in.swiggy.android.dls.q.Theme_Swiggy_Storefront_Light;
        }
        LayoutInflater layoutInflaterCloneInContext = layoutInflater.cloneInContext(new ContextThemeWrapper(activity, i2));
        layoutInflaterCloneInContext.getClass();
        return super.onCreateView(layoutInflaterCloneInContext, viewGroup, bundle);
    }

    @Override // in.swiggy.android.commonsui.ui.arch.BaseBottomSheetDialogFragment, in.swiggy.android.dls.bottomhalfcards.DlsBottomHalfCard, androidx.fragment.app.Fragment
    public final void onViewCreated(View view, Bundle bundle) {
        ComboCustomisationBottomSheet comboCustomisationBottomSheet;
        view.getClass();
        if (this.a2 != null) {
            super.onViewCreated(view, bundle);
            e eVar = this.a2;
            if (eVar == null) {
                Intrinsics.l("cartCommunicationService");
                throw null;
            }
            View viewRequireView = requireView();
            viewRequireView.getClass();
            in.swiggy.android.commonsFeature.interfaces.a aVar = this.b2;
            if (aVar == null) {
                Intrinsics.l("localCartCommunicationService");
                throw null;
            }
            comboCustomisationBottomSheet = this;
            new in.swiggy.android.dish.customisation.clicknavigator.a(comboCustomisationBottomSheet, this, eVar, viewRequireView, aVar).a(((g) comboCustomisationBottomSheet.E1()).R3().C());
            Context f30397e = comboCustomisationBottomSheet.getF30397e();
            FragmentActivity activity = comboCustomisationBottomSheet.getActivity();
            com.facebook.appevents.internal.e.E(f30397e, activity != null ? activity.getCurrentFocus() : null);
            View view2 = ((in.swiggy.android.dish.databinding.b) comboCustomisationBottomSheet.D1()).f10142e;
            view2.getClass();
            in.swiggy.android.feature.logout.a.c(view2);
        } else {
            comboCustomisationBottomSheet = this;
            comboCustomisationBottomSheet.dismiss();
        }
        if (comboCustomisationBottomSheet.P) {
            ((in.swiggy.android.dish.databinding.b) comboCustomisationBottomSheet.D1()).w.setVisibility(4);
            ((in.swiggy.android.dish.databinding.b) comboCustomisationBottomSheet.D1()).A.setVisibility(8);
        }
    }
}
