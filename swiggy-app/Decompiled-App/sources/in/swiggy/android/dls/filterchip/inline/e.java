package in.swiggy.android.dls.filterchip.inline;

import android.animation.ValueAnimator;

/* JADX INFO: loaded from: classes6.dex */
public final /* synthetic */ class e implements ValueAnimator.AnimatorUpdateListener {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f45108a;
    public final /* synthetic */ f b;

    public /* synthetic */ e(f fVar, int i2) {
        this.f45108a = i2;
        this.b = fVar;
    }

    @Override // android.animation.ValueAnimator.AnimatorUpdateListener
    public final void onAnimationUpdate(ValueAnimator valueAnimator) {
        int i2 = this.f45108a;
        f fVar = this.b;
        Object objF = com.appsflyer.internal.k.f(valueAnimator);
        switch (i2) {
            case 0:
                fVar.a(((Integer) objF).intValue());
                break;
            case 1:
                fVar.b(((Integer) objF).intValue());
                break;
            default:
                fVar.f45116i.setAlpha((int) (255.0f * ((Float) objF).floatValue()));
                fVar.invalidateSelf();
                break;
        }
    }
}
