package org.bouncycastle.crypto.util;

import java.io.IOException;
import java.io.InputStream;
import java.math.BigInteger;
import org.bouncycastle.asn1.g;
import org.bouncycastle.asn1.h;
import org.bouncycastle.asn1.k;
import org.bouncycastle.asn1.n;
import org.bouncycastle.asn1.n0;
import org.bouncycastle.asn1.p;
import org.bouncycastle.asn1.pkcs.b;
import org.bouncycastle.asn1.pkcs.c;
import org.bouncycastle.asn1.x509.a;
import org.bouncycastle.asn1.x509.e;
import org.bouncycastle.asn1.x9.f;
import org.bouncycastle.asn1.x9.l;
import org.bouncycastle.crypto.ec.CustomNamedCurves;
import org.bouncycastle.crypto.params.AsymmetricKeyParameter;
import org.bouncycastle.crypto.params.DHParameters;
import org.bouncycastle.crypto.params.DHPrivateKeyParameters;
import org.bouncycastle.crypto.params.DSAParameters;
import org.bouncycastle.crypto.params.DSAPrivateKeyParameters;
import org.bouncycastle.crypto.params.ECDomainParameters;
import org.bouncycastle.crypto.params.ECGOST3410Parameters;
import org.bouncycastle.crypto.params.ECNamedDomainParameters;
import org.bouncycastle.crypto.params.ECPrivateKeyParameters;
import org.bouncycastle.crypto.params.Ed25519PrivateKeyParameters;
import org.bouncycastle.crypto.params.Ed448PrivateKeyParameters;
import org.bouncycastle.crypto.params.ElGamalParameters;
import org.bouncycastle.crypto.params.ElGamalPrivateKeyParameters;
import org.bouncycastle.crypto.params.RSAPrivateCrtKeyParameters;
import org.bouncycastle.crypto.params.X25519PrivateKeyParameters;
import org.bouncycastle.crypto.params.X448PrivateKeyParameters;

/* JADX INFO: loaded from: classes8.dex */
public class PrivateKeyFactory {
    public static AsymmetricKeyParameter createKey(c cVar) throws IOException {
        BigInteger bigIntegerR;
        ECGOST3410Parameters eCGOST3410Parameters;
        ECDomainParameters eCDomainParameters;
        a aVar = cVar.b;
        k kVar = aVar.f89453a;
        org.bouncycastle.asn1.c cVar2 = aVar.b;
        if (kVar.k(b.f89355a) || kVar.k(b.b) || kVar.k(e.b)) {
            org.bouncycastle.asn1.pkcs.e eVarH = org.bouncycastle.asn1.pkcs.e.h(cVar.i());
            return new RSAPrivateCrtKeyParameters(eVarH.b, eVarH.f89373c, eVarH.f89374d, eVarH.f89375e, eVarH.f89376f, eVarH.f89377g, eVarH.f89378h, eVarH.f89379i);
        }
        ECGOST3410Parameters eCGOST3410Parameters2 = null;
        DSAParameters dSAParameters = null;
        if (kVar.k(b.f89356c)) {
            org.bouncycastle.asn1.pkcs.a aVarH = org.bouncycastle.asn1.pkcs.a.h(cVar2);
            h hVar = (h) cVar.i();
            h hVar2 = aVarH.f89354c;
            BigInteger bigIntegerQ = hVar2 == null ? null : hVar2.q();
            return new DHPrivateKeyParameters(hVar.r(), new DHParameters(aVarH.f89353a.q(), aVarH.b.q(), null, bigIntegerQ != null ? bigIntegerQ.intValue() : 0));
        }
        if (kVar.k(org.bouncycastle.asn1.oiw.b.f89351d)) {
            org.bouncycastle.asn1.oiw.a aVarH2 = org.bouncycastle.asn1.oiw.a.h(cVar2);
            return new ElGamalPrivateKeyParameters(((h) cVar.i()).r(), new ElGamalParameters(aVarH2.f89348a.q(), aVarH2.b.q()));
        }
        if (kVar.k(l.R1)) {
            h hVar3 = (h) cVar.i();
            if (cVar2 != null) {
                org.bouncycastle.asn1.x509.b bVarH = org.bouncycastle.asn1.x509.b.h(cVar2.c());
                dSAParameters = new DSAParameters(bVarH.f89454a.q(), bVarH.b.q(), bVarH.f89455c.q());
            }
            return new DSAPrivateKeyParameters(hVar3.r(), dSAParameters);
        }
        if (kVar.k(l.o1)) {
            n nVar = f.h(cVar2).f89468a;
            if (nVar instanceof k) {
                k kVar2 = (k) nVar;
                org.bouncycastle.asn1.x9.h byOID = CustomNamedCurves.getByOID(kVar2);
                if (byOID == null) {
                    byOID = utils.a.a(kVar2);
                }
                eCDomainParameters = new ECNamedDomainParameters(kVar2, byOID);
            } else {
                org.bouncycastle.asn1.x9.h hVarH = org.bouncycastle.asn1.x9.h.h(nVar);
                eCDomainParameters = new ECDomainParameters(hVarH.b, hVarH.f89473c.h(), hVarH.f89474d, hVarH.f89475e, in.swiggy.android.widget.multisizemxn.item.n.g(hVarH.f89476f));
            }
            return new ECPrivateKeyParameters(new BigInteger(1, ((org.bouncycastle.asn1.l) org.bouncycastle.asn1.sec.a.h(cVar.i()).f89395a.q(1)).f89324a), eCDomainParameters);
        }
        if (kVar.k(org.bouncycastle.asn1.edec.a.f89293a)) {
            return new X25519PrivateKeyParameters(getRawKey(cVar, 32), 0);
        }
        if (kVar.k(org.bouncycastle.asn1.edec.a.b)) {
            return new X448PrivateKeyParameters(getRawKey(cVar, 56), 0);
        }
        if (kVar.k(org.bouncycastle.asn1.edec.a.f89294c)) {
            return new Ed25519PrivateKeyParameters(getRawKey(cVar, 32), 0);
        }
        if (kVar.k(org.bouncycastle.asn1.edec.a.f89295d)) {
            return new Ed448PrivateKeyParameters(getRawKey(cVar, 57), 0);
        }
        if (!kVar.k(org.bouncycastle.asn1.cryptopro.a.b) && !kVar.k(org.bouncycastle.asn1.rosstandart.a.f89389d) && !kVar.k(org.bouncycastle.asn1.rosstandart.a.f89388c)) {
            kotlinx.io.a.s("algorithm identifier in private key not recognised");
            return null;
        }
        org.bouncycastle.asn1.c cVar3 = aVar.b;
        org.bouncycastle.asn1.c cVar4 = aVar.b;
        org.bouncycastle.asn1.cryptopro.c cVarH = org.bouncycastle.asn1.cryptopro.c.h(cVar3);
        n nVarC = cVar4.c();
        if ((nVarC instanceof p) && (p.p(nVarC).size() == 2 || p.p(nVarC).size() == 3)) {
            k kVar3 = cVarH.f89282a;
            eCGOST3410Parameters = new ECGOST3410Parameters(new ECNamedDomainParameters(kVar3, org.bouncycastle.asn1.cryptopro.b.a(kVar3)), kVar3, cVarH.b, cVarH.f89283c);
            byte[] bArr = cVar.f89368c.f89324a;
            if (bArr == null) {
                com.google.gson.internal.c.s("'string' cannot be null");
                return null;
            }
            if (bArr.length == 32 || bArr.length == 64) {
                bigIntegerR = new BigInteger(1, in.swiggy.android.widget.multisizemxn.item.n.E(bArr));
            } else {
                n nVarI = cVar.i();
                bigIntegerR = nVarI instanceof h ? h.p(nVarI).q() : new BigInteger(1, in.swiggy.android.widget.multisizemxn.item.n.E(org.bouncycastle.asn1.l.p(nVarI).f89324a));
            }
        } else {
            n nVar2 = f.h(cVar4).f89468a;
            if (nVar2 instanceof k) {
                k kVarR = k.r(nVar2);
                eCGOST3410Parameters2 = new ECGOST3410Parameters(new ECNamedDomainParameters(kVarR, utils.a.a(kVarR)), cVarH.f89282a, cVarH.b, cVarH.f89283c);
            } else if (!(nVar2 instanceof n0)) {
                eCGOST3410Parameters2 = new ECGOST3410Parameters(new ECNamedDomainParameters(kVar, org.bouncycastle.asn1.x9.h.h(nVar2)), cVarH.f89282a, cVarH.b, cVarH.f89283c);
            }
            n nVarI2 = cVar.i();
            bigIntegerR = nVarI2 instanceof h ? h.p(nVarI2).r() : new BigInteger(1, ((org.bouncycastle.asn1.l) org.bouncycastle.asn1.sec.a.h(nVarI2).f89395a.q(1)).f89324a);
            eCGOST3410Parameters = eCGOST3410Parameters2;
        }
        return new ECPrivateKeyParameters(bigIntegerR, new ECGOST3410Parameters(eCGOST3410Parameters, cVarH.f89282a, cVarH.b, cVarH.f89283c));
    }

    private static byte[] getRawKey(c cVar, int i2) throws IOException {
        byte[] bArr = org.bouncycastle.asn1.l.p(cVar.i()).f89324a;
        if (i2 == bArr.length) {
            return bArr;
        }
        kotlinx.io.a.s("private key encoding has incorrect length");
        return null;
    }

    public static AsymmetricKeyParameter createKey(InputStream inputStream) throws IOException {
        return createKey(c.h(new g(inputStream).q()));
    }

    public static AsymmetricKeyParameter createKey(byte[] bArr) throws IOException {
        return createKey(c.h(n.l(bArr)));
    }
}
