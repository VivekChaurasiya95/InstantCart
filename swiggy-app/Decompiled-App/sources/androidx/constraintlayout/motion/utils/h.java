package androidx.constraintlayout.motion.utils;

import android.view.View;

/* JADX INFO: loaded from: classes3.dex */
public final class h extends l {

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final /* synthetic */ int f9212f;

    @Override // androidx.constraintlayout.motion.utils.l
    public final void c(View view, float f2) {
        switch (this.f9212f) {
            case 0:
                view.setAlpha(a(f2));
                break;
            case 1:
                view.setElevation(a(f2));
                break;
            case 2:
                view.setPivotX(a(f2));
                break;
            case 3:
                view.setPivotY(a(f2));
                break;
            case 4:
                view.setRotation(a(f2));
                break;
            case 5:
                view.setRotationX(a(f2));
                break;
            case 6:
                view.setRotationY(a(f2));
                break;
            case 7:
                view.setScaleX(a(f2));
                break;
            case 8:
                view.setScaleY(a(f2));
                break;
            case 9:
                view.setTranslationX(a(f2));
                break;
            case 10:
                view.setTranslationY(a(f2));
                break;
            default:
                view.setTranslationZ(a(f2));
                break;
        }
    }
}
