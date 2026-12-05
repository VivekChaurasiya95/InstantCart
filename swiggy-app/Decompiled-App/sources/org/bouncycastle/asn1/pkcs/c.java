package org.bouncycastle.asn1.pkcs;

import java.util.Enumeration;
import org.bouncycastle.asn1.b0;
import org.bouncycastle.asn1.d0;
import org.bouncycastle.asn1.h;
import org.bouncycastle.asn1.h0;
import org.bouncycastle.asn1.i;
import org.bouncycastle.asn1.l;
import org.bouncycastle.asn1.n;
import org.bouncycastle.asn1.p;
import org.bouncycastle.asn1.p0;
import org.bouncycastle.asn1.q;
import org.bouncycastle.asn1.r;
import org.bouncycastle.asn1.s0;
import org.bouncycastle.asn1.t0;
import org.bouncycastle.asn1.v0;

/* JADX INFO: loaded from: classes8.dex */
public final class c extends i {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public h f89367a;
    public org.bouncycastle.asn1.x509.a b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public l f89368c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public q f89369d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public h0 f89370e;

    public c(org.bouncycastle.asn1.x509.a aVar, i iVar, q qVar, byte[] bArr) {
        this.f89367a = new h(bArr != null ? org.bouncycastle.util.b.b : org.bouncycastle.util.b.f90040a);
        this.b = aVar;
        this.f89368c = new p0(iVar.c().g("DER"));
        this.f89369d = qVar;
        this.f89370e = bArr == null ? null : new h0(bArr, 0);
    }

    public static c h(Object obj) {
        q b0Var;
        h0 h0Var;
        if (obj instanceof c) {
            return (c) obj;
        }
        if (obj != null) {
            p pVarP = p.p(obj);
            c cVar = new c();
            Enumeration enumerationR = pVarP.r();
            h hVarP = h.p(enumerationR.nextElement());
            cVar.f89367a = hVarP;
            int iV = hVarP.v();
            if (iV >= 0 && iV <= 1) {
                cVar.b = org.bouncycastle.asn1.x509.a.h(enumerationR.nextElement());
                cVar.f89368c = l.p(enumerationR.nextElement());
                int i2 = -1;
                while (enumerationR.hasMoreElements()) {
                    r rVar = (r) enumerationR.nextElement();
                    int i3 = rVar.f89384a;
                    org.bouncycastle.asn1.c cVar2 = rVar.f89385c;
                    if (i3 <= i2) {
                        com.google.gson.internal.c.t("invalid optional field in private key info");
                        return null;
                    }
                    if (i3 == 0) {
                        n nVarC = cVar2.c();
                        if (rVar.b) {
                            if (rVar instanceof d0) {
                                b0Var = new b0(nVarC);
                            } else {
                                t0 t0Var = new t0(nVarC);
                                t0Var.f89415d = -1;
                                b0Var = t0Var;
                            }
                        } else if (nVarC instanceof q) {
                            q qVar = (q) nVarC;
                            b0Var = qVar;
                            if (!(rVar instanceof d0)) {
                                b0Var = (q) qVar.o();
                            }
                        } else {
                            if (!(nVarC instanceof p)) {
                                com.google.gson.internal.c.t("unknown object in getInstance: ".concat(rVar.getClass().getName()));
                                return null;
                            }
                            org.bouncycastle.asn1.c[] cVarArrS = ((p) nVarC).s();
                            b0Var = rVar instanceof d0 ? new b0(false, cVarArrS) : new t0(1, false, cVarArrS);
                        }
                        cVar.f89369d = b0Var;
                    } else {
                        if (i3 != 1) {
                            com.google.gson.internal.c.t("unknown optional field in private key info");
                            return null;
                        }
                        if (iV < 1) {
                            com.google.gson.internal.c.t("'publicKey' requires version v2(1) or later");
                            return null;
                        }
                        n nVarC2 = cVar2.c();
                        if (nVarC2 instanceof h0) {
                            h0Var = h0.r(nVarC2);
                        } else {
                            byte[] bArr = l.p(nVarC2).f89324a;
                            if (bArr.length < 1) {
                                com.google.gson.internal.c.t("truncated BIT STRING detected");
                                return null;
                            }
                            byte b = bArr[0];
                            int length = bArr.length - 1;
                            byte[] bArr2 = new byte[length];
                            if (length != 0) {
                                System.arraycopy(bArr, 1, bArr2, 0, bArr.length - 1);
                            }
                            h0Var = new h0(bArr2, b);
                        }
                        cVar.f89370e = h0Var;
                    }
                    i2 = i3;
                }
                return cVar;
            }
            com.google.gson.internal.c.t("invalid version for private key info");
        }
        return null;
    }

    @Override // org.bouncycastle.asn1.i, org.bouncycastle.asn1.c
    public final n c() {
        org.bouncycastle.asn1.d dVar = new org.bouncycastle.asn1.d(5);
        dVar.a(this.f89367a);
        dVar.a(this.b);
        dVar.a(this.f89368c);
        q qVar = this.f89369d;
        if (qVar != null) {
            dVar.a(new v0(false, 0, qVar, 0));
        }
        h0 h0Var = this.f89370e;
        if (h0Var != null) {
            dVar.a(new v0(false, 1, h0Var, 0));
        }
        s0 s0Var = new s0(dVar);
        s0Var.b = -1;
        return s0Var;
    }

    public final n i() {
        return n.l(this.f89368c.f89324a);
    }
}
