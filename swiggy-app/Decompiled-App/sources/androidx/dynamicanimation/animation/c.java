package androidx.dynamicanimation.animation;

import android.view.View;

/* JADX INFO: loaded from: classes3.dex */
public final class c extends in.swiggy.android.widget.clustercard.di.a {
    public final /* synthetic */ int b;

    public /* synthetic */ c(int i2) {
        this.b = i2;
    }

    @Override // in.swiggy.android.widget.clustercard.di.a
    public final void I(Object obj, float f2) {
        switch (this.b) {
            case 0:
                ((View) obj).setAlpha(f2);
                break;
            case 1:
                ((View) obj).setTranslationX(f2);
                break;
            case 2:
                ((View) obj).setTranslationY(f2);
                break;
            case 3:
                ((View) obj).setScaleX(f2);
                break;
            case 4:
                ((View) obj).setScaleY(f2);
                break;
            case 5:
                ((View) obj).setRotation(f2);
                break;
            case 6:
                ((View) obj).setRotationX(f2);
                break;
            default:
                ((View) obj).setRotationY(f2);
                break;
        }
    }

    @Override // in.swiggy.android.widget.clustercard.di.a
    public final float r(Object obj) {
        switch (this.b) {
            case 0:
                return ((View) obj).getAlpha();
            case 1:
                return ((View) obj).getTranslationX();
            case 2:
                return ((View) obj).getTranslationY();
            case 3:
                return ((View) obj).getScaleX();
            case 4:
                return ((View) obj).getScaleY();
            case 5:
                return ((View) obj).getRotation();
            case 6:
                return ((View) obj).getRotationX();
            default:
                return ((View) obj).getRotationY();
        }
    }
}
