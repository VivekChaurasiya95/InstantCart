package com.google.android.material.snackbar;

import android.animation.ValueAnimator;
import android.os.Handler;

/* JADX INFO: loaded from: classes4.dex */
public final class c implements ValueAnimator.AnimatorUpdateListener {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f22404a;
    public final /* synthetic */ l b;

    public c(l lVar, int i2) {
        this.f22404a = 2;
        this.b = lVar;
    }

    @Override // android.animation.ValueAnimator.AnimatorUpdateListener
    public final void onAnimationUpdate(ValueAnimator valueAnimator) {
        int i2 = this.f22404a;
        l lVar = this.b;
        switch (i2) {
            case 0:
                lVar.f22417c.setAlpha(((Float) valueAnimator.getAnimatedValue()).floatValue());
                break;
            case 1:
                float fFloatValue = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                k kVar = lVar.f22417c;
                kVar.setScaleX(fFloatValue);
                kVar.setScaleY(fFloatValue);
                break;
            case 2:
                int iIntValue = ((Integer) valueAnimator.getAnimatedValue()).intValue();
                Handler handler = l.q;
                lVar.f22417c.setTranslationY(iIntValue);
                break;
            default:
                int iIntValue2 = ((Integer) valueAnimator.getAnimatedValue()).intValue();
                Handler handler2 = l.q;
                lVar.f22417c.setTranslationY(iIntValue2);
                break;
        }
    }

    public /* synthetic */ c(l lVar, int i2, byte b) {
        this.f22404a = i2;
        this.b = lVar;
    }
}
