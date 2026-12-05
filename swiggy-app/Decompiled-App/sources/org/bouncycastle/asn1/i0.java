package org.bouncycastle.asn1;

import java.io.ByteArrayOutputStream;
import java.io.IOException;

/* JADX INFO: loaded from: classes8.dex */
public final class i0 extends n {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public k f89311a;
    public h b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public n f89312c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public int f89313d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public n f89314e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final /* synthetic */ int f89315f = 0;

    public i0(d dVar) {
        int i2 = 0;
        n nVarP = p(dVar, 0);
        if (nVarP instanceof k) {
            this.f89311a = (k) nVarP;
            nVarP = p(dVar, 1);
            i2 = 1;
        }
        if (nVarP instanceof h) {
            this.b = (h) nVarP;
            i2++;
            nVarP = p(dVar, i2);
        }
        if (!(nVarP instanceof r)) {
            this.f89312c = nVarP;
            i2++;
            nVarP = p(dVar, i2);
        }
        if (dVar.b != i2 + 1) {
            com.google.gson.internal.c.t("input vector too large");
            throw null;
        }
        if (!(nVarP instanceof r)) {
            com.google.gson.internal.c.t("No tagged object found in vector. Structure doesn't seem to be of type External");
            throw null;
        }
        r rVar = (r) nVarP;
        int i3 = rVar.f89384a;
        if (i3 < 0 || i3 > 2) {
            com.google.gson.internal.c.t(androidx.camera.camera2.internal.l.i(i3, "invalid encoding value: "));
            throw null;
        }
        this.f89313d = i3;
        this.f89314e = rVar.f89385c.c();
    }

    public static n p(d dVar, int i2) {
        if (dVar.b > i2) {
            return dVar.b(i2).c();
        }
        com.google.gson.internal.c.t("too few objects in input vector");
        return null;
    }

    @Override // org.bouncycastle.asn1.n
    public final boolean h(n nVar) {
        n nVar2;
        h hVar;
        k kVar;
        if (!(nVar instanceof i0)) {
            return false;
        }
        if (this == nVar) {
            return true;
        }
        i0 i0Var = (i0) nVar;
        k kVar2 = this.f89311a;
        if (kVar2 != null && ((kVar = i0Var.f89311a) == null || !kVar.k(kVar2))) {
            return false;
        }
        h hVar2 = this.b;
        if (hVar2 != null && ((hVar = i0Var.b) == null || !hVar.k(hVar2))) {
            return false;
        }
        n nVar3 = this.f89312c;
        if (nVar3 == null || ((nVar2 = i0Var.f89312c) != null && nVar2.k(nVar3))) {
            return this.f89314e.k(i0Var.f89314e);
        }
        return false;
    }

    @Override // org.bouncycastle.asn1.n, org.bouncycastle.asn1.i
    public final int hashCode() {
        k kVar = this.f89311a;
        int iHashCode = kVar != null ? kVar.f89322a.hashCode() : 0;
        h hVar = this.b;
        if (hVar != null) {
            iHashCode ^= in.swiggy.android.widget.multisizemxn.item.n.x(hVar.f89310a);
        }
        n nVar = this.f89312c;
        if (nVar != null) {
            iHashCode ^= nVar.hashCode();
        }
        return this.f89314e.hashCode() ^ iHashCode;
    }

    @Override // org.bouncycastle.asn1.n
    public final void i(in.swiggy.dls.do_component_kit.offerwidget.v3.d dVar, boolean z) throws IOException {
        switch (this.f89315f) {
            case 0:
                ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream();
                k kVar = this.f89311a;
                if (kVar != null) {
                    byteArrayOutputStream.write(kVar.g("DER"));
                }
                h hVar = this.b;
                if (hVar != null) {
                    byteArrayOutputStream.write(hVar.g("DER"));
                }
                n nVar = this.f89312c;
                if (nVar != null) {
                    byteArrayOutputStream.write(nVar.g("DER"));
                }
                byteArrayOutputStream.write(new v0(true, this.f89313d, this.f89314e, 0).g("DER"));
                byte[] byteArray = byteArrayOutputStream.toByteArray();
                dVar.t(32, 8, z);
                dVar.q(byteArray.length);
                dVar.m(byteArray, 0, byteArray.length);
                break;
            default:
                ByteArrayOutputStream byteArrayOutputStream2 = new ByteArrayOutputStream();
                k kVar2 = this.f89311a;
                if (kVar2 != null) {
                    byteArrayOutputStream2.write(kVar2.g("DL"));
                }
                h hVar2 = this.b;
                if (hVar2 != null) {
                    byteArrayOutputStream2.write(hVar2.g("DL"));
                }
                n nVar2 = this.f89312c;
                if (nVar2 != null) {
                    byteArrayOutputStream2.write(nVar2.g("DL"));
                }
                byteArrayOutputStream2.write(new v0(true, this.f89313d, this.f89314e, 1).g("DL"));
                byte[] byteArray2 = byteArrayOutputStream2.toByteArray();
                dVar.t(32, 8, z);
                dVar.q(byteArray2.length);
                dVar.m(byteArray2, 0, byteArray2.length);
                break;
        }
    }

    @Override // org.bouncycastle.asn1.n
    public final int j() {
        switch (this.f89315f) {
            case 0:
                break;
        }
        return getEncoded().length;
    }

    @Override // org.bouncycastle.asn1.n
    public final boolean m() {
        return true;
    }

    @Override // org.bouncycastle.asn1.n
    public n n() {
        switch (this.f89315f) {
            case 0:
                return this;
            default:
                k kVar = this.f89311a;
                h hVar = this.b;
                n nVar = this.f89312c;
                int i2 = this.f89313d;
                n nVar2 = this.f89314e;
                i0 i0Var = new i0();
                i0Var.f89311a = kVar;
                i0Var.b = hVar;
                i0Var.f89312c = nVar;
                if (i2 < 0 || i2 > 2) {
                    com.google.gson.internal.c.t(androidx.camera.camera2.internal.l.i(i2, "invalid encoding value: "));
                    return null;
                }
                i0Var.f89313d = i2;
                nVar2.getClass();
                i0Var.f89314e = nVar2;
                return i0Var;
        }
    }

    @Override // org.bouncycastle.asn1.n
    public final n o() {
        int i2 = this.f89315f;
        return this;
    }

    public /* synthetic */ i0() {
    }
}
