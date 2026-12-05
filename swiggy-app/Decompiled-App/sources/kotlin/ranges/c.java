package kotlin.ranges;

import kotlin.collections.y;

/* JADX INFO: loaded from: classes8.dex */
public final class c extends y {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final int f87481a;
    public final int b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public boolean f87482c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public int f87483d;

    public c(char c2, char c3, int i2) {
        this.f87481a = i2;
        this.b = c3;
        boolean z = false;
        if (i2 <= 0 ? c2 >= c3 : c2 <= c3) {
            z = true;
        }
        this.f87482c = z;
        this.f87483d = z ? c2 : c3;
    }

    @Override // kotlin.collections.y
    public final char a() {
        int i2 = this.f87483d;
        if (i2 != this.b) {
            this.f87483d = this.f87481a + i2;
        } else {
            if (!this.f87482c) {
                retrofit2.b.a();
                return (char) 0;
            }
            this.f87482c = false;
        }
        return (char) i2;
    }

    @Override // java.util.Iterator
    public final boolean hasNext() {
        return this.f87482c;
    }
}
