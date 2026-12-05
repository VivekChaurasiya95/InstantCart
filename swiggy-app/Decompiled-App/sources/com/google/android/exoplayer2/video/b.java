package com.google.android.exoplayer2.video;

import java.util.Arrays;

/* JADX INFO: loaded from: classes3.dex */
public final class b implements com.google.android.exoplayer2.g {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final int f19788a;
    public final int b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final int f19789c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final byte[] f19790d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public int f19791e;

    public b(int i2, byte[] bArr, int i3, int i4) {
        this.f19788a = i2;
        this.b = i3;
        this.f19789c = i4;
        this.f19790d = bArr;
    }

    public static int a(int i2) {
        if (i2 == 1) {
            return 1;
        }
        if (i2 != 9) {
            return (i2 == 4 || i2 == 5 || i2 == 6 || i2 == 7) ? 2 : -1;
        }
        return 6;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj != null && b.class == obj.getClass()) {
            b bVar = (b) obj;
            if (this.f19788a == bVar.f19788a && this.b == bVar.b && this.f19789c == bVar.f19789c && Arrays.equals(this.f19790d, bVar.f19790d)) {
                return true;
            }
        }
        return false;
    }

    public final int hashCode() {
        if (this.f19791e == 0) {
            this.f19791e = Arrays.hashCode(this.f19790d) + ((((((527 + this.f19788a) * 31) + this.b) * 31) + this.f19789c) * 31);
        }
        return this.f19791e;
    }

    public final String toString() {
        boolean z = this.f19790d != null;
        StringBuilder sb = new StringBuilder(55);
        sb.append("ColorInfo(");
        sb.append(this.f19788a);
        sb.append(", ");
        sb.append(this.b);
        sb.append(", ");
        sb.append(this.f19789c);
        sb.append(", ");
        sb.append(z);
        sb.append(")");
        return sb.toString();
    }
}
