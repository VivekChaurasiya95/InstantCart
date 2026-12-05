package org.bouncycastle.math.ec;

/* JADX INFO: loaded from: classes8.dex */
public final class c0 implements v {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ o f89564a;
    public final /* synthetic */ byte b;

    public c0(o oVar, byte b) {
        this.f89564a = oVar;
        this.b = b;
    }

    @Override // org.bouncycastle.math.ec.v
    public final w i(w wVar) {
        if (wVar instanceof d0) {
            return wVar;
        }
        d0 d0Var = new d0();
        d0Var.f89718a = null;
        byte[][] bArr = this.b == 0 ? y.f89782d : y.f89784f;
        int length = (bArr.length + 1) >>> 1;
        o[] oVarArr = new o[length];
        o oVar = this.f89564a;
        oVarArr[0] = oVar;
        int length2 = bArr.length;
        for (int i2 = 3; i2 < length2; i2 += 2) {
            int i3 = i2 >>> 1;
            byte[] bArr2 = bArr[i2];
            o oVarD = (o) oVar.f89751a.l();
            o oVar2 = (o) oVar.m();
            int i4 = 0;
            for (int length3 = bArr2.length - 1; length3 >= 0; length3--) {
                i4++;
                byte b = bArr2[length3];
                if (b != 0) {
                    oVarD = (o) oVarD.D(i4).a(b > 0 ? oVar : oVar2);
                    i4 = 0;
                }
            }
            if (i4 > 0) {
                oVarD = oVarD.D(i4);
            }
            oVarArr[i3] = oVarD;
        }
        h hVar = oVar.f89751a;
        hVar.getClass();
        hVar.o(oVarArr, 0, length, null);
        d0Var.f89718a = oVarArr;
        return d0Var;
    }
}
