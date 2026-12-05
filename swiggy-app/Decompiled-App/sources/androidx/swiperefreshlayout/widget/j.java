package androidx.swiperefreshlayout.widget;

import android.view.animation.Animation;
import android.view.animation.Transformation;

/* JADX INFO: loaded from: classes.dex */
public final class j extends Animation {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f12054a;
    public final /* synthetic */ m b;

    public /* synthetic */ j(m mVar, int i2) {
        this.f12054a = i2;
        this.b = mVar;
    }

    @Override // android.view.animation.Animation
    public final void applyTransformation(float f2, Transformation transformation) {
        int i2 = this.f12054a;
        m mVar = this.b;
        switch (i2) {
            case 0:
                boolean z = mVar.F;
                int iAbs = mVar.w;
                if (!z) {
                    iAbs -= Math.abs(mVar.v);
                }
                int i3 = mVar.u;
                mVar.setTargetOffsetTopAndBottom((i3 + ((int) ((iAbs - i3) * f2))) - mVar.s.getTop());
                e eVar = mVar.y;
                float f3 = 1.0f - f2;
                d dVar = eVar.f12043a;
                if (f3 != dVar.p) {
                    dVar.p = f3;
                }
                eVar.invalidateSelf();
                break;
            default:
                mVar.e(f2);
                break;
        }
    }
}
