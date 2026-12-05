package com.google.common.collect;

import java.util.Comparator;

/* JADX INFO: loaded from: classes4.dex */
public final class f0 extends h0 {
    public static h0 f(int i2) {
        if (i2 < 0) {
            return h0.b;
        }
        return i2 > 0 ? h0.f23045c : h0.f23044a;
    }

    @Override // com.google.common.collect.h0
    public final h0 a(int i2, int i3) {
        int i4;
        if (i2 < i3) {
            i4 = -1;
        } else {
            i4 = i2 > i3 ? 1 : 0;
        }
        return f(i4);
    }

    @Override // com.google.common.collect.h0
    public final h0 b(Object obj, Object obj2, Comparator comparator) {
        return f(comparator.compare(obj, obj2));
    }

    @Override // com.google.common.collect.h0
    public final h0 c(boolean z, boolean z2) {
        int i2;
        if (z == z2) {
            i2 = 0;
        } else {
            i2 = z ? 1 : -1;
        }
        return f(i2);
    }

    @Override // com.google.common.collect.h0
    public final h0 d(boolean z, boolean z2) {
        int i2;
        if (z2 == z) {
            i2 = 0;
        } else {
            i2 = z2 ? 1 : -1;
        }
        return f(i2);
    }

    @Override // com.google.common.collect.h0
    public final int e() {
        return 0;
    }
}
