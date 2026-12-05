package androidx.fragment.app;

import android.transition.Transition;

/* JADX INFO: loaded from: classes3.dex */
public final class h extends g {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final Object f10715c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final boolean f10716d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final Object f10717e;

    public h(c2 c2Var, androidx.core.os.f fVar, boolean z, boolean z2) {
        super(c2Var, fVar);
        Fragment fragment = c2Var.f10688c;
        SpecialEffectsController$Operation$State specialEffectsController$Operation$State = c2Var.f10687a;
        SpecialEffectsController$Operation$State specialEffectsController$Operation$State2 = SpecialEffectsController$Operation$State.VISIBLE;
        this.f10715c = specialEffectsController$Operation$State == specialEffectsController$Operation$State2 ? z ? fragment.getReenterTransition() : fragment.getEnterTransition() : z ? fragment.getReturnTransition() : fragment.getExitTransition();
        this.f10716d = c2Var.f10687a == specialEffectsController$Operation$State2 ? z ? fragment.getAllowReturnTransitionOverlap() : fragment.getAllowEnterTransitionOverlap() : true;
        this.f10717e = z2 ? z ? fragment.getSharedElementReturnTransition() : fragment.getSharedElementEnterTransition() : null;
    }

    public final x1 e() {
        Object obj = this.f10715c;
        x1 x1VarF = f(obj);
        Object obj2 = this.f10717e;
        x1 x1VarF2 = f(obj2);
        if (x1VarF == null || x1VarF2 == null || x1VarF == x1VarF2) {
            return x1VarF == null ? x1VarF2 : x1VarF;
        }
        androidx.core.view.d2.p("Mixing framework transitions and AndroidX transitions is not allowed. Fragment ", this.f10713a.f10688c, " returned Transition ", obj, " which uses a different Transition  type than its shared element transition ", obj2);
        return null;
    }

    public final x1 f(Object obj) {
        if (obj == null) {
            return null;
        }
        v1 v1Var = r1.f10784a;
        if (obj instanceof Transition) {
            return v1Var;
        }
        x1 x1Var = r1.b;
        if (x1Var != null && x1Var.e(obj)) {
            return x1Var;
        }
        StringBuilder sb = new StringBuilder("Transition ");
        sb.append(obj);
        Fragment fragment = this.f10713a.f10688c;
        sb.append(" for fragment ");
        sb.append(fragment);
        sb.append(" is not a valid framework Transition or AndroidX Transition");
        throw new IllegalArgumentException(sb.toString());
    }

    public final Object g() {
        return this.f10717e;
    }

    public final Object h() {
        return this.f10715c;
    }

    public final boolean i() {
        return this.f10717e != null;
    }

    public final boolean j() {
        return this.f10716d;
    }
}
