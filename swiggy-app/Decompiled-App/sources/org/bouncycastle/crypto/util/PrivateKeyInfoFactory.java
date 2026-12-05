package org.bouncycastle.crypto.util;

import java.io.IOException;
import java.math.BigInteger;
import java.util.HashSet;
import java.util.Set;
import org.bouncycastle.asn1.cryptopro.a;
import org.bouncycastle.asn1.d;
import org.bouncycastle.asn1.h;
import org.bouncycastle.asn1.h0;
import org.bouncycastle.asn1.k;
import org.bouncycastle.asn1.n0;
import org.bouncycastle.asn1.p0;
import org.bouncycastle.asn1.pkcs.b;
import org.bouncycastle.asn1.pkcs.c;
import org.bouncycastle.asn1.pkcs.e;
import org.bouncycastle.asn1.q;
import org.bouncycastle.asn1.s0;
import org.bouncycastle.asn1.v0;
import org.bouncycastle.asn1.x9.f;
import org.bouncycastle.asn1.x9.j;
import org.bouncycastle.asn1.x9.l;
import org.bouncycastle.crypto.params.AsymmetricKeyParameter;
import org.bouncycastle.crypto.params.DSAParameters;
import org.bouncycastle.crypto.params.DSAPrivateKeyParameters;
import org.bouncycastle.crypto.params.ECDomainParameters;
import org.bouncycastle.crypto.params.ECGOST3410Parameters;
import org.bouncycastle.crypto.params.ECNamedDomainParameters;
import org.bouncycastle.crypto.params.ECPrivateKeyParameters;
import org.bouncycastle.crypto.params.Ed25519PrivateKeyParameters;
import org.bouncycastle.crypto.params.Ed448PrivateKeyParameters;
import org.bouncycastle.crypto.params.RSAKeyParameters;
import org.bouncycastle.crypto.params.RSAPrivateCrtKeyParameters;
import org.bouncycastle.crypto.params.X25519PrivateKeyParameters;
import org.bouncycastle.crypto.params.X448PrivateKeyParameters;
import org.bouncycastle.math.ec.r;

/* JADX INFO: loaded from: classes8.dex */
public class PrivateKeyInfoFactory {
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

    private PrivateKeyInfoFactory() {
    }

    public static c createPrivateKeyInfo(AsymmetricKeyParameter asymmetricKeyParameter, q qVar) throws IOException {
        f fVar;
        BigInteger n;
        k kVar;
        if (asymmetricKeyParameter instanceof RSAKeyParameters) {
            RSAPrivateCrtKeyParameters rSAPrivateCrtKeyParameters = (RSAPrivateCrtKeyParameters) asymmetricKeyParameter;
            org.bouncycastle.asn1.x509.a aVar = new org.bouncycastle.asn1.x509.a(b.f89355a, n0.f89329a);
            BigInteger modulus = rSAPrivateCrtKeyParameters.getModulus();
            BigInteger publicExponent = rSAPrivateCrtKeyParameters.getPublicExponent();
            BigInteger exponent = rSAPrivateCrtKeyParameters.getExponent();
            BigInteger p = rSAPrivateCrtKeyParameters.getP();
            BigInteger q = rSAPrivateCrtKeyParameters.getQ();
            BigInteger dp = rSAPrivateCrtKeyParameters.getDP();
            BigInteger dq = rSAPrivateCrtKeyParameters.getDQ();
            BigInteger qInv = rSAPrivateCrtKeyParameters.getQInv();
            e eVar = new e();
            eVar.f89380j = null;
            eVar.f89372a = BigInteger.valueOf(0L);
            eVar.b = modulus;
            eVar.f89373c = publicExponent;
            eVar.f89374d = exponent;
            eVar.f89375e = p;
            eVar.f89376f = q;
            eVar.f89377g = dp;
            eVar.f89378h = dq;
            eVar.f89379i = qInv;
            return new c(aVar, eVar, qVar, null);
        }
        if (asymmetricKeyParameter instanceof DSAPrivateKeyParameters) {
            DSAPrivateKeyParameters dSAPrivateKeyParameters = (DSAPrivateKeyParameters) asymmetricKeyParameter;
            DSAParameters parameters = dSAPrivateKeyParameters.getParameters();
            return new c(new org.bouncycastle.asn1.x509.a(l.R1, new org.bouncycastle.asn1.x509.b(parameters.getP(), parameters.getQ(), parameters.getG())), new h(dSAPrivateKeyParameters.getX()), qVar, null);
        }
        if (!(asymmetricKeyParameter instanceof ECPrivateKeyParameters)) {
            if (asymmetricKeyParameter instanceof X448PrivateKeyParameters) {
                X448PrivateKeyParameters x448PrivateKeyParameters = (X448PrivateKeyParameters) asymmetricKeyParameter;
                return new c(new org.bouncycastle.asn1.x509.a(org.bouncycastle.asn1.edec.a.b), new p0(x448PrivateKeyParameters.getEncoded()), qVar, x448PrivateKeyParameters.generatePublicKey().getEncoded());
            }
            if (asymmetricKeyParameter instanceof X25519PrivateKeyParameters) {
                X25519PrivateKeyParameters x25519PrivateKeyParameters = (X25519PrivateKeyParameters) asymmetricKeyParameter;
                return new c(new org.bouncycastle.asn1.x509.a(org.bouncycastle.asn1.edec.a.f89293a), new p0(x25519PrivateKeyParameters.getEncoded()), qVar, x25519PrivateKeyParameters.generatePublicKey().getEncoded());
            }
            if (asymmetricKeyParameter instanceof Ed448PrivateKeyParameters) {
                Ed448PrivateKeyParameters ed448PrivateKeyParameters = (Ed448PrivateKeyParameters) asymmetricKeyParameter;
                return new c(new org.bouncycastle.asn1.x509.a(org.bouncycastle.asn1.edec.a.f89295d), new p0(ed448PrivateKeyParameters.getEncoded()), qVar, ed448PrivateKeyParameters.generatePublicKey().getEncoded());
            }
            if (asymmetricKeyParameter instanceof Ed25519PrivateKeyParameters) {
                Ed25519PrivateKeyParameters ed25519PrivateKeyParameters = (Ed25519PrivateKeyParameters) asymmetricKeyParameter;
                return new c(new org.bouncycastle.asn1.x509.a(org.bouncycastle.asn1.edec.a.f89294c), new p0(ed25519PrivateKeyParameters.getEncoded()), qVar, ed25519PrivateKeyParameters.generatePublicKey().getEncoded());
            }
            kotlinx.io.a.B("key parameters not recognized");
            return null;
        }
        ECPrivateKeyParameters eCPrivateKeyParameters = (ECPrivateKeyParameters) asymmetricKeyParameter;
        ECDomainParameters parameters2 = eCPrivateKeyParameters.getParameters();
        if (parameters2 == null) {
            fVar = new f();
            n = eCPrivateKeyParameters.getD();
        } else {
            if (parameters2 instanceof ECGOST3410Parameters) {
                ECGOST3410Parameters eCGOST3410Parameters = (ECGOST3410Parameters) parameters2;
                k publicKeyParamSet = eCGOST3410Parameters.getPublicKeyParamSet();
                k digestParamSet = eCGOST3410Parameters.getDigestParamSet();
                k encryptionParamSet = eCGOST3410Parameters.getEncryptionParamSet();
                org.bouncycastle.asn1.cryptopro.c cVar = new org.bouncycastle.asn1.cryptopro.c();
                cVar.f89282a = publicKeyParamSet;
                cVar.b = digestParamSet;
                cVar.f89283c = encryptionParamSet;
                boolean zContains = cryptoProOids.contains(publicKeyParamSet);
                int i2 = 32;
                if (zContains) {
                    kVar = a.b;
                } else {
                    boolean z = eCPrivateKeyParameters.getD().bitLength() > 256;
                    kVar = z ? org.bouncycastle.asn1.rosstandart.a.f89389d : org.bouncycastle.asn1.rosstandart.a.f89388c;
                    if (z) {
                        i2 = 64;
                    }
                }
                byte[] bArr = new byte[i2];
                extractBytes(bArr, i2, 0, eCPrivateKeyParameters.getD());
                return new c(new org.bouncycastle.asn1.x509.a(kVar, cVar), new p0(bArr), null, null);
            }
            fVar = parameters2 instanceof ECNamedDomainParameters ? new f(((ECNamedDomainParameters) parameters2).getName()) : new f(new org.bouncycastle.asn1.x9.h(parameters2.getCurve(), new j(parameters2.getG()), parameters2.getN(), parameters2.getH(), parameters2.getSeed()));
            n = parameters2.getN();
        }
        int iBitLength = n.bitLength();
        h0 h0Var = new h0(new r(0).K(parameters2.getG(), eCPrivateKeyParameters.getD()).f(), 0);
        org.bouncycastle.asn1.x509.a aVar2 = new org.bouncycastle.asn1.x509.a(l.o1, fVar);
        BigInteger d2 = eCPrivateKeyParameters.getD();
        org.bouncycastle.asn1.sec.a aVar3 = new org.bouncycastle.asn1.sec.a();
        byte[] bArrC = org.bouncycastle.util.b.c(d2, (iBitLength + 7) / 8);
        d dVar = new d(4);
        dVar.a(new h(1L));
        dVar.a(new p0(bArrC));
        dVar.a(new v0(true, 0, fVar, 0));
        dVar.a(new v0(true, 1, h0Var, 0));
        s0 s0Var = new s0(dVar);
        s0Var.b = -1;
        aVar3.f89395a = s0Var;
        return new c(aVar2, aVar3, qVar, null);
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

    public static c createPrivateKeyInfo(AsymmetricKeyParameter asymmetricKeyParameter) throws IOException {
        return createPrivateKeyInfo(asymmetricKeyParameter, null);
    }
}
