package androidx.compose.material;

import kotlin.Pair;
import kotlin.jvm.functions.Function0;

/* JADX INFO: loaded from: classes3.dex */
public final /* synthetic */ class m implements Function0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f5742a;
    public final /* synthetic */ q b;

    public /* synthetic */ m(q qVar, int i2) {
        this.f5742a = i2;
        this.b = qVar;
    }

    /* JADX WARN: Code duplicated, block: B:19:0x0062  */
    @Override // kotlin.jvm.functions.Function0
    public final Object invoke() {
        int i2 = this.f5742a;
        float f2 = in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO;
        q qVar = this.b;
        switch (i2) {
            case 0:
                Object value = ((androidx.compose.runtime.w2) qVar.f5866l).getValue();
                if (value != null) {
                    return value;
                }
                float fI = qVar.f5864j.i();
                boolean zIsNaN = Float.isNaN(fI);
                androidx.compose.runtime.h1 h1Var = qVar.f5861g;
                return !zIsNaN ? qVar.c(fI, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, ((androidx.compose.runtime.w2) h1Var).getValue()) : ((androidx.compose.runtime.w2) h1Var).getValue();
            case 1:
                Object value2 = ((androidx.compose.runtime.w2) qVar.f5866l).getValue();
                if (value2 != null) {
                    return value2;
                }
                float fI2 = qVar.f5864j.i();
                boolean zIsNaN2 = Float.isNaN(fI2);
                androidx.compose.runtime.h1 h1Var2 = qVar.f5861g;
                if (zIsNaN2) {
                    return ((androidx.compose.runtime.w2) h1Var2).getValue();
                }
                Object value3 = ((androidx.compose.runtime.w2) h1Var2).getValue();
                p1 p1VarD = qVar.d();
                float fD = p1VarD.d(value3);
                if (fD != fI2 && !Float.isNaN(fD)) {
                    if (fD < fI2) {
                        Object objB = p1VarD.b(fI2, true);
                        if (objB != null) {
                            return objB;
                        }
                    } else {
                        Object objB2 = p1VarD.b(fI2, false);
                        if (objB2 != null) {
                            return objB2;
                        }
                    }
                }
                return value3;
            case 2:
                float fD2 = qVar.d().d(((androidx.compose.runtime.w2) qVar.f5861g).getValue());
                float fD3 = qVar.d().d(qVar.f5863i.getValue()) - fD2;
                float fAbs = Math.abs(fD3);
                if (Float.isNaN(fAbs) || fAbs <= 1.0E-6f) {
                    f2 = 1.0f;
                } else {
                    float f3 = (qVar.f() - fD2) / fD3;
                    if (f3 >= 1.0E-6f) {
                        if (f3 > 0.999999f) {
                            f2 = 1.0f;
                        } else {
                            f2 = f3;
                        }
                    }
                }
                return Float.valueOf(f2);
            case 3:
                return qVar.d();
            default:
                return new Pair(qVar.d(), qVar.f5862h.getValue());
        }
    }
}
