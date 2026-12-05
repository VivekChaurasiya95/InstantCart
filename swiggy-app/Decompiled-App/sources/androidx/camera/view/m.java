package androidx.camera.view;

import android.animation.ValueAnimator;
import androidx.camera.core.s0;
import androidx.camera.core.t0;
import java.util.Objects;

/* JADX INFO: loaded from: classes3.dex */
public final class m implements s0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public float f2013a;
    public ValueAnimator b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ o f2014c;

    public m(o oVar) {
        this.f2014c = oVar;
    }

    @Override // androidx.camera.core.s0
    public final void a(long j2, t0 t0Var) {
        in.swiggy.android.instamart_widgets.di.b.s("ScreenFlashView", "ScreenFlash#apply");
        o oVar = this.f2014c;
        this.f2013a = oVar.getBrightness();
        oVar.setBrightness(1.0f);
        ValueAnimator valueAnimator = this.b;
        if (valueAnimator != null) {
            valueAnimator.cancel();
        }
        Objects.requireNonNull(t0Var);
        androidx.activity.o oVar2 = new androidx.activity.o(t0Var, 16);
        in.swiggy.android.instamart_widgets.di.b.s("ScreenFlashView", "animateToFullOpacity");
        ValueAnimator valueAnimatorOfFloat = ValueAnimator.ofFloat(in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, 1.0f);
        valueAnimatorOfFloat.setDuration(oVar.getVisibilityRampUpAnimationDurationMillis());
        valueAnimatorOfFloat.addUpdateListener(new l(oVar, 0));
        valueAnimatorOfFloat.addListener(new n(oVar2, 0));
        valueAnimatorOfFloat.start();
        this.b = valueAnimatorOfFloat;
    }

    @Override // androidx.camera.core.s0
    public final void clear() {
        in.swiggy.android.instamart_widgets.di.b.s("ScreenFlashView", "ScreenFlash#clearScreenFlashUi");
        ValueAnimator valueAnimator = this.b;
        if (valueAnimator != null) {
            valueAnimator.cancel();
            this.b = null;
        }
        o oVar = this.f2014c;
        oVar.setAlpha(in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO);
        oVar.setBrightness(this.f2013a);
    }
}
