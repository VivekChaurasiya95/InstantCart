package org.bouncycastle.asn1;

import com.google.mlkit.genai.common.GenAiException;
import java.io.ByteArrayInputStream;
import java.io.ByteArrayOutputStream;
import java.io.FilterInputStream;
import java.io.IOException;
import java.io.InputStream;
import java.util.concurrent.ConcurrentHashMap;
import org.bouncycastle.crypto.params.Argon2Parameters;

/* JADX INFO: loaded from: classes8.dex */
public final class g extends FilterInputStream {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final int f89303a;
    public final boolean b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final byte[][] f89304c;

    public g(InputStream inputStream, int i2, boolean z) {
        super(inputStream);
        this.f89303a = i2;
        this.b = z;
        this.f89304c = new byte[11][];
    }

    public static n d(int i2, d1 d1Var, byte[][] bArr) throws IOException {
        byte b;
        byte b2;
        int i3 = 0;
        if (i2 == 10) {
            byte[] bArrE = e(d1Var, bArr);
            if (bArrE.length > 1) {
                return new e(bArrE);
            }
            if (bArrE.length == 0) {
                com.google.gson.internal.c.t("ENUMERATED has zero length");
                return null;
            }
            int i4 = bArrE[0] & 255;
            if (i4 >= 12) {
                return new e(bArrE);
            }
            e[] eVarArr = e.b;
            e eVar = eVarArr[i4];
            if (eVar != null) {
                return eVar;
            }
            e eVar2 = new e(bArrE);
            eVarArr[i4] = eVar2;
            return eVar2;
        }
        if (i2 == 12) {
            return new w0(d1Var.d());
        }
        if (i2 == 30) {
            int i5 = d1Var.f89289d;
            if ((i5 & 1) != 0) {
                kotlinx.io.a.B("malformed BMPString encoding encountered");
                return null;
            }
            int i6 = i5 / 2;
            char[] cArr = new char[i6];
            byte[] bArr2 = new byte[8];
            int i7 = 0;
            while (i5 >= 8) {
                if (in.swiggy.android.widget.rxcards.viewmodels.rdg.h.E(d1Var, bArr2, 0, 8) != 8) {
                    com.google.gson.internal.c.v("EOF encountered in middle of BMPString");
                    return null;
                }
                cArr[i7] = (char) ((bArr2[0] << 8) | (bArr2[1] & 255));
                cArr[i7 + 1] = (char) ((bArr2[2] << 8) | (bArr2[3] & 255));
                cArr[i7 + 2] = (char) ((bArr2[4] << 8) | (bArr2[5] & 255));
                cArr[i7 + 3] = (char) ((bArr2[6] << 8) | (bArr2[7] & 255));
                i7 += 4;
                i5 -= 8;
            }
            if (i5 > 0) {
                if (in.swiggy.android.widget.rxcards.viewmodels.rdg.h.E(d1Var, bArr2, 0, i5) != i5) {
                    com.google.gson.internal.c.v("EOF encountered in middle of BMPString");
                    return null;
                }
                do {
                    int i8 = i3 + 1;
                    int i9 = bArr2[i3] << 8;
                    i3 += 2;
                    cArr[i7] = (char) ((bArr2[i8] & 255) | i9);
                    i7++;
                } while (i3 < i5);
            }
            if (d1Var.f89289d == 0 && i6 == i7) {
                return new g0(cArr);
            }
            kotlinx.io.a.z();
            return null;
        }
        switch (i2) {
            case 1:
                byte[] bArrE2 = e(d1Var, bArr);
                if (bArrE2.length != 1) {
                    com.google.gson.internal.c.t("BOOLEAN value should have 1 byte in it");
                    return null;
                }
                byte b3 = bArrE2[0];
                if (b3 != -1) {
                    return b3 != 0 ? new b(b3) : b.b;
                }
                return b.f89263c;
            case 2:
                return new h(false, d1Var.d());
            case 3:
                int i10 = d1Var.f89289d;
                if (i10 < 1) {
                    com.google.gson.internal.c.t("truncated BIT STRING detected");
                    return null;
                }
                int i11 = d1Var.read();
                int i12 = i10 - 1;
                byte[] bArr3 = new byte[i12];
                if (i12 != 0) {
                    if (in.swiggy.android.widget.rxcards.viewmodels.rdg.h.E(d1Var, bArr3, 0, i12) != i12) {
                        com.google.gson.internal.c.v("EOF encountered in middle of BIT STRING");
                        return null;
                    }
                    if (i11 > 0 && i11 < 8) {
                        byte b4 = bArr3[i10 - 2];
                        if (b4 != ((byte) ((255 << i11) & b4))) {
                            return new a1(bArr3, i11);
                        }
                    }
                }
                return new h0(bArr3, i11);
            case 4:
                return new p0(d1Var.d());
            case 5:
                return n0.f89329a;
            case 6:
                byte[] bArrE3 = e(d1Var, bArr);
                ConcurrentHashMap concurrentHashMap = k.f89321c;
                k kVar = (k) k.f89321c.get(new j(bArrE3));
                return kVar == null ? new k(bArrE3) : kVar;
            default:
                switch (i2) {
                    case 18:
                        return new o0(d1Var.d());
                    case Argon2Parameters.ARGON2_VERSION_13 /* 19 */:
                        return new r0(d1Var.d());
                    case 20:
                        byte[] bArrD = d1Var.d();
                        u0 u0Var = new u0();
                        u0Var.f89431a = in.swiggy.android.widget.multisizemxn.item.n.g(bArrD);
                        return u0Var;
                    case 21:
                        return new y0(d1Var.d());
                    case 22:
                        return new m0(d1Var.d());
                    case 23:
                        byte[] bArrD2 = d1Var.d();
                        s sVar = new s();
                        if (bArrD2.length < 2) {
                            com.google.gson.internal.c.t("UTCTime string too short");
                            return null;
                        }
                        sVar.f89394a = bArrD2;
                        if (bArrD2.length > 0 && (b = bArrD2[0]) >= 48 && b <= 57 && bArrD2.length > 1 && (b2 = bArrD2[1]) >= 48 && b2 <= 57) {
                            return sVar;
                        }
                        com.google.gson.internal.c.t("illegal characters in UTCTime string");
                        return null;
                    case 24:
                        return new f(d1Var.d());
                    case 25:
                        return new l0(d1Var.d());
                    case 26:
                        return new z0(d1Var.d());
                    case GenAiException.ErrorCode.PER_APP_BATTERY_USE_QUOTA_EXCEEDED /* 27 */:
                        return new j0(d1Var.d());
                    case 28:
                        return new x0(d1Var.d());
                    default:
                        kotlinx.io.a.B(androidx.camera.camera2.internal.l.j(i2, "unknown tag ", " encountered"));
                        return null;
                }
        }
    }

    public static byte[] e(d1 d1Var, byte[][] bArr) throws IOException {
        int i2 = d1Var.f89289d;
        if (i2 >= bArr.length) {
            return d1Var.d();
        }
        byte[] bArr2 = bArr[i2];
        if (bArr2 == null) {
            bArr2 = new byte[i2];
            bArr[i2] = bArr2;
        }
        if (i2 != bArr2.length) {
            com.google.gson.internal.c.t("buffer length not right for data");
            return null;
        }
        if (i2 == 0) {
            return bArr2;
        }
        int i3 = d1Var.b;
        if (i2 >= i3) {
            org.apache.commons.io.file.d.t("corrupted stream - out of bounds length found: ", d1Var.f89289d, i3, " >= ");
            return null;
        }
        int iE = i2 - in.swiggy.android.widget.rxcards.viewmodels.rdg.h.E(d1Var.f89316a, bArr2, 0, bArr2.length);
        d1Var.f89289d = iE;
        if (iE == 0) {
            d1Var.a();
            return bArr2;
        }
        org.apache.commons.io.file.d.e(d1Var.f89288c, d1Var.f89289d);
        return null;
    }

    public static int k(InputStream inputStream, int i2, boolean z) {
        int i3 = inputStream.read();
        if (i3 < 0) {
            com.google.gson.internal.c.v("EOF found when length expected");
            return 0;
        }
        if (i3 == 128) {
            return -1;
        }
        if (i3 <= 127) {
            return i3;
        }
        int i4 = i3 & 127;
        if (i4 > 4) {
            kotlinx.io.a.B(androidx.camera.camera2.internal.l.i(i4, "DER length more than 4 bytes: "));
            return 0;
        }
        int i5 = 0;
        for (int i6 = 0; i6 < i4; i6++) {
            int i7 = inputStream.read();
            if (i7 < 0) {
                com.google.gson.internal.c.v("EOF found reading length");
                return 0;
            }
            i5 = (i5 << 8) + i7;
        }
        if (i5 < 0) {
            kotlinx.io.a.B("corrupted stream - negative length found");
            return 0;
        }
        if (i5 < i2 || z) {
            return i5;
        }
        kotlinx.io.a.B(defpackage.w.g(i5, i2, "corrupted stream - out of bounds length found: ", " >= "));
        return 0;
    }

    public static int r(InputStream inputStream, int i2) {
        int i3 = i2 & 31;
        if (i3 != 31) {
            return i3;
        }
        int i4 = inputStream.read();
        if ((i4 & 127) == 0) {
            kotlinx.io.a.B("corrupted stream - invalid high tag number found");
            return 0;
        }
        int i5 = 0;
        while (i4 >= 0 && (i4 & 128) != 0) {
            i5 = ((i4 & 127) | i5) << 7;
            i4 = inputStream.read();
        }
        if (i4 >= 0) {
            return (i4 & 127) | i5;
        }
        com.google.gson.internal.c.v("EOF found inside tag value.");
        return 0;
    }

    public static d s(d1 d1Var) {
        if (d1Var.f89289d < 1) {
            return new d(0);
        }
        g gVar = new g(d1Var);
        d dVar = new d();
        while (true) {
            n nVarQ = gVar.q();
            if (nVarQ == null) {
                return dVar;
            }
            dVar.a(nVarQ);
        }
    }

    public final n a(int i2, int i3, int i4) throws IOException {
        boolean z = (i2 & 32) != 0;
        d1 d1Var = new d1(this, i4, this.f89303a);
        if ((i2 & 64) != 0) {
            return new t(d1Var.d(), i3, 1, z);
        }
        if ((i2 & 128) != 0) {
            return new androidx.compose.foundation.lazy.staggeredgrid.j(d1Var).F(i3, z);
        }
        if (!z) {
            return d(i3, d1Var, this.f89304c);
        }
        if (i3 == 4) {
            d dVarS = s(d1Var);
            int i5 = dVarS.b;
            l[] lVarArr = new l[i5];
            for (int i6 = 0; i6 != i5; i6++) {
                c cVarB = dVarS.b(i6);
                if (!(cVarB instanceof l)) {
                    throw new ASN1Exception("unknown object encountered in constructed OCTET STRING: " + cVarB.getClass());
                }
                lVarArr[i6] = (l) cVarB;
            }
            ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream();
            for (int i7 = 0; i7 != lVarArr.length; i7++) {
                try {
                    byteArrayOutputStream.write(lVarArr[i7].f89324a);
                } catch (IOException e2) {
                    org.apache.commons.io.file.d.n(e2, "exception converting octets ");
                    throw null;
                }
            }
            return new x(byteArrayOutputStream.toByteArray(), lVarArr);
        }
        if (i3 == 8) {
            return new i0(s(d1Var));
        }
        if (i3 != 16) {
            if (i3 != 17) {
                kotlinx.io.a.B(androidx.camera.camera2.internal.l.j(i3, "unknown tag ", " encountered"));
                return null;
            }
            d dVarS2 = s(d1Var);
            c1 c1Var = b1.f89265a;
            if (dVarS2.b < 1) {
                return b1.b;
            }
            t0 t0Var = new t0(dVarS2);
            t0Var.f89415d = -1;
            return t0Var;
        }
        if (this.b) {
            byte[] bArrD = d1Var.d();
            h1 h1Var = new h1();
            h1Var.b = bArrD;
            return h1Var;
        }
        d dVarS3 = s(d1Var);
        if (dVarS3.b < 1) {
            return b1.f89265a;
        }
        c1 c1Var2 = b1.f89265a;
        c1 c1Var3 = new c1(dVarS3);
        c1Var3.b = -1;
        return c1Var3;
    }

    public final n q() {
        int i2 = read();
        if (i2 <= 0) {
            if (i2 != 0) {
                return null;
            }
            kotlinx.io.a.B("unexpected end-of-contents marker");
            return null;
        }
        int iR = r(this, i2);
        boolean z = (i2 & 32) != 0;
        int i3 = this.f89303a;
        int iK = k(this, i3, false);
        if (iK >= 0) {
            try {
                return a(i2, iR, iK);
            } catch (IllegalArgumentException e2) {
                throw new ASN1Exception("corrupted stream detected", e2);
            }
        }
        if (!z) {
            kotlinx.io.a.B("indefinite-length primitive encoding encountered");
            return null;
        }
        androidx.compose.foundation.lazy.staggeredgrid.j jVar = new androidx.compose.foundation.lazy.staggeredgrid.j(new f1(this, i3), i3);
        if ((i2 & 64) != 0) {
            return new u(iR, jVar).b();
        }
        if ((i2 & 128) != 0) {
            return jVar.F(iR, true);
        }
        if (iR == 4) {
            return new x(in.swiggy.android.widget.rxcards.viewmodels.rdg.h.D(new f0(jVar)), null);
        }
        if (iR == 8) {
            try {
                return new i0(jVar.G());
            } catch (IllegalArgumentException e3) {
                throw new ASN1Exception(e3.getMessage(), e3);
            }
        }
        if (iR == 16) {
            return new z(jVar.G());
        }
        if (iR == 17) {
            return new b0(jVar.G());
        }
        kotlinx.io.a.B("unknown BER object encountered");
        return null;
    }

    public g(InputStream inputStream) {
        this(inputStream, j1.c(inputStream), false);
    }

    public g(byte[] bArr) {
        this(new ByteArrayInputStream(bArr), bArr.length, false);
    }
}
