package org.bouncycastle.crypto.util;

import java.io.IOException;
import java.math.BigInteger;
import java.util.HashSet;
import java.util.Set;
import org.bouncycastle.asn1.cryptopro.a;
import org.bouncycastle.asn1.cryptopro.c;
import org.bouncycastle.asn1.h;
import org.bouncycastle.asn1.k;
import org.bouncycastle.asn1.n0;
import org.bouncycastle.asn1.p0;
import org.bouncycastle.asn1.pkcs.b;
import org.bouncycastle.asn1.x509.d;
import org.bouncycastle.asn1.x9.f;
import org.bouncycastle.asn1.x9.j;
import org.bouncycastle.asn1.x9.l;
import org.bouncycastle.crypto.params.AsymmetricKeyParameter;
import org.bouncycastle.crypto.params.DSAParameters;
import org.bouncycastle.crypto.params.DSAPublicKeyParameters;
import org.bouncycastle.crypto.params.ECDomainParameters;
import org.bouncycastle.crypto.params.ECGOST3410Parameters;
import org.bouncycastle.crypto.params.ECNamedDomainParameters;
import org.bouncycastle.crypto.params.ECPublicKeyParameters;
import org.bouncycastle.crypto.params.Ed25519PublicKeyParameters;
import org.bouncycastle.crypto.params.Ed448PublicKeyParameters;
import org.bouncycastle.crypto.params.RSAKeyParameters;
import org.bouncycastle.crypto.params.X25519PublicKeyParameters;
import org.bouncycastle.crypto.params.X448PublicKeyParameters;
import org.bouncycastle.math.ec.q;

/* JADX INFO: loaded from: classes8.dex */
public class SubjectPublicKeyInfoFactory {
    private static Set cryptoProOids;

    static {
        HashSet hashSet = new HashSet(5);
        cryptoProOids = hashSet;
        hashSet.add(a.f89276c);
        cryptoProOids.add(a.f89277d);
        cryptoProOids.add(a.f89278e);
        cryptoProOids.add(a.f89279f);
        cryptoProOids.add(a.f89280g);
    }

    private SubjectPublicKeyInfoFactory() {
    }

    public static d createSubjectPublicKeyInfo(AsymmetricKeyParameter asymmetricKeyParameter) throws IOException {
        f fVar;
        k kVar;
        if (asymmetricKeyParameter instanceof RSAKeyParameters) {
            RSAKeyParameters rSAKeyParameters = (RSAKeyParameters) asymmetricKeyParameter;
            org.bouncycastle.asn1.x509.a aVar = new org.bouncycastle.asn1.x509.a(b.f89355a, n0.f89329a);
            BigInteger modulus = rSAKeyParameters.getModulus();
            BigInteger exponent = rSAKeyParameters.getExponent();
            org.bouncycastle.asn1.pkcs.f fVar2 = new org.bouncycastle.asn1.pkcs.f();
            fVar2.f89381a = modulus;
            fVar2.b = exponent;
            return new d(aVar, fVar2);
        }
        if (asymmetricKeyParameter instanceof DSAPublicKeyParameters) {
            DSAPublicKeyParameters dSAPublicKeyParameters = (DSAPublicKeyParameters) asymmetricKeyParameter;
            DSAParameters parameters = dSAPublicKeyParameters.getParameters();
            return new d(new org.bouncycastle.asn1.x509.a(l.R1, parameters != null ? new org.bouncycastle.asn1.x509.b(parameters.getP(), parameters.getQ(), parameters.getG()) : null), new h(dSAPublicKeyParameters.getY()));
        }
        if (!(asymmetricKeyParameter instanceof ECPublicKeyParameters)) {
            if (asymmetricKeyParameter instanceof X448PublicKeyParameters) {
                return new d(new org.bouncycastle.asn1.x509.a(org.bouncycastle.asn1.edec.a.b), ((X448PublicKeyParameters) asymmetricKeyParameter).getEncoded());
            }
            if (asymmetricKeyParameter instanceof X25519PublicKeyParameters) {
                return new d(new org.bouncycastle.asn1.x509.a(org.bouncycastle.asn1.edec.a.f89293a), ((X25519PublicKeyParameters) asymmetricKeyParameter).getEncoded());
            }
            if (asymmetricKeyParameter instanceof Ed448PublicKeyParameters) {
                return new d(new org.bouncycastle.asn1.x509.a(org.bouncycastle.asn1.edec.a.f89295d), ((Ed448PublicKeyParameters) asymmetricKeyParameter).getEncoded());
            }
            if (asymmetricKeyParameter instanceof Ed25519PublicKeyParameters) {
                return new d(new org.bouncycastle.asn1.x509.a(org.bouncycastle.asn1.edec.a.f89294c), ((Ed25519PublicKeyParameters) asymmetricKeyParameter).getEncoded());
            }
            kotlinx.io.a.B("key parameters not recognized");
            return null;
        }
        ECPublicKeyParameters eCPublicKeyParameters = (ECPublicKeyParameters) asymmetricKeyParameter;
        ECDomainParameters parameters2 = eCPublicKeyParameters.getParameters();
        if (parameters2 == null) {
            fVar = new f();
        } else {
            if (parameters2 instanceof ECGOST3410Parameters) {
                ECGOST3410Parameters eCGOST3410Parameters = (ECGOST3410Parameters) parameters2;
                q q = eCPublicKeyParameters.getQ();
                q.b();
                BigInteger bigIntegerT = q.b.t();
                BigInteger bigIntegerT2 = eCPublicKeyParameters.getQ().d().t();
                k publicKeyParamSet = eCGOST3410Parameters.getPublicKeyParamSet();
                k digestParamSet = eCGOST3410Parameters.getDigestParamSet();
                c cVar = new c();
                cVar.f89282a = publicKeyParamSet;
                cVar.b = digestParamSet;
                cVar.f89283c = null;
                int i2 = 32;
                int i3 = 64;
                if (cryptoProOids.contains(eCGOST3410Parameters.getPublicKeyParamSet())) {
                    kVar = a.b;
                } else if (bigIntegerT.bitLength() > 256) {
                    kVar = org.bouncycastle.asn1.rosstandart.a.f89389d;
                    i3 = 128;
                    i2 = 64;
                } else {
                    kVar = org.bouncycastle.asn1.rosstandart.a.f89388c;
                }
                byte[] bArr = new byte[i3];
                int i4 = i3 / 2;
                extractBytes(bArr, i4, 0, bigIntegerT);
                extractBytes(bArr, i4, i2, bigIntegerT2);
                try {
                    return new d(new org.bouncycastle.asn1.x509.a(kVar, cVar), new p0(bArr));
                } catch (IOException unused) {
                    return null;
                }
            }
            fVar = parameters2 instanceof ECNamedDomainParameters ? new f(((ECNamedDomainParameters) parameters2).getName()) : new f(new org.bouncycastle.asn1.x9.h(parameters2.getCurve(), new j(parameters2.getG()), parameters2.getN(), parameters2.getH(), parameters2.getSeed()));
        }
        return new d(new org.bouncycastle.asn1.x509.a(l.o1, fVar), eCPublicKeyParameters.getQ().f());
    }

    private static void extractBytes(byte[] bArr, int i2, int i3, BigInteger bigInteger) {
        byte[] byteArray = bigInteger.toByteArray();
        if (byteArray.length < i2) {
            byte[] bArr2 = new byte[i2];
            System.arraycopy(byteArray, 0, bArr2, i2 - byteArray.length, byteArray.length);
            byteArray = bArr2;
        }
        for (int i4 = 0; i4 != i2; i4++) {
            bArr[i3 + i4] = byteArray[(byteArray.length - 1) - i4];
        }
    }
}
