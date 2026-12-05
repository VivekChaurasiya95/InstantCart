package androidx.compose.foundation;

/* JADX INFO: loaded from: classes3.dex */
public final class s1 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final MutatePriority f4480a;
    public final kotlinx.coroutines.g1 b;

    public s1(MutatePriority mutatePriority, kotlinx.coroutines.g1 g1Var) {
        this.f4480a = mutatePriority;
        this.b = g1Var;
    }

    public final boolean a(s1 s1Var) {
        return this.f4480a.compareTo(s1Var.f4480a) >= 0;
    }

    public final void b() {
        this.b.e(new MutationInterruptedException("Mutation interrupted"));
    }
}
