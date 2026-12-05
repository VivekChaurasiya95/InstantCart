package com.google.android.exoplayer2.util;

import android.util.SparseBooleanArray;

/* JADX INFO: loaded from: classes3.dex */
public final class g {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final SparseBooleanArray f19712a;

    public g(SparseBooleanArray sparseBooleanArray) {
        this.f19712a = sparseBooleanArray;
    }

    public final int a(int i2) {
        SparseBooleanArray sparseBooleanArray = this.f19712a;
        c.h(i2, sparseBooleanArray.size());
        return sparseBooleanArray.keyAt(i2);
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof g)) {
            return false;
        }
        g gVar = (g) obj;
        SparseBooleanArray sparseBooleanArray = gVar.f19712a;
        int i2 = x.f19759a;
        SparseBooleanArray sparseBooleanArray2 = this.f19712a;
        if (i2 >= 24) {
            return sparseBooleanArray2.equals(sparseBooleanArray);
        }
        if (sparseBooleanArray2.size() != sparseBooleanArray.size()) {
            return false;
        }
        for (int i3 = 0; i3 < sparseBooleanArray2.size(); i3++) {
            if (a(i3) != gVar.a(i3)) {
                return false;
            }
        }
        return true;
    }

    public final int hashCode() {
        int i2 = x.f19759a;
        SparseBooleanArray sparseBooleanArray = this.f19712a;
        if (i2 >= 24) {
            return sparseBooleanArray.hashCode();
        }
        int size = sparseBooleanArray.size();
        for (int i3 = 0; i3 < sparseBooleanArray.size(); i3++) {
            size = (size * 31) + a(i3);
        }
        return size;
    }
}
