package in.swiggy.android.dash.timeline.list.viewModel;

import android.animation.Animator;
import in.swiggy.android.dish.customisation.viewmodels.f0;
import in.swiggy.android.menu.header.h0;
import in.swiggy.android.track.v4.service.d0;

/* JADX INFO: loaded from: classes3.dex */
public final class a extends in.swiggy.android.commonsui.view.i {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f40977a;
    public final /* synthetic */ Object b;

    public /* synthetic */ a(Object obj, int i2) {
        this.f40977a = i2;
        this.b = obj;
    }

    @Override // in.swiggy.android.commonsui.view.i, android.animation.Animator.AnimatorListener
    public void onAnimationEnd(Animator animator) {
        int i2 = this.f40977a;
        Object obj = this.b;
        switch (i2) {
            case 0:
                animator.getClass();
                ((in.swiggy.android.composer.feature.referral.ui.t) obj).invoke();
                break;
            case 1:
                animator.getClass();
                ((in.swiggy.android.dish.customisation.viewmodels.s) obj).x1.f(true);
                break;
            case 2:
                animator.getClass();
                ((f0) obj).L.f(true);
                break;
            case 4:
                animator.getClass();
                ((h0) obj).W1.f(true);
                break;
            case 5:
                animator.getClass();
                animator.removeAllListeners();
                ((d0) obj).d().H.setVisibility(8);
                break;
        }
    }

    @Override // in.swiggy.android.commonsui.view.i, android.animation.Animator.AnimatorListener
    public void onAnimationStart(Animator animator) {
        int i2 = this.f40977a;
        Object obj = this.b;
        switch (i2) {
            case 3:
                animator.getClass();
                super/*android.view.View*/.setVisibility(0);
                break;
            case 6:
                animator.getClass();
                super/*android.view.View*/.setVisibility(0);
                break;
            case 7:
                animator.getClass();
                super/*android.view.View*/.setVisibility(0);
                break;
            case 8:
                super/*android.view.View*/.setVisibility(0);
                break;
        }
    }
}
