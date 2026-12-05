package com.google.android.exoplayer2.ui;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;

/* JADX INFO: loaded from: classes3.dex */
public final class s0 extends AnimatorListenerAdapter {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f19449a;
    public final /* synthetic */ o0 b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ t0 f19450c;

    public /* synthetic */ s0(t0 t0Var, o0 o0Var, int i2) {
        this.f19449a = i2;
        this.f19450c = t0Var;
        this.b = o0Var;
    }

    @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
    public final void onAnimationEnd(Animator animator) {
        int i2 = this.f19449a;
        o0 o0Var = this.b;
        t0 t0Var = this.f19450c;
        switch (i2) {
            case 0:
                t0Var.i(1);
                if (t0Var.B) {
                    o0Var.post(t0Var.s);
                    t0Var.B = false;
                }
                break;
            case 1:
                t0Var.i(2);
                if (t0Var.B) {
                    o0Var.post(t0Var.s);
                    t0Var.B = false;
                }
                break;
            default:
                t0Var.i(2);
                if (t0Var.B) {
                    o0Var.post(t0Var.s);
                    t0Var.B = false;
                }
                break;
        }
    }

    @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
    public final void onAnimationStart(Animator animator) {
        int i2 = this.f19449a;
        t0 t0Var = this.f19450c;
        switch (i2) {
            case 0:
                t0Var.i(3);
                break;
            case 1:
                t0Var.i(3);
                break;
            default:
                t0Var.i(3);
                break;
        }
    }
}
