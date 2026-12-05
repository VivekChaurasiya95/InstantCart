package in.swiggy.android.widget.cart.crouton.compose;

/* JADX INFO: loaded from: classes8.dex */
public final class x implements androidx.compose.animation.core.w {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final float f69231a;

    public /* synthetic */ x() {
        this(2.0f);
    }

    @Override // androidx.compose.animation.core.w
    public final float a(float f2) {
        float f3 = f2 - 1.0f;
        float f4 = this.f69231a;
        return ((((f4 + 1.0f) * f3) + f4) * f3 * f3) + 1.0f;
    }

    public x(float f2) {
        this.f69231a = f2;
    }
}
