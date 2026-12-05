package androidx.compose.foundation.text;

/* JADX INFO: loaded from: classes.dex */
public final class t2 implements androidx.compose.ui.text.input.r {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public int f5242a;
    public int b;

    public t2(int i2, int i3) {
        this.f5242a = i2;
        this.b = i3;
    }

    @Override // androidx.compose.ui.text.input.r
    public int a(int i2) {
        if (i2 >= 0 && i2 <= this.b) {
            x.e(i2, this.f5242a, i2);
        }
        return i2;
    }

    @Override // androidx.compose.ui.text.input.r
    public int b(int i2) {
        if (i2 >= 0 && i2 <= this.f5242a) {
            x.d(i2, this.b, i2);
        }
        return i2;
    }
}
