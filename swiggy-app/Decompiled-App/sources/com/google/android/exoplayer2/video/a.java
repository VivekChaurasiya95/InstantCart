package com.google.android.exoplayer2.video;

import com.google.android.exoplayer2.ParserException;
import java.util.ArrayList;

/* JADX INFO: loaded from: classes3.dex */
public final class a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final ArrayList f19783a;
    public final int b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final int f19784c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final int f19785d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final float f19786e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final String f19787f;

    public a(ArrayList arrayList, int i2, int i3, int i4, float f2, String str) {
        this.f19783a = arrayList;
        this.b = i2;
        this.f19784c = i3;
        this.f19785d = i4;
        this.f19786e = f2;
        this.f19787f = str;
    }

    public static a a(com.bumptech.glide.util.a aVar) throws ParserException {
        byte[] bArr;
        float f2;
        String strC;
        int i2;
        int i3;
        try {
            aVar.B(4);
            int iQ = (aVar.q() & 3) + 1;
            if (iQ == 3) {
                throw new IllegalStateException();
            }
            ArrayList arrayList = new ArrayList();
            int iQ2 = aVar.q() & 31;
            int i4 = 0;
            while (true) {
                bArr = com.google.android.exoplayer2.util.c.f19702a;
                if (i4 >= iQ2) {
                    break;
                }
                int iV = aVar.v();
                int i5 = aVar.b;
                aVar.B(iV);
                byte[] bArr2 = aVar.f15602a;
                byte[] bArr3 = new byte[iV + 4];
                System.arraycopy(bArr, 0, bArr3, 0, 4);
                System.arraycopy(bArr2, i5, bArr3, 4, iV);
                arrayList.add(bArr3);
                i4++;
            }
            int iQ3 = aVar.q();
            for (int i6 = 0; i6 < iQ3; i6++) {
                int iV2 = aVar.v();
                int i7 = aVar.b;
                aVar.B(iV2);
                byte[] bArr4 = aVar.f15602a;
                byte[] bArr5 = new byte[iV2 + 4];
                System.arraycopy(bArr, 0, bArr5, 0, 4);
                System.arraycopy(bArr4, i7, bArr5, 4, iV2);
                arrayList.add(bArr5);
            }
            if (iQ2 > 0) {
                com.google.android.exoplayer2.util.p pVarK = com.google.android.exoplayer2.util.b.k(iQ, (byte[]) arrayList.get(0), ((byte[]) arrayList.get(0)).length);
                int i8 = pVarK.f19733e;
                int i9 = pVarK.f19734f;
                f2 = pVarK.f19735g;
                strC = com.google.android.exoplayer2.util.c.c(pVarK.f19730a, pVarK.b, pVarK.f19731c);
                i2 = i8;
                i3 = i9;
            } else {
                f2 = 1.0f;
                strC = null;
                i2 = -1;
                i3 = -1;
            }
            return new a(arrayList, iQ, i2, i3, f2, strC);
        } catch (ArrayIndexOutOfBoundsException e2) {
            throw ParserException.a("Error parsing AVC config", e2);
        }
    }
}
