package org.bouncycastle.crypto.util;

import com.google.gson.internal.c;
import in.swiggy.android.widget.multisizemxn.item.n;
import java.security.SecureRandom;
import org.bouncycastle.asn1.h;
import org.bouncycastle.asn1.k;
import org.bouncycastle.asn1.n0;
import org.bouncycastle.asn1.nist.b;
import org.bouncycastle.asn1.p0;
import org.bouncycastle.asn1.pkcs.d;
import org.bouncycastle.asn1.x509.a;

/* JADX INFO: loaded from: classes8.dex */
public class AlgorithmIdentifierFactory {
    static final k IDEA_CBC = new k("1.3.6.1.4.1.188.7.1.1.2").s();
    static final k CAST5_CBC = new k("1.2.840.113533.7.66.10").s();
    private static final short[] rc2Table = {189, 86, 234, 242, 162, 241, 172, 42, 176, 147, 209, 156, 27, 51, 253, 208, 48, 4, 182, 220, 125, 223, 50, 75, 247, 203, 69, 155, 49, 187, 33, 90, 65, 159, 225, 217, 74, 77, 158, 218, 160, 104, 44, 195, 39, 95, 128, 54, 62, 238, 251, 149, 26, 254, 206, 168, 52, 169, 19, 240, 166, 63, 216, 12, 120, 36, 175, 35, 82, 193, 103, 23, 245, 102, 144, 231, 232, 7, 184, 96, 72, 230, 30, 83, 243, 146, 164, 114, 140, 8, 21, 110, 134, 0, 132, 250, 244, 127, 138, 66, 25, 246, 219, 205, 20, 141, 80, 18, 186, 60, 6, 78, 236, 179, 53, 17, 161, 136, 142, 43, 148, 153, 183, 113, 116, 211, 228, 191, 58, 222, 150, 14, 188, 10, 237, 119, 252, 55, 107, 3, 121, 137, 98, 198, 215, 192, 210, 124, 106, 139, 34, 163, 91, 5, 93, 2, 117, 213, 97, 227, 24, 143, 85, 81, 173, 31, 11, 94, 133, 229, 194, 87, 99, 202, 61, 108, 180, 197, 204, 112, 178, 145, 89, 13, 71, 32, 200, 79, 88, 224, 1, 226, 22, 56, 196, 111, 59, 15, 101, 70, 190, 126, 45, 123, 130, 249, 64, 181, 29, 115, 248, 235, 38, 199, 135, 151, 37, 84, 177, 40, 170, 152, 157, 165, 100, 109, 122, 212, 16, 129, 68, 239, 73, 214, 174, 46, 221, 118, 92, 47, 167, 28, 201, 9, 105, 154, 131, 207, 41, 57, 185, 233, 76, 255, 67, 171};

    private AlgorithmIdentifierFactory() {
    }

    public static a generateEncryptionAlgID(k kVar, int i2, SecureRandom secureRandom) throws IllegalArgumentException {
        if (kVar.k(b.q) || kVar.k(b.s) || kVar.k(b.u) || kVar.k(org.bouncycastle.asn1.ntt.a.f89343a) || kVar.k(org.bouncycastle.asn1.ntt.a.b) || kVar.k(org.bouncycastle.asn1.ntt.a.f89344c) || kVar.k(org.bouncycastle.asn1.kisa.a.f89323a)) {
            byte[] bArr = new byte[16];
            secureRandom.nextBytes(bArr);
            return new a(kVar, new p0(bArr));
        }
        if (kVar.k(b.r) || kVar.k(b.t) || kVar.k(b.v)) {
            byte[] bArr2 = new byte[16];
            secureRandom.nextBytes(bArr2);
            org.bouncycastle.asn1.cms.a aVar = new org.bouncycastle.asn1.cms.a();
            aVar.f89273a = n.g(bArr2);
            aVar.b = 12;
            return new a(kVar, aVar);
        }
        if (kVar.k(org.bouncycastle.asn1.pkcs.b.f89358e) || kVar.k(IDEA_CBC) || kVar.k(org.bouncycastle.asn1.oiw.b.f89349a)) {
            byte[] bArr3 = new byte[8];
            secureRandom.nextBytes(bArr3);
            return new a(kVar, new p0(bArr3));
        }
        if (kVar.k(CAST5_CBC)) {
            byte[] bArr4 = new byte[8];
            secureRandom.nextBytes(bArr4);
            org.bouncycastle.asn1.misc.a aVar2 = new org.bouncycastle.asn1.misc.a();
            aVar2.b = new p0(n.g(bArr4));
            aVar2.f89327a = new h(i2);
            return new a(kVar, aVar2);
        }
        if (kVar.k(org.bouncycastle.asn1.pkcs.b.f89360g)) {
            return new a(kVar, n0.f89329a);
        }
        if (!kVar.k(org.bouncycastle.asn1.pkcs.b.f89359f)) {
            c.t("unable to match algorithm");
            return null;
        }
        byte[] bArr5 = new byte[8];
        secureRandom.nextBytes(bArr5);
        short s = rc2Table[128];
        d dVar = new d();
        dVar.f89371a = new h(s);
        dVar.b = new p0(bArr5);
        return new a(kVar, dVar);
    }
}
