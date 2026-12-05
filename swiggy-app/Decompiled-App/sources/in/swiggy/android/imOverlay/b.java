package in.swiggy.android.imOverlay;

import android.view.LayoutInflater;
import android.view.View;
import androidx.fragment.app.Fragment;
import in.swiggy.android.imOverlay.ui.MiniMxnFragment;
import in.swiggy.android.instamartcommons.fragments.splitPageOverlay.SplitPageOverlayFragment;
import in.swiggy.android.mndutils.interfaces.r;
import in.swiggy.android.swiggylocation.utils.LocationPermissionState;
import in.swiggy.android.tejas.commons.feature.discovery.pageskeleton.model.BottomBarItemThemeConfig;
import in.swiggy.android.tejas.commons.listing.analytics.model.AnalyticsData;
import in.swiggy.android.tejas.commons.listing.grid.model.ThemeType;
import in.swiggy.dls.componentkit.snackbar.datamodels.g;
import java.lang.ref.WeakReference;
import java.util.HashMap;
import java.util.List;
import kotlin.Result;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.k;

/* JADX INFO: loaded from: classes6.dex */
public final class b implements r {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f52522a = 1;
    public final Object b;

    public b(Fragment fragment) {
        fragment.getClass();
        this.b = fragment;
    }

    @Override // in.swiggy.android.mndutils.interfaces.r
    public final void a(String str) {
        int i2 = this.f52522a;
    }

    @Override // in.swiggy.android.mndutils.interfaces.r
    public final void c() {
        int i2 = this.f52522a;
    }

    @Override // in.swiggy.android.mndutils.interfaces.r
    public final void d(boolean z) {
        int i2 = this.f52522a;
    }

    @Override // in.swiggy.android.mndutils.interfaces.r
    public final View g() {
        switch (this.f52522a) {
        }
        return null;
    }

    @Override // in.swiggy.android.mndutils.interfaces.r
    public final void h(View view) {
        int i2 = this.f52522a;
    }

    @Override // in.swiggy.android.mndutils.interfaces.r
    public final void i(BottomBarItemThemeConfig bottomBarItemThemeConfig, ThemeType themeType) {
        int i2 = this.f52522a;
    }

    @Override // in.swiggy.android.mndutils.interfaces.r
    public final void j(g gVar, View view) {
        int i2 = this.f52522a;
        Object obj = this.b;
        switch (i2) {
            case 0:
                gVar.getClass();
                Object obj2 = ((WeakReference) obj).get();
                MiniMxnFragment miniMxnFragment = obj2 instanceof MiniMxnFragment ? (MiniMxnFragment) obj2 : null;
                if (miniMxnFragment == null) {
                    return;
                }
                try {
                    k kVar = Result.b;
                    View view2 = miniMxnFragment.getView();
                    if (view2 != null) {
                        dagger.a aVar = miniMxnFragment.d2;
                        if (aVar == null) {
                            Intrinsics.l("resourceService");
                            throw null;
                        }
                        int iN = ((in.swiggy.android.mvvm.services.k) aVar.get()).n(in.swiggy.android.commonsui.ui.g.dimen_16dp);
                        LayoutInflater.Factory activity = miniMxnFragment.getActivity();
                        if ((activity instanceof in.swiggy.android.commonapp_kit.interfaces.b ? (in.swiggy.android.commonapp_kit.interfaces.b) activity : null) == null) {
                            dagger.a aVar2 = miniMxnFragment.d2;
                            if (aVar2 == null) {
                                Intrinsics.l("resourceService");
                                throw null;
                            }
                            iN += ((in.swiggy.android.mvvm.services.k) aVar2.get()).e();
                        }
                        in.swiggy.dls.componentkit.snackbar.helpers.c.e(view2, gVar, view, iN, false, 16).c();
                        return;
                    }
                    return;
                } catch (Throwable th) {
                    k kVar2 = Result.b;
                    new Result.Failure(th);
                    return;
                }
            default:
                gVar.getClass();
                Fragment fragment = (Fragment) obj;
                SplitPageOverlayFragment splitPageOverlayFragment = fragment instanceof SplitPageOverlayFragment ? (SplitPageOverlayFragment) fragment : null;
                if (splitPageOverlayFragment == null) {
                    return;
                }
                try {
                    k kVar3 = Result.b;
                    View view3 = splitPageOverlayFragment.getView();
                    if (view3 != null) {
                        dagger.a aVar3 = splitPageOverlayFragment.y1;
                        if (aVar3 == null) {
                            Intrinsics.l("resourceService");
                            throw null;
                        }
                        int iN2 = ((in.swiggy.android.mvvm.services.k) aVar3.get()).n(in.swiggy.android.commonsui.ui.g.dimen_16dp);
                        if (in.swiggy.android.widget.list.expandable.cta.di.a.Q(splitPageOverlayFragment) == null) {
                            dagger.a aVar4 = splitPageOverlayFragment.y1;
                            if (aVar4 == null) {
                                Intrinsics.l("resourceService");
                                throw null;
                            }
                            iN2 += ((in.swiggy.android.mvvm.services.k) aVar4.get()).e();
                        }
                        in.swiggy.dls.componentkit.snackbar.helpers.c.e(view3, gVar, view, iN2, false, 16).c();
                        return;
                    }
                    return;
                } catch (Throwable th2) {
                    k kVar4 = Result.b;
                    new Result.Failure(th2);
                    return;
                }
        }
    }

    @Override // in.swiggy.android.mndutils.interfaces.r
    public final void k() {
        int i2 = this.f52522a;
    }

    @Override // in.swiggy.android.mndutils.interfaces.r
    public final void l(List list, View view, HashMap map, AnalyticsData analyticsData, Function2 function2) {
        int i2 = this.f52522a;
        list.getClass();
        view.getClass();
        map.getClass();
        function2.getClass();
    }

    @Override // in.swiggy.android.mndutils.interfaces.r
    public final void m(LocationPermissionState locationPermissionState) {
        int i2 = this.f52522a;
        locationPermissionState.getClass();
    }

    @Override // in.swiggy.android.mndutils.interfaces.r
    public final View o() {
        switch (this.f52522a) {
        }
        return null;
    }

    @Override // in.swiggy.android.mndutils.interfaces.r
    public final void p(boolean z) {
        int i2 = this.f52522a;
    }

    public b(WeakReference weakReference) {
        weakReference.getClass();
        this.b = weakReference;
    }

    private final void r() {
    }

    private final void s() {
    }

    private final void t() {
    }

    private final void u() {
    }

    private final void A(boolean z) {
    }

    private final void D(View view) {
    }

    private final void E(View view) {
    }

    private final void v(boolean z) {
    }

    private final void w(boolean z) {
    }

    private final void x(String str) {
    }

    private final void y(String str) {
    }

    private final void z(boolean z) {
    }

    private final void B(BottomBarItemThemeConfig bottomBarItemThemeConfig, ThemeType themeType) {
    }

    private final void C(BottomBarItemThemeConfig bottomBarItemThemeConfig, ThemeType themeType) {
    }
}
