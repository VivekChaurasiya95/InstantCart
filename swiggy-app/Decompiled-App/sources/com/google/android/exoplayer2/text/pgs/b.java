package com.google.android.exoplayer2.text.pgs;

import android.graphics.Bitmap;
import com.google.android.exoplayer2.text.e;
import com.google.android.exoplayer2.text.f;
import com.google.android.exoplayer2.util.x;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.zip.Inflater;

/* JADX INFO: loaded from: classes3.dex */
public final class b extends e {

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public final com.bumptech.glide.util.a f19117m = new com.bumptech.glide.util.a();
    public final com.bumptech.glide.util.a n = new com.bumptech.glide.util.a();
    public final a o = new a();
    public Inflater p;

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* JADX WARN: Code duplicated, block: B:21:0x007c  */
    @Override // com.google.android.exoplayer2.text.e
    public final f e(int i2, boolean z, byte[] bArr) {
        char c2;
        com.google.android.exoplayer2.text.b bVar;
        int i3;
        int i4;
        int iQ;
        int i5;
        int i6;
        int iS;
        com.bumptech.glide.util.a aVar = this.f19117m;
        aVar.y(i2, bArr);
        char c3 = 255;
        if (aVar.a() > 0 && (aVar.f15602a[aVar.b] & 255) == 120) {
            if (this.p == null) {
                this.p = new Inflater();
            }
            Inflater inflater = this.p;
            com.bumptech.glide.util.a aVar2 = this.n;
            if (x.A(aVar, aVar2, inflater)) {
                aVar.y(aVar2.f15603c, aVar2.f15602a);
            }
        }
        a aVar3 = this.o;
        int i7 = 0;
        aVar3.f19111d = 0;
        int[] iArr = aVar3.b;
        com.bumptech.glide.util.a aVar4 = aVar3.f19109a;
        aVar3.f19112e = 0;
        aVar3.f19113f = 0;
        aVar3.f19114g = 0;
        aVar3.f19115h = 0;
        aVar3.f19116i = 0;
        aVar4.x(0);
        aVar3.f19110c = false;
        ArrayList arrayList = new ArrayList();
        while (aVar.a() >= 3) {
            int i8 = aVar.f15603c;
            int iQ2 = aVar.q();
            int iV = aVar.v();
            int i9 = aVar.b + iV;
            if (i9 > i8) {
                aVar.A(i8);
                i3 = i7;
                c2 = c3;
                bVar = null;
            } else {
                char c4 = 128;
                if (iQ2 != 128) {
                    switch (iQ2) {
                        case 20:
                            if (iV % 5 == 2) {
                                aVar.B(2);
                                Arrays.fill(iArr, i7);
                                int i10 = iV / 5;
                                int i11 = i7;
                                while (i11 < i10) {
                                    int iQ3 = aVar.q();
                                    char c5 = c4;
                                    double dQ = aVar.q();
                                    double dQ2 = aVar.q() - 128;
                                    double dQ3 = aVar.q() - 128;
                                    iArr[iQ3] = x.i((int) ((dQ3 * 1.772d) + dQ), 0, 255) | (aVar.q() << 24) | (x.i((int) ((1.402d * dQ2) + dQ), 0, 255) << 16) | (x.i((int) ((dQ - (0.34414d * dQ3)) - (dQ2 * 0.71414d)), 0, 255) << 8);
                                    i11++;
                                    c3 = 255;
                                    c4 = c5;
                                }
                                c2 = c3;
                                aVar3.f19110c = true;
                            } else {
                                c2 = c3;
                            }
                            break;
                        case 21:
                            if (iV >= 4) {
                                aVar.B(3);
                                int i12 = iV - 4;
                                if (((128 & aVar.q()) != 0 ? 1 : i7) == 0) {
                                    i5 = aVar4.b;
                                    i6 = aVar4.f15603c;
                                    if (i5 < i6 && i12 > 0) {
                                        int iMin = Math.min(i12, i6 - i5);
                                        aVar.c(i5, aVar4.f15602a, iMin);
                                        aVar4.A(i5 + iMin);
                                    }
                                } else if (i12 >= 7 && (iS = aVar.s()) >= 4) {
                                    aVar3.f19115h = aVar.v();
                                    aVar3.f19116i = aVar.v();
                                    aVar4.x(iS - 4);
                                    i12 = iV - 11;
                                    i5 = aVar4.b;
                                    i6 = aVar4.f15603c;
                                    if (i5 < i6) {
                                        int iMin2 = Math.min(i12, i6 - i5);
                                        aVar.c(i5, aVar4.f15602a, iMin2);
                                        aVar4.A(i5 + iMin2);
                                    }
                                }
                            }
                            c2 = c3;
                            break;
                        case 22:
                            if (iV >= 19) {
                                aVar3.f19111d = aVar.v();
                                aVar3.f19112e = aVar.v();
                                aVar.B(11);
                                aVar3.f19113f = aVar.v();
                                aVar3.f19114g = aVar.v();
                            }
                            c2 = c3;
                            break;
                        default:
                            c2 = c3;
                            break;
                    }
                    i3 = 0;
                    bVar = null;
                } else {
                    c2 = c3;
                    if (aVar3.f19111d == 0 || aVar3.f19112e == 0 || aVar3.f19115h == 0 || aVar3.f19116i == 0 || (i4 = aVar4.f15603c) == 0 || aVar4.b != i4 || !aVar3.f19110c) {
                        bVar = null;
                    } else {
                        aVar4.A(0);
                        int i13 = aVar3.f19115h * aVar3.f19116i;
                        int[] iArr2 = new int[i13];
                        int i14 = 0;
                        while (i14 < i13) {
                            int iQ4 = aVar4.q();
                            if (iQ4 != 0) {
                                iQ = i14 + 1;
                                iArr2[i14] = iArr[iQ4];
                            } else {
                                int iQ5 = aVar4.q();
                                if (iQ5 != 0) {
                                    iQ = ((iQ5 & 64) == 0 ? iQ5 & 63 : ((iQ5 & 63) << 8) | aVar4.q()) + i14;
                                    Arrays.fill(iArr2, i14, iQ, (iQ5 & 128) == 0 ? 0 : iArr[aVar4.q()]);
                                }
                            }
                            i14 = iQ;
                        }
                        Bitmap bitmapCreateBitmap = Bitmap.createBitmap(iArr2, aVar3.f19115h, aVar3.f19116i, Bitmap.Config.ARGB_8888);
                        float f2 = aVar3.f19113f;
                        float f3 = aVar3.f19111d;
                        float f4 = f2 / f3;
                        float f5 = aVar3.f19114g;
                        float f6 = aVar3.f19112e;
                        bVar = new com.google.android.exoplayer2.text.b(null, null, null, bitmapCreateBitmap, f5 / f6, 0, 0, f4, 0, Integer.MIN_VALUE, -3.4028235E38f, aVar3.f19115h / f3, aVar3.f19116i / f6, false, -16777216, Integer.MIN_VALUE, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO);
                    }
                    i3 = 0;
                    aVar3.f19111d = 0;
                    aVar3.f19112e = 0;
                    aVar3.f19113f = 0;
                    aVar3.f19114g = 0;
                    aVar3.f19115h = 0;
                    aVar3.f19116i = 0;
                    aVar4.x(0);
                    aVar3.f19110c = false;
                }
                aVar.A(i9);
            }
            if (bVar != null) {
                arrayList.add(bVar);
            }
            c3 = c2;
            i7 = i3;
        }
        return new c(Collections.unmodifiableList(arrayList), i7);
    }
}
