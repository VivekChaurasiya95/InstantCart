package androidx.swiperefreshlayout.widget;

import android.view.animation.Animation;
import android.view.animation.Transformation;

/* JADX INFO: loaded from: classes3.dex */
public final class g extends Animation {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f12049a;
    public final /* synthetic */ m b;

    public /* synthetic */ g(m mVar, int i2) {
        this.f12049a = i2;
        this.b = mVar;
    }

    @Override // android.view.animation.Animation
    public final void applyTransformation(float f2, Transformation transformation) {
        int i2 = this.f12049a;
        m mVar = this.b;
        switch (i2) {
            case 0:
                mVar.setAnimationProgress(f2);
                break;
            default:
                mVar.setAnimationProgress(1.0f - f2);
                break;
        }
    }
}
