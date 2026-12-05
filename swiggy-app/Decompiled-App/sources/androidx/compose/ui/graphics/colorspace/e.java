package androidx.compose.ui.graphics.colorspace;

import androidx.compose.ui.graphics.a0;
import androidx.compose.ui.graphics.i0;

/* JADX INFO: loaded from: classes3.dex */
public final class e extends f {

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final o f7042e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final o f7043f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final float[] f7044g;

    public e(o oVar, o oVar2) {
        float[] fArrI;
        super(oVar2, oVar, oVar2, null);
        this.f7042e = oVar;
        this.f7043f = oVar2;
        float[] fArr = a.b.f7027a;
        q qVar = oVar.f7061d;
        float[] fArr2 = oVar.f7066i;
        q qVar2 = oVar2.f7061d;
        float[] fArr3 = oVar2.f7067j;
        if (com.facebook.appevents.f.g(qVar, qVar2)) {
            fArrI = com.facebook.appevents.f.I(fArr3, fArr2);
        } else {
            float[] fArrA = qVar.a();
            float[] fArrA2 = qVar2.a();
            q qVar3 = i.b;
            fArrI = com.facebook.appevents.f.I(com.facebook.appevents.f.g(qVar2, qVar3) ? fArr3 : com.facebook.appevents.f.G(com.facebook.appevents.f.I(com.facebook.appevents.f.f(fArr, fArrA2, new float[]{0.964212f, 1.0f, 0.825188f}), oVar2.f7066i)), com.facebook.appevents.f.g(qVar, qVar3) ? fArr2 : com.facebook.appevents.f.I(com.facebook.appevents.f.f(fArr, fArrA, new float[]{0.964212f, 1.0f, 0.825188f}), fArr2));
        }
        this.f7044g = fArrI;
    }

    @Override // androidx.compose.ui.graphics.colorspace.f
    public final long a(long j2) {
        float fI = a0.i(j2);
        float fH = a0.h(j2);
        float f2 = a0.f(j2);
        float fE = a0.e(j2);
        l lVar = this.f7042e.p;
        float fA = (float) lVar.a(fI);
        float fA2 = (float) lVar.a(fH);
        float fA3 = (float) lVar.a(f2);
        float[] fArr = this.f7044g;
        float f3 = (fArr[6] * fA3) + (fArr[3] * fA2) + (fArr[0] * fA);
        float f4 = (fArr[7] * fA3) + (fArr[4] * fA2) + (fArr[1] * fA);
        float f5 = (fArr[8] * fA3) + (fArr[5] * fA2) + (fArr[2] * fA);
        o oVar = this.f7043f;
        float fA4 = (float) oVar.f7070m.a(f3);
        l lVar2 = oVar.f7070m;
        return i0.a(fA4, (float) lVar2.a(f4), (float) lVar2.a(f5), fE, oVar);
    }
}
