package com.google.android.exoplayer2.extractor.mp4;

import com.google.android.exoplayer2.extractor.v;
import com.google.android.exoplayer2.util.x;

/* JADX INFO: loaded from: classes3.dex */
public final class h {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final v f17393a;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public s f17395d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public f f17396e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public int f17397f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public int f17398g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public int f17399h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public int f17400i;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public boolean f17403l;
    public final r b = new r();

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final com.bumptech.glide.util.a f17394c = new com.bumptech.glide.util.a();

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public final com.bumptech.glide.util.a f17401j = new com.bumptech.glide.util.a(1);

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public final com.bumptech.glide.util.a f17402k = new com.bumptech.glide.util.a();

    public h(v vVar, s sVar, f fVar) {
        this.f17393a = vVar;
        this.f17395d = sVar;
        this.f17396e = fVar;
        this.f17395d = sVar;
        this.f17396e = fVar;
        vVar.b(sVar.f17465a.f17443f);
        d();
    }

    public final q a() {
        if (this.f17403l) {
            r rVar = this.b;
            f fVar = rVar.f17453a;
            int i2 = x.f19759a;
            int i3 = fVar.f17389a;
            q qVar = rVar.f17464m;
            if (qVar == null) {
                q[] qVarArr = this.f17395d.f17465a.f17448k;
                qVar = qVarArr == null ? null : qVarArr[i3];
            }
            if (qVar != null && qVar.f17449a) {
                return qVar;
            }
        }
        return null;
    }

    public final boolean b() {
        this.f17397f++;
        if (!this.f17403l) {
            return false;
        }
        int i2 = this.f17398g + 1;
        this.f17398g = i2;
        int[] iArr = this.b.f17458g;
        int i3 = this.f17399h;
        if (i2 != iArr[i3]) {
            return true;
        }
        this.f17399h = i3 + 1;
        this.f17398g = 0;
        return false;
    }

    public final int c(int i2, int i3) {
        com.bumptech.glide.util.a aVar;
        q qVarA = a();
        if (qVarA == null) {
            return 0;
        }
        int length = qVarA.f17451d;
        r rVar = this.b;
        if (length != 0) {
            aVar = rVar.n;
        } else {
            byte[] bArr = qVarA.f17452e;
            int i4 = x.f19759a;
            int length2 = bArr.length;
            com.bumptech.glide.util.a aVar2 = this.f17402k;
            aVar2.y(length2, bArr);
            length = bArr.length;
            aVar = aVar2;
        }
        boolean z = rVar.f17462k && rVar.f17463l[this.f17397f];
        boolean z2 = z || i3 != 0;
        com.bumptech.glide.util.a aVar3 = this.f17401j;
        aVar3.f15602a[0] = (byte) ((z2 ? 128 : 0) | length);
        aVar3.A(0);
        v vVar = this.f17393a;
        vVar.c(1, aVar3);
        vVar.c(length, aVar);
        if (!z2) {
            return length + 1;
        }
        com.bumptech.glide.util.a aVar4 = this.f17394c;
        if (!z) {
            aVar4.x(8);
            byte[] bArr2 = aVar4.f15602a;
            bArr2[0] = 0;
            bArr2[1] = 1;
            bArr2[2] = 0;
            bArr2[3] = (byte) (i3 & 255);
            bArr2[4] = (byte) ((i2 >> 24) & 255);
            bArr2[5] = (byte) ((i2 >> 16) & 255);
            bArr2[6] = (byte) ((i2 >> 8) & 255);
            bArr2[7] = (byte) (i2 & 255);
            vVar.c(8, aVar4);
            return length + 9;
        }
        com.bumptech.glide.util.a aVar5 = rVar.n;
        int iV = aVar5.v();
        aVar5.B(-2);
        int i5 = (iV * 6) + 2;
        if (i3 != 0) {
            aVar4.x(i5);
            byte[] bArr3 = aVar4.f15602a;
            aVar5.c(0, bArr3, i5);
            int i6 = (((bArr3[2] & 255) << 8) | (bArr3[3] & 255)) + i3;
            bArr3[2] = (byte) ((i6 >> 8) & 255);
            bArr3[3] = (byte) (i6 & 255);
        } else {
            aVar4 = aVar5;
        }
        vVar.c(i5, aVar4);
        return length + 1 + i5;
    }

    public final void d() {
        r rVar = this.b;
        rVar.f17455d = 0;
        rVar.p = 0L;
        rVar.q = false;
        rVar.f17462k = false;
        rVar.o = false;
        rVar.f17464m = null;
        this.f17397f = 0;
        this.f17399h = 0;
        this.f17398g = 0;
        this.f17400i = 0;
        this.f17403l = false;
    }
}
