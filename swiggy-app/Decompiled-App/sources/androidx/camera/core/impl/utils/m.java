package androidx.camera.core.impl.utils;

import com.newrelic.agent.android.util.Streams;
import java.io.BufferedOutputStream;
import java.io.ByteArrayOutputStream;
import java.io.FilterOutputStream;
import java.io.IOException;
import java.io.OutputStream;
import java.nio.ByteBuffer;
import java.nio.ByteOrder;
import java.util.HashMap;
import java.util.Iterator;
import java.util.Map;

/* JADX INFO: loaded from: classes3.dex */
public final class m extends FilterOutputStream {

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public static final byte[] f1617g = "Exif\u0000\u0000".getBytes(g.f1600d);

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final l f1618a;
    public final byte[] b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final ByteBuffer f1619c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public int f1620d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public int f1621e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public int f1622f;

    public m(ByteArrayOutputStream byteArrayOutputStream, l lVar) {
        super(new BufferedOutputStream(byteArrayOutputStream, Streams.DEFAULT_BUFFER_SIZE));
        this.b = new byte[1];
        this.f1619c = ByteBuffer.allocate(4);
        this.f1620d = 0;
        this.f1618a = lVar;
    }

    @Override // java.io.FilterOutputStream, java.io.OutputStream
    public final void write(byte[] bArr, int i2, int i3) throws IOException {
        l lVar;
        int i4 = i2;
        int i5 = i3;
        while (true) {
            int i6 = this.f1621e;
            if ((i6 <= 0 && this.f1622f <= 0 && this.f1620d == 2) || i5 <= 0) {
                break;
            }
            if (i6 > 0) {
                int iMin = Math.min(i5, i6);
                i5 -= iMin;
                this.f1621e -= iMin;
                i4 += iMin;
            }
            int i7 = this.f1622f;
            if (i7 > 0) {
                int iMin2 = Math.min(i5, i7);
                ((FilterOutputStream) this).out.write(bArr, i4, iMin2);
                i5 -= iMin2;
                this.f1622f -= iMin2;
                i4 += iMin2;
            }
            if (i5 == 0) {
                return;
            }
            int i8 = this.f1620d;
            int i9 = 4;
            ByteBuffer byteBuffer = this.f1619c;
            if (i8 == 0) {
                int iMin3 = Math.min(i5, 2 - byteBuffer.position());
                byteBuffer.put(bArr, i4, iMin3);
                i4 += iMin3;
                i5 -= iMin3;
                if (byteBuffer.position() < 2) {
                    return;
                }
                byteBuffer.rewind();
                if (byteBuffer.getShort() != -40) {
                    kotlinx.io.a.B("Not a valid jpeg image, cannot write exif");
                    return;
                }
                ((FilterOutputStream) this).out.write(byteBuffer.array(), 0, 2);
                this.f1620d = 1;
                byteBuffer.rewind();
                OutputStream outputStream = ((FilterOutputStream) this).out;
                ByteOrder byteOrder = ByteOrder.BIG_ENDIAN;
                c cVar = new c(outputStream);
                cVar.k((short) -31);
                int[] iArr = new int[4];
                int[] iArr2 = new int[4];
                n[] nVarArr = l.f1613c;
                int i10 = 0;
                while (true) {
                    lVar = this.f1618a;
                    if (i10 >= i9) {
                        break;
                    }
                    n nVar = nVarArr[i10];
                    int i11 = 0;
                    while (true) {
                        n[] nVarArr2 = l.f1613c;
                        if (i11 < i9) {
                            lVar.a(i11).remove(nVar.b);
                            i11++;
                            i9 = 4;
                        }
                    }
                    i10++;
                    i9 = 4;
                }
                Map mapA = lVar.a(1);
                ByteOrder byteOrder2 = lVar.b;
                if (!mapA.isEmpty()) {
                    lVar.a(0).put(l.f1613c[1].b, g.a(0L, byteOrder2));
                }
                if (!lVar.a(2).isEmpty()) {
                    lVar.a(0).put(l.f1613c[2].b, g.a(0L, byteOrder2));
                }
                if (!lVar.a(3).isEmpty()) {
                    lVar.a(1).put(l.f1613c[3].b, g.a(0L, byteOrder2));
                }
                int i12 = 0;
                while (true) {
                    n[] nVarArr3 = l.f1613c;
                    if (i12 >= 4) {
                        break;
                    }
                    Iterator it = lVar.a(i12).entrySet().iterator();
                    int i13 = 0;
                    while (it.hasNext()) {
                        g gVar = (g) ((Map.Entry) it.next()).getValue();
                        int i14 = g.f1602f[gVar.f1603a] * gVar.b;
                        if (i14 > 4) {
                            i13 += i14;
                        }
                    }
                    iArr2[i12] = iArr2[i12] + i13;
                    i12++;
                }
                int i15 = 0;
                int size = 8;
                while (true) {
                    n[] nVarArr4 = l.f1613c;
                    if (i15 >= 4) {
                        break;
                    }
                    if (!lVar.a(i15).isEmpty()) {
                        iArr[i15] = size;
                        size += (lVar.a(i15).size() * 12) + 6 + iArr2[i15];
                    }
                    i15++;
                }
                int i16 = size + 8;
                if (!lVar.a(1).isEmpty()) {
                    lVar.a(0).put(l.f1613c[1].b, g.a(iArr[1], byteOrder2));
                }
                if (!lVar.a(2).isEmpty()) {
                    lVar.a(0).put(l.f1613c[2].b, g.a(iArr[2], byteOrder2));
                }
                if (!lVar.a(3).isEmpty()) {
                    lVar.a(1).put(l.f1613c[3].b, g.a(iArr[3], byteOrder2));
                }
                cVar.k((short) i16);
                cVar.write(f1617g);
                cVar.k(byteOrder2 == ByteOrder.BIG_ENDIAN ? (short) 19789 : (short) 18761);
                cVar.b = byteOrder2;
                cVar.k((short) 42);
                cVar.e(8);
                int i17 = 0;
                while (true) {
                    n[] nVarArr5 = l.f1613c;
                    if (i17 >= 4) {
                        break;
                    }
                    if (!lVar.a(i17).isEmpty()) {
                        cVar.k((short) lVar.a(i17).size());
                        int size2 = (lVar.a(i17).size() * 12) + iArr[i17] + 2 + 4;
                        for (Map.Entry entry : lVar.a(i17).entrySet()) {
                            n nVar2 = (n) ((HashMap) k.f1611f.get(i17)).get(entry.getKey());
                            in.swiggy.android.feature.logout.a.n(nVar2, "Tag not supported: " + ((String) entry.getKey()) + ". Tag needs to be ported from ExifInterface to ExifData.");
                            int i18 = nVar2.f1623a;
                            g gVar2 = (g) entry.getValue();
                            int[] iArr3 = g.f1602f;
                            int i19 = gVar2.f1603a;
                            int i20 = gVar2.b;
                            int i21 = iArr3[i19] * i20;
                            cVar.k((short) i18);
                            cVar.k((short) gVar2.f1603a);
                            cVar.e(i20);
                            if (i21 > 4) {
                                cVar.e(size2);
                                size2 += i21;
                            } else {
                                cVar.write(gVar2.f1604c);
                                if (i21 < 4) {
                                    for (int i22 = 4; i21 < i22; i22 = 4) {
                                        cVar.f1551c.write(0);
                                        i21++;
                                    }
                                }
                            }
                        }
                        cVar.e(0);
                        Iterator it2 = lVar.a(i17).entrySet().iterator();
                        while (it2.hasNext()) {
                            byte[] bArr2 = ((g) ((Map.Entry) it2.next()).getValue()).f1604c;
                            if (bArr2.length > 4) {
                                cVar.write(bArr2, 0, bArr2.length);
                            }
                        }
                    }
                    i17++;
                }
                cVar.b = ByteOrder.BIG_ENDIAN;
            } else if (i8 != 1) {
                continue;
            } else {
                int iMin4 = Math.min(i5, 4 - byteBuffer.position());
                byteBuffer.put(bArr, i4, iMin4);
                i4 += iMin4;
                i5 -= iMin4;
                if (byteBuffer.position() == 2 && byteBuffer.getShort() == -39) {
                    ((FilterOutputStream) this).out.write(byteBuffer.array(), 0, 2);
                    byteBuffer.rewind();
                }
                if (byteBuffer.position() < 4) {
                    return;
                }
                byteBuffer.rewind();
                short s = byteBuffer.getShort();
                if (s == -31) {
                    this.f1621e = (byteBuffer.getShort() & 65535) - 2;
                    this.f1620d = 2;
                } else if (s < -64 || s > -49 || s == -60 || s == -56 || s == -52) {
                    ((FilterOutputStream) this).out.write(byteBuffer.array(), 0, 4);
                    this.f1622f = (byteBuffer.getShort() & 65535) - 2;
                } else {
                    ((FilterOutputStream) this).out.write(byteBuffer.array(), 0, 4);
                    this.f1620d = 2;
                }
                byteBuffer.rewind();
            }
        }
        if (i5 > 0) {
            ((FilterOutputStream) this).out.write(bArr, i4, i5);
        }
    }

    @Override // java.io.FilterOutputStream, java.io.OutputStream
    public final void write(int i2) throws IOException {
        byte[] bArr = this.b;
        bArr[0] = (byte) (i2 & 255);
        write(bArr);
    }

    @Override // java.io.FilterOutputStream, java.io.OutputStream
    public final void write(byte[] bArr) throws IOException {
        write(bArr, 0, bArr.length);
    }
}
