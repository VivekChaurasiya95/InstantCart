package com.google.android.exoplayer2.video;

import com.google.android.exoplayer2.ParserException;
import java.util.Collections;
import java.util.List;

/* JADX INFO: loaded from: classes3.dex */
public final class f {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final List f19807a;
    public final int b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final float f19808c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final String f19809d;

    public f(List list, int i2, float f2, String str) {
        this.f19807a = list;
        this.b = i2;
        this.f19808c = f2;
        this.f19809d = str;
    }

    public static f a(com.bumptech.glide.util.a aVar) throws ParserException {
        boolean z;
        try {
            aVar.B(21);
            int iQ = aVar.q() & 3;
            int iQ2 = aVar.q();
            int i2 = aVar.b;
            int i3 = 0;
            int i4 = 0;
            int i5 = 0;
            while (true) {
                z = true;
                if (i4 >= iQ2) {
                    break;
                }
                aVar.B(1);
                int iV = aVar.v();
                for (int i6 = 0; i6 < iV; i6++) {
                    int iV2 = aVar.v();
                    i5 += iV2 + 4;
                    aVar.B(iV2);
                }
                i4++;
            }
            aVar.A(i2);
            byte[] bArr = new byte[i5];
            float f2 = 1.0f;
            String strD = null;
            int i7 = 0;
            int i8 = 0;
            while (i7 < iQ2) {
                int iQ3 = aVar.q() & 127;
                int iV3 = aVar.v();
                int i9 = i3;
                while (i9 < iV3) {
                    int iV4 = aVar.v();
                    boolean z2 = z;
                    System.arraycopy(com.google.android.exoplayer2.util.b.f19695a, i3, bArr, i8, 4);
                    int i10 = i8 + 4;
                    System.arraycopy(aVar.f15602a, aVar.b, bArr, i10, iV4);
                    if (iQ3 == 33 && i9 == 0) {
                        com.google.android.exoplayer2.util.n nVarJ = com.google.android.exoplayer2.util.b.j(i10, bArr, i10 + iV4);
                        float f3 = nVarJ.f19728g;
                        strD = com.google.android.exoplayer2.util.c.d(nVarJ.f19723a, nVarJ.b, nVarJ.f19724c, nVarJ.f19725d, nVarJ.f19726e, nVarJ.f19727f);
                        f2 = f3;
                    }
                    i8 = i10 + iV4;
                    aVar.B(iV4);
                    i9++;
                    z = z2;
                    iQ = iQ;
                    i3 = 0;
                }
                i7++;
                i3 = 0;
            }
            return new f(i5 == 0 ? Collections.EMPTY_LIST : Collections.singletonList(bArr), iQ + 1, f2, strD);
        } catch (ArrayIndexOutOfBoundsException e2) {
            throw ParserException.a("Error parsing HEVC config", e2);
        }
    }
}
