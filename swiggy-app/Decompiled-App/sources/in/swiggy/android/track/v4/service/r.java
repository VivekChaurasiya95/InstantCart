package in.swiggy.android.track.v4.service;

import android.animation.Animator;

/* JADX INFO: loaded from: classes7.dex */
public final class r extends in.swiggy.android.commonsui.view.i {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ s f67285a;
    public final /* synthetic */ int b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ com.google.android.gms.maps.g f67286c;

    public r(s sVar, int i2, com.google.android.gms.maps.g gVar) {
        this.f67285a = sVar;
        this.b = i2;
        this.f67286c = gVar;
    }

    @Override // in.swiggy.android.commonsui.view.i, android.animation.Animator.AnimatorListener
    public final void onAnimationCancel(Animator animator) {
        animator.getClass();
        animator.removeAllListeners();
        s sVar = this.f67285a;
        int i2 = sVar.P;
        int i3 = sVar.R + sVar.Q;
        com.google.android.gms.maps.g gVar = this.f67286c;
        int i4 = this.b;
        gVar.q(i2, i3, i2, i4);
        sVar.S = i4;
    }

    @Override // in.swiggy.android.commonsui.view.i, android.animation.Animator.AnimatorListener
    public final void onAnimationEnd(Animator animator) {
        animator.getClass();
        s sVar = this.f67285a;
        if (sVar.h()) {
            in.swiggy.android.track.v4.service.extension.maps.g.b(sVar, sVar.c(), true, 600, 8);
            sVar.S = this.b;
        }
    }
}
