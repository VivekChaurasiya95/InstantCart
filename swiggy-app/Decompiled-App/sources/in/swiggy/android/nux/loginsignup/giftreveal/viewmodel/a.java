package in.swiggy.android.nux.loginsignup.giftreveal.viewmodel;

import android.animation.Animator;
import androidx.lifecycle.ViewModelKt;
import kotlinx.coroutines.n;

/* JADX INFO: loaded from: classes6.dex */
public final class a implements Animator.AnimatorListener {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ b f60683a;

    public a(b bVar) {
        this.f60683a = bVar;
    }

    @Override // android.animation.Animator.AnimatorListener
    public final void onAnimationCancel(Animator animator) {
        animator.getClass();
    }

    @Override // android.animation.Animator.AnimatorListener
    public final void onAnimationEnd(Animator animator) {
        animator.getClass();
        b bVar = this.f60683a;
        bVar.getClass();
        n.w(ViewModelKt.getViewModelScope(bVar), null, null, new GiftIntrigueFragmentViewModel$launchGiftReveal$1(bVar, null), 3);
    }

    @Override // android.animation.Animator.AnimatorListener
    public final void onAnimationRepeat(Animator animator) {
        animator.getClass();
    }

    @Override // android.animation.Animator.AnimatorListener
    public final void onAnimationStart(Animator animator) {
        animator.getClass();
    }
}
