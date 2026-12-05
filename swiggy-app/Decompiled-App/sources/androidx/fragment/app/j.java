package androidx.fragment.app;

import android.util.Log;
import android.view.View;
import android.view.animation.Animation;

/* JADX INFO: loaded from: classes3.dex */
public final class j implements Animation.AnimationListener {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ c2 f10727a;
    public final /* synthetic */ k b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ View f10728c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final /* synthetic */ f f10729d;

    public j(c2 c2Var, k kVar, View view, f fVar) {
        this.f10727a = c2Var;
        this.b = kVar;
        this.f10728c = view;
        this.f10729d = fVar;
    }

    @Override // android.view.animation.Animation.AnimationListener
    public final void onAnimationEnd(Animation animation) {
        animation.getClass();
        k kVar = this.b;
        kVar.f10740a.post(new androidx.camera.camera2.internal.compat.g(11, kVar, this.f10728c, this.f10729d));
        if (FragmentManager.isLoggingEnabled(2)) {
            Log.v(FragmentManager.TAG, "Animation from operation " + this.f10727a + " has ended.");
        }
    }

    @Override // android.view.animation.Animation.AnimationListener
    public final void onAnimationRepeat(Animation animation) {
        animation.getClass();
    }

    @Override // android.view.animation.Animation.AnimationListener
    public final void onAnimationStart(Animation animation) {
        animation.getClass();
        if (FragmentManager.isLoggingEnabled(2)) {
            Log.v(FragmentManager.TAG, "Animation from operation " + this.f10727a + " has reached onAnimationStart.");
        }
    }
}
