package in.swiggy.android.discovery.utils;

import android.animation.Animator;
import android.os.Handler;
import android.os.Looper;

/* JADX INFO: loaded from: classes6.dex */
public final class r implements Animator.AnimatorListener {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ s f43222a;
    public final /* synthetic */ long b;

    public r(s sVar, long j2) {
        this.f43222a = sVar;
        this.b = j2;
    }

    @Override // android.animation.Animator.AnimatorListener
    public final void onAnimationCancel(Animator animator) {
    }

    @Override // android.animation.Animator.AnimatorListener
    public final void onAnimationEnd(Animator animator) {
        s sVar = this.f43222a;
        sVar.f43229h = false;
        if (sVar.f43230i) {
            sVar.a();
        } else {
            new Handler(Looper.getMainLooper()).postDelayed(new in.swiggy.android.commonsui.swipeslider.e(sVar, 7), this.b);
        }
    }

    @Override // android.animation.Animator.AnimatorListener
    public final void onAnimationRepeat(Animator animator) {
    }

    @Override // android.animation.Animator.AnimatorListener
    public final void onAnimationStart(Animator animator) {
    }
}
