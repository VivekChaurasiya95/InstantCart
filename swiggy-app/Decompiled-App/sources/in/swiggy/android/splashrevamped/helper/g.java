package in.swiggy.android.splashrevamped.helper;

import android.graphics.Path;
import android.graphics.PathMeasure;
import android.view.View;
import android.view.ViewStub;
import in.swiggy.android.composer.common.m;
import in.swiggy.android.discovery.viewmodels.i;
import in.swiggy.android.splashrevamped.fragment.SplashLocationFragmentRevamped;
import in.swiggy.android.splashrevamped.view.CorneredIconView;
import in.swiggy.android.view.VisibilityControlledShimmerFrameLayout;
import kotlin.collections.x;

/* JADX INFO: loaded from: classes7.dex */
public final class g {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final SplashLocationFragmentRevamped f64643a;
    public final in.swiggy.android.splashrevamped.fragment.b b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public m f64644c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public m f64645d;

    public g(SplashLocationFragmentRevamped splashLocationFragmentRevamped, in.swiggy.android.splashrevamped.fragment.b bVar) {
        this.f64643a = splashLocationFragmentRevamped;
        this.b = bVar;
    }

    public final VisibilityControlledShimmerFrameLayout a() {
        View view;
        in.swiggy.android.splash_revamped.databinding.a aVar = this.f64643a.g1;
        if (aVar == null || (view = aVar.f10142e) == null) {
            return null;
        }
        return (VisibilityControlledShimmerFrameLayout) view.findViewById(in.swiggy.android.splash_revamped.c.aggregated_shimmer);
    }

    public final View b(boolean z) {
        androidx.compose.runtime.internal.b bVar;
        ViewStub viewStub;
        in.swiggy.android.splash_revamped.databinding.a aVar = this.f64643a.g1;
        if (aVar == null || (bVar = aVar.z) == null) {
            return null;
        }
        if (bVar.m()) {
            return (View) bVar.f6553c;
        }
        if (!z || (viewStub = (ViewStub) bVar.f6552a) == null) {
            return null;
        }
        return viewStub.inflate();
    }

    public final void c(boolean z) {
        in.swiggy.android.splash_revamped.databinding.f fVar;
        View view;
        if (((Boolean) this.b.invoke()).booleanValue()) {
            if (!z) {
                VisibilityControlledShimmerFrameLayout visibilityControlledShimmerFrameLayoutA = a();
                if (visibilityControlledShimmerFrameLayoutA != null) {
                    visibilityControlledShimmerFrameLayoutA.stopShimmer();
                }
                VisibilityControlledShimmerFrameLayout visibilityControlledShimmerFrameLayoutA2 = a();
                if (visibilityControlledShimmerFrameLayoutA2 != null) {
                    visibilityControlledShimmerFrameLayoutA2.setVisibility(8);
                }
                View viewB = b(false);
                if (viewB != null) {
                    viewB.setVisibility(8);
                    return;
                }
                return;
            }
            View viewB2 = b(true);
            if (viewB2 != null) {
                viewB2.setVisibility(0);
            }
            VisibilityControlledShimmerFrameLayout visibilityControlledShimmerFrameLayoutA3 = a();
            if (visibilityControlledShimmerFrameLayoutA3 != null) {
                visibilityControlledShimmerFrameLayoutA3.setVisibility(0);
            }
            VisibilityControlledShimmerFrameLayout visibilityControlledShimmerFrameLayoutA4 = a();
            if (visibilityControlledShimmerFrameLayoutA4 != null) {
                visibilityControlledShimmerFrameLayoutA4.startShimmer();
            }
            in.swiggy.android.splash_revamped.databinding.a aVar = this.f64643a.g1;
            if (aVar == null || (fVar = aVar.A) == null || (view = fVar.f10142e) == null) {
                return;
            }
            view.setVisibility(8);
        }
    }

    public final void d() {
        m mVar = this.f64644c;
        SplashLocationFragmentRevamped splashLocationFragmentRevamped = this.f64643a;
        if (mVar != null) {
            ((i) ((in.swiggy.android.splashrevamped.viewmodel.a) splashLocationFragmentRevamped.u1()).e4()).J.y3(mVar);
        }
        m mVar2 = this.f64645d;
        if (mVar2 != null) {
            ((i) ((in.swiggy.android.splashrevamped.viewmodel.a) splashLocationFragmentRevamped.u1()).e4()).m0.y3(mVar2);
        }
    }

    public final void e(in.swiggy.android.splash_revamped.databinding.a aVar) {
        SplashLocationFragmentRevamped splashLocationFragmentRevamped = this.f64643a;
        if (splashLocationFragmentRevamped.isAdded()) {
            int[] iArr = new int[2];
            aVar.w.getIconIvBinding().getLocationOnScreen(iArr);
            aVar.w.getIconIvBinding().setAlpha(in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO);
            in.swiggy.android.splashrevamped.viewmodel.a aVar2 = (in.swiggy.android.splashrevamped.viewmodel.a) splashLocationFragmentRevamped.u1();
            aVar2.getClass();
            aVar2.c0 = iArr;
            if (splashLocationFragmentRevamped.A1().a()) {
                ((in.swiggy.android.splash_revamped.databinding.d) splashLocationFragmentRevamped.t1()).A.F(in.swiggy.android.splash_revamped.c.shimmer);
                return;
            }
            float f2 = splashLocationFragmentRevamped.getResources().getDisplayMetrics().density;
            CorneredIconView corneredIconView = ((in.swiggy.android.splash_revamped.databinding.d) splashLocationFragmentRevamped.t1()).D;
            corneredIconView.getClass();
            float x = corneredIconView.getX();
            float y = corneredIconView.getY();
            Integer numB = x.B(0, ((in.swiggy.android.splashrevamped.viewmodel.a) splashLocationFragmentRevamped.u1()).c0);
            float f3 = 9.5f * f2;
            float fIntValue = (numB != null ? numB.intValue() : 0) - f3;
            Integer numB2 = x.B(1, ((in.swiggy.android.splashrevamped.viewmodel.a) splashLocationFragmentRevamped.u1()).c0);
            float fIntValue2 = (numB2 != null ? numB2.intValue() : 0) - f3;
            float dimensionPixelSize = splashLocationFragmentRevamped.getResources().getDimensionPixelSize(in.swiggy.android.splash_revamped.b.curve) + y;
            Path path = new Path();
            path.moveTo(x, y);
            path.quadTo((x + fIntValue) / 2.0f, dimensionPixelSize, fIntValue, fIntValue2);
            ((in.swiggy.android.splash_revamped.databinding.d) splashLocationFragmentRevamped.t1()).D.setPath(new PathMeasure(path, false));
            Path path2 = new Path();
            path2.moveTo(fIntValue, fIntValue2);
            path2.lineTo(fIntValue, fIntValue2 - (12.0f * f2));
            path2.lineTo(fIntValue, fIntValue2);
            ((in.swiggy.android.splash_revamped.databinding.d) splashLocationFragmentRevamped.t1()).D.setBouncePath(path2);
            CorneredIconView corneredIconView2 = ((in.swiggy.android.splash_revamped.databinding.d) splashLocationFragmentRevamped.t1()).D;
            corneredIconView2.u = corneredIconView2.o;
            corneredIconView2.t = Integer.valueOf(corneredIconView2.f64658k);
            ((in.swiggy.android.splash_revamped.databinding.d) splashLocationFragmentRevamped.t1()).D.setFinalTintColor(Integer.valueOf(splashLocationFragmentRevamped.requireContext().getColor(com.bumptech.glide.d.h0(((in.swiggy.android.dependencyconfig.d) splashLocationFragmentRevamped.v1()).a()) ? in.swiggy.android.dls.g.slateAlpha92 : in.swiggy.android.dls.g.orange1)));
            ((in.swiggy.android.splash_revamped.databinding.d) splashLocationFragmentRevamped.t1()).D.setFinalBackgroundColor(Integer.valueOf(splashLocationFragmentRevamped.requireContext().getColor(in.swiggy.android.commonsui.ui.f.transparent)));
            CorneredIconView corneredIconView3 = ((in.swiggy.android.splash_revamped.databinding.d) splashLocationFragmentRevamped.t1()).D;
            corneredIconView3.f64658k = 0;
            corneredIconView3.f64659l = null;
            corneredIconView3.invalidate();
            ((in.swiggy.android.splash_revamped.databinding.d) splashLocationFragmentRevamped.t1()).A.F(in.swiggy.android.splash_revamped.c.shimmer);
        }
    }
}
