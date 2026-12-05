package in.swiggy.android.blpathways.view;

import android.animation.ValueAnimator;
import android.view.animation.DecelerateInterpolator;
import kotlin.Triple;

/* JADX INFO: loaded from: classes3.dex */
public final class n {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final BlPathwaysIndicatorView f30716a;
    public s b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public Integer f30717c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public ValueAnimator f30718d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public boolean f30719e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public boolean f30720f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public boolean f30721g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final DecelerateInterpolator f30722h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public long f30723i;

    public n(BlPathwaysIndicatorView blPathwaysIndicatorView) {
        blPathwaysIndicatorView.getClass();
        this.f30716a = blPathwaysIndicatorView;
        this.f30722h = new DecelerateInterpolator();
        this.f30723i = 300L;
    }

    public final void a(Triple triple) {
        float fFloatValue = ((Number) triple.f87271a).floatValue();
        float fFloatValue2 = ((Number) triple.b).floatValue();
        int iIntValue = ((Number) triple.f87272c).intValue();
        Integer num = this.f30717c;
        s sVar = this.b;
        float fadeStartX = (sVar == null || num == null || sVar.d(num.intValue())) ? in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO : sVar.getFadeStartX();
        BlPathwaysIndicatorView blPathwaysIndicatorView = this.f30716a;
        blPathwaysIndicatorView.setDrawingStartX(fadeStartX);
        blPathwaysIndicatorView.setIndicatorContentHeight(iIntValue);
        blPathwaysIndicatorView.a(fFloatValue, fFloatValue2);
    }

    public final boolean b() {
        ValueAnimator valueAnimator = this.f30718d;
        return (valueAnimator != null && valueAnimator.isRunning()) || this.f30721g;
    }

    public final void c() {
        Integer num = this.f30717c;
        if (num != null) {
            int iIntValue = num.intValue();
            s sVar = this.b;
            if (sVar != null) {
                f(sVar, iIntValue);
            }
            if (b()) {
                this.f30719e = true;
            }
            if (this.f30720f) {
                return;
            }
            if (sVar != null) {
                this.f30720f = true;
                sVar.e(new l(this, sVar, 0));
            } else {
                if (b()) {
                    return;
                }
                this.f30716a.post(new k(this, iIntValue, 0));
            }
        }
    }

    public final void d(int i2, int i3) {
        s sVar;
        if (b() || (sVar = this.b) == null) {
            return;
        }
        ValueAnimator valueAnimator = this.f30718d;
        if (valueAnimator != null) {
            valueAnimator.cancel();
        }
        Triple triple = null;
        this.f30718d = null;
        this.f30717c = Integer.valueOf(i2);
        BlPathwaysIndicatorView blPathwaysIndicatorView = this.f30716a;
        blPathwaysIndicatorView.getClass();
        Triple tripleH = in.swiggy.android.swiggylynx.utils.f.h(sVar, i2, blPathwaysIndicatorView);
        if (tripleH != null) {
            float fFloatValue = ((Number) tripleH.f87271a).floatValue();
            float fFloatValue2 = ((Number) tripleH.b).floatValue();
            int iIntValue = ((Number) tripleH.f87272c).intValue();
            float width = blPathwaysIndicatorView.getWidth();
            if (width > in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO) {
                float fC = kotlin.ranges.r.c(fFloatValue, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, width);
                triple = new Triple(Float.valueOf(fC), Float.valueOf(kotlin.ranges.r.c(fFloatValue + fFloatValue2, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, width) - fC), Integer.valueOf(iIntValue));
            }
        }
        if (triple != null) {
            a(triple);
        } else if (i3 > 0) {
            blPathwaysIndicatorView.post(new androidx.camera.core.processing.j(this, i2, i3, 1));
        }
    }

    public final void e() {
        s sVar;
        Integer num;
        if (b() || (sVar = this.b) == null || (num = this.f30717c) == null) {
            return;
        }
        int iIntValue = num.intValue();
        f(sVar, iIntValue);
        boolean zG = sVar.g(iIntValue);
        BlPathwaysIndicatorView blPathwaysIndicatorView = this.f30716a;
        if (!zG) {
            blPathwaysIndicatorView.a(blPathwaysIndicatorView.getStartX$blpathways(), in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO);
            return;
        }
        Triple tripleH = in.swiggy.android.swiggylynx.utils.f.h(sVar, iIntValue, blPathwaysIndicatorView);
        if (tripleH == null) {
            return;
        }
        a(tripleH);
    }

    public final void f(s sVar, int i2) {
        boolean zM = sVar.m();
        BlPathwaysIndicatorView blPathwaysIndicatorView = this.f30716a;
        blPathwaysIndicatorView.setVerticalOrientation(zM);
        blPathwaysIndicatorView.setDrawingStartX(sVar.d(i2) ? in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO : sVar.getFadeStartX());
    }
}
