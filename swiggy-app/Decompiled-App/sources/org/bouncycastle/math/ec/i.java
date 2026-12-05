package org.bouncycastle.math.ec;

/* JADX INFO: loaded from: classes8.dex */
public abstract class i extends m {
    @Override // org.bouncycastle.math.ec.m
    public m r(m mVar) {
        return a(mVar);
    }

    public m u() {
        int iF = f();
        if ((iF & 1) == 0) {
            defpackage.e.f("Half-trace only defined for odd m");
            return null;
        }
        int i2 = (iF + 1) >>> 1;
        int iNumberOfLeadingZeros = 31 - Integer.numberOfLeadingZeros(i2);
        m mVarA = this;
        int i3 = 1;
        while (iNumberOfLeadingZeros > 0) {
            mVarA = mVarA.q(i3 << 1).a(mVarA);
            iNumberOfLeadingZeros--;
            i3 = i2 >>> iNumberOfLeadingZeros;
            if ((i3 & 1) != 0) {
                mVarA = mVarA.q(2).a(this);
            }
        }
        return mVarA;
    }

    public boolean v() {
        return this instanceof org.bouncycastle.math.ec.custom.sec.z;
    }

    public int w() {
        int iF = f();
        int iNumberOfLeadingZeros = 31 - Integer.numberOfLeadingZeros(iF);
        m mVarA = this;
        int i2 = 1;
        while (iNumberOfLeadingZeros > 0) {
            mVarA = mVarA.q(i2).a(mVarA);
            iNumberOfLeadingZeros--;
            i2 = iF >>> iNumberOfLeadingZeros;
            if ((i2 & 1) != 0) {
                mVarA = mVarA.o().a(this);
            }
        }
        if (mVarA.i()) {
            return 0;
        }
        if (mVarA.h()) {
            return 1;
        }
        defpackage.e.f("Internal error in trace calculation");
        return 0;
    }
}
