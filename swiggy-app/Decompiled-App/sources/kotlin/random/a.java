package kotlin.random;

import in.swiggy.android.widget.rxcards.viewmodels.rig.h;

/* JADX INFO: loaded from: classes3.dex */
public abstract class a extends Random {
    @Override // kotlin.random.Random
    public final int a(int i2) {
        return h.G(h().nextInt(), i2);
    }

    @Override // kotlin.random.Random
    public final int b() {
        return h().nextInt();
    }

    @Override // kotlin.random.Random
    public final int c(int i2) {
        return h().nextInt(i2);
    }

    @Override // kotlin.random.Random
    public final long e() {
        return h().nextLong();
    }

    public abstract java.util.Random h();
}
