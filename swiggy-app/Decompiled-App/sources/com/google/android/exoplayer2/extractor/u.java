package com.google.android.exoplayer2.extractor;

import java.util.Arrays;

/* JADX INFO: loaded from: classes3.dex */
public final class u {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final int f17771a;
    public final byte[] b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final int f17772c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final int f17773d;

    public u(int i2, byte[] bArr, int i3, int i4) {
        this.f17771a = i2;
        this.b = bArr;
        this.f17772c = i3;
        this.f17773d = i4;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || u.class != obj.getClass()) {
            return false;
        }
        u uVar = (u) obj;
        return this.f17771a == uVar.f17771a && this.f17772c == uVar.f17772c && this.f17773d == uVar.f17773d && Arrays.equals(this.b, uVar.b);
    }

    public final int hashCode() {
        return ((((Arrays.hashCode(this.b) + (this.f17771a * 31)) * 31) + this.f17772c) * 31) + this.f17773d;
    }
}
