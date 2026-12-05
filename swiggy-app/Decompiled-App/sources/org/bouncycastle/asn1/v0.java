package org.bouncycastle.asn1;

import java.io.IOException;

/* JADX INFO: loaded from: classes8.dex */
public final class v0 extends r {

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final /* synthetic */ int f89447d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ v0(boolean z, int i2, c cVar, int i3) {
        super(z, i2, cVar);
        this.f89447d = i3;
    }

    @Override // org.bouncycastle.asn1.n
    public final void i(in.swiggy.dls.do_component_kit.offerwidget.v3.d dVar, boolean z) throws IOException {
        int i2 = this.f89447d;
        int i3 = this.f89384a;
        int i4 = 160;
        boolean z2 = this.b;
        c cVar = this.f89385c;
        switch (i2) {
            case 0:
                n nVarN = cVar.c().n();
                if (!z2 && !nVarN.m()) {
                    i4 = 128;
                }
                dVar.t(i4, i3, z);
                if (z2) {
                    dVar.q(nVarN.j());
                }
                nVarN.i(dVar.f(), z2);
                break;
            default:
                n nVarO = cVar.c().o();
                if (!z2 && !nVarO.m()) {
                    i4 = 128;
                }
                dVar.t(i4, i3, z);
                if (z2) {
                    dVar.q(nVarO.j());
                }
                dVar.h().s(nVarO, z2);
                break;
        }
    }

    @Override // org.bouncycastle.asn1.n
    public final int j() {
        int i2 = this.f89447d;
        int i3 = this.f89384a;
        boolean z = this.b;
        c cVar = this.f89385c;
        switch (i2) {
            case 0:
                int iJ = cVar.c().n().j();
                if (z) {
                    return j1.a(iJ) + j1.b(i3) + iJ;
                }
                return j1.b(i3) + (iJ - 1);
            default:
                int iJ2 = cVar.c().o().j();
                if (z) {
                    return j1.a(iJ2) + j1.b(i3) + iJ2;
                }
                return j1.b(i3) + (iJ2 - 1);
        }
    }

    @Override // org.bouncycastle.asn1.n
    public final boolean m() {
        int i2 = this.f89447d;
        c cVar = this.f89385c;
        boolean z = this.b;
        switch (i2) {
            case 0:
                return z || cVar.c().n().m();
            default:
                return z || cVar.c().o().m();
        }
    }

    @Override // org.bouncycastle.asn1.r, org.bouncycastle.asn1.n
    public n n() {
        switch (this.f89447d) {
            case 0:
                return this;
            default:
                return super.n();
        }
    }

    @Override // org.bouncycastle.asn1.r, org.bouncycastle.asn1.n
    public final n o() {
        int i2 = this.f89447d;
        return this;
    }
}
