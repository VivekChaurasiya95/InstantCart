package com.google.android.material.progressindicator;

import android.animation.ObjectAnimator;
import android.graphics.Canvas;

/* JADX INFO: loaded from: classes4.dex */
public abstract class m {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public h f22257a;
    public l b;

    public final void a(Canvas canvas, float f2) {
        ObjectAnimator objectAnimator;
        ObjectAnimator objectAnimator2;
        this.f22257a.getClass();
        e eVar = (e) this;
        h hVar = eVar.f22257a;
        float f3 = (hVar.f22241g / 2.0f) + hVar.f22242h;
        canvas.translate(f3, f3);
        canvas.rotate(-90.0f);
        float f4 = -f3;
        canvas.clipRect(f4, f4, f3, f3);
        eVar.f22219c = hVar.f22243i == 0 ? 1 : -1;
        int i2 = hVar.f22236a;
        eVar.f22220d = i2 * f2;
        eVar.f22221e = hVar.b * f2;
        eVar.f22222f = (hVar.f22241g - i2) / 2.0f;
        ObjectAnimator objectAnimator3 = eVar.b.f22250d;
        if ((objectAnimator3 != null && objectAnimator3.isRunning() && hVar.f22239e == 2) || ((objectAnimator = eVar.b.f22251e) != null && objectAnimator.isRunning() && hVar.f22240f == 1)) {
            eVar.f22222f = (((1.0f - f2) * hVar.f22236a) / 2.0f) + eVar.f22222f;
            return;
        }
        ObjectAnimator objectAnimator4 = eVar.b.f22250d;
        if ((objectAnimator4 != null && objectAnimator4.isRunning() && hVar.f22239e == 1) || ((objectAnimator2 = eVar.b.f22251e) != null && objectAnimator2.isRunning() && hVar.f22240f == 2)) {
            eVar.f22222f -= ((1.0f - f2) * hVar.f22236a) / 2.0f;
        }
    }
}
