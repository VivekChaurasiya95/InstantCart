package androidx.constraintlayout.motion.utils;

import android.view.View;

/* JADX INFO: loaded from: classes3.dex */
public final class m extends q {

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public final /* synthetic */ int f9220k;

    @Override // androidx.constraintlayout.motion.utils.q
    public final boolean d(float f2, long j2, View view, androidx.constraintlayout.core.motion.utils.e eVar) {
        switch (this.f9220k) {
            case 0:
                view.setAlpha(b(f2, j2, view, eVar));
                break;
            case 1:
                view.setElevation(b(f2, j2, view, eVar));
                break;
            case 2:
                view.setRotation(b(f2, j2, view, eVar));
                break;
            case 3:
                view.setRotationX(b(f2, j2, view, eVar));
                break;
            case 4:
                view.setRotationY(b(f2, j2, view, eVar));
                break;
            case 5:
                view.setScaleX(b(f2, j2, view, eVar));
                break;
            case 6:
                view.setScaleY(b(f2, j2, view, eVar));
                break;
            case 7:
                view.setTranslationX(b(f2, j2, view, eVar));
                break;
            case 8:
                view.setTranslationY(b(f2, j2, view, eVar));
                break;
            default:
                view.setTranslationZ(b(f2, j2, view, eVar));
                break;
        }
        return this.f9231h;
    }
}
