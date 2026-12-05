package in.swiggy.android.blpathways.view;

import android.animation.ValueAnimator;
import android.view.View;
import android.view.animation.DecelerateInterpolator;
import androidx.appcompat.widget.a1;
import in.swiggy.android.categoryTab.TopNavigationTabBarV2;
import in.swiggy.android.feature.home.stackedwidget.DineoutSlidingSelectorLayout;
import kotlin.Triple;

/* JADX INFO: loaded from: classes3.dex */
public final /* synthetic */ class j implements Runnable {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f30704a;
    public final /* synthetic */ boolean b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ int f30705c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final /* synthetic */ Object f30706d;

    public /* synthetic */ j(int i2, int i3, View view, boolean z) {
        this.f30704a = i3;
        this.f30706d = view;
        this.f30705c = i2;
        this.b = z;
    }

    @Override // java.lang.Runnable
    public final void run() {
        int i2 = this.f30704a;
        boolean z = this.b;
        int i3 = this.f30705c;
        Object obj = this.f30706d;
        switch (i2) {
            case 0:
                final n nVar = (n) obj;
                if (!z) {
                    nVar.d(i3, 10);
                } else {
                    DecelerateInterpolator decelerateInterpolator = nVar.f30722h;
                    BlPathwaysIndicatorView blPathwaysIndicatorView = nVar.f30716a;
                    s sVar = nVar.b;
                    if (sVar != null) {
                        ValueAnimator valueAnimator = nVar.f30718d;
                        if (valueAnimator != null) {
                            valueAnimator.cancel();
                        }
                        nVar.f30718d = null;
                        nVar.f30721g = false;
                        sVar.b(i3);
                        int i4 = sVar.i(i3);
                        Triple tripleH = in.swiggy.android.swiggylynx.utils.f.h(sVar, i3, blPathwaysIndicatorView);
                        if (tripleH != null && blPathwaysIndicatorView.getBarWidth$blpathways() > in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO) {
                            float fFloatValue = ((Number) tripleH.f87271a).floatValue();
                            final float fFloatValue2 = ((Number) tripleH.b).floatValue();
                            final float f2 = fFloatValue - i4;
                            blPathwaysIndicatorView.setIndicatorContentHeight(((Number) tripleH.f87272c).intValue());
                            if (i4 != 0) {
                                sVar.c(i4, decelerateInterpolator, nVar.f30723i);
                            }
                            final float startX$blpathways = blPathwaysIndicatorView.getStartX$blpathways();
                            final float barWidth$blpathways = blPathwaysIndicatorView.getBarWidth$blpathways();
                            final ValueAnimator valueAnimatorOfFloat = ValueAnimator.ofFloat(in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, 1.0f);
                            valueAnimatorOfFloat.setDuration(nVar.f30723i);
                            valueAnimatorOfFloat.setInterpolator(decelerateInterpolator);
                            valueAnimatorOfFloat.addUpdateListener(new ValueAnimator.AnimatorUpdateListener() { // from class: in.swiggy.android.blpathways.view.m
                                @Override // android.animation.ValueAnimator.AnimatorUpdateListener
                                public final void onAnimationUpdate(ValueAnimator valueAnimator2) {
                                    valueAnimator2.getClass();
                                    float animatedFraction = valueAnimatorOfFloat.getAnimatedFraction();
                                    BlPathwaysIndicatorView blPathwaysIndicatorView2 = nVar.f30716a;
                                    float f3 = f2;
                                    float f4 = startX$blpathways;
                                    float fA = a1.a(f3, f4, animatedFraction, f4);
                                    float f5 = fFloatValue2;
                                    float f6 = barWidth$blpathways;
                                    blPathwaysIndicatorView2.a(fA, a1.a(f5, f6, animatedFraction, f6));
                                }
                            });
                            valueAnimatorOfFloat.addListener(new com.google.android.material.tabs.f(nVar, i3, 1));
                            valueAnimatorOfFloat.start();
                            nVar.f30718d = valueAnimatorOfFloat;
                        } else if (i4 == 0) {
                            nVar.d(i3, 10);
                        } else {
                            sVar.c(i4, decelerateInterpolator, nVar.f30723i);
                        }
                    } else {
                        nVar.f30721g = false;
                    }
                }
                break;
            case 1:
                TopNavigationTabBarV2 topNavigationTabBarV2 = (TopNavigationTabBarV2) obj;
                int i5 = TopNavigationTabBarV2.B;
                if (!z) {
                    if (i3 < 0) {
                        i3 = 0;
                    }
                    topNavigationTabBarV2.scrollTo(i3, 0);
                } else {
                    if (i3 < 0) {
                        i3 = 0;
                    }
                    topNavigationTabBarV2.smoothScrollTo(i3, 0);
                }
                break;
            case 2:
                DineoutSlidingSelectorLayout.b((DineoutSlidingSelectorLayout) obj, i3, z);
                break;
            default:
                View view = (View) obj;
                if (view.getHeight() > 0 && i3 > 0) {
                    ValueAnimator valueAnimatorOfInt = ValueAnimator.ofInt(view.getHeight(), i3);
                    valueAnimatorOfInt.addUpdateListener(new com.swiggy.android.dw.renderer.view.utils.video.b(view, 15));
                    valueAnimatorOfInt.setDuration(z ? 250L : 0L);
                    valueAnimatorOfInt.start();
                }
                break;
        }
    }

    public /* synthetic */ j(int i2, boolean z, Object obj, int i3) {
        this.f30704a = i3;
        this.b = z;
        this.f30706d = obj;
        this.f30705c = i2;
    }
}
