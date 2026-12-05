package androidx.emoji2.text;

/* JADX INFO: loaded from: classes3.dex */
public final class p implements o {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final int f10585a;
    public int b = -1;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public int f10586c = -1;

    public p(int i2) {
        this.f10585a = i2;
    }

    @Override // androidx.emoji2.text.o
    public final boolean b(CharSequence charSequence, int i2, int i3, w wVar) {
        int i4 = this.f10585a;
        if (i2 > i4 || i4 >= i3) {
            return i3 <= i4;
        }
        this.b = i2;
        this.f10586c = i3;
        return false;
    }

    @Override // androidx.emoji2.text.o
    public final Object getResult() {
        return this;
    }
}
