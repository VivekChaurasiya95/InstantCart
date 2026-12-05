package com.google.android.exoplayer2.audio;

import java.io.Serializable;

/* JADX INFO: loaded from: classes3.dex */
public final class h0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public int f16978a;
    public int b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public int f16979c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public int f16980d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public int f16981e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public int f16982f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public Serializable f16983g;

    public boolean a(int i2) {
        int i3;
        int i4;
        int i5;
        int i6;
        if ((i2 & (-2097152)) != -2097152 || (i3 = (i2 >>> 19) & 3) == 1 || (i4 = (i2 >>> 17) & 3) == 0 || (i5 = (i2 >>> 12) & 15) == 0 || i5 == 15 || (i6 = (i2 >>> 10) & 3) == 3) {
            return false;
        }
        this.f16978a = i3;
        this.f16983g = c.f16947g[3 - i4];
        int i7 = c.f16948h[i6];
        this.f16979c = i7;
        if (i3 == 2) {
            this.f16979c = i7 / 2;
        } else if (i3 == 0) {
            this.f16979c = i7 / 4;
        }
        int i8 = (i2 >>> 9) & 1;
        int i9 = 1152;
        if (i4 != 1) {
            if (i4 != 2) {
                if (i4 != 3) {
                    kotlinx.io.a.w();
                    return false;
                }
                i9 = 384;
            }
        } else if (i3 != 3) {
            i9 = 576;
        }
        this.f16982f = i9;
        if (i4 == 3) {
            int i10 = i3 == 3 ? c.f16949i[i5 - 1] : c.f16950j[i5 - 1];
            this.f16981e = i10;
            this.b = (((i10 * 12) / this.f16979c) + i8) * 4;
        } else {
            if (i3 == 3) {
                int i11 = i4 == 2 ? c.f16951k[i5 - 1] : c.f16952l[i5 - 1];
                this.f16981e = i11;
                this.b = ((i11 * 144) / this.f16979c) + i8;
            } else {
                int i12 = c.f16953m[i5 - 1];
                this.f16981e = i12;
                this.b = (((i4 == 1 ? 72 : 144) * i12) / this.f16979c) + i8;
            }
        }
        this.f16980d = ((i2 >> 6) & 3) == 3 ? 1 : 2;
        return true;
    }
}
