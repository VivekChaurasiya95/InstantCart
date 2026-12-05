package androidx.compose.animation.core;

/* JADX INFO: loaded from: classes3.dex */
public interface c0 extends i {
    @Override // androidx.compose.animation.core.i
    default y1 a(x1 x1Var) {
        return new c2(this);
    }

    default float b(float f2, float f3, float f4) {
        return c(f2, f3, e(f2, f3, f4), f4);
    }

    float c(float f2, float f3, long j2, float f4);

    float d(float f2, float f3, long j2, float f4);

    long e(float f2, float f3, float f4);
}
