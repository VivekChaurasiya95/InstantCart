package androidx.compose.ui.graphics.colorspace;

import androidx.compose.ui.graphics.a0;

/* JADX INFO: loaded from: classes.dex */
public class f {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final b f7045a;
    public final b b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final b f7046c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final float[] f7047d;

    /* JADX WARN: Code duplicated, block: B:28:0x006c  */
    /* JADX WARN: Illegal instructions before constructor call */
    public f(b bVar, b bVar2, int i2) {
        float[] fArr;
        b bVarC = i.a(bVar.b, 12884901888L) ? com.facebook.appevents.f.c(bVar) : bVar;
        b bVarC2 = i.a(bVar2.b, 12884901888L) ? com.facebook.appevents.f.c(bVar2) : bVar2;
        if (i2 == 3) {
            boolean zA = i.a(bVar.b, 12884901888L);
            boolean zA2 = i.a(bVar2.b, 12884901888L);
            if (!(zA && zA2) && (zA || zA2)) {
                q qVar = ((o) (zA ? bVar : bVar2)).f7061d;
                float[] fArrA = i.f7052e;
                float[] fArrA2 = zA ? qVar.a() : fArrA;
                fArrA = zA2 ? qVar.a() : fArrA;
                fArr = new float[]{fArrA2[0] / fArrA[0], fArrA2[1] / fArrA[1], fArrA2[2] / fArrA[2]};
            } else {
                fArr = null;
            }
        } else {
            fArr = null;
        }
        this(bVar2, bVarC, bVarC2, fArr);
    }

    public long a(long j2) {
        float fI = a0.i(j2);
        float fH = a0.h(j2);
        float f2 = a0.f(j2);
        float fE = a0.e(j2);
        b bVar = this.b;
        long jD = bVar.d(fI, fH, f2);
        float fIntBitsToFloat = Float.intBitsToFloat((int) (jD >> 32));
        float fIntBitsToFloat2 = Float.intBitsToFloat((int) (jD & 4294967295L));
        float fE2 = bVar.e(fI, fH, f2);
        float[] fArr = this.f7047d;
        if (fArr != null) {
            fIntBitsToFloat *= fArr[0];
            fIntBitsToFloat2 *= fArr[1];
            fE2 *= fArr[2];
        }
        float f3 = fIntBitsToFloat;
        float f4 = fIntBitsToFloat2;
        return this.f7046c.f(f3, f4, fE2, fE, this.f7045a);
    }

    public f(b bVar, b bVar2, b bVar3, float[] fArr) {
        this.f7045a = bVar;
        this.b = bVar2;
        this.f7046c = bVar3;
        this.f7047d = fArr;
    }
}
