package androidx.datastore.preferences.protobuf;

import java.io.IOException;
import java.io.OutputStream;
import java.util.logging.Level;
import java.util.logging.Logger;

/* JADX INFO: loaded from: classes.dex */
public final class m {

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public static final Logger f10440f = Logger.getLogger(m.class.getName());

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public static final boolean f10441g = m1.f10450e;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public j0 f10442a;
    public final byte[] b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final int f10443c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public int f10444d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final OutputStream f10445e;

    public m(OutputStream outputStream, int i2) {
        if (i2 < 0) {
            com.google.gson.internal.c.t("bufferSize must be >= 0");
            throw null;
        }
        int iMax = Math.max(i2, 20);
        this.b = new byte[iMax];
        this.f10443c = iMax;
        if (outputStream != null) {
            this.f10445e = outputStream;
        } else {
            com.google.gson.internal.c.s("out");
            throw null;
        }
    }

    public static int f(int i2, ByteString byteString) {
        int iH = h(i2);
        int size = byteString.size();
        return i(size) + size + iH;
    }

    public static int g(String str) {
        int length;
        try {
            length = o1.a(str);
        } catch (Utf8$UnpairedSurrogateException unused) {
            length = str.getBytes(c0.f10402a).length;
        }
        return i(length) + length;
    }

    public static int h(int i2) {
        return i(i2 << 3);
    }

    public static int i(int i2) {
        return (352 - (Integer.numberOfLeadingZeros(i2) * 9)) >>> 6;
    }

    public static int j(long j2) {
        return (640 - (Long.numberOfLeadingZeros(j2) * 9)) >>> 6;
    }

    public final void A(String str) throws IOException {
        try {
            int length = str.length() * 3;
            int i2 = i(length);
            int i3 = i2 + length;
            int i4 = this.f10443c;
            if (i3 > i4) {
                byte[] bArr = new byte[length];
                int iQ = o1.f10456a.q(str, bArr, 0, length);
                D(iQ);
                n(bArr, 0, iQ);
                return;
            }
            if (i3 > i4 - this.f10444d) {
                k();
            }
            int i5 = i(str.length());
            int i6 = this.f10444d;
            byte[] bArr2 = this.b;
            try {
                try {
                    if (i5 == i2) {
                        int i7 = i6 + i5;
                        this.f10444d = i7;
                        int iQ2 = o1.f10456a.q(str, bArr2, i7, i4 - i7);
                        this.f10444d = i6;
                        d((iQ2 - i6) - i5);
                        this.f10444d = iQ2;
                    } else {
                        int iA = o1.a(str);
                        d(iA);
                        this.f10444d = o1.f10456a.q(str, bArr2, this.f10444d, iA);
                    }
                } catch (Utf8$UnpairedSurrogateException e2) {
                    this.f10444d = i6;
                    throw e2;
                }
            } catch (ArrayIndexOutOfBoundsException e3) {
                throw new IOException(e3) { // from class: androidx.datastore.preferences.protobuf.CodedOutputStream$OutOfSpaceException
                    private static final long serialVersionUID = -6947486886997889499L;
                };
            }
        } catch (Utf8$UnpairedSurrogateException e4) {
            f10440f.log(Level.WARNING, "Converting ill-formed UTF-16. Your Protocol Buffer will not round trip correctly!", (Throwable) e4);
            byte[] bytes = str.getBytes(c0.f10402a);
            try {
                D(bytes.length);
                x(0, bytes, bytes.length);
            } catch (IndexOutOfBoundsException e5) {
                throw new IOException(e5) { // from class: androidx.datastore.preferences.protobuf.CodedOutputStream$OutOfSpaceException
                    private static final long serialVersionUID = -6947486886997889499L;
                };
            }
        }
    }

    public final void B(int i2, int i3) {
        D((i2 << 3) | i3);
    }

    public final void C(int i2, int i3) throws IOException {
        l(20);
        c(i2, 0);
        d(i3);
    }

    public final void D(int i2) throws IOException {
        l(5);
        d(i2);
    }

    public final void E(int i2, long j2) throws IOException {
        l(20);
        c(i2, 0);
        e(j2);
    }

    public final void F(long j2) throws IOException {
        l(10);
        e(j2);
    }

    public final void a(int i2) {
        int i3 = this.f10444d;
        int i4 = i3 + 1;
        this.f10444d = i4;
        byte[] bArr = this.b;
        bArr[i3] = (byte) (i2 & 255);
        int i5 = i3 + 2;
        this.f10444d = i5;
        bArr[i4] = (byte) ((i2 >> 8) & 255);
        int i6 = i3 + 3;
        this.f10444d = i6;
        bArr[i5] = (byte) ((i2 >> 16) & 255);
        this.f10444d = i3 + 4;
        bArr[i6] = (byte) ((i2 >> 24) & 255);
    }

    public final void b(long j2) {
        int i2 = this.f10444d;
        int i3 = i2 + 1;
        this.f10444d = i3;
        byte[] bArr = this.b;
        bArr[i2] = (byte) (j2 & 255);
        int i4 = i2 + 2;
        this.f10444d = i4;
        bArr[i3] = (byte) ((j2 >> 8) & 255);
        int i5 = i2 + 3;
        this.f10444d = i5;
        bArr[i4] = (byte) ((j2 >> 16) & 255);
        int i6 = i2 + 4;
        this.f10444d = i6;
        bArr[i5] = (byte) (255 & (j2 >> 24));
        int i7 = i2 + 5;
        this.f10444d = i7;
        bArr[i6] = (byte) (((int) (j2 >> 32)) & 255);
        int i8 = i2 + 6;
        this.f10444d = i8;
        bArr[i7] = (byte) (((int) (j2 >> 40)) & 255);
        int i9 = i2 + 7;
        this.f10444d = i9;
        bArr[i8] = (byte) (((int) (j2 >> 48)) & 255);
        this.f10444d = i2 + 8;
        bArr[i9] = (byte) (((int) (j2 >> 56)) & 255);
    }

    public final void c(int i2, int i3) {
        d((i2 << 3) | i3);
    }

    public final void d(int i2) {
        boolean z = f10441g;
        byte[] bArr = this.b;
        if (z) {
            while (true) {
                int i3 = i2 & (-128);
                int i4 = this.f10444d;
                if (i3 == 0) {
                    this.f10444d = i4 + 1;
                    m1.j(bArr, i4, (byte) i2);
                    return;
                } else {
                    this.f10444d = i4 + 1;
                    m1.j(bArr, i4, (byte) ((i2 | 128) & 255));
                    i2 >>>= 7;
                }
            }
        } else {
            while (true) {
                int i5 = i2 & (-128);
                int i6 = this.f10444d;
                if (i5 == 0) {
                    this.f10444d = i6 + 1;
                    bArr[i6] = (byte) i2;
                    return;
                } else {
                    this.f10444d = i6 + 1;
                    bArr[i6] = (byte) ((i2 | 128) & 255);
                    i2 >>>= 7;
                }
            }
        }
    }

    public final void e(long j2) {
        boolean z = f10441g;
        byte[] bArr = this.b;
        if (z) {
            while (true) {
                long j3 = j2 & (-128);
                int i2 = this.f10444d;
                if (j3 == 0) {
                    this.f10444d = i2 + 1;
                    m1.j(bArr, i2, (byte) j2);
                    return;
                } else {
                    this.f10444d = i2 + 1;
                    m1.j(bArr, i2, (byte) ((((int) j2) | 128) & 255));
                    j2 >>>= 7;
                }
            }
        } else {
            while (true) {
                long j4 = j2 & (-128);
                int i3 = this.f10444d;
                if (j4 == 0) {
                    this.f10444d = i3 + 1;
                    bArr[i3] = (byte) j2;
                    return;
                } else {
                    this.f10444d = i3 + 1;
                    bArr[i3] = (byte) ((((int) j2) | 128) & 255);
                    j2 >>>= 7;
                }
            }
        }
    }

    public final void k() throws IOException {
        this.f10445e.write(this.b, 0, this.f10444d);
        this.f10444d = 0;
    }

    public final void l(int i2) throws IOException {
        if (this.f10443c - this.f10444d < i2) {
            k();
        }
    }

    public final void m(byte b) throws IOException {
        if (this.f10444d == this.f10443c) {
            k();
        }
        int i2 = this.f10444d;
        this.f10444d = i2 + 1;
        this.b[i2] = b;
    }

    public final void n(byte[] bArr, int i2, int i3) throws IOException {
        int i4 = this.f10444d;
        int i5 = this.f10443c;
        int i6 = i5 - i4;
        byte[] bArr2 = this.b;
        if (i6 >= i3) {
            System.arraycopy(bArr, i2, bArr2, i4, i3);
            this.f10444d += i3;
            return;
        }
        System.arraycopy(bArr, i2, bArr2, i4, i6);
        int i7 = i2 + i6;
        int i8 = i3 - i6;
        this.f10444d = i5;
        k();
        if (i8 > i5) {
            this.f10445e.write(bArr, i7, i8);
        } else {
            System.arraycopy(bArr, i7, bArr2, 0, i8);
            this.f10444d = i8;
        }
    }

    public final void o(int i2, boolean z) throws IOException {
        l(11);
        c(i2, 0);
        byte b = z ? (byte) 1 : (byte) 0;
        int i3 = this.f10444d;
        this.f10444d = i3 + 1;
        this.b[i3] = b;
    }

    public final void p(int i2, ByteString byteString) {
        B(i2, 2);
        q(byteString);
    }

    public final void q(ByteString byteString) throws IOException {
        D(byteString.size());
        ByteString.LiteralByteString literalByteString = (ByteString.LiteralByteString) byteString;
        x(literalByteString.g(), literalByteString.f10390d, literalByteString.size());
    }

    public final void r(int i2, int i3) throws IOException {
        l(14);
        c(i2, 5);
        a(i3);
    }

    public final void s(int i2) throws IOException {
        l(4);
        a(i2);
    }

    public final void t(int i2, long j2) throws IOException {
        l(18);
        c(i2, 1);
        b(j2);
    }

    public final void u(long j2) throws IOException {
        l(8);
        b(j2);
    }

    public final void v(int i2, int i3) throws IOException {
        l(20);
        c(i2, 0);
        if (i3 >= 0) {
            d(i3);
        } else {
            e(i3);
        }
    }

    public final void w(int i2) throws IOException {
        if (i2 >= 0) {
            D(i2);
        } else {
            F(i2);
        }
    }

    public final void x(int i2, byte[] bArr, int i3) throws IOException {
        n(bArr, i2, i3);
    }

    public final void y(int i2, a aVar, y0 y0Var) throws IOException {
        B(i2, 2);
        D(aVar.a(y0Var));
        y0Var.b(aVar, this.f10442a);
    }

    public final void z(int i2, String str) throws IOException {
        B(i2, 2);
        A(str);
    }
}
