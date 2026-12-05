package androidx.swiperefreshlayout.widget;

import android.animation.ValueAnimator;

/* JADX INFO: loaded from: classes.dex */
public final class b implements ValueAnimator.AnimatorUpdateListener {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ d f12026a;
    public final /* synthetic */ e b;

    public b(e eVar, d dVar) {
        this.b = eVar;
        this.f12026a = dVar;
    }

    @Override // android.animation.ValueAnimator.AnimatorUpdateListener
    public final void onAnimationUpdate(ValueAnimator valueAnimator) {
        float fFloatValue = ((Float) valueAnimator.getAnimatedValue()).floatValue();
        d dVar = this.f12026a;
        e.d(fFloatValue, dVar);
        e eVar = this.b;
        eVar.a(fFloatValue, dVar, false);
        eVar.invalidateSelf();
    }
}
