package com.google.android.exoplayer2;

import com.google.common.collect.ImmutableList;

/* JADX INFO: loaded from: classes3.dex */
public final class e2 implements g {
    public static final e2 b = new e2(ImmutableList.m());

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final ImmutableList f17202a;

    public e2(ImmutableList immutableList) {
        this.f17202a = ImmutableList.j(immutableList);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final boolean a() {
        int i2 = 0;
        while (true) {
            ImmutableList immutableList = this.f17202a;
            if (i2 >= immutableList.size()) {
                return false;
            }
            d2 d2Var = (d2) immutableList.get(i2);
            for (boolean z : d2Var.f17132d) {
                if (z) {
                    if (d2Var.f17131c != 2) {
                        break;
                    }
                    return true;
                }
            }
            i2++;
        }
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || e2.class != obj.getClass()) {
            return false;
        }
        return this.f17202a.equals(((e2) obj).f17202a);
    }

    public final int hashCode() {
        return this.f17202a.hashCode();
    }
}
