package androidx.vectordrawable.graphics.drawable;

/* JADX INFO: loaded from: classes3.dex */
public abstract class l extends k {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public androidx.core.graphics.e[] f12185a;
    public String b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public int f12186c;

    public l(l lVar) {
        this.f12185a = null;
        this.f12186c = 0;
        this.b = lVar.b;
        androidx.core.graphics.e[] eVarArr = lVar.f12185a;
        androidx.core.graphics.e[] eVarArr2 = new androidx.core.graphics.e[eVarArr.length];
        for (int i2 = 0; i2 < eVarArr.length; i2++) {
            eVarArr2[i2] = new androidx.core.graphics.e(eVarArr[i2]);
        }
        this.f12185a = eVarArr2;
    }

    public androidx.core.graphics.e[] getPathData() {
        return this.f12185a;
    }

    public String getPathName() {
        return this.b;
    }

    public void setPathData(androidx.core.graphics.e[] eVarArr) {
        androidx.core.graphics.e[] eVarArr2 = this.f12185a;
        if (eVarArr2 != null && eVarArr != null && eVarArr2.length == eVarArr.length) {
            int i2 = 0;
            while (true) {
                if (i2 >= eVarArr2.length) {
                    androidx.core.graphics.e[] eVarArr3 = this.f12185a;
                    for (int i3 = 0; i3 < eVarArr.length; i3++) {
                        eVarArr3[i3].f9776a = eVarArr[i3].f9776a;
                        int i4 = 0;
                        while (true) {
                            float[] fArr = eVarArr[i3].b;
                            if (i4 < fArr.length) {
                                eVarArr3[i3].b[i4] = fArr[i4];
                                i4++;
                            }
                        }
                    }
                    return;
                }
                androidx.core.graphics.e eVar = eVarArr2[i2];
                char c2 = eVar.f9776a;
                androidx.core.graphics.e eVar2 = eVarArr[i2];
                if (c2 != eVar2.f9776a || eVar.b.length != eVar2.b.length) {
                    break;
                } else {
                    i2++;
                }
            }
        }
        androidx.core.graphics.e[] eVarArr4 = new androidx.core.graphics.e[eVarArr.length];
        for (int i5 = 0; i5 < eVarArr.length; i5++) {
            eVarArr4[i5] = new androidx.core.graphics.e(eVarArr[i5]);
        }
        this.f12185a = eVarArr4;
    }

    public l() {
        this.f12185a = null;
        this.f12186c = 0;
    }
}
