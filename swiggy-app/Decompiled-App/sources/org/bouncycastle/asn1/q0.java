package org.bouncycastle.asn1;

import java.io.ByteArrayOutputStream;

/* JADX INFO: loaded from: classes8.dex */
public final class q0 extends in.swiggy.dls.do_component_kit.offerwidget.v3.d {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ int f89383c;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ q0(ByteArrayOutputStream byteArrayOutputStream, int i2) {
        super(byteArrayOutputStream, 6);
        this.f89383c = i2;
    }

    @Override // in.swiggy.dls.do_component_kit.offerwidget.v3.d
    public q0 f() {
        switch (this.f89383c) {
            case 0:
                return this;
            default:
                return super.f();
        }
    }

    @Override // in.swiggy.dls.do_component_kit.offerwidget.v3.d
    public final in.swiggy.dls.do_component_kit.offerwidget.v3.d h() {
        int i2 = this.f89383c;
        return this;
    }

    @Override // in.swiggy.dls.do_component_kit.offerwidget.v3.d
    public final void s(n nVar, boolean z) {
        switch (this.f89383c) {
            case 0:
                nVar.n().i(this, z);
                break;
            default:
                nVar.o().i(this, z);
                break;
        }
    }
}
