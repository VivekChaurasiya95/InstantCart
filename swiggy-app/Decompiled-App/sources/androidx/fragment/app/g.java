package androidx.fragment.app;

import android.view.View;
import java.util.LinkedHashSet;

/* JADX INFO: loaded from: classes3.dex */
public abstract class g {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final c2 f10713a;
    public final androidx.core.os.f b;

    public g(c2 c2Var, androidx.core.os.f fVar) {
        this.f10713a = c2Var;
        this.b = fVar;
    }

    public final void a() {
        c2 c2Var = this.f10713a;
        LinkedHashSet linkedHashSet = c2Var.f10690e;
        if (linkedHashSet.remove(this.b) && linkedHashSet.isEmpty()) {
            c2Var.b();
        }
    }

    public final c2 b() {
        return this.f10713a;
    }

    public final androidx.core.os.f c() {
        return this.b;
    }

    public final boolean d() {
        e2 e2Var = SpecialEffectsController$Operation$State.Companion;
        c2 c2Var = this.f10713a;
        View view = c2Var.f10688c.mView;
        view.getClass();
        e2Var.getClass();
        SpecialEffectsController$Operation$State specialEffectsController$Operation$StateA = e2.a(view);
        SpecialEffectsController$Operation$State specialEffectsController$Operation$State = c2Var.f10687a;
        if (specialEffectsController$Operation$StateA == specialEffectsController$Operation$State) {
            return true;
        }
        SpecialEffectsController$Operation$State specialEffectsController$Operation$State2 = SpecialEffectsController$Operation$State.VISIBLE;
        return (specialEffectsController$Operation$StateA == specialEffectsController$Operation$State2 || specialEffectsController$Operation$State == specialEffectsController$Operation$State2) ? false : true;
    }
}
