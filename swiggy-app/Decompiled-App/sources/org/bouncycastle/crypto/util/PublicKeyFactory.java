package org.bouncycastle.crypto.util;

import in.swiggy.android.widget.multisizemxn.item.n;
import java.io.IOException;
import java.io.InputStream;
import java.math.BigInteger;
import java.util.Enumeration;
import java.util.HashMap;
import java.util.Map;
import org.bouncycastle.asn1.g;
import org.bouncycastle.asn1.h;
import org.bouncycastle.asn1.k;
import org.bouncycastle.asn1.l;
import org.bouncycastle.asn1.n0;
import org.bouncycastle.asn1.p;
import org.bouncycastle.asn1.p0;
import org.bouncycastle.asn1.pkcs.a;
import org.bouncycastle.asn1.r;
import org.bouncycastle.asn1.ua.e;
import org.bouncycastle.asn1.x509.d;
import org.bouncycastle.asn1.x9.b;
import org.bouncycastle.crypto.ec.CustomNamedCurves;
import org.bouncycastle.crypto.params.AsymmetricKeyParameter;
import org.bouncycastle.crypto.params.DHParameters;
import org.bouncycastle.crypto.params.DHPublicKeyParameters;
import org.bouncycastle.crypto.params.DHValidationParameters;
import org.bouncycastle.crypto.params.DSAParameters;
import org.bouncycastle.crypto.params.DSAPublicKeyParameters;
import org.bouncycastle.crypto.params.ECDomainParameters;
import org.bouncycastle.crypto.params.ECGOST3410Parameters;
import org.bouncycastle.crypto.params.ECNamedDomainParameters;
import org.bouncycastle.crypto.params.ECPublicKeyParameters;
import org.bouncycastle.crypto.params.Ed25519PublicKeyParameters;
import org.bouncycastle.crypto.params.Ed448PublicKeyParameters;
import org.bouncycastle.crypto.params.ElGamalParameters;
import org.bouncycastle.crypto.params.ElGamalPublicKeyParameters;
import org.bouncycastle.crypto.params.RSAKeyParameters;
import org.bouncycastle.crypto.params.X25519PublicKeyParameters;
import org.bouncycastle.crypto.params.X448PublicKeyParameters;
import org.bouncycastle.math.ec.f;
import org.bouncycastle.util.c;

/* JADX INFO: loaded from: classes8.dex */
public class PublicKeyFactory {
    private static Map converters;

    public static class DHAgreementConverter extends SubjectPublicKeyInfoConverter {
        private DHAgreementConverter() {
            super();
        }

        @Override // org.bouncycastle.crypto.util.PublicKeyFactory.SubjectPublicKeyInfoConverter
        public AsymmetricKeyParameter getPublicKeyParameters(d dVar, Object obj) throws IOException {
            a aVarH = a.h(dVar.f89457a.b);
            h hVar = (h) dVar.i();
            h hVar2 = aVarH.f89354c;
            BigInteger bigIntegerQ = hVar2 == null ? null : hVar2.q();
            return new DHPublicKeyParameters(hVar.r(), new DHParameters(aVarH.f89353a.q(), aVarH.b.q(), null, bigIntegerQ == null ? 0 : bigIntegerQ.intValue()));
        }
    }

    public static class DHPublicNumberConverter extends SubjectPublicKeyInfoConverter {
        private DHPublicNumberConverter() {
            super();
        }

        @Override // org.bouncycastle.crypto.util.PublicKeyFactory.SubjectPublicKeyInfoConverter
        public AsymmetricKeyParameter getPublicKeyParameters(d dVar, Object obj) throws IOException {
            org.bouncycastle.asn1.x9.a aVar;
            b bVar;
            BigInteger bigIntegerQ;
            c cVarI = dVar.i();
            if (cVarI == null) {
                aVar = (org.bouncycastle.asn1.x9.a) cVarI;
            } else {
                if (!(cVarI instanceof h)) {
                    com.google.gson.internal.c.t("Invalid DHPublicKey: ".concat(cVarI.getClass().getName()));
                    return null;
                }
                aVar = new org.bouncycastle.asn1.x9.a();
                aVar.f89459a = (h) cVarI;
            }
            BigInteger bigIntegerQ2 = aVar.f89459a.q();
            org.bouncycastle.asn1.c cVar = dVar.f89457a.b;
            if (cVar instanceof b) {
                bVar = (b) cVar;
            } else {
                bVar = cVar != null ? new b(p.p(cVar)) : null;
            }
            h hVar = bVar.f89460a;
            h hVar2 = bVar.f89462d;
            BigInteger bigIntegerQ3 = hVar.q();
            BigInteger bigIntegerQ4 = bVar.b.q();
            BigInteger bigIntegerQ5 = bVar.f89461c.q();
            if ((hVar2 == null ? null : hVar2.q()) != null) {
                bigIntegerQ = hVar2 == null ? null : hVar2.q();
            } else {
                bigIntegerQ = null;
            }
            org.bouncycastle.asn1.x9.c cVar2 = bVar.f89463e;
            return new DHPublicKeyParameters(bigIntegerQ2, new DHParameters(bigIntegerQ3, bigIntegerQ4, bigIntegerQ5, bigIntegerQ, cVar2 != null ? new DHValidationParameters(cVar2.f89464a.p(), cVar2.b.q().intValue()) : null));
        }
    }

    public static class DSAConverter extends SubjectPublicKeyInfoConverter {
        private DSAConverter() {
            super();
        }

        @Override // org.bouncycastle.crypto.util.PublicKeyFactory.SubjectPublicKeyInfoConverter
        public AsymmetricKeyParameter getPublicKeyParameters(d dVar, Object obj) throws IOException {
            DSAParameters dSAParameters;
            h hVar = (h) dVar.i();
            org.bouncycastle.asn1.c cVar = dVar.f89457a.b;
            if (cVar != null) {
                org.bouncycastle.asn1.x509.b bVarH = org.bouncycastle.asn1.x509.b.h(cVar.c());
                dSAParameters = new DSAParameters(bVarH.f89454a.q(), bVarH.b.q(), bVarH.f89455c.q());
            } else {
                dSAParameters = null;
            }
            return new DSAPublicKeyParameters(hVar.r(), dSAParameters);
        }
    }

    public static class DSTUConverter extends SubjectPublicKeyInfoConverter {
        private DSTUConverter() {
            super();
        }

        private void reverseBytes(byte[] bArr) {
            for (int i2 = 0; i2 < bArr.length / 2; i2++) {
                byte b = bArr[i2];
                bArr[i2] = bArr[(bArr.length - 1) - i2];
                bArr[(bArr.length - 1) - i2] = b;
            }
        }

        /* JADX WARN: Code duplicated, block: B:62:0x01a7  */
        /* JADX WARN: Multi-variable type inference failed */
        /* JADX WARN: Type inference failed for: r5v38, types: [org.bouncycastle.crypto.params.ECDomainParameters] */
        /* JADX WARN: Type inference failed for: r5v39 */
        /* JADX WARN: Type inference failed for: r5v41 */
        /* JADX WARN: Type inference failed for: r5v42 */
        @Override // org.bouncycastle.crypto.util.PublicKeyFactory.SubjectPublicKeyInfoConverter
        public AsymmetricKeyParameter getPublicKeyParameters(d dVar, Object obj) throws IOException {
            org.bouncycastle.asn1.ua.d dVar2;
            AsymmetricKeyParameter asymmetricKeyParameter;
            org.bouncycastle.asn1.ua.b bVar;
            int i2;
            org.bouncycastle.asn1.ua.a aVar;
            org.bouncycastle.asn1.ua.d dVar3;
            ?? eCDomainParameters;
            int i3;
            org.bouncycastle.asn1.x509.a aVar2 = dVar.f89457a;
            k kVar = aVar2.f89453a;
            org.bouncycastle.asn1.c cVar = aVar2.b;
            if (cVar instanceof org.bouncycastle.asn1.ua.d) {
                dVar3 = (org.bouncycastle.asn1.ua.d) cVar;
                asymmetricKeyParameter = null;
            } else {
                if (cVar == null) {
                    com.google.gson.internal.c.t("object parse error");
                    return null;
                }
                p pVarP = p.p(cVar);
                boolean z = pVarP.q(0) instanceof k;
                byte[] bArr = org.bouncycastle.asn1.ua.d.f89442d;
                if (z) {
                    k kVarR = k.r(pVarP.q(0));
                    dVar2 = new org.bouncycastle.asn1.ua.d();
                    dVar2.f89444c = bArr;
                    dVar2.f89443a = kVarR;
                    asymmetricKeyParameter = null;
                } else {
                    org.bouncycastle.asn1.c cVarQ = pVarP.q(0);
                    if (cVarQ instanceof org.bouncycastle.asn1.ua.b) {
                        bVar = (org.bouncycastle.asn1.ua.b) cVarQ;
                        asymmetricKeyParameter = null;
                    } else if (cVarQ != null) {
                        p pVarP2 = p.p(cVarQ);
                        org.bouncycastle.asn1.ua.b bVar2 = new org.bouncycastle.asn1.ua.b();
                        bVar2.f89435a = BigInteger.valueOf(0L);
                        if (pVarP2.q(0) instanceof r) {
                            r rVar = (r) pVarP2.q(0);
                            if (!rVar.b || rVar.f89384a != 0) {
                                com.google.gson.internal.c.t("object parse error");
                                return null;
                            }
                            bVar2.f89435a = h.p(rVar).r();
                            i2 = 1;
                        } else {
                            i2 = 0;
                        }
                        org.bouncycastle.asn1.c cVarQ2 = pVarP2.q(i2);
                        if (cVarQ2 instanceof org.bouncycastle.asn1.ua.a) {
                            aVar = (org.bouncycastle.asn1.ua.a) cVarQ2;
                            asymmetricKeyParameter = null;
                        } else if (cVarQ2 != null) {
                            p pVarP3 = p.p(cVarQ2);
                            org.bouncycastle.asn1.ua.a aVar3 = new org.bouncycastle.asn1.ua.a();
                            asymmetricKeyParameter = null;
                            aVar3.f89432a = h.p(pVarP3.q(0)).t();
                            if (pVarP3.q(1) instanceof h) {
                                aVar3.b = ((h) pVarP3.q(1)).t();
                            } else {
                                if (!(pVarP3.q(1) instanceof p)) {
                                    com.google.gson.internal.c.t("object parse error");
                                    return null;
                                }
                                p pVarP4 = p.p(pVarP3.q(1));
                                aVar3.b = h.p(pVarP4.q(0)).t();
                                aVar3.f89433c = h.p(pVarP4.q(1)).t();
                                aVar3.f89434d = h.p(pVarP4.q(2)).t();
                            }
                            aVar = aVar3;
                        } else {
                            asymmetricKeyParameter = null;
                            aVar = null;
                        }
                        bVar2.b = aVar;
                        bVar2.f89436c = h.p(pVarP2.q(i2 + 1));
                        bVar2.f89437d = l.p(pVarP2.q(i2 + 2));
                        bVar2.f89438e = h.p(pVarP2.q(i2 + 3));
                        bVar2.f89439f = l.p(pVarP2.q(i2 + 4));
                        bVar = bVar2;
                    } else {
                        asymmetricKeyParameter = null;
                        bVar = null;
                    }
                    dVar2 = new org.bouncycastle.asn1.ua.d();
                    dVar2.f89444c = bArr;
                    dVar2.b = bVar;
                }
                if (pVarP.size() == 2) {
                    byte[] bArr2 = l.p(pVarP.q(1)).f89324a;
                    dVar2.f89444c = bArr2;
                    if (bArr2.length != 64) {
                        com.google.gson.internal.c.t("object parse error");
                        return asymmetricKeyParameter;
                    }
                }
                dVar3 = dVar2;
            }
            try {
                byte[] bArrG = n.g(((l) dVar.i()).f89324a);
                k kVar2 = e.f89445a;
                if (kVar.k(kVar2)) {
                    reverseBytes(bArrG);
                }
                k kVar3 = dVar3.f89443a;
                if (kVar3 != null) {
                    ECDomainParameters[] eCDomainParametersArr = org.bouncycastle.asn1.ua.c.f89440a;
                    String str = kVar3.f89322a;
                    if (!str.startsWith(org.bouncycastle.asn1.ua.c.f89441c) || (i3 = Integer.parseInt(str.substring(str.lastIndexOf(46) + 1))) < 0) {
                        eCDomainParameters = asymmetricKeyParameter;
                    } else {
                        ECDomainParameters[] eCDomainParametersArr2 = org.bouncycastle.asn1.ua.c.f89440a;
                        if (i3 < eCDomainParametersArr2.length) {
                            eCDomainParameters = eCDomainParametersArr2[i3];
                        } else {
                            eCDomainParameters = asymmetricKeyParameter;
                        }
                    }
                } else {
                    org.bouncycastle.asn1.ua.b bVar3 = dVar3.b;
                    byte[] bArrG2 = n.g(bVar3.f89437d.f89324a);
                    if (kVar.k(kVar2)) {
                        reverseBytes(bArrG2);
                    }
                    BigInteger bigInteger = new BigInteger(1, bArrG2);
                    org.bouncycastle.asn1.ua.a aVar4 = bVar3.b;
                    f fVar = new f(aVar4.f89432a, aVar4.b, aVar4.f89433c, aVar4.f89434d, bVar3.f89436c.r(), bigInteger, null, null);
                    byte[] bArrG3 = n.g(bVar3.f89439f.f89324a);
                    if (kVar.k(kVar2)) {
                        reverseBytes(bArrG3);
                    }
                    eCDomainParameters = new ECDomainParameters(fVar, in.swiggy.android.dodineoutwidgets.di.a.l(fVar, bArrG3), bVar3.f89438e.r());
                }
                return new ECPublicKeyParameters(in.swiggy.android.dodineoutwidgets.di.a.l(eCDomainParameters.getCurve(), bArrG), eCDomainParameters);
            } catch (IOException unused) {
                com.google.gson.internal.c.t("error recovering DSTU public key");
                return asymmetricKeyParameter;
            }
        }
    }

    public static class ECConverter extends SubjectPublicKeyInfoConverter {
        private ECConverter() {
            super();
        }

        @Override // org.bouncycastle.crypto.util.PublicKeyFactory.SubjectPublicKeyInfoConverter
        public AsymmetricKeyParameter getPublicKeyParameters(d dVar, Object obj) {
            ECDomainParameters eCDomainParameters;
            byte b;
            org.bouncycastle.asn1.n nVar = org.bouncycastle.asn1.x9.f.h(dVar.f89457a.b).f89468a;
            if (nVar instanceof k) {
                k kVar = (k) nVar;
                org.bouncycastle.asn1.x9.h byOID = CustomNamedCurves.getByOID(kVar);
                if (byOID == null) {
                    byOID = utils.a.a(kVar);
                }
                eCDomainParameters = new ECNamedDomainParameters(kVar, byOID);
            } else {
                eCDomainParameters = nVar instanceof n0 ? (ECDomainParameters) obj : new ECDomainParameters(org.bouncycastle.asn1.x9.h.h(nVar));
            }
            byte[] bArrP = dVar.b.p();
            l p0Var = new p0(bArrP);
            if (bArrP[0] == 4 && bArrP[1] == bArrP.length - 2 && (((b = bArrP[2]) == 2 || b == 3) && (eCDomainParameters.getCurve().k() + 7) / 8 >= bArrP.length - 3)) {
                try {
                    p0Var = (l) org.bouncycastle.asn1.n.l(bArrP);
                } catch (IOException unused) {
                    com.google.gson.internal.c.t("error recovering public key");
                    return null;
                }
            }
            org.bouncycastle.math.ec.h curve = eCDomainParameters.getCurve();
            byte[] bArrG = n.g(p0Var.f89324a);
            if (bArrG != null) {
                return new ECPublicKeyParameters(curve.g(bArrG).n(), eCDomainParameters);
            }
            com.google.gson.internal.c.s("'string' cannot be null");
            return null;
        }
    }

    public static class Ed25519Converter extends SubjectPublicKeyInfoConverter {
        private Ed25519Converter() {
            super();
        }

        @Override // org.bouncycastle.crypto.util.PublicKeyFactory.SubjectPublicKeyInfoConverter
        public AsymmetricKeyParameter getPublicKeyParameters(d dVar, Object obj) {
            return new Ed25519PublicKeyParameters(PublicKeyFactory.getRawKey(dVar, obj, 32), 0);
        }
    }

    public static class Ed448Converter extends SubjectPublicKeyInfoConverter {
        private Ed448Converter() {
            super();
        }

        @Override // org.bouncycastle.crypto.util.PublicKeyFactory.SubjectPublicKeyInfoConverter
        public AsymmetricKeyParameter getPublicKeyParameters(d dVar, Object obj) {
            return new Ed448PublicKeyParameters(PublicKeyFactory.getRawKey(dVar, obj, 57), 0);
        }
    }

    public static class ElGamalConverter extends SubjectPublicKeyInfoConverter {
        private ElGamalConverter() {
            super();
        }

        @Override // org.bouncycastle.crypto.util.PublicKeyFactory.SubjectPublicKeyInfoConverter
        public AsymmetricKeyParameter getPublicKeyParameters(d dVar, Object obj) throws IOException {
            org.bouncycastle.asn1.oiw.a aVarH = org.bouncycastle.asn1.oiw.a.h(dVar.f89457a.b);
            return new ElGamalPublicKeyParameters(((h) dVar.i()).r(), new ElGamalParameters(aVarH.f89348a.q(), aVarH.b.q()));
        }
    }

    public static class GOST3410_2001Converter extends SubjectPublicKeyInfoConverter {
        private GOST3410_2001Converter() {
            super();
        }

        @Override // org.bouncycastle.crypto.util.PublicKeyFactory.SubjectPublicKeyInfoConverter
        public AsymmetricKeyParameter getPublicKeyParameters(d dVar, Object obj) {
            String str;
            org.bouncycastle.asn1.cryptopro.c cVarH = org.bouncycastle.asn1.cryptopro.c.h(dVar.f89457a.b);
            k kVar = cVarH.f89282a;
            ECGOST3410Parameters eCGOST3410Parameters = new ECGOST3410Parameters(new ECNamedDomainParameters(kVar, org.bouncycastle.asn1.cryptopro.b.a(kVar)), kVar, cVarH.b, cVarH.f89283c);
            try {
                byte[] bArr = ((l) dVar.i()).f89324a;
                if (bArr.length != 64) {
                    str = "invalid length for GOST3410_2001 public key";
                    com.google.gson.internal.c.t(str);
                    return null;
                }
                byte[] bArr2 = new byte[65];
                bArr2[0] = 4;
                for (int i2 = 1; i2 <= 32; i2++) {
                    bArr2[i2] = bArr[32 - i2];
                    bArr2[i2 + 32] = bArr[64 - i2];
                }
                return new ECPublicKeyParameters(eCGOST3410Parameters.getCurve().g(bArr2), eCGOST3410Parameters);
            } catch (IOException unused) {
                str = "error recovering GOST3410_2001 public key";
            }
        }
    }

    public static class GOST3410_2012Converter extends SubjectPublicKeyInfoConverter {
        private GOST3410_2012Converter() {
            super();
        }

        @Override // org.bouncycastle.crypto.util.PublicKeyFactory.SubjectPublicKeyInfoConverter
        public AsymmetricKeyParameter getPublicKeyParameters(d dVar, Object obj) {
            String str;
            org.bouncycastle.asn1.x509.a aVar = dVar.f89457a;
            k kVar = aVar.f89453a;
            org.bouncycastle.asn1.cryptopro.c cVarH = org.bouncycastle.asn1.cryptopro.c.h(aVar.b);
            k kVar2 = cVarH.f89282a;
            ECGOST3410Parameters eCGOST3410Parameters = new ECGOST3410Parameters(new ECNamedDomainParameters(kVar2, org.bouncycastle.asn1.cryptopro.b.a(kVar2)), kVar2, cVarH.b, cVarH.f89283c);
            try {
                l lVar = (l) dVar.i();
                int i2 = kVar.k(org.bouncycastle.asn1.rosstandart.a.f89389d) ? 64 : 32;
                int i3 = i2 * 2;
                byte[] bArr = lVar.f89324a;
                if (bArr.length != i3) {
                    str = "invalid length for GOST3410_2012 public key";
                    com.google.gson.internal.c.t(str);
                    return null;
                }
                byte[] bArr2 = new byte[i3 + 1];
                bArr2[0] = 4;
                for (int i4 = 1; i4 <= i2; i4++) {
                    bArr2[i4] = bArr[i2 - i4];
                    bArr2[i4 + i2] = bArr[i3 - i4];
                }
                return new ECPublicKeyParameters(eCGOST3410Parameters.getCurve().g(bArr2), eCGOST3410Parameters);
            } catch (IOException unused) {
                str = "error recovering GOST3410_2012 public key";
            }
        }
    }

    public static class RSAConverter extends SubjectPublicKeyInfoConverter {
        private RSAConverter() {
            super();
        }

        @Override // org.bouncycastle.crypto.util.PublicKeyFactory.SubjectPublicKeyInfoConverter
        public AsymmetricKeyParameter getPublicKeyParameters(d dVar, Object obj) throws IOException {
            org.bouncycastle.asn1.n nVarI = dVar.i();
            org.bouncycastle.asn1.pkcs.f fVar = null;
            if (nVarI != null) {
                p pVarP = p.p(nVarI);
                org.bouncycastle.asn1.pkcs.f fVar2 = new org.bouncycastle.asn1.pkcs.f();
                if (pVarP.size() != 2) {
                    com.google.gson.internal.c.h(pVarP.size(), "Bad sequence size: ");
                    return null;
                }
                Enumeration enumerationR = pVarP.r();
                fVar2.f89381a = h.p(enumerationR.nextElement()).q();
                fVar2.b = h.p(enumerationR.nextElement()).q();
                fVar = fVar2;
            }
            return new RSAKeyParameters(false, fVar.f89381a, fVar.b);
        }
    }

    public static abstract class SubjectPublicKeyInfoConverter {
        private SubjectPublicKeyInfoConverter() {
        }

        public abstract AsymmetricKeyParameter getPublicKeyParameters(d dVar, Object obj) throws IOException;
    }

    public static class X25519Converter extends SubjectPublicKeyInfoConverter {
        private X25519Converter() {
            super();
        }

        @Override // org.bouncycastle.crypto.util.PublicKeyFactory.SubjectPublicKeyInfoConverter
        public AsymmetricKeyParameter getPublicKeyParameters(d dVar, Object obj) {
            return new X25519PublicKeyParameters(PublicKeyFactory.getRawKey(dVar, obj, 32), 0);
        }
    }

    public static class X448Converter extends SubjectPublicKeyInfoConverter {
        private X448Converter() {
            super();
        }

        @Override // org.bouncycastle.crypto.util.PublicKeyFactory.SubjectPublicKeyInfoConverter
        public AsymmetricKeyParameter getPublicKeyParameters(d dVar, Object obj) {
            return new X448PublicKeyParameters(PublicKeyFactory.getRawKey(dVar, obj, 56), 0);
        }
    }

    static {
        HashMap map = new HashMap();
        converters = map;
        map.put(org.bouncycastle.asn1.pkcs.b.f89355a, new RSAConverter());
        converters.put(org.bouncycastle.asn1.pkcs.b.b, new RSAConverter());
        converters.put(org.bouncycastle.asn1.x509.e.b, new RSAConverter());
        converters.put(org.bouncycastle.asn1.x9.l.S1, new DHPublicNumberConverter());
        converters.put(org.bouncycastle.asn1.pkcs.b.f89356c, new DHAgreementConverter());
        converters.put(org.bouncycastle.asn1.x9.l.R1, new DSAConverter());
        converters.put(org.bouncycastle.asn1.oiw.b.f89350c, new DSAConverter());
        converters.put(org.bouncycastle.asn1.oiw.b.f89351d, new ElGamalConverter());
        converters.put(org.bouncycastle.asn1.x9.l.o1, new ECConverter());
        converters.put(org.bouncycastle.asn1.cryptopro.a.b, new GOST3410_2001Converter());
        converters.put(org.bouncycastle.asn1.rosstandart.a.f89388c, new GOST3410_2012Converter());
        converters.put(org.bouncycastle.asn1.rosstandart.a.f89389d, new GOST3410_2012Converter());
        converters.put(e.b, new DSTUConverter());
        converters.put(e.f89445a, new DSTUConverter());
        converters.put(org.bouncycastle.asn1.edec.a.f89293a, new X25519Converter());
        converters.put(org.bouncycastle.asn1.edec.a.b, new X448Converter());
        converters.put(org.bouncycastle.asn1.edec.a.f89294c, new Ed25519Converter());
        converters.put(org.bouncycastle.asn1.edec.a.f89295d, new Ed448Converter());
    }

    public static AsymmetricKeyParameter createKey(d dVar, Object obj) throws IOException {
        org.bouncycastle.asn1.x509.a aVar = dVar.f89457a;
        SubjectPublicKeyInfoConverter subjectPublicKeyInfoConverter = (SubjectPublicKeyInfoConverter) converters.get(aVar.f89453a);
        if (subjectPublicKeyInfoConverter != null) {
            return subjectPublicKeyInfoConverter.getPublicKeyParameters(dVar, obj);
        }
        kotlinx.io.a.r(aVar.f89453a, "algorithm identifier in public key not recognised: ");
        return null;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static byte[] getRawKey(d dVar, Object obj, int i2) {
        byte[] bArrQ = dVar.b.q();
        if (i2 == bArrQ.length) {
            return bArrQ;
        }
        kotlinx.io.a.s("public key encoding has incorrect length");
        return null;
    }

    public static AsymmetricKeyParameter createKey(d dVar) throws IOException {
        return createKey(dVar, null);
    }

    public static AsymmetricKeyParameter createKey(InputStream inputStream) throws IOException {
        return createKey(d.h(new g(inputStream).q()));
    }

    public static AsymmetricKeyParameter createKey(byte[] bArr) throws IOException {
        return createKey(d.h(org.bouncycastle.asn1.n.l(bArr)));
    }
}
