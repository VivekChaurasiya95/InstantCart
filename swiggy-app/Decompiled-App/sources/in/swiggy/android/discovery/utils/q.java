package in.swiggy.android.discovery.utils;

import android.animation.ValueAnimator;

/* JADX INFO: loaded from: classes6.dex */
public final /* synthetic */ class q implements ValueAnimator.AnimatorUpdateListener {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f43221a;
    public final /* synthetic */ s b;

    public /* synthetic */ q(s sVar, int i2) {
        this.f43221a = i2;
        this.b = sVar;
    }

    @Override // android.animation.ValueAnimator.AnimatorUpdateListener
    public final void onAnimationUpdate(ValueAnimator valueAnimator) {
        int i2 = this.f43221a;
        s sVar = this.b;
        Object objF = com.appsflyer.internal.k.f(valueAnimator);
        switch (i2) {
            case 0:
                sVar.f43231j.f(((Float) objF).floatValue());
                break;
            default:
                sVar.f43231j.f(((Float) objF).floatValue());
                break;
        }
    }
}
