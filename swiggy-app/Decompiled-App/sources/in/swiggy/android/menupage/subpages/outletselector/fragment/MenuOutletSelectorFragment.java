package in.swiggy.android.menupage.subpages.outletselector.fragment;

import android.app.Dialog;
import android.content.Context;
import android.os.Bundle;
import android.view.ContextThemeWrapper;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.view.Window;
import androidx.lifecycle.LifecycleOwner;
import in.swiggy.android.commonapp.navigator.e;
import in.swiggy.android.commons.utils.AppType;
import in.swiggy.android.commonsui.ui.f;
import in.swiggy.android.menucommons.intefaces.d;
import in.swiggy.android.menucommons.ui.MenuNavEntryBottomSheetDialogFragment;
import in.swiggy.android.menupage.databinding.j;
import in.swiggy.android.menupage.subpages.outletselector.fragment.viewmodels.a;
import io.ktor.client.plugins.api.c;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.MutablePropertyReference1Impl;
import kotlin.jvm.internal.q;
import kotlin.reflect.k;
import org.bouncycastle.crypto.params.SkeinParameters;

/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\b\u0007\u0018\u00002\u000e\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u00030\u0001:\u0001\u0006B\u0007¢\u0006\u0004\b\u0004\u0010\u0005¨\u0006\u0007"}, d2 = {"Lin/swiggy/android/menupage/subpages/outletselector/fragment/MenuOutletSelectorFragment;", "Lin/swiggy/android/menucommons/ui/MenuNavEntryBottomSheetDialogFragment;", "Lin/swiggy/android/menupage/subpages/outletselector/fragment/viewmodels/a;", "Lin/swiggy/android/menupage/databinding/j;", "<init>", "()V", "in/swiggy/android/commonapp/navigator/e", "menupage"}, k = 1, mv = {2, 2, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
public final class MenuOutletSelectorFragment extends MenuNavEntryBottomSheetDialogFragment<a, j> {
    public static final e d2;
    public static final /* synthetic */ k[] e2;
    public d Z1;
    public final in.swiggy.android.commonapp.navigator.a a2;
    public in.swiggy.android.menupage.subpages.fasteroutletnudge.service.a b2;
    public in.swiggy.android.commons.utils.a c2;

    static {
        MutablePropertyReference1Impl mutablePropertyReference1Impl = new MutablePropertyReference1Impl(MenuOutletSelectorFragment.class, "bundle", "getBundle()Lin/swiggy/android/tejas/feature/menu/outletselector/model/OutletSelectorBundle;", 0);
        q.f87457a.getClass();
        e2 = new k[]{mutablePropertyReference1Impl};
        d2 = new e(26);
    }

    public MenuOutletSelectorFragment() {
        super(in.swiggy.android.menupage.j.fragment_menu_outlet_selector, q.a(a.class));
        this.a2 = in.swiggy.android.instamart_widgets.di.a.g(this);
    }

    @Override // in.swiggy.android.dls.bottomhalfcards.DlsBottomHalfCard, androidx.fragment.app.Fragment
    public final View onCreateView(LayoutInflater layoutInflater, ViewGroup viewGroup, Bundle bundle) {
        int i2;
        layoutInflater.getClass();
        Context context = layoutInflater.getContext();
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
        LayoutInflater layoutInflaterCloneInContext = layoutInflater.cloneInContext(new ContextThemeWrapper(context, i2));
        layoutInflaterCloneInContext.getClass();
        return super.onCreateView(layoutInflaterCloneInContext, viewGroup, bundle);
    }

    @Override // in.swiggy.android.commonsui.ui.arch.BaseBottomSheetDialogFragment, in.swiggy.android.dls.bottomhalfcards.DlsBottomHalfCard, androidx.fragment.app.Fragment
    public final void onViewCreated(View view, Bundle bundle) {
        Dialog dialog;
        Window window;
        view.getClass();
        super.onViewCreated(view, bundle);
        d dVar = this.Z1;
        in.swiggy.android.menupage.subpages.fasteroutletnudge.service.a aVar = this.b2;
        if (aVar == null) {
            Intrinsics.l("componentService");
            throw null;
        }
        LifecycleOwner viewLifecycleOwner = getViewLifecycleOwner();
        viewLifecycleOwner.getClass();
        new c(dVar, aVar, viewLifecycleOwner).X(((a) E1()).T3());
        Context context = getContext();
        if (context != null && (dialog = getDialog()) != null && (window = dialog.getWindow()) != null) {
            window.setStatusBarColor(context.getColor(f.transparent));
        }
        if (this.P) {
            ((j) D1()).w.setVisibility(4);
            ((j) D1()).A.setVisibility(8);
        }
    }
}
