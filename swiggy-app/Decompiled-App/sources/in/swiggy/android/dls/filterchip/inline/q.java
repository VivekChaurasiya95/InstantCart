package in.swiggy.android.dls.filterchip.inline;

import kotlin.jvm.functions.Function1;

/* JADX INFO: loaded from: classes6.dex */
public final class q extends in.swiggy.android.swiggylynx.utils.f {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final Function1 f45139a;

    public q(Function1 function1) {
        this.f45139a = function1;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof q) && this.f45139a.equals(((q) obj).f45139a);
    }

    public final int hashCode() {
        return this.f45139a.hashCode();
    }

    public final String toString() {
        return "Local(logo=" + this.f45139a + ")";
    }
}
