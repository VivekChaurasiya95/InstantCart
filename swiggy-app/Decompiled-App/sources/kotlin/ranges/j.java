package kotlin.ranges;

import kotlin.collections.k0;

/* JADX INFO: loaded from: classes8.dex */
public final class j extends k0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final int f87489a;
    public final int b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public boolean f87490c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public int f87491d;

    public j(int i2, int i3, int i4) {
        this.f87489a = i4;
        this.b = i3;
        boolean z = false;
        if (i4 <= 0 ? i2 >= i3 : i2 <= i3) {
            z = true;
        }
        this.f87490c = z;
        this.f87491d = z ? i2 : i3;
    }

    @Override // java.util.Iterator
    public final boolean hasNext() {
        return this.f87490c;
    }

    @Override // kotlin.collections.k0
    public final int nextInt() {
        int i2 = this.f87491d;
        if (i2 != this.b) {
            this.f87491d = this.f87489a + i2;
            return i2;
        }
        if (this.f87490c) {
            this.f87490c = false;
            return i2;
        }
        retrofit2.b.a();
        return 0;
    }
}
