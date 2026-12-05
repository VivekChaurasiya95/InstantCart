package androidx.constraintlayout.motion.widget;

import android.view.animation.Interpolator;

/* JADX INFO: loaded from: classes3.dex */
public final class o implements Interpolator {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f9373a;
    public final /* synthetic */ androidx.constraintlayout.core.motion.utils.e b;

    public /* synthetic */ o(androidx.constraintlayout.core.motion.utils.e eVar, int i2) {
        this.f9373a = i2;
        this.b = eVar;
    }

    @Override // android.animation.TimeInterpolator
    public final float getInterpolation(float f2) {
        double dA;
        switch (this.f9373a) {
            case 0:
                dA = this.b.a(f2);
                break;
            case 1:
                dA = this.b.a(f2);
                break;
            default:
                dA = this.b.a(f2);
                break;
        }
        return (float) dA;
    }
}
