package androidx.collection;

/* JADX INFO: loaded from: classes3.dex */
public final class c1 extends kotlin.collections.k0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public int f2110a;
    public final /* synthetic */ a1 b;

    public c1(a1 a1Var) {
        this.b = a1Var;
    }

    @Override // java.util.Iterator
    public final boolean hasNext() {
        return this.f2110a < this.b.e();
    }

    @Override // kotlin.collections.k0
    public final int nextInt() {
        int i2 = this.f2110a;
        this.f2110a = i2 + 1;
        return this.b.c(i2);
    }
}
