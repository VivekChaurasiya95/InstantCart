package com.facebook.shimmer;

import android.graphics.Rect;
import android.view.View;
import android.view.ViewTreeObserver;
import in.swiggy.android.clusterwidget.masthead.i;
import in.swiggy.android.commons.utils.imageutil.BusinessLine;
import in.swiggy.android.dls.tilt.b;
import in.swiggy.android.dls.tilt.c;
import in.swiggy.android.mxn.feature.dineout.featureAds.ui.AnimatedFeaturedDineoutWidget;

/* JADX INFO: loaded from: classes3.dex */
public final /* synthetic */ class a implements ViewTreeObserver.OnGlobalLayoutListener {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f16399a;
    public final /* synthetic */ Object b;

    public /* synthetic */ a(Object obj, int i2) {
        this.f16399a = i2;
        this.b = obj;
    }

    @Override // android.view.ViewTreeObserver.OnGlobalLayoutListener
    public final void onGlobalLayout() {
        int i2 = this.f16399a;
        Object obj = this.b;
        switch (i2) {
            case 0:
                ScreenIdleAndInViewportShimmerFrameLayout.runIfInViewportShimmerAnimation$lambda$0((ScreenIdleAndInViewportShimmerFrameLayout) obj);
                break;
            case 1:
                i iVar = (i) obj;
                if (iVar.b != BusinessLine.Instamart) {
                    iVar.C();
                }
                break;
            case 2:
                b bVar = (b) obj;
                in.swiggy.android.dls.tilt.model.b bVar2 = bVar.f45244c;
                View view = bVar.f45243a;
                if (bVar2 != null && view.getWidth() > 0 && view.getHeight() > 0) {
                    bVar.a(bVar2, bVar.f45245d);
                    break;
                }
                break;
            case 3:
                c cVar = (c) obj;
                View view2 = cVar.f45247a;
                if (view2.getWidth() > 0 && view2.getHeight() > 0) {
                    in.swiggy.android.dls.tilt.a aVar = cVar.f45258m;
                    if (aVar != null) {
                        aVar.a(in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, cVar.b.f45263a);
                    }
                    view2.invalidate();
                    a aVar2 = cVar.n;
                    if (aVar2 != null) {
                        view2.getViewTreeObserver().removeOnGlobalLayoutListener(aVar2);
                    }
                    cVar.n = null;
                    break;
                }
                break;
            default:
                AnimatedFeaturedDineoutWidget animatedFeaturedDineoutWidget = (AnimatedFeaturedDineoutWidget) obj;
                int i3 = AnimatedFeaturedDineoutWidget.f58573m;
                Rect rect = new Rect();
                in.swiggy.android.mxn.databinding.a aVar3 = animatedFeaturedDineoutWidget.f58583k;
                aVar3.y.getGlobalVisibleRect(rect);
                boolean z = rect.height() >= aVar3.y.getHeight() / 2;
                animatedFeaturedDineoutWidget.f58580h = z;
                if (!z) {
                    animatedFeaturedDineoutWidget.t();
                    break;
                } else if (animatedFeaturedDineoutWidget.f58578f == null && !animatedFeaturedDineoutWidget.f58581i) {
                    in.swiggy.android.mxn.feature.dineout.featureAds.model.a aVar4 = animatedFeaturedDineoutWidget.f58574a;
                    animatedFeaturedDineoutWidget.q(aVar4 != null ? aVar4.f58561a : 0);
                    break;
                }
                break;
        }
    }
}
