package in.swiggy.android.commonsui.ui.view;

import android.animation.ValueAnimator;

/* JADX INFO: loaded from: classes4.dex */
public final /* synthetic */ class b implements ValueAnimator.AnimatorUpdateListener {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f32472a;
    public final /* synthetic */ d b;

    public /* synthetic */ b(d dVar, int i2) {
        this.f32472a = i2;
        this.b = dVar;
    }

    @Override // android.animation.ValueAnimator.AnimatorUpdateListener
    public final void onAnimationUpdate(ValueAnimator valueAnimator) {
        int i2 = this.f32472a;
        d dVar = this.b;
        Object objF = com.appsflyer.internal.k.f(valueAnimator);
        switch (i2) {
            case 0:
                dVar.e(((Float) objF).floatValue());
                break;
            default:
                dVar.f32477e.setAlpha(((Integer) objF).intValue());
                dVar.invalidateSelf();
                break;
        }
    }
}
