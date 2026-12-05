package androidx.fragment.app;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import android.util.Log;
import android.view.View;
import android.view.ViewGroup;

/* JADX INFO: loaded from: classes3.dex */
public final class i extends AnimatorListenerAdapter {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ k f10722a;
    public final /* synthetic */ View b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ boolean f10723c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final /* synthetic */ c2 f10724d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final /* synthetic */ f f10725e;

    public i(k kVar, View view, boolean z, c2 c2Var, f fVar) {
        this.f10722a = kVar;
        this.b = view;
        this.f10723c = z;
        this.f10724d = c2Var;
        this.f10725e = fVar;
    }

    @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
    public final void onAnimationEnd(Animator animator) {
        animator.getClass();
        ViewGroup viewGroup = this.f10722a.f10740a;
        View view = this.b;
        viewGroup.endViewTransition(view);
        boolean z = this.f10723c;
        c2 c2Var = this.f10724d;
        if (z) {
            SpecialEffectsController$Operation$State specialEffectsController$Operation$State = c2Var.f10687a;
            view.getClass();
            specialEffectsController$Operation$State.applyState(view);
        }
        this.f10725e.a();
        if (FragmentManager.isLoggingEnabled(2)) {
            Log.v(FragmentManager.TAG, "Animator from operation " + c2Var + " has ended.");
        }
    }
}
