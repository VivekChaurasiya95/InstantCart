package in.swiggy.android.fragmentservices.impl;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import android.view.View;
import in.swiggy.android.commonapp.databinding.g4;
import in.swiggy.android.commonapp.databinding.n6;
import in.swiggy.android.dls.icon.DlsIcon;

/* JADX INFO: loaded from: classes6.dex */
public final class b extends AnimatorListenerAdapter {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f51547a;
    public final /* synthetic */ n6 b;

    public /* synthetic */ b(n6 n6Var, int i2) {
        this.f51547a = i2;
        this.b = n6Var;
    }

    @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
    public final void onAnimationEnd(Animator animator) {
        g4 g4Var;
        View view;
        g4 g4Var2;
        DlsIcon dlsIcon;
        g4 g4Var3;
        DlsIcon dlsIcon2;
        int i2 = this.f51547a;
        n6 n6Var = this.b;
        animator.getClass();
        switch (i2) {
            case 0:
                if (n6Var != null && (g4Var = n6Var.x) != null && (view = g4Var.A) != null) {
                    view.setVisibility(8);
                    break;
                }
                break;
            case 1:
                if (n6Var != null && (g4Var2 = n6Var.x) != null && (dlsIcon = g4Var2.B) != null) {
                    dlsIcon.setVisibility(0);
                    break;
                }
                break;
            default:
                if (n6Var != null && (g4Var3 = n6Var.x) != null && (dlsIcon2 = g4Var3.F) != null) {
                    dlsIcon2.setVisibility(8);
                    break;
                }
                break;
        }
    }

    @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
    public void onAnimationStart(Animator animator) {
        switch (this.f51547a) {
            case 1:
                animator.getClass();
                break;
            default:
                super.onAnimationStart(animator);
                break;
        }
    }
}
