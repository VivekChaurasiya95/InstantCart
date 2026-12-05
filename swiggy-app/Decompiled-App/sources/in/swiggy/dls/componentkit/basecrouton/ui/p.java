package in.swiggy.dls.componentkit.basecrouton.ui;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import in.swiggy.dls.componentkit.basecrouton.models.a0;
import java.util.List;
import kotlin.jvm.internal.Ref$BooleanRef;

/* JADX INFO: loaded from: classes8.dex */
public final class p extends AnimatorListenerAdapter {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ CroutonsHalfCard f80228a;
    public final /* synthetic */ Ref$BooleanRef b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ int f80229c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final /* synthetic */ List f80230d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final /* synthetic */ a0 f80231e;

    public p(CroutonsHalfCard croutonsHalfCard, Ref$BooleanRef ref$BooleanRef, int i2, List list, a0 a0Var) {
        this.f80228a = croutonsHalfCard;
        this.b = ref$BooleanRef;
        this.f80229c = i2;
        this.f80230d = list;
        this.f80231e = a0Var;
    }

    @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
    public final void onAnimationCancel(Animator animator) {
        animator.getClass();
        this.b.f87424a = true;
        int i2 = CroutonsHalfCard.f80194m;
        this.f80228a.n();
    }

    @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
    public final void onAnimationEnd(Animator animator) {
        animator.getClass();
        CroutonsHalfCard croutonsHalfCard = this.f80228a;
        croutonsHalfCard.f80200g = null;
        if (this.b.f87424a) {
            return;
        }
        int i2 = croutonsHalfCard.f80201h;
        int i3 = this.f80229c;
        if (i3 != i2) {
            return;
        }
        o oVar = croutonsHalfCard.f80196c;
        oVar.f11495d.b(this.f80230d, new androidx.activity.q(i3, croutonsHalfCard, this.f80231e));
    }
}
