package com.google.android.exoplayer2;

import android.util.SparseBooleanArray;

/* JADX INFO: loaded from: classes3.dex */
public final class k1 implements g {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final com.google.android.exoplayer2.util.g f17880a;

    static {
        SparseBooleanArray sparseBooleanArray = new SparseBooleanArray();
        com.google.android.exoplayer2.util.c.i(!false);
        new com.google.android.exoplayer2.util.g(sparseBooleanArray);
    }

    public k1(com.google.android.exoplayer2.util.g gVar) {
        this.f17880a = gVar;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof k1) {
            return this.f17880a.equals(((k1) obj).f17880a);
        }
        return false;
    }

    public final int hashCode() {
        return this.f17880a.hashCode();
    }
}
