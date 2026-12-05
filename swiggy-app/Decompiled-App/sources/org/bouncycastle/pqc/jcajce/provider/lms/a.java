package org.bouncycastle.pqc.jcajce.provider.lms;

import java.io.IOException;
import java.security.InvalidKeyException;
import java.security.Key;
import java.security.KeyFactorySpi;
import java.security.PrivateKey;
import java.security.PublicKey;
import java.security.spec.InvalidKeySpecException;
import java.security.spec.KeySpec;
import java.security.spec.PKCS8EncodedKeySpec;
import java.security.spec.X509EncodedKeySpec;
import org.bouncycastle.asn1.h;
import org.bouncycastle.asn1.k;
import org.bouncycastle.asn1.l;
import org.bouncycastle.asn1.n;
import org.bouncycastle.asn1.p;
import org.bouncycastle.asn1.pkcs.c;
import org.bouncycastle.asn1.x509.d;
import org.bouncycastle.pqc.asn1.e;
import org.bouncycastle.pqc.asn1.f;
import org.bouncycastle.pqc.asn1.g;
import org.bouncycastle.pqc.asn1.i;
import org.bouncycastle.pqc.asn1.j;
import org.bouncycastle.pqc.crypto.xmss.o;
import org.bouncycastle.pqc.crypto.xmss.r;
import org.bouncycastle.pqc.crypto.xmss.s;
import org.bouncycastle.pqc.jcajce.provider.mceliece.BCMcElieceCCA2PrivateKey;
import org.bouncycastle.pqc.jcajce.provider.mceliece.BCMcElieceCCA2PublicKey;
import org.bouncycastle.pqc.jcajce.provider.mceliece.BCMcEliecePrivateKey;
import org.bouncycastle.pqc.jcajce.provider.mceliece.BCMcEliecePublicKey;
import org.bouncycastle.pqc.jcajce.provider.newhope.BCNHPrivateKey;
import org.bouncycastle.pqc.jcajce.provider.newhope.BCNHPublicKey;
import org.bouncycastle.pqc.jcajce.provider.qtesla.BCqTESLAPrivateKey;
import org.bouncycastle.pqc.jcajce.provider.qtesla.BCqTESLAPublicKey;
import org.bouncycastle.pqc.jcajce.provider.rainbow.BCRainbowPrivateKey;
import org.bouncycastle.pqc.jcajce.provider.rainbow.BCRainbowPublicKey;
import org.bouncycastle.pqc.jcajce.provider.sphincs.BCSphincs256PrivateKey;
import org.bouncycastle.pqc.jcajce.provider.sphincs.BCSphincs256PublicKey;
import org.bouncycastle.pqc.jcajce.provider.xmss.BCXMSSMTPrivateKey;
import org.bouncycastle.pqc.jcajce.provider.xmss.BCXMSSMTPublicKey;
import org.bouncycastle.pqc.jcajce.provider.xmss.BCXMSSPrivateKey;
import org.bouncycastle.pqc.jcajce.provider.xmss.BCXMSSPublicKey;
import org.bouncycastle.pqc.math.linearalgebra.b;
import org.npci.upi.security.pinactivitycomponent.CLConstants;

/* JADX INFO: loaded from: classes8.dex */
public final class a extends KeyFactorySpi {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f89996a;

    public /* synthetic */ a(int i2) {
        this.f89996a = i2;
    }

    public PrivateKey a(c cVar) {
        f fVar;
        n nVarI = cVar.i();
        int i2 = 0;
        if (nVarI != null) {
            p pVarP = p.p(nVarI);
            fVar = new f();
            if (pVarP.q(0) instanceof h) {
                fVar.f89815a = h.p(pVarP.q(0));
            } else {
                fVar.b = k.r(pVarP.q(0));
            }
            p pVar = (p) pVarP.q(1);
            fVar.f89816c = new byte[pVar.size()][];
            for (int i3 = 0; i3 < pVar.size(); i3++) {
                fVar.f89816c[i3] = ((l) pVar.q(i3)).f89324a;
            }
            fVar.f89817d = ((l) ((p) pVarP.q(2)).q(0)).f89324a;
            p pVar2 = (p) pVarP.q(3);
            fVar.f89818e = new byte[pVar2.size()][];
            for (int i4 = 0; i4 < pVar2.size(); i4++) {
                fVar.f89818e[i4] = ((l) pVar2.q(i4)).f89324a;
            }
            fVar.f89819f = ((l) ((p) pVarP.q(4)).q(0)).f89324a;
            fVar.f89820g = ((l) ((p) pVarP.q(5)).q(0)).f89324a;
            p pVar3 = (p) pVarP.q(6);
            byte[][][][] bArr = new byte[pVar3.size()][][][];
            byte[][][][] bArr2 = new byte[pVar3.size()][][][];
            byte[][][] bArr3 = new byte[pVar3.size()][][];
            byte[][] bArr4 = new byte[pVar3.size()][];
            int i5 = 0;
            while (i5 < pVar3.size()) {
                p pVar4 = (p) pVar3.q(i5);
                p pVar5 = (p) pVar4.q(i2);
                bArr[i5] = new byte[pVar5.size()][][];
                for (int i6 = i2; i6 < pVar5.size(); i6++) {
                    p pVar6 = (p) pVar5.q(i6);
                    bArr[i5][i6] = new byte[pVar6.size()][];
                    for (int i7 = 0; i7 < pVar6.size(); i7++) {
                        bArr[i5][i6][i7] = ((l) pVar6.q(i7)).f89324a;
                    }
                }
                p pVar7 = (p) pVar4.q(1);
                bArr2[i5] = new byte[pVar7.size()][][];
                for (int i8 = 0; i8 < pVar7.size(); i8++) {
                    p pVar8 = (p) pVar7.q(i8);
                    bArr2[i5][i8] = new byte[pVar8.size()][];
                    for (int i9 = 0; i9 < pVar8.size(); i9++) {
                        bArr2[i5][i8][i9] = ((l) pVar8.q(i9)).f89324a;
                    }
                }
                p pVar9 = (p) pVar4.q(2);
                bArr3[i5] = new byte[pVar9.size()][];
                for (int i10 = 0; i10 < pVar9.size(); i10++) {
                    bArr3[i5][i10] = ((l) pVar9.q(i10)).f89324a;
                }
                bArr4[i5] = ((l) pVar4.q(3)).f89324a;
                i5++;
                i2 = 0;
            }
            int length = fVar.f89820g.length - 1;
            fVar.f89821h = new org.bouncycastle.pqc.crypto.rainbow.a[length];
            int i11 = 0;
            while (i11 < length) {
                byte[] bArr5 = fVar.f89820g;
                byte b = bArr5[i11];
                int i12 = i11 + 1;
                byte b2 = bArr5[i12];
                short[][][] sArrR = in.swiggy.android.widget.list.expandable.cta.di.a.r(bArr[i11]);
                short[][][] sArrR2 = in.swiggy.android.widget.list.expandable.cta.di.a.r(bArr2[i11]);
                short[][] sArrP = in.swiggy.android.widget.list.expandable.cta.di.a.p(bArr3[i11]);
                short[] sArrN = in.swiggy.android.widget.list.expandable.cta.di.a.n(bArr4[i11]);
                org.bouncycastle.pqc.crypto.rainbow.a aVar = new org.bouncycastle.pqc.crypto.rainbow.a();
                int i13 = b & 255;
                aVar.f89898a = i13;
                int i14 = b2 & 255;
                aVar.b = i14;
                aVar.f89899c = i14 - i13;
                aVar.f89900d = sArrR;
                aVar.f89901e = sArrR2;
                aVar.f89902f = sArrP;
                aVar.f89903g = sArrN;
                fVar.f89821h[i11] = aVar;
                i11 = i12;
            }
        } else {
            fVar = null;
        }
        short[][] sArrP2 = in.swiggy.android.widget.list.expandable.cta.di.a.p(fVar.f89816c);
        short[] sArrN2 = in.swiggy.android.widget.list.expandable.cta.di.a.n(fVar.f89817d);
        short[][] sArrP3 = in.swiggy.android.widget.list.expandable.cta.di.a.p(fVar.f89818e);
        short[] sArrN3 = in.swiggy.android.widget.list.expandable.cta.di.a.n(fVar.f89819f);
        byte[] bArr6 = fVar.f89820g;
        int[] iArr = new int[bArr6.length];
        for (int i15 = 0; i15 < bArr6.length; i15++) {
            iArr[i15] = bArr6[i15] & 255;
        }
        return new BCRainbowPrivateKey(sArrP2, sArrN2, sArrP3, sArrN3, iArr, fVar.f89821h);
    }

    public PublicKey b(d dVar) {
        g gVar;
        n nVarI = dVar.i();
        if (nVarI != null) {
            p pVarP = p.p(nVarI);
            gVar = new g();
            if (pVarP.q(0) instanceof h) {
                gVar.f89822a = h.p(pVarP.q(0));
            } else {
                gVar.b = k.r(pVarP.q(0));
            }
            gVar.f89823c = h.p(pVarP.q(1));
            p pVarP2 = p.p(pVarP.q(2));
            gVar.f89824d = new byte[pVarP2.size()][];
            for (int i2 = 0; i2 < pVarP2.size(); i2++) {
                gVar.f89824d[i2] = l.p(pVarP2.q(i2)).f89324a;
            }
            p pVar = (p) pVarP.q(3);
            gVar.f89825e = new byte[pVar.size()][];
            for (int i3 = 0; i3 < pVar.size(); i3++) {
                gVar.f89825e[i3] = l.p(pVar.q(i3)).f89324a;
            }
            gVar.f89826f = l.p(((p) pVarP.q(4)).q(0)).f89324a;
        } else {
            gVar = null;
        }
        return new BCRainbowPublicKey(gVar.f89823c.v(), in.swiggy.android.widget.list.expandable.cta.di.a.p(gVar.f89824d), in.swiggy.android.widget.list.expandable.cta.di.a.p(gVar.f89825e), in.swiggy.android.widget.list.expandable.cta.di.a.n(gVar.f89826f));
    }

    @Override // java.security.KeyFactorySpi
    public final PrivateKey engineGeneratePrivate(KeySpec keySpec) throws InvalidKeySpecException {
        switch (this.f89996a) {
            case 0:
                if (!(keySpec instanceof PKCS8EncodedKeySpec)) {
                    throw new InvalidKeySpecException("unsupported key specification: " + keySpec.getClass() + CLConstants.DOT_SALT_DELIMETER);
                }
                try {
                    c cVarH = c.h(n.l(((PKCS8EncodedKeySpec) keySpec).getEncoded()));
                    BCLMSPrivateKey bCLMSPrivateKey = new BCLMSPrivateKey();
                    bCLMSPrivateKey.b = cVarH.f89369d;
                    bCLMSPrivateKey.f89994a = (org.bouncycastle.pqc.crypto.lms.f) in.swiggy.android.widget.list.label.di.a.q(cVarH);
                    return bCLMSPrivateKey;
                } catch (Exception e2) {
                    throw new InvalidKeySpecException(e2.toString(), e2);
                }
            case 1:
                if (!(keySpec instanceof PKCS8EncodedKeySpec)) {
                    throw new InvalidKeySpecException("Unsupported key specification: " + keySpec.getClass() + CLConstants.DOT_SALT_DELIMETER);
                }
                try {
                    c cVarH2 = c.h(n.l(((PKCS8EncodedKeySpec) keySpec).getEncoded()));
                    try {
                        if (!e.f89808c.k(cVarH2.b.f89453a)) {
                            throw new InvalidKeySpecException("Unable to recognise OID in McEliece public key");
                        }
                        org.bouncycastle.pqc.asn1.a aVarH = org.bouncycastle.pqc.asn1.a.h(cVarH2.i());
                        int i2 = aVarH.f89791a;
                        byte[] bArr = aVarH.f89792c;
                        int i3 = aVarH.b;
                        b bVar = new b(bArr);
                        org.bouncycastle.pqc.math.linearalgebra.e eVar = new org.bouncycastle.pqc.math.linearalgebra.e(new b(bArr), aVarH.f89793d);
                        org.bouncycastle.pqc.math.linearalgebra.d dVar = new org.bouncycastle.pqc.math.linearalgebra.d(aVarH.f89794e);
                        String algorithmName = in.swiggy.android.widget.griddishfirst.view.di.a.y(aVarH.f89795f).getAlgorithmName();
                        org.bouncycastle.pqc.math.linearalgebra.a aVarF = in.swiggy.android.widget.instamart.grid.di.a.f(bVar, eVar);
                        org.bouncycastle.pqc.crypto.mceliece.b bVar2 = new org.bouncycastle.pqc.crypto.mceliece.b(true, algorithmName);
                        bVar2.b = i2;
                        bVar2.f89879f = i3;
                        bVar2.f89880i = bVar;
                        bVar2.f89881j = eVar;
                        bVar2.f89883l = aVarF;
                        bVar2.f89882k = dVar;
                        new in.swiggy.klytics.transformer.c(bVar, eVar);
                        BCMcElieceCCA2PrivateKey bCMcElieceCCA2PrivateKey = new BCMcElieceCCA2PrivateKey();
                        bCMcElieceCCA2PrivateKey.f89997a = bVar2;
                        return bCMcElieceCCA2PrivateKey;
                    } catch (IOException unused) {
                        throw new InvalidKeySpecException("Unable to decode PKCS8EncodedKeySpec.");
                    }
                } catch (IOException e3) {
                    throw new InvalidKeySpecException("Unable to decode PKCS8EncodedKeySpec: " + e3);
                }
            case 2:
                if (!(keySpec instanceof PKCS8EncodedKeySpec)) {
                    throw new InvalidKeySpecException("Unsupported key specification: " + keySpec.getClass() + CLConstants.DOT_SALT_DELIMETER);
                }
                try {
                    c cVarH3 = c.h(n.l(((PKCS8EncodedKeySpec) keySpec).getEncoded()));
                    try {
                        if (!e.b.k(cVarH3.b.f89453a)) {
                            throw new InvalidKeySpecException("Unable to recognise OID in McEliece private key");
                        }
                        org.bouncycastle.pqc.asn1.c cVarH4 = org.bouncycastle.pqc.asn1.c.h(cVarH3.i());
                        int i4 = cVarH4.f89799a;
                        byte[] bArr2 = cVarH4.f89800c;
                        int i5 = cVarH4.b;
                        b bVar3 = new b(bArr2);
                        org.bouncycastle.pqc.math.linearalgebra.e eVar2 = new org.bouncycastle.pqc.math.linearalgebra.e(new b(bArr2), cVarH4.f89801d);
                        org.bouncycastle.pqc.math.linearalgebra.d dVar2 = new org.bouncycastle.pqc.math.linearalgebra.d(cVarH4.f89803f);
                        org.bouncycastle.pqc.math.linearalgebra.d dVar3 = new org.bouncycastle.pqc.math.linearalgebra.d(cVarH4.f89804g);
                        org.bouncycastle.pqc.math.linearalgebra.a aVar = new org.bouncycastle.pqc.math.linearalgebra.a(cVarH4.f89802e);
                        org.bouncycastle.pqc.crypto.mceliece.e eVar3 = new org.bouncycastle.pqc.crypto.mceliece.e(true);
                        eVar3.b = i5;
                        eVar3.f89886a = i4;
                        eVar3.f89887f = bVar3;
                        eVar3.f89888i = eVar2;
                        eVar3.f89889j = aVar;
                        eVar3.f89890k = dVar2;
                        eVar3.f89891l = dVar3;
                        in.swiggy.android.widget.instamart.grid.di.a.f(bVar3, eVar2);
                        new in.swiggy.klytics.transformer.c(bVar3, eVar2);
                        BCMcEliecePrivateKey bCMcEliecePrivateKey = new BCMcEliecePrivateKey();
                        bCMcEliecePrivateKey.f89999a = eVar3;
                        return bCMcEliecePrivateKey;
                    } catch (IOException unused2) {
                        throw new InvalidKeySpecException("Unable to decode PKCS8EncodedKeySpec.");
                    }
                } catch (IOException e4) {
                    throw new InvalidKeySpecException("Unable to decode PKCS8EncodedKeySpec: " + e4);
                }
            case 3:
                if (!(keySpec instanceof PKCS8EncodedKeySpec)) {
                    throw new InvalidKeySpecException("Unsupported key specification: " + keySpec.getClass() + CLConstants.DOT_SALT_DELIMETER);
                }
                try {
                    c cVarH5 = c.h(n.l(((PKCS8EncodedKeySpec) keySpec).getEncoded()));
                    BCNHPrivateKey bCNHPrivateKey = new BCNHPrivateKey();
                    bCNHPrivateKey.b = cVarH5.f89369d;
                    bCNHPrivateKey.f90001a = (org.bouncycastle.pqc.crypto.newhope.a) in.swiggy.android.widget.list.label.di.a.q(cVarH5);
                    return bCNHPrivateKey;
                } catch (Exception e5) {
                    org.apache.commons.io.file.d.j(e5);
                    return null;
                }
            case 4:
                if (!(keySpec instanceof PKCS8EncodedKeySpec)) {
                    throw new InvalidKeySpecException("Unsupported key specification: " + keySpec.getClass() + CLConstants.DOT_SALT_DELIMETER);
                }
                try {
                    c cVarH6 = c.h(n.l(((PKCS8EncodedKeySpec) keySpec).getEncoded()));
                    BCqTESLAPrivateKey bCqTESLAPrivateKey = new BCqTESLAPrivateKey();
                    bCqTESLAPrivateKey.b = cVarH6.f89369d;
                    bCqTESLAPrivateKey.f90003a = (org.bouncycastle.pqc.crypto.qtesla.a) in.swiggy.android.widget.list.label.di.a.q(cVarH6);
                    return bCqTESLAPrivateKey;
                } catch (Exception e6) {
                    org.apache.commons.io.file.d.j(e6);
                    return null;
                }
            case 5:
                if (keySpec instanceof org.bouncycastle.pqc.jcajce.spec.a) {
                    org.bouncycastle.pqc.jcajce.spec.a aVar2 = (org.bouncycastle.pqc.jcajce.spec.a) keySpec;
                    return new BCRainbowPrivateKey(aVar2.f90022a, aVar2.b, aVar2.f90023c, aVar2.f90024d, aVar2.f90025e, aVar2.f90026f);
                }
                if (keySpec instanceof PKCS8EncodedKeySpec) {
                    try {
                        return a(c.h(n.l(((PKCS8EncodedKeySpec) keySpec).getEncoded())));
                    } catch (Exception e7) {
                        org.apache.commons.io.file.d.j(e7);
                        return null;
                    }
                }
                throw new InvalidKeySpecException("Unsupported key specification: " + keySpec.getClass() + CLConstants.DOT_SALT_DELIMETER);
            case 6:
                if (!(keySpec instanceof PKCS8EncodedKeySpec)) {
                    throw new InvalidKeySpecException("Unsupported key specification: " + keySpec.getClass() + CLConstants.DOT_SALT_DELIMETER);
                }
                try {
                    c cVarH7 = c.h(n.l(((PKCS8EncodedKeySpec) keySpec).getEncoded()));
                    BCSphincs256PrivateKey bCSphincs256PrivateKey = new BCSphincs256PrivateKey();
                    bCSphincs256PrivateKey.f90014c = cVarH7.f89369d;
                    bCSphincs256PrivateKey.f90013a = org.bouncycastle.pqc.asn1.h.h(cVarH7.b.b).b.f89453a;
                    bCSphincs256PrivateKey.b = (org.bouncycastle.pqc.crypto.sphincs.a) in.swiggy.android.widget.list.label.di.a.q(cVarH7);
                    return bCSphincs256PrivateKey;
                } catch (Exception e8) {
                    org.apache.commons.io.file.d.j(e8);
                    return null;
                }
            case 7:
                if (!(keySpec instanceof PKCS8EncodedKeySpec)) {
                    throw new InvalidKeySpecException("unsupported key specification: " + keySpec.getClass() + CLConstants.DOT_SALT_DELIMETER);
                }
                try {
                    c cVarH8 = c.h(n.l(((PKCS8EncodedKeySpec) keySpec).getEncoded()));
                    BCXMSSPrivateKey bCXMSSPrivateKey = new BCXMSSPrivateKey();
                    bCXMSSPrivateKey.f90020c = cVarH8.f89369d;
                    bCXMSSPrivateKey.b = i.h(cVarH8.b.b).f89829c.f89453a;
                    bCXMSSPrivateKey.f90019a = (r) in.swiggy.android.widget.list.label.di.a.q(cVarH8);
                    return bCXMSSPrivateKey;
                } catch (Exception e9) {
                    org.apache.commons.io.file.d.j(e9);
                    return null;
                }
            default:
                if (!(keySpec instanceof PKCS8EncodedKeySpec)) {
                    throw new InvalidKeySpecException("unsupported key specification: " + keySpec.getClass() + CLConstants.DOT_SALT_DELIMETER);
                }
                try {
                    c cVarH9 = c.h(n.l(((PKCS8EncodedKeySpec) keySpec).getEncoded()));
                    BCXMSSMTPrivateKey bCXMSSMTPrivateKey = new BCXMSSMTPrivateKey();
                    bCXMSSMTPrivateKey.f90017c = cVarH9.f89369d;
                    bCXMSSMTPrivateKey.f90016a = j.h(cVarH9.b.b).f89832d.f89453a;
                    bCXMSSMTPrivateKey.b = (o) in.swiggy.android.widget.list.label.di.a.q(cVarH9);
                    return bCXMSSMTPrivateKey;
                } catch (Exception e10) {
                    org.apache.commons.io.file.d.j(e10);
                    return null;
                }
        }
    }

    @Override // java.security.KeyFactorySpi
    public final PublicKey engineGeneratePublic(KeySpec keySpec) throws InvalidKeySpecException {
        switch (this.f89996a) {
            case 0:
                if (!(keySpec instanceof X509EncodedKeySpec)) {
                    org.apache.commons.io.file.d.w(keySpec, "unknown key specification: ");
                    return null;
                }
                try {
                    d dVarH = d.h(((X509EncodedKeySpec) keySpec).getEncoded());
                    BCLMSPublicKey bCLMSPublicKey = new BCLMSPublicKey();
                    bCLMSPublicKey.f89995a = (org.bouncycastle.pqc.crypto.lms.f) org.bouncycastle.pqc.crypto.util.b.a(dVarH);
                    return bCLMSPublicKey;
                } catch (Exception e2) {
                    throw new InvalidKeySpecException(e2.toString(), e2);
                }
            case 1:
                if (!(keySpec instanceof X509EncodedKeySpec)) {
                    throw new InvalidKeySpecException("Unsupported key specification: " + keySpec.getClass() + CLConstants.DOT_SALT_DELIMETER);
                }
                try {
                    d dVarH2 = d.h(n.l(((X509EncodedKeySpec) keySpec).getEncoded()));
                    try {
                        if (!e.f89808c.k(dVarH2.f89457a.f89453a)) {
                            throw new InvalidKeySpecException("Unable to recognise OID in McEliece private key");
                        }
                        n nVarI = dVarH2.i();
                        org.bouncycastle.pqc.asn1.b bVar = nVarI != null ? new org.bouncycastle.pqc.asn1.b(p.p(nVarI)) : null;
                        int i2 = bVar.f89796a;
                        int i3 = bVar.b;
                        org.bouncycastle.pqc.math.linearalgebra.a aVar = bVar.f89797c;
                        org.bouncycastle.pqc.crypto.mceliece.c cVar = new org.bouncycastle.pqc.crypto.mceliece.c(false, in.swiggy.android.widget.griddishfirst.view.di.a.y(bVar.f89798d).getAlgorithmName());
                        cVar.b = i2;
                        cVar.f89884f = i3;
                        cVar.f89885i = new org.bouncycastle.pqc.math.linearalgebra.a(aVar);
                        BCMcElieceCCA2PublicKey bCMcElieceCCA2PublicKey = new BCMcElieceCCA2PublicKey();
                        bCMcElieceCCA2PublicKey.f89998a = cVar;
                        return bCMcElieceCCA2PublicKey;
                    } catch (IOException e3) {
                        throw new InvalidKeySpecException(com.google.android.gms.internal.ads.a.e(e3, new StringBuilder("Unable to decode X509EncodedKeySpec: ")));
                    }
                } catch (IOException e4) {
                    org.apache.commons.io.file.d.j(e4);
                    return null;
                }
            case 2:
                if (!(keySpec instanceof X509EncodedKeySpec)) {
                    throw new InvalidKeySpecException("Unsupported key specification: " + keySpec.getClass() + CLConstants.DOT_SALT_DELIMETER);
                }
                try {
                    d dVarH3 = d.h(n.l(((X509EncodedKeySpec) keySpec).getEncoded()));
                    try {
                        if (!e.b.k(dVarH3.f89457a.f89453a)) {
                            throw new InvalidKeySpecException("Unable to recognise OID in McEliece public key");
                        }
                        n nVarI2 = dVarH3.i();
                        org.bouncycastle.pqc.asn1.d dVar = nVarI2 != null ? new org.bouncycastle.pqc.asn1.d(p.p(nVarI2)) : null;
                        int i4 = dVar.f89805a;
                        int i5 = dVar.b;
                        org.bouncycastle.pqc.math.linearalgebra.a aVar2 = new org.bouncycastle.pqc.math.linearalgebra.a(dVar.f89806c);
                        org.bouncycastle.pqc.crypto.mceliece.f fVar = new org.bouncycastle.pqc.crypto.mceliece.f(false);
                        fVar.f89892a = i4;
                        fVar.b = i5;
                        fVar.f89893f = new org.bouncycastle.pqc.math.linearalgebra.a(aVar2);
                        BCMcEliecePublicKey bCMcEliecePublicKey = new BCMcEliecePublicKey();
                        bCMcEliecePublicKey.f90000a = fVar;
                        return bCMcEliecePublicKey;
                    } catch (IOException e5) {
                        throw new InvalidKeySpecException(com.google.android.gms.internal.ads.a.e(e5, new StringBuilder("Unable to decode X509EncodedKeySpec: ")));
                    }
                } catch (IOException e6) {
                    org.apache.commons.io.file.d.j(e6);
                    return null;
                }
            case 3:
                if (!(keySpec instanceof X509EncodedKeySpec)) {
                    org.apache.commons.io.file.d.w(keySpec, "Unknown key specification: ");
                    return null;
                }
                try {
                    d dVarH4 = d.h(((X509EncodedKeySpec) keySpec).getEncoded());
                    BCNHPublicKey bCNHPublicKey = new BCNHPublicKey();
                    bCNHPublicKey.f90002a = (org.bouncycastle.pqc.crypto.newhope.b) org.bouncycastle.pqc.crypto.util.b.a(dVarH4);
                    return bCNHPublicKey;
                } catch (Exception e7) {
                    org.apache.commons.io.file.d.j(e7);
                    return null;
                }
            case 4:
                if (!(keySpec instanceof X509EncodedKeySpec)) {
                    org.apache.commons.io.file.d.w(keySpec, "Unknown key specification: ");
                    return null;
                }
                try {
                    d dVarH5 = d.h(((X509EncodedKeySpec) keySpec).getEncoded());
                    BCqTESLAPublicKey bCqTESLAPublicKey = new BCqTESLAPublicKey();
                    bCqTESLAPublicKey.f90004a = (org.bouncycastle.pqc.crypto.qtesla.b) org.bouncycastle.pqc.crypto.util.b.a(dVarH5);
                    return bCqTESLAPublicKey;
                } catch (Exception e8) {
                    org.apache.commons.io.file.d.j(e8);
                    return null;
                }
            case 5:
                if (keySpec instanceof org.bouncycastle.pqc.jcajce.spec.b) {
                    org.bouncycastle.pqc.jcajce.spec.b bVar2 = (org.bouncycastle.pqc.jcajce.spec.b) keySpec;
                    return new BCRainbowPublicKey(bVar2.f90029d, bVar2.f90027a, bVar2.b, bVar2.f90028c);
                }
                if (!(keySpec instanceof X509EncodedKeySpec)) {
                    org.apache.commons.io.file.d.w(keySpec, "Unknown key specification: ");
                    return null;
                }
                try {
                    return b(d.h(((X509EncodedKeySpec) keySpec).getEncoded()));
                } catch (Exception e9) {
                    org.apache.commons.io.file.d.j(e9);
                    return null;
                }
            case 6:
                if (!(keySpec instanceof X509EncodedKeySpec)) {
                    org.apache.commons.io.file.d.w(keySpec, "Unknown key specification: ");
                    return null;
                }
                try {
                    d dVarH6 = d.h(((X509EncodedKeySpec) keySpec).getEncoded());
                    BCSphincs256PublicKey bCSphincs256PublicKey = new BCSphincs256PublicKey();
                    bCSphincs256PublicKey.f90015a = org.bouncycastle.pqc.asn1.h.h(dVarH6.f89457a.b).b.f89453a;
                    bCSphincs256PublicKey.b = (org.bouncycastle.pqc.crypto.sphincs.b) org.bouncycastle.pqc.crypto.util.b.a(dVarH6);
                    return bCSphincs256PublicKey;
                } catch (Exception e10) {
                    org.apache.commons.io.file.d.j(e10);
                    return null;
                }
            case 7:
                if (!(keySpec instanceof X509EncodedKeySpec)) {
                    org.apache.commons.io.file.d.w(keySpec, "unknown key specification: ");
                    return null;
                }
                try {
                    d dVarH7 = d.h(((X509EncodedKeySpec) keySpec).getEncoded());
                    BCXMSSPublicKey bCXMSSPublicKey = new BCXMSSPublicKey();
                    s sVar = (s) org.bouncycastle.pqc.crypto.util.b.a(dVarH7);
                    bCXMSSPublicKey.f90021a = sVar;
                    bCXMSSPublicKey.b = in.swiggy.android.widget_grid_dinersone_restaurant.items.view.di.a.s(sVar.f89956a);
                    return bCXMSSPublicKey;
                } catch (Exception e11) {
                    org.apache.commons.io.file.d.j(e11);
                    return null;
                }
            default:
                if (!(keySpec instanceof X509EncodedKeySpec)) {
                    org.apache.commons.io.file.d.w(keySpec, "unknown key specification: ");
                    return null;
                }
                try {
                    d dVarH8 = d.h(((X509EncodedKeySpec) keySpec).getEncoded());
                    BCXMSSMTPublicKey bCXMSSMTPublicKey = new BCXMSSMTPublicKey();
                    org.bouncycastle.pqc.crypto.xmss.p pVar = (org.bouncycastle.pqc.crypto.xmss.p) org.bouncycastle.pqc.crypto.util.b.a(dVarH8);
                    bCXMSSMTPublicKey.b = pVar;
                    bCXMSSMTPublicKey.f90018a = in.swiggy.android.widget_grid_dinersone_restaurant.items.view.di.a.s(pVar.f89878a);
                    return bCXMSSMTPublicKey;
                } catch (Exception e12) {
                    org.apache.commons.io.file.d.j(e12);
                    return null;
                }
        }
    }

    @Override // java.security.KeyFactorySpi
    public final KeySpec engineGetKeySpec(Key key, Class cls) throws InvalidKeySpecException {
        switch (this.f89996a) {
            case 0:
                if (!(key instanceof BCLMSPrivateKey)) {
                    if (!(key instanceof BCLMSPublicKey)) {
                        throw new InvalidKeySpecException("unsupported key type: " + key.getClass() + CLConstants.DOT_SALT_DELIMETER);
                    }
                    if (X509EncodedKeySpec.class.isAssignableFrom(cls)) {
                        return new X509EncodedKeySpec(key.getEncoded());
                    }
                } else if (PKCS8EncodedKeySpec.class.isAssignableFrom(cls)) {
                    return new PKCS8EncodedKeySpec(key.getEncoded());
                }
                throw new InvalidKeySpecException(androidx.camera.camera2.internal.l.l(cls, "unknown key specification: ", CLConstants.DOT_SALT_DELIMETER));
            case 1:
            case 2:
                return null;
            case 3:
                if (!(key instanceof BCNHPrivateKey)) {
                    if (!(key instanceof BCNHPublicKey)) {
                        throw new InvalidKeySpecException("Unsupported key type: " + key.getClass() + CLConstants.DOT_SALT_DELIMETER);
                    }
                    if (X509EncodedKeySpec.class.isAssignableFrom(cls)) {
                        return new X509EncodedKeySpec(key.getEncoded());
                    }
                } else if (PKCS8EncodedKeySpec.class.isAssignableFrom(cls)) {
                    return new PKCS8EncodedKeySpec(key.getEncoded());
                }
                throw new InvalidKeySpecException(androidx.camera.camera2.internal.l.l(cls, "Unknown key specification: ", CLConstants.DOT_SALT_DELIMETER));
            case 4:
                if (!(key instanceof BCqTESLAPrivateKey)) {
                    if (!(key instanceof BCqTESLAPublicKey)) {
                        throw new InvalidKeySpecException("Unsupported key type: " + key.getClass() + CLConstants.DOT_SALT_DELIMETER);
                    }
                    if (X509EncodedKeySpec.class.isAssignableFrom(cls)) {
                        return new X509EncodedKeySpec(key.getEncoded());
                    }
                } else if (PKCS8EncodedKeySpec.class.isAssignableFrom(cls)) {
                    return new PKCS8EncodedKeySpec(key.getEncoded());
                }
                throw new InvalidKeySpecException(androidx.camera.camera2.internal.l.l(cls, "Unknown key specification: ", CLConstants.DOT_SALT_DELIMETER));
            case 5:
                if (key instanceof BCRainbowPrivateKey) {
                    if (PKCS8EncodedKeySpec.class.isAssignableFrom(cls)) {
                        return new PKCS8EncodedKeySpec(key.getEncoded());
                    }
                    if (org.bouncycastle.pqc.jcajce.spec.a.class.isAssignableFrom(cls)) {
                        BCRainbowPrivateKey bCRainbowPrivateKey = (BCRainbowPrivateKey) key;
                        short[][] sArr = bCRainbowPrivateKey.f90005a;
                        short[] sArr2 = bCRainbowPrivateKey.b;
                        short[][] sArr3 = bCRainbowPrivateKey.f90006c;
                        short[] sArr4 = bCRainbowPrivateKey.f90007d;
                        int[] iArr = bCRainbowPrivateKey.f90009f;
                        org.bouncycastle.pqc.crypto.rainbow.a[] aVarArr = bCRainbowPrivateKey.f90008e;
                        org.bouncycastle.pqc.jcajce.spec.a aVar = new org.bouncycastle.pqc.jcajce.spec.a();
                        aVar.f90022a = sArr;
                        aVar.b = sArr2;
                        aVar.f90023c = sArr3;
                        aVar.f90024d = sArr4;
                        aVar.f90025e = iArr;
                        aVar.f90026f = aVarArr;
                        return aVar;
                    }
                } else {
                    if (!(key instanceof BCRainbowPublicKey)) {
                        throw new InvalidKeySpecException("Unsupported key type: " + key.getClass() + CLConstants.DOT_SALT_DELIMETER);
                    }
                    if (X509EncodedKeySpec.class.isAssignableFrom(cls)) {
                        return new X509EncodedKeySpec(key.getEncoded());
                    }
                    if (org.bouncycastle.pqc.jcajce.spec.b.class.isAssignableFrom(cls)) {
                        BCRainbowPublicKey bCRainbowPublicKey = (BCRainbowPublicKey) key;
                        int i2 = bCRainbowPublicKey.f90012d;
                        short[][] sArr5 = bCRainbowPublicKey.f90010a;
                        short[][] sArr6 = bCRainbowPublicKey.b;
                        short[][] sArr7 = new short[sArr6.length][];
                        for (int i3 = 0; i3 != sArr6.length; i3++) {
                            sArr7[i3] = in.swiggy.android.widget.multisizemxn.item.n.j(sArr6[i3]);
                        }
                        short[] sArrJ = in.swiggy.android.widget.multisizemxn.item.n.j(bCRainbowPublicKey.f90011c);
                        org.bouncycastle.pqc.jcajce.spec.b bVar = new org.bouncycastle.pqc.jcajce.spec.b();
                        bVar.f90029d = i2;
                        bVar.f90027a = sArr5;
                        bVar.b = sArr7;
                        bVar.f90028c = sArrJ;
                        return bVar;
                    }
                }
                throw new InvalidKeySpecException(androidx.camera.camera2.internal.l.l(cls, "Unknown key specification: ", CLConstants.DOT_SALT_DELIMETER));
            case 6:
                if (!(key instanceof BCSphincs256PrivateKey)) {
                    if (!(key instanceof BCSphincs256PublicKey)) {
                        throw new InvalidKeySpecException("Unsupported key type: " + key.getClass() + CLConstants.DOT_SALT_DELIMETER);
                    }
                    if (X509EncodedKeySpec.class.isAssignableFrom(cls)) {
                        return new X509EncodedKeySpec(key.getEncoded());
                    }
                } else if (PKCS8EncodedKeySpec.class.isAssignableFrom(cls)) {
                    return new PKCS8EncodedKeySpec(key.getEncoded());
                }
                throw new InvalidKeySpecException(androidx.camera.camera2.internal.l.l(cls, "Unknown key specification: ", CLConstants.DOT_SALT_DELIMETER));
            case 7:
                if (!(key instanceof BCXMSSPrivateKey)) {
                    if (!(key instanceof BCXMSSPublicKey)) {
                        throw new InvalidKeySpecException("unsupported key type: " + key.getClass() + CLConstants.DOT_SALT_DELIMETER);
                    }
                    if (X509EncodedKeySpec.class.isAssignableFrom(cls)) {
                        return new X509EncodedKeySpec(key.getEncoded());
                    }
                } else if (PKCS8EncodedKeySpec.class.isAssignableFrom(cls)) {
                    return new PKCS8EncodedKeySpec(key.getEncoded());
                }
                throw new InvalidKeySpecException(androidx.camera.camera2.internal.l.l(cls, "unknown key specification: ", CLConstants.DOT_SALT_DELIMETER));
            default:
                if (!(key instanceof BCXMSSMTPrivateKey)) {
                    if (!(key instanceof BCXMSSMTPublicKey)) {
                        throw new InvalidKeySpecException("unsupported key type: " + key.getClass() + CLConstants.DOT_SALT_DELIMETER);
                    }
                    if (X509EncodedKeySpec.class.isAssignableFrom(cls)) {
                        return new X509EncodedKeySpec(key.getEncoded());
                    }
                } else if (PKCS8EncodedKeySpec.class.isAssignableFrom(cls)) {
                    return new PKCS8EncodedKeySpec(key.getEncoded());
                }
                throw new InvalidKeySpecException(androidx.camera.camera2.internal.l.l(cls, "unknown key specification: ", CLConstants.DOT_SALT_DELIMETER));
        }
    }

    @Override // java.security.KeyFactorySpi
    public final Key engineTranslateKey(Key key) throws InvalidKeyException {
        switch (this.f89996a) {
            case 0:
                if ((key instanceof BCLMSPrivateKey) || (key instanceof BCLMSPublicKey)) {
                    return key;
                }
                throw new InvalidKeyException("unsupported key type");
            case 1:
            case 2:
                return null;
            case 3:
                if ((key instanceof BCNHPrivateKey) || (key instanceof BCNHPublicKey)) {
                    return key;
                }
                throw new InvalidKeyException("Unsupported key type");
            case 4:
                if ((key instanceof BCqTESLAPrivateKey) || (key instanceof BCqTESLAPublicKey)) {
                    return key;
                }
                throw new InvalidKeyException("Unsupported key type");
            case 5:
                if ((key instanceof BCRainbowPrivateKey) || (key instanceof BCRainbowPublicKey)) {
                    return key;
                }
                throw new InvalidKeyException("Unsupported key type");
            case 6:
                if ((key instanceof BCSphincs256PrivateKey) || (key instanceof BCSphincs256PublicKey)) {
                    return key;
                }
                throw new InvalidKeyException("Unsupported key type");
            case 7:
                if ((key instanceof BCXMSSPrivateKey) || (key instanceof BCXMSSPublicKey)) {
                    return key;
                }
                throw new InvalidKeyException("unsupported key type");
            default:
                if ((key instanceof BCXMSSMTPrivateKey) || (key instanceof BCXMSSMTPublicKey)) {
                    return key;
                }
                throw new InvalidKeyException("unsupported key type");
        }
    }
}
