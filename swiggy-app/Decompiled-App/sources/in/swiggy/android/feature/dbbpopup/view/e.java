package in.swiggy.android.feature.dbbpopup.view;

import android.view.animation.Animation;
import com.facebook.shimmer.Shimmer;
import com.facebook.shimmer.ShimmerFrameLayout;

/* JADX INFO: loaded from: classes6.dex */
public final class e implements Animation.AnimationListener {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ FYICrouton f48408a;

    public e(FYICrouton fYICrouton) {
        this.f48408a = fYICrouton;
    }

    @Override // android.view.animation.Animation.AnimationListener
    public final void onAnimationEnd(Animation animation) {
        in.swiggy.android.tejas.feature.home.model.pageconfig.dbbpopup.f fVar;
        in.swiggy.android.tejas.feature.home.model.pageconfig.dbbpopup.f fVar2;
        String strA;
        FYICrouton fYICrouton = this.f48408a;
        in.swiggy.android.feature.dbbpopup.datamodel.e eVar = fYICrouton.b;
        if ((eVar != null ? eVar.f48318j : null) == null) {
            return;
        }
        ShimmerFrameLayout shimmerFrameLayout = fYICrouton.f48382a.A;
        int iN = (eVar == null || (fVar2 = eVar.f48318j) == null || (strA = fVar2.a()) == null) ? -1073741825 : in.swiggy.android.foodcartcommons.services.c.N(strA, 0);
        in.swiggy.android.feature.dbbpopup.datamodel.e eVar2 = fYICrouton.b;
        shimmerFrameLayout.setShimmer(new Shimmer.ColorHighlightBuilder().setHighlightColor(iN).setDuration(2500L).setRepeatDelay(1500L).setRepeatCount(((eVar2 == null || (fVar = eVar2.f48318j) == null) ? 1 : fVar.b()) - 1).setTilt(30.0f).setHighlightAlpha(0.8f).setBaseAlpha(in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO).setFixedWidth(shimmerFrameLayout.getResources().getDimensionPixelSize(in.swiggy.android.commonsui.ui.g.dimen_100dp)).build());
        shimmerFrameLayout.startShimmer();
    }

    @Override // android.view.animation.Animation.AnimationListener
    public final void onAnimationRepeat(Animation animation) {
    }

    @Override // android.view.animation.Animation.AnimationListener
    public final void onAnimationStart(Animation animation) {
    }
}
