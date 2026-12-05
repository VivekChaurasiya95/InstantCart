package androidx.compose.foundation.lazy.layout;

import androidx.compose.runtime.w2;
import androidx.compose.runtime.y2;
import kotlin.ranges.IntRange;

/* JADX INFO: loaded from: classes3.dex */
public final class w0 implements y2 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final int f4082a;
    public final int b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final androidx.compose.runtime.h1 f4083c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public int f4084d;

    public w0(int i2, int i3, int i4) {
        this.f4082a = i3;
        this.b = i4;
        int i5 = (i2 / i3) * i3;
        this.f4083c = androidx.compose.runtime.t.o(kotlin.ranges.r.k(Math.max(i5 - i4, 0), i5 + i3 + i4), androidx.compose.runtime.w0.f6823f);
        this.f4084d = i2;
    }

    public final void b(int i2) {
        if (i2 != this.f4084d) {
            this.f4084d = i2;
            int i3 = this.f4082a;
            int i4 = (i2 / i3) * i3;
            int i5 = this.b;
            ((w2) this.f4083c).setValue(kotlin.ranges.r.k(Math.max(i4 - i5, 0), i4 + i3 + i5));
        }
    }

    @Override // androidx.compose.runtime.y2
    public final Object getValue() {
        return (IntRange) ((w2) this.f4083c).getValue();
    }
}
