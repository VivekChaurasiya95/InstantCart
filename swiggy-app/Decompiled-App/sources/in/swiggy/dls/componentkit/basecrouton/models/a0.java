package in.swiggy.dls.componentkit.basecrouton.models;

import kotlin.jvm.functions.Function0;

/* JADX INFO: loaded from: classes8.dex */
public final class a0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final Function0 f79991a;
    public final Function0 b;

    public a0(Function0 function0, Function0 function1) {
        this.f79991a = function0;
        this.b = function1;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof a0)) {
            return false;
        }
        a0 a0Var = (a0) obj;
        return this.f79991a.equals(a0Var.f79991a) && this.b.equals(a0Var.b);
    }

    public final int hashCode() {
        return this.b.hashCode() + (this.f79991a.hashCode() * 31);
    }

    public final String toString() {
        return "CroutonsHalfCardSlideOutTransition(onSlideOutStart=" + this.f79991a + ", onSlideOutEnd=" + this.b + ")";
    }
}
