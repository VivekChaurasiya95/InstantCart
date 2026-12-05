package in.swiggy.android.fragments.outletTiming;

import android.app.Dialog;
import android.content.Context;
import android.content.res.Resources;
import android.os.Build;
import android.os.Bundle;
import android.util.TypedValue;
import android.view.ContextThemeWrapper;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.view.Window;
import android.widget.FrameLayout;
import androidx.appcompat.app.v;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.core.view.l2;
import androidx.core.view.m2;
import androidx.core.view.n2;
import androidx.core.view.o2;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import com.google.android.material.bottomsheet.BottomSheetBehavior;
import com.google.android.material.bottomsheet.g;
import in.juspay.airborne.ota.Constants;
import in.swiggy.android.commonapp.navigator.e;
import in.swiggy.android.commonsui.ui.arch.BaseBottomSheetDialogFragment;
import in.swiggy.android.databinding.m0;
import in.swiggy.android.dls.bottomhalfcards.l;
import in.swiggy.android.dls.f;
import in.swiggy.android.dls.theme.ThemeType;
import in.swiggy.android.menu.header.s;
import in.swiggy.android.t;
import in.swiggy.dls.componentkit.rdpmasthead.datamodels.OutletTimingData;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.MutablePropertyReference1Impl;
import kotlin.jvm.internal.q;
import kotlin.reflect.k;
import org.bouncycastle.crypto.params.SkeinParameters;

/* JADX INFO: loaded from: classes6.dex */
@Metadata(d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\b\u0007\u0018\u00002\u000e\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u00030\u0001:\u0001\u0006B\u0007¢\u0006\u0004\b\u0004\u0010\u0005¨\u0006\u0007"}, d2 = {"Lin/swiggy/android/fragments/outletTiming/OutletTimingDialogFragment;", "Lin/swiggy/android/commonsui/ui/arch/BaseBottomSheetDialogFragment;", "Lin/swiggy/android/fragments/outletTiming/b;", "Lin/swiggy/android/databinding/m0;", "<init>", "()V", "in/swiggy/android/commonapp/navigator/a", Constants.APP_DIR}, k = 1, mv = {2, 2, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
public final class OutletTimingDialogFragment extends BaseBottomSheetDialogFragment<b, m0> {
    public static final in.swiggy.android.commonapp.navigator.a a2;
    public static final /* synthetic */ k[] b2;
    public final e Z1;

    static {
        MutablePropertyReference1Impl mutablePropertyReference1Impl = new MutablePropertyReference1Impl(OutletTimingDialogFragment.class, "dataHolder", "getDataHolder()Lin/swiggy/dls/componentkit/rdpmasthead/datamodels/OutletTimingData;", 0);
        q.f87457a.getClass();
        b2 = new k[]{mutablePropertyReference1Impl};
        a2 = new in.swiggy.android.commonapp.navigator.a(21);
    }

    public OutletTimingDialogFragment() {
        super(t.fragment_outlet_timing_dialog, q.a(b.class));
        this.Z1 = new e(27);
    }

    @Override // in.swiggy.android.mvvm.aarch.MvvmBottomSheetDialogFragment
    public final void F1() {
        Window window;
        Dialog dialog;
        Window window2;
        com.facebook.appevents.cloudbridge.c m2Var;
        super.F1();
        if (this.R) {
            L1();
        } else {
            Context f30397e = getF30397e();
            Context applicationContext = f30397e != null ? f30397e.getApplicationContext() : null;
            if ((applicationContext instanceof l ? (l) applicationContext : null) != null && in.swiggy.android.discovery.viewmodels.l.z(getResources().getConfiguration().smallestScreenWidthDp)) {
                Dialog dialog2 = getDialog();
                if (dialog2 != null && (window = dialog2.getWindow()) != null) {
                    Context contextRequireContext = requireContext();
                    contextRequireContext.getClass();
                    window.setLayout(com.google.android.play.core.appupdate.b.Q(640.0f, contextRequireContext), -1);
                }
                L1();
            }
        }
        J1(M1().b);
        if (!in.swiggy.android.foodcartcommons.services.c.F(M1().b) || !s.w(M1().b) || (dialog = getDialog()) == null || (window2 = dialog.getWindow()) == null) {
            return;
        }
        Context context = ((m0) D1()).y.getContext();
        context.getClass();
        window2.setNavigationBarColor(in.swiggy.android.widget.instamart.grid.di.a.l(context, f.canvasSecondary));
        v vVar = new v(window2.getDecorView());
        int i2 = Build.VERSION.SDK_INT;
        if (i2 >= 35) {
            m2Var = new o2(window2, vVar);
        } else if (i2 >= 30) {
            m2Var = new n2(window2, vVar);
        } else {
            m2Var = i2 >= 26 ? new m2(window2, vVar) : new l2(window2, vVar);
        }
        m2Var.Y(false);
        if (Build.VERSION.SDK_INT >= 29) {
            window2.setNavigationBarContrastEnforced(false);
        }
    }

    public final void L1() {
        Dialog dialog = getDialog();
        g gVar = dialog instanceof g ? (g) dialog : null;
        View viewFindViewById = gVar != null ? gVar.findViewById(com.google.android.material.f.design_bottom_sheet) : null;
        FrameLayout frameLayout = viewFindViewById instanceof FrameLayout ? (FrameLayout) viewFindViewById : null;
        if (frameLayout != null) {
            BottomSheetBehavior.y(frameLayout).L(3);
        }
    }

    public final OutletTimingData M1() {
        return (OutletTimingData) this.Z1.getValue(this, b2[0]);
    }

    @Override // in.swiggy.android.dls.bottomhalfcards.DlsBottomHalfCard, androidx.fragment.app.Fragment
    public final View onCreateView(LayoutInflater layoutInflater, ViewGroup viewGroup, Bundle bundle) {
        int i2;
        layoutInflater.getClass();
        ThemeType themeType = M1().b;
        int i3 = themeType == null ? -1 : in.swiggy.android.dlsutils.g.b[themeType.ordinal()];
        if (i3 == 1) {
            i2 = in.swiggy.android.dls.q.Theme_Swiggy_Storefront_Dark;
        } else if (i3 != 2) {
            i2 = i3 != 3 ? in.swiggy.android.dls.q.Theme_Swiggy_Storefront_Light : in.swiggy.android.dls.q.Theme_Swiggy_Dineout_Dark;
        } else {
            i2 = in.swiggy.android.dls.q.Theme_Swiggy_Dineout_Light;
        }
        LayoutInflater layoutInflaterCloneInContext = layoutInflater.cloneInContext(new ContextThemeWrapper(getActivity(), i2));
        layoutInflaterCloneInContext.getClass();
        return super.onCreateView(layoutInflaterCloneInContext, viewGroup, bundle);
    }

    @Override // in.swiggy.android.commonsui.ui.arch.BaseBottomSheetDialogFragment, in.swiggy.android.dls.bottomhalfcards.DlsBottomHalfCard, androidx.fragment.app.Fragment
    public final void onViewCreated(View view, Bundle bundle) {
        float fApplyDimension;
        Resources resources;
        view.getClass();
        super.onViewCreated(view, bundle);
        if (in.swiggy.android.foodcartcommons.services.c.F(M1().b)) {
            ConstraintLayout constraintLayout = ((m0) D1()).y;
            Context context = ((m0) D1()).y.getContext();
            context.getClass();
            constraintLayout.setBackgroundColor(in.swiggy.android.widget.instamart.grid.di.a.l(context, f.canvasSecondary));
        }
        List list = M1().f81604c;
        if (list != null) {
            RecyclerView recyclerView = ((m0) D1()).z;
            recyclerView.setLayoutManager(new LinearLayoutManager(recyclerView.getContext()));
            recyclerView.h(new in.swiggy.dls.componentkit.util.c(recyclerView.getContext().getResources().getDimensionPixelSize(in.swiggy.android.q.margin_large), (byte) 0, 1));
            recyclerView.setAdapter(new a(list, 0));
        }
        ((b) E1()).f51438f.observe(getViewLifecycleOwner(), new in.swiggy.android.activities.l(28, new in.swiggy.android.food.feature.offers.bottomsheet.a(this, 6)));
        if (this.P) {
            fApplyDimension = in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO;
        } else {
            Context f30397e = getF30397e();
            fApplyDimension = TypedValue.applyDimension(1, 24.0f, (f30397e == null || (resources = f30397e.getResources()) == null) ? null : resources.getDisplayMetrics());
        }
        ((m0) D1()).y.setOutlineProvider(new in.swiggy.android.dinersone.dineoutHalfCard.f(fApplyDimension, 8));
        ((m0) D1()).y.setClipToOutline(true);
        if (this.P) {
            ((m0) D1()).w.setVisibility(4);
        }
    }

    @Override // in.swiggy.android.dls.bottomhalfcards.DlsBottomHalfCard
    public final Integer x1() {
        return null;
    }
}
