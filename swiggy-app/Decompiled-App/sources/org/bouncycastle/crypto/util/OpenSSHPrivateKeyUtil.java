package org.bouncycastle.crypto.util;

import androidx.core.view.d2;
import com.google.gson.internal.c;
import java.io.IOException;
import java.math.BigInteger;
import java.util.Enumeration;
import java.util.Hashtable;
import org.bouncycastle.asn1.d;
import org.bouncycastle.asn1.k;
import org.bouncycastle.asn1.l;
import org.bouncycastle.asn1.n;
import org.bouncycastle.asn1.p;
import org.bouncycastle.asn1.pkcs.e;
import org.bouncycastle.asn1.r;
import org.bouncycastle.asn1.s0;
import org.bouncycastle.asn1.sec.a;
import org.bouncycastle.crypto.CryptoServicesRegistrar;
import org.bouncycastle.crypto.params.AsymmetricKeyParameter;
import org.bouncycastle.crypto.params.DSAParameters;
import org.bouncycastle.crypto.params.DSAPrivateKeyParameters;
import org.bouncycastle.crypto.params.ECNamedDomainParameters;
import org.bouncycastle.crypto.params.ECPrivateKeyParameters;
import org.bouncycastle.crypto.params.Ed25519PrivateKeyParameters;
import org.bouncycastle.crypto.params.Ed25519PublicKeyParameters;
import org.bouncycastle.crypto.params.RSAPrivateCrtKeyParameters;
import org.bouncycastle.util.b;
import org.bouncycastle.util.h;

/* JADX INFO: loaded from: classes8.dex */
public class OpenSSHPrivateKeyUtil {
    static final byte[] AUTH_MAGIC = h.b("openssh-key-v1\u0000");

    private OpenSSHPrivateKeyUtil() {
    }

    private static boolean allIntegers(p pVar) {
        for (int i2 = 0; i2 < pVar.size(); i2++) {
            if (!(pVar.q(i2) instanceof org.bouncycastle.asn1.h)) {
                return false;
            }
        }
        return true;
    }

    public static byte[] encodePrivateKey(AsymmetricKeyParameter asymmetricKeyParameter) throws IOException {
        if (asymmetricKeyParameter == null) {
            c.t("param is null");
            return null;
        }
        if (asymmetricKeyParameter instanceof RSAPrivateCrtKeyParameters) {
            n nVarI = PrivateKeyInfoFactory.createPrivateKeyInfo(asymmetricKeyParameter).i();
            nVarI.getClass();
            return nVarI.getEncoded();
        }
        if (asymmetricKeyParameter instanceof ECPrivateKeyParameters) {
            n nVarI2 = PrivateKeyInfoFactory.createPrivateKeyInfo(asymmetricKeyParameter).i();
            nVarI2.getClass();
            return nVarI2.getEncoded();
        }
        if (asymmetricKeyParameter instanceof DSAPrivateKeyParameters) {
            DSAPrivateKeyParameters dSAPrivateKeyParameters = (DSAPrivateKeyParameters) asymmetricKeyParameter;
            DSAParameters parameters = dSAPrivateKeyParameters.getParameters();
            d dVar = new d();
            dVar.a(new org.bouncycastle.asn1.h(0L));
            dVar.a(new org.bouncycastle.asn1.h(parameters.getP()));
            dVar.a(new org.bouncycastle.asn1.h(parameters.getQ()));
            dVar.a(new org.bouncycastle.asn1.h(parameters.getG()));
            dVar.a(new org.bouncycastle.asn1.h(parameters.getG().modPow(dSAPrivateKeyParameters.getX(), parameters.getP())));
            dVar.a(new org.bouncycastle.asn1.h(dSAPrivateKeyParameters.getX()));
            try {
                s0 s0Var = new s0(dVar);
                s0Var.b = -1;
                return s0Var.getEncoded();
            } catch (Exception e2) {
                d2.n(e2.getMessage(), "unable to encode DSAPrivateKeyParameters ");
                return null;
            }
        }
        if (!(asymmetricKeyParameter instanceof Ed25519PrivateKeyParameters)) {
            com.facebook.appevents.h.h(asymmetricKeyParameter.getClass().getName(), "unable to convert ", " to openssh private key");
            return null;
        }
        Ed25519PrivateKeyParameters ed25519PrivateKeyParameters = (Ed25519PrivateKeyParameters) asymmetricKeyParameter;
        Ed25519PublicKeyParameters ed25519PublicKeyParametersGeneratePublicKey = ed25519PrivateKeyParameters.generatePublicKey();
        SSHBuilder sSHBuilder = new SSHBuilder();
        sSHBuilder.writeBytes(AUTH_MAGIC);
        sSHBuilder.writeString("none");
        sSHBuilder.writeString("none");
        sSHBuilder.writeString("");
        sSHBuilder.u32(1);
        sSHBuilder.writeBlock(OpenSSHPublicKeyUtil.encodePublicKey(ed25519PublicKeyParametersGeneratePublicKey));
        SSHBuilder sSHBuilder2 = new SSHBuilder();
        int iNextInt = CryptoServicesRegistrar.getSecureRandom().nextInt();
        sSHBuilder2.u32(iNextInt);
        sSHBuilder2.u32(iNextInt);
        sSHBuilder2.writeString("ssh-ed25519");
        byte[] encoded = ed25519PublicKeyParametersGeneratePublicKey.getEncoded();
        sSHBuilder2.writeBlock(encoded);
        sSHBuilder2.writeBlock(in.swiggy.android.widget.multisizemxn.item.n.k(ed25519PrivateKeyParameters.getEncoded(), encoded));
        sSHBuilder2.writeString("");
        sSHBuilder.writeBlock(sSHBuilder2.getPaddedBytes());
        return sSHBuilder.getBytes();
    }

    /* JADX WARN: Code duplicated, block: B:34:0x0103  */
    public static AsymmetricKeyParameter parsePrivateKeyBlob(byte[] bArr) {
        AsymmetricKeyParameter eCPrivateKeyParameters;
        n nVarC;
        if (bArr[0] == 48) {
            p pVarP = p.p(bArr);
            if (pVarP.size() == 6) {
                if (allIntegers(pVarP) && ((org.bouncycastle.asn1.h) pVarP.q(0)).q().equals(b.f90040a)) {
                    eCPrivateKeyParameters = new DSAPrivateKeyParameters(((org.bouncycastle.asn1.h) pVarP.q(5)).q(), new DSAParameters(((org.bouncycastle.asn1.h) pVarP.q(1)).q(), ((org.bouncycastle.asn1.h) pVarP.q(2)).q(), ((org.bouncycastle.asn1.h) pVarP.q(3)).q()));
                } else {
                    eCPrivateKeyParameters = null;
                }
            } else if (pVarP.size() == 9) {
                if (allIntegers(pVarP) && ((org.bouncycastle.asn1.h) pVarP.q(0)).q().equals(b.f90040a)) {
                    e eVarH = e.h(pVarP);
                    eCPrivateKeyParameters = new RSAPrivateCrtKeyParameters(eVarH.b, eVarH.f89373c, eVarH.f89374d, eVarH.f89375e, eVarH.f89376f, eVarH.f89377g, eVarH.f89378h, eVarH.f89379i);
                } else {
                    eCPrivateKeyParameters = null;
                }
            } else if (pVarP.size() == 4 && (pVarP.q(3) instanceof r) && (pVarP.q(2) instanceof r)) {
                a aVarH = a.h(pVarP);
                Enumeration enumerationR = aVarH.f89395a.r();
                while (true) {
                    if (!enumerationR.hasMoreElements()) {
                        nVarC = null;
                        break;
                    }
                    org.bouncycastle.asn1.c cVar = (org.bouncycastle.asn1.c) enumerationR.nextElement();
                    if (cVar instanceof r) {
                        r rVar = (r) cVar;
                        if (rVar.f89384a == 0) {
                            nVarC = rVar.f89385c.c();
                            nVarC.getClass();
                            break;
                        }
                    }
                }
                k kVar = (k) nVarC;
                eCPrivateKeyParameters = new ECPrivateKeyParameters(new BigInteger(1, ((l) aVarH.f89395a.q(1)).f89324a), new ECNamedDomainParameters(kVar, utils.a.a(kVar)));
            } else {
                eCPrivateKeyParameters = null;
            }
        } else {
            SSHBuffer sSHBuffer = new SSHBuffer(AUTH_MAGIC, bArr);
            if (!"none".equals(sSHBuffer.readString())) {
                defpackage.e.f("encrypted keys not supported");
                return null;
            }
            sSHBuffer.skipBlock();
            sSHBuffer.skipBlock();
            if (sSHBuffer.readU32() != 1) {
                defpackage.e.f("multiple keys not supported");
                return null;
            }
            OpenSSHPublicKeyUtil.parsePublicKey(sSHBuffer.readBlock());
            byte[] paddedBlock = sSHBuffer.readPaddedBlock();
            if (sSHBuffer.hasRemaining()) {
                c.t("decoded key has trailing data");
                return null;
            }
            SSHBuffer sSHBuffer2 = new SSHBuffer(paddedBlock);
            if (sSHBuffer2.readU32() != sSHBuffer2.readU32()) {
                defpackage.e.f("private key check values are not the same");
                return null;
            }
            String string = sSHBuffer2.readString();
            if ("ssh-ed25519".equals(string)) {
                sSHBuffer2.readBlock();
                byte[] block = sSHBuffer2.readBlock();
                if (block.length != 64) {
                    defpackage.e.f("private key value of wrong length");
                    return null;
                }
                eCPrivateKeyParameters = new Ed25519PrivateKeyParameters(block, 0);
            } else if (string.startsWith("ecdsa")) {
                k byName = SSHNamedCurves.getByName(h.a(sSHBuffer2.readBlock()));
                if (byName == null) {
                    defpackage.e.f("OID not found for: ".concat(string));
                    return null;
                }
                Hashtable hashtable = org.bouncycastle.asn1.nist.a.f89330a;
                org.bouncycastle.asn1.x9.h hVarE = org.bouncycastle.asn1.sec.c.e(byName);
                if (hVarE == null) {
                    com.facebook.appevents.h.j(byName, "Curve not found for: ");
                    return null;
                }
                sSHBuffer2.readBlock();
                eCPrivateKeyParameters = new ECPrivateKeyParameters(new BigInteger(1, sSHBuffer2.readBlock()), new ECNamedDomainParameters(byName, hVarE));
            } else {
                eCPrivateKeyParameters = null;
            }
            sSHBuffer2.skipBlock();
            if (sSHBuffer2.hasRemaining()) {
                c.t("private key block has trailing data");
                return null;
            }
        }
        if (eCPrivateKeyParameters != null) {
            return eCPrivateKeyParameters;
        }
        c.t("unable to parse key");
        return null;
    }
}
