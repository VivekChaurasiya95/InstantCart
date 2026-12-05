package org.bouncycastle.asn1;

import java.io.IOException;

/* JADX INFO: loaded from: classes8.dex */
public final class t0 extends q {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ int f89414c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public int f89415d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public t0(int i2, boolean z, c[] cVarArr) {
        super(z, cVarArr);
        this.f89414c = i2;
        switch (i2) {
            case 1:
                super(z, cVarArr);
                this.f89415d = -1;
                break;
            default:
                break;
        }
    }

    @Override // org.bouncycastle.asn1.n
    public final void i(in.swiggy.dls.do_component_kit.offerwidget.v3.d dVar, boolean z) throws IOException {
        int i2 = this.f89414c;
        int i3 = 0;
        c[] cVarArr = this.f89382a;
        switch (i2) {
            case 0:
                if (z) {
                    dVar.l(49);
                }
                q0 q0VarF = dVar.f();
                int length = cVarArr.length;
                if (this.f89415d >= 0 || length > 16) {
                    dVar.q(r());
                    while (i3 < length) {
                        cVarArr[i3].c().n().i(q0VarF, true);
                        i3++;
                    }
                } else {
                    n[] nVarArr = new n[length];
                    int iJ = 0;
                    for (int i4 = 0; i4 < length; i4++) {
                        n nVarN = cVarArr[i4].c().n();
                        nVarArr[i4] = nVarN;
                        iJ += nVarN.j();
                    }
                    this.f89415d = iJ;
                    dVar.q(iJ);
                    while (i3 < length) {
                        nVarArr[i3].i(q0VarF, true);
                        i3++;
                    }
                }
                break;
            default:
                if (z) {
                    dVar.l(49);
                }
                in.swiggy.dls.do_component_kit.offerwidget.v3.d dVarH = dVar.h();
                int length2 = cVarArr.length;
                if (this.f89415d >= 0 || length2 > 16) {
                    dVar.q(s());
                    while (i3 < length2) {
                        dVarH.s(cVarArr[i3].c(), true);
                        i3++;
                    }
                } else {
                    n[] nVarArr2 = new n[length2];
                    int iJ2 = 0;
                    for (int i5 = 0; i5 < length2; i5++) {
                        n nVarO = cVarArr[i5].c().o();
                        nVarArr2[i5] = nVarO;
                        iJ2 += nVarO.j();
                    }
                    this.f89415d = iJ2;
                    dVar.q(iJ2);
                    while (i3 < length2) {
                        dVarH.s(nVarArr2[i3], true);
                        i3++;
                    }
                }
                break;
        }
    }

    @Override // org.bouncycastle.asn1.n
    public final int j() {
        int iR;
        int iA;
        switch (this.f89414c) {
            case 0:
                iR = r();
                iA = j1.a(iR);
                break;
            default:
                iR = s();
                iA = j1.a(iR);
                break;
        }
        return iA + 1 + iR;
    }

    @Override // org.bouncycastle.asn1.q, org.bouncycastle.asn1.n
    public n n() {
        switch (this.f89414c) {
            case 0:
                return this.b ? this : super.n();
            default:
                return super.n();
        }
    }

    @Override // org.bouncycastle.asn1.q, org.bouncycastle.asn1.n
    public final n o() {
        int i2 = this.f89414c;
        return this;
    }

    public int r() {
        if (this.f89415d < 0) {
            int iJ = 0;
            for (c cVar : this.f89382a) {
                iJ += cVar.c().n().j();
            }
            this.f89415d = iJ;
        }
        return this.f89415d;
    }

    public int s() {
        if (this.f89415d < 0) {
            int iJ = 0;
            for (c cVar : this.f89382a) {
                iJ += cVar.c().o().j();
            }
            this.f89415d = iJ;
        }
        return this.f89415d;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ t0(d dVar) {
        super(dVar);
        this.f89414c = 1;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ t0(n nVar) {
        super(nVar);
        this.f89414c = 1;
    }
}
