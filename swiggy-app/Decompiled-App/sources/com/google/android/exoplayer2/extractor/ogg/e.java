package com.google.android.exoplayer2.extractor.ogg;

import com.google.android.exoplayer2.extractor.k;
import java.io.EOFException;

/* JADX INFO: loaded from: classes3.dex */
public final class e {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final f f17499a = new f();
    public final com.bumptech.glide.util.a b = new com.bumptech.glide.util.a(new byte[65025], 0);

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public int f17500c = -1;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public int f17501d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public boolean f17502e;

    public final int a(int i2) {
        int i3;
        int i4 = 0;
        this.f17501d = 0;
        do {
            int i5 = this.f17501d;
            int i6 = i2 + i5;
            f fVar = this.f17499a;
            if (i6 >= fVar.f17504c) {
                break;
            }
            int[] iArr = fVar.f17507f;
            this.f17501d = i5 + 1;
            i3 = iArr[i6];
            i4 += i3;
        } while (i3 == 255);
        return i4;
    }

    public final boolean b(k kVar) {
        int i2;
        com.google.android.exoplayer2.util.c.i(kVar != null);
        boolean z = this.f17502e;
        com.bumptech.glide.util.a aVar = this.b;
        if (z) {
            this.f17502e = false;
            aVar.x(0);
        }
        while (!this.f17502e) {
            int i3 = this.f17500c;
            f fVar = this.f17499a;
            if (i3 < 0) {
                if (fVar.b(kVar, -1L) && fVar.a(kVar, true)) {
                    int iA = fVar.f17505d;
                    if ((fVar.f17503a & 1) == 1 && aVar.f15603c == 0) {
                        iA += a(0);
                        i2 = this.f17501d;
                    } else {
                        i2 = 0;
                    }
                    try {
                        kVar.w(iA);
                        this.f17500c = i2;
                    } catch (EOFException unused) {
                    }
                }
                return false;
            }
            int iA2 = a(this.f17500c);
            int i4 = this.f17500c + this.f17501d;
            if (iA2 > 0) {
                aVar.b(aVar.f15603c + iA2);
                try {
                    kVar.readFully(aVar.f15602a, aVar.f15603c, iA2);
                    aVar.z(aVar.f15603c + iA2);
                    this.f17502e = fVar.f17507f[i4 + (-1)] != 255;
                } catch (EOFException unused2) {
                    return false;
                }
            }
            if (i4 == fVar.f17504c) {
                i4 = -1;
            }
            this.f17500c = i4;
        }
        return true;
    }
}
