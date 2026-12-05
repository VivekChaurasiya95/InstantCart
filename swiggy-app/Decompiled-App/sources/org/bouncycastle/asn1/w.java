package org.bouncycastle.asn1;

import java.util.Enumeration;

/* JADX INFO: loaded from: classes8.dex */
public final class w implements Enumeration {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f89448a;
    public int b = 0;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ x f89449c;

    public /* synthetic */ w(x xVar, int i2) {
        this.f89448a = i2;
        this.f89449c = xVar;
    }

    @Override // java.util.Enumeration
    public final boolean hasMoreElements() {
        int i2 = this.f89448a;
        x xVar = this.f89449c;
        switch (i2) {
            case 0:
                return this.b < xVar.f89324a.length;
            default:
                return this.b < xVar.f89451c.length;
        }
    }

    @Override // java.util.Enumeration
    public final Object nextElement() {
        int i2 = this.f89448a;
        x xVar = this.f89449c;
        switch (i2) {
            case 0:
                int i3 = this.b;
                byte[] bArr = xVar.f89324a;
                if (i3 >= bArr.length) {
                    retrofit2.b.a();
                    return null;
                }
                int iMin = Math.min(bArr.length - i3, xVar.b);
                byte[] bArr2 = new byte[iMin];
                System.arraycopy(bArr, this.b, bArr2, 0, iMin);
                this.b += iMin;
                return new p0(bArr2);
            default:
                int i4 = this.b;
                l[] lVarArr = xVar.f89451c;
                if (i4 < lVarArr.length) {
                    this.b = i4 + 1;
                    return lVarArr[i4];
                }
                retrofit2.b.a();
                return null;
        }
    }
}
