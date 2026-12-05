package in.swiggy.android.commonapp.navigator;

import android.view.View;
import androidx.core.view.o0;
import androidx.core.view.x0;
import androidx.databinding.ObservableField;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentActivity;
import androidx.fragment.app.FragmentManager;
import com.google.android.gms.measurement.internal.x;
import in.swiggy.android.activities.HomeActivity;
import in.swiggy.android.activities.QuickOverlayActivity;
import in.swiggy.android.mndutils.datamodel.ToolTipTargetData;
import in.swiggy.android.mvvm.home.viewmodel.w;
import in.swiggy.android.mxn.feature.instamart.TooltipHighlightFragment;
import in.swiggy.android.tejas.giftStore.models.ProductCardWidgetDataModel;
import java.util.Iterator;
import java.util.List;
import java.util.WeakHashMap;

/* JADX INFO: loaded from: classes4.dex */
public final class c {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final dagger.a f31350a;
    public final dagger.a b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public dagger.b f31351c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public dagger.a f31352d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public in.swiggy.android.imOverlay.multivariant.a f31353e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public dagger.b f31354f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public dagger.b f31355g;

    public c(dagger.a aVar, dagger.a aVar2, dagger.a aVar3) {
        aVar.getClass();
        aVar2.getClass();
        aVar3.getClass();
        this.f31350a = aVar2;
        this.b = aVar3;
    }

    public final void a(Fragment fragment) {
        FragmentManager supportFragmentManager;
        fragment.getClass();
        FragmentActivity activity = fragment.getActivity();
        if (activity == null || (supportFragmentManager = activity.getSupportFragmentManager()) == null || supportFragmentManager.isDestroyed()) {
            return;
        }
        String str = TooltipHighlightFragment.C0;
        Fragment fragmentFindFragmentByTag = supportFragmentManager.findFragmentByTag(TooltipHighlightFragment.C0);
        if (fragmentFindFragmentByTag instanceof TooltipHighlightFragment) {
            ((TooltipHighlightFragment) fragmentFindFragmentByTag).dismissAllowingStateLoss();
        }
    }

    public final void b(Fragment fragment, ProductCardWidgetDataModel productCardWidgetDataModel, List list) {
        fragment.getClass();
        list.getClass();
        Iterator it = list.iterator();
        while (it.hasNext()) {
            in.swiggy.android.mndutils.model.j jVar = (in.swiggy.android.mndutils.model.j) it.next();
            View view = jVar.b;
            String str = jVar.f57218a;
            WeakHashMap weakHashMap = x0.f10008a;
            o0.n(view, str);
        }
        int i2 = QuickOverlayActivity.L;
        FragmentActivity fragmentActivityRequireActivity = fragment.requireActivity();
        fragmentActivityRequireActivity.getClass();
        x.q(fragmentActivityRequireActivity, productCardWidgetDataModel, productCardWidgetDataModel.getProductId(), list);
    }

    public final void c(Fragment fragment, boolean z, ToolTipTargetData toolTipTargetData) {
        FragmentActivity activity;
        FragmentManager supportFragmentManager;
        w wVarV1;
        ObservableField observableField;
        fragment.getClass();
        toolTipTargetData.getClass();
        if (z) {
            FragmentActivity activity2 = fragment.getActivity();
            in.swiggy.android.feature.dbbpopup.datamodel.b bVar = null;
            HomeActivity homeActivity = activity2 instanceof HomeActivity ? (HomeActivity) activity2 : null;
            if (homeActivity != null && (wVarV1 = homeActivity.v1()) != null && (observableField = wVarV1.a4) != null) {
                bVar = (in.swiggy.android.feature.dbbpopup.datamodel.b) observableField.b;
            }
            if (bVar != null) {
                return;
            }
        }
        if (in.swiggy.android.dodineoutwidgets.di.a.z(fragment) && (activity = fragment.getActivity()) != null && (supportFragmentManager = activity.getSupportFragmentManager()) != null && in.swiggy.android.discovery.utils.g.a(supportFragmentManager)) {
            String str = TooltipHighlightFragment.C0;
            in.swiggy.android.dodineoutwidgets.di.a.M(in.swiggy.android.nux.fragments.b.H(toolTipTargetData), supportFragmentManager, TooltipHighlightFragment.C0, false);
        }
    }
}
