package com.google.android.exoplayer2.metadata.dvbsi;

import com.google.android.exoplayer2.extractor.x;
import com.google.android.exoplayer2.metadata.Metadata;
import com.google.android.exoplayer2.metadata.c;
import com.google.android.play.core.splitinstall.l;
import com.google.common.base.i;
import java.nio.ByteBuffer;
import java.nio.charset.Charset;
import java.util.ArrayList;

/* JADX INFO: loaded from: classes3.dex */
public final class a extends l {
    @Override // com.google.android.play.core.splitinstall.l
    public final Metadata l(c cVar, ByteBuffer byteBuffer) {
        if (byteBuffer.get() == 116) {
            x xVar = new x(byteBuffer.array(), byteBuffer.limit());
            xVar.r(12);
            int iF = (xVar.f() + xVar.i(12)) - 4;
            xVar.r(44);
            xVar.s(xVar.i(12));
            xVar.r(16);
            ArrayList arrayList = new ArrayList();
            while (xVar.f() < iF) {
                xVar.r(48);
                int i2 = xVar.i(8);
                xVar.r(4);
                int iF2 = xVar.f() + xVar.i(12);
                String str = null;
                String str2 = null;
                while (xVar.f() < iF2) {
                    int i3 = xVar.i(8);
                    int i4 = xVar.i(8);
                    int iF3 = xVar.f() + i4;
                    if (i3 == 2) {
                        int i5 = xVar.i(16);
                        xVar.r(8);
                        if (i5 == 3) {
                            while (xVar.f() < iF3) {
                                int i6 = xVar.i(8);
                                Charset charset = i.f22912a;
                                byte[] bArr = new byte[i6];
                                xVar.k(i6, bArr);
                                str = new String(bArr, charset);
                                int i7 = xVar.i(8);
                                for (int i8 = 0; i8 < i7; i8++) {
                                    xVar.s(xVar.i(8));
                                }
                            }
                        }
                    } else if (i3 == 21) {
                        Charset charset2 = i.f22912a;
                        byte[] bArr2 = new byte[i4];
                        xVar.k(i4, bArr2);
                        str2 = new String(bArr2, charset2);
                    }
                    xVar.o(iF3 * 8);
                }
                xVar.o(iF2 * 8);
                if (str != null && str2 != null) {
                    arrayList.add(new AppInfoTable(i2, str2.length() != 0 ? str.concat(str2) : new String(str)));
                }
            }
            if (!arrayList.isEmpty()) {
                return new Metadata(arrayList);
            }
        }
        return null;
    }
}
