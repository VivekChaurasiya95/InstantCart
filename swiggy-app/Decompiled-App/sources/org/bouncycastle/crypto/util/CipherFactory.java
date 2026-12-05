package org.bouncycastle.crypto.util;

import com.facebook.appevents.h;
import defpackage.w;
import in.swiggy.android.widget.multisizemxn.item.n;
import java.io.OutputStream;
import org.bouncycastle.asn1.c;
import org.bouncycastle.asn1.k;
import org.bouncycastle.asn1.l;
import org.bouncycastle.asn1.n0;
import org.bouncycastle.asn1.nist.b;
import org.bouncycastle.asn1.p;
import org.bouncycastle.asn1.pkcs.d;
import org.bouncycastle.asn1.x509.a;
import org.bouncycastle.crypto.BufferedBlockCipher;
import org.bouncycastle.crypto.CipherParameters;
import org.bouncycastle.crypto.StreamCipher;
import org.bouncycastle.crypto.engines.AESEngine;
import org.bouncycastle.crypto.engines.CAST5Engine;
import org.bouncycastle.crypto.engines.DESEngine;
import org.bouncycastle.crypto.engines.DESedeEngine;
import org.bouncycastle.crypto.engines.RC2Engine;
import org.bouncycastle.crypto.engines.RC4Engine;
import org.bouncycastle.crypto.io.CipherOutputStream;
import org.bouncycastle.crypto.modes.AEADBlockCipher;
import org.bouncycastle.crypto.modes.CBCBlockCipher;
import org.bouncycastle.crypto.modes.GCMBlockCipher;
import org.bouncycastle.crypto.paddings.PKCS7Padding;
import org.bouncycastle.crypto.paddings.PaddedBufferedBlockCipher;
import org.bouncycastle.crypto.params.AEADParameters;
import org.bouncycastle.crypto.params.KeyParameter;
import org.bouncycastle.crypto.params.ParametersWithIV;
import org.bouncycastle.crypto.params.RC2Parameters;

/* JADX INFO: loaded from: classes8.dex */
public class CipherFactory {
    private static final short[] rc2Ekb = {93, 190, 155, 139, 17, 153, 110, 77, 89, 243, 133, 166, 63, 183, 131, 197, 228, 115, 107, 58, 104, 90, 192, 71, 160, 100, 52, 12, 241, 208, 82, 165, 185, 30, 150, 67, 65, 216, 212, 44, 219, 248, 7, 119, 42, 202, 235, 239, 16, 28, 22, 13, 56, 114, 47, 137, 193, 249, 128, 196, 109, 174, 48, 61, 206, 32, 99, 254, 230, 26, 199, 184, 80, 232, 36, 23, 252, 37, 111, 187, 106, 163, 68, 83, 217, 162, 1, 171, 188, 182, 31, 152, 238, 154, 167, 45, 79, 158, 142, 172, 224, 198, 73, 70, 41, 244, 148, 138, 175, 225, 91, 195, 179, 123, 87, 209, 124, 156, 237, 135, 64, 140, 226, 203, 147, 20, 201, 97, 46, 229, 204, 246, 94, 168, 92, 214, 117, 141, 98, 149, 88, 105, 118, 161, 74, 181, 85, 9, 120, 51, 130, 215, 221, 121, 245, 27, 11, 222, 38, 33, 40, 116, 4, 151, 86, 223, 60, 240, 55, 57, 220, 255, 6, 164, 234, 66, 8, 218, 180, 113, 176, 207, 18, 122, 78, 250, 108, 29, 132, 0, 200, 127, 145, 69, 170, 43, 194, 177, 143, 213, 186, 242, 173, 25, 178, 103, 54, 247, 15, 10, 146, 125, 227, 157, 233, 144, 62, 35, 39, 102, 19, 236, 129, 21, 189, 34, 191, 159, 126, 169, 81, 75, 76, 251, 2, 211, 112, 134, 49, 231, 59, 5, 3, 84, 96, 72, 101, 24, 210, 205, 95, 50, 136, 14, 53, 253};

    private static AEADBlockCipher createAEADCipher(k kVar) {
        if (b.r.k(kVar) || b.t.k(kVar) || b.v.k(kVar)) {
            return new GCMBlockCipher(new AESEngine());
        }
        h.g(kVar, "cannot recognise cipher: ");
        return null;
    }

    private static BufferedBlockCipher createCipher(k kVar) throws IllegalArgumentException {
        CBCBlockCipher cBCBlockCipher;
        if (b.q.k(kVar) || b.s.k(kVar) || b.u.k(kVar)) {
            cBCBlockCipher = new CBCBlockCipher(new AESEngine());
        } else if (org.bouncycastle.asn1.pkcs.b.f89358e.k(kVar)) {
            cBCBlockCipher = new CBCBlockCipher(new DESedeEngine());
        } else if (org.bouncycastle.asn1.oiw.b.f89349a.k(kVar)) {
            cBCBlockCipher = new CBCBlockCipher(new DESEngine());
        } else if (org.bouncycastle.asn1.pkcs.b.f89359f.k(kVar)) {
            cBCBlockCipher = new CBCBlockCipher(new RC2Engine());
        } else {
            if (!org.bouncycastle.asn1.misc.b.f89328a.k(kVar)) {
                h.g(kVar, "cannot recognise cipher: ");
                return null;
            }
            cBCBlockCipher = new CBCBlockCipher(new CAST5Engine());
        }
        return new PaddedBufferedBlockCipher(cBCBlockCipher, new PKCS7Padding());
    }

    public static Object createContentCipher(boolean z, CipherParameters cipherParameters, a aVar) throws IllegalArgumentException {
        org.bouncycastle.asn1.cms.a aVar2;
        String str;
        c cVarQ;
        k kVar = aVar.f89453a;
        c cVar = aVar.b;
        if (kVar.k(org.bouncycastle.asn1.pkcs.b.f89360g)) {
            RC4Engine rC4Engine = new RC4Engine();
            rC4Engine.init(z, cipherParameters);
            return rC4Engine;
        }
        if (kVar.k(b.r) || kVar.k(b.t) || kVar.k(b.v)) {
            AEADBlockCipher aEADBlockCipherCreateAEADCipher = createAEADCipher(kVar);
            if (cVar instanceof org.bouncycastle.asn1.cms.a) {
                aVar2 = (org.bouncycastle.asn1.cms.a) cVar;
            } else if (cVar != null) {
                p pVarP = p.p(cVar);
                org.bouncycastle.asn1.cms.a aVar3 = new org.bouncycastle.asn1.cms.a();
                aVar3.f89273a = l.p(pVarP.q(0)).f89324a;
                aVar3.b = pVarP.size() == 2 ? org.bouncycastle.asn1.h.p(pVarP.q(1)).v() : 12;
                aVar2 = aVar3;
            } else {
                aVar2 = null;
            }
            if (cipherParameters instanceof KeyParameter) {
                aEADBlockCipherCreateAEADCipher.init(z, new AEADParameters((KeyParameter) cipherParameters, aVar2.b * 8, n.g(aVar2.f89273a)));
                return aEADBlockCipherCreateAEADCipher;
            }
            str = "key data must be accessible for GCM operation";
        } else {
            BufferedBlockCipher bufferedBlockCipherCreateCipher = createCipher(kVar);
            org.bouncycastle.asn1.n nVarC = cVar.c();
            if (nVarC == null || (nVarC instanceof n0)) {
                if (kVar.k(org.bouncycastle.asn1.pkcs.b.f89358e) || kVar.k(AlgorithmIdentifierFactory.IDEA_CBC) || kVar.k(AlgorithmIdentifierFactory.CAST5_CBC)) {
                    bufferedBlockCipherCreateCipher.init(z, new ParametersWithIV(cipherParameters, new byte[8]));
                    return bufferedBlockCipherCreateCipher;
                }
                bufferedBlockCipherCreateCipher.init(z, cipherParameters);
                return bufferedBlockCipherCreateCipher;
            }
            if (kVar.k(org.bouncycastle.asn1.pkcs.b.f89358e) || kVar.k(AlgorithmIdentifierFactory.IDEA_CBC) || kVar.k(b.q) || kVar.k(b.s) || kVar.k(b.u) || kVar.k(org.bouncycastle.asn1.ntt.a.f89343a) || kVar.k(org.bouncycastle.asn1.ntt.a.b) || kVar.k(org.bouncycastle.asn1.ntt.a.f89344c) || kVar.k(org.bouncycastle.asn1.kisa.a.f89323a) || kVar.k(org.bouncycastle.asn1.oiw.b.f89349a)) {
                bufferedBlockCipherCreateCipher.init(z, new ParametersWithIV(cipherParameters, l.p(nVarC).f89324a));
                return bufferedBlockCipherCreateCipher;
            }
            if (kVar.k(AlgorithmIdentifierFactory.CAST5_CBC)) {
                p pVarP2 = p.p(nVarC);
                org.bouncycastle.asn1.misc.a aVar4 = new org.bouncycastle.asn1.misc.a();
                aVar4.b = (l) pVarP2.q(0);
                aVar4.f89327a = (org.bouncycastle.asn1.h) pVarP2.q(1);
                bufferedBlockCipherCreateCipher.init(z, new ParametersWithIV(cipherParameters, n.g(aVar4.b.f89324a)));
                return bufferedBlockCipherCreateCipher;
            }
            if (kVar.k(org.bouncycastle.asn1.pkcs.b.f89359f)) {
                p pVarP3 = p.p(nVarC);
                d dVar = new d();
                if (pVarP3.size() == 1) {
                    dVar.f89371a = null;
                    cVarQ = pVarP3.q(0);
                } else {
                    dVar.f89371a = (org.bouncycastle.asn1.h) pVarP3.q(0);
                    cVarQ = pVarP3.q(1);
                }
                dVar.b = (l) cVarQ;
                byte[] key = ((KeyParameter) cipherParameters).getKey();
                short[] sArr = rc2Ekb;
                org.bouncycastle.asn1.h hVar = dVar.f89371a;
                bufferedBlockCipherCreateCipher.init(z, new ParametersWithIV(new RC2Parameters(key, sArr[(hVar != null ? hVar.r() : null).intValue()]), dVar.b.f89324a));
                return bufferedBlockCipherCreateCipher;
            }
            str = "cannot match parameters";
        }
        com.google.gson.internal.c.t(str);
        return null;
    }

    public static CipherOutputStream createOutputStream(OutputStream outputStream, Object obj) {
        if (obj instanceof BufferedBlockCipher) {
            return new CipherOutputStream(outputStream, (BufferedBlockCipher) obj);
        }
        if (obj instanceof StreamCipher) {
            return new CipherOutputStream(outputStream, (StreamCipher) obj);
        }
        if (obj instanceof AEADBlockCipher) {
            return new CipherOutputStream(outputStream, (AEADBlockCipher) obj);
        }
        com.google.gson.internal.c.t(w.j(obj, "unknown cipher object: "));
        return null;
    }
}
