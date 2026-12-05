package in.swiggy.android.widget.grid.dish.first.compose.factory;

import kotlin.Unit;
import kotlin.jvm.functions.Function2;

/* JADX INFO: loaded from: classes8.dex */
public final /* synthetic */ class f implements Function2 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f71947a;
    public final /* synthetic */ in.swiggy.android.widget.compose.kit.o b;

    public /* synthetic */ f(in.swiggy.android.widget.compose.kit.o oVar, int i2) {
        this.f71947a = i2;
        this.b = oVar;
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        boolean z;
        int i2 = this.f71947a;
        in.swiggy.android.widget.compose.kit.o oVar = this.b;
        switch (i2) {
            case 0:
                h hVar = (h) oVar;
                Integer num = (Integer) obj;
                int iIntValue = num.intValue();
                Integer num2 = (Integer) obj2;
                int iIntValue2 = num2.intValue();
                boolean z2 = iIntValue > 0 && iIntValue2 <= 0;
                boolean z3 = hVar.t;
                z = z3 && hVar.u && iIntValue2 > iIntValue;
                if (z3 || z2) {
                    hVar.t = false;
                    hVar.u = false;
                    if (z) {
                        hVar.f71958i.invoke(in.swiggy.android.widget.multisizemxn.item.n.N(hVar.f71959j, iIntValue, iIntValue2));
                    } else {
                        hVar.n.invoke(num, num2);
                    }
                }
                break;
            case 1:
                p pVar = (p) oVar;
                Integer num3 = (Integer) obj;
                int iIntValue3 = num3.intValue();
                Integer num4 = (Integer) obj2;
                int iIntValue4 = num4.intValue();
                boolean z4 = iIntValue3 > 0 && iIntValue4 <= 0;
                boolean z5 = pVar.f72010k;
                z = z5 && pVar.f72011l && iIntValue4 > iIntValue3;
                if (z5 || z4) {
                    pVar.f72010k = false;
                    pVar.f72011l = false;
                    if (z) {
                        pVar.f72005f.invoke(in.swiggy.android.widget.multisizemxn.item.n.N(pVar.f72006g, iIntValue3, iIntValue4));
                    } else {
                        pVar.f72007h.invoke(num3, num4);
                    }
                }
                break;
            case 2:
                r rVar = (r) oVar;
                Integer num5 = (Integer) obj;
                int iIntValue5 = num5.intValue();
                Integer num6 = (Integer) obj2;
                int iIntValue6 = num6.intValue();
                boolean z6 = iIntValue5 > 0 && iIntValue6 <= 0;
                boolean z7 = rVar.f72025m;
                z = z7 && rVar.n && iIntValue6 > iIntValue5;
                if (z7 || z6) {
                    rVar.f72025m = false;
                    rVar.n = false;
                    if (z) {
                        rVar.f72018f.invoke(in.swiggy.android.widget.multisizemxn.item.n.N(rVar.f72019g, iIntValue5, iIntValue6));
                    } else {
                        rVar.f72020h.invoke(num5, num6);
                    }
                }
                break;
            case 3:
                w wVar = (w) oVar;
                Integer num7 = (Integer) obj;
                int iIntValue7 = num7.intValue();
                Integer num8 = (Integer) obj2;
                int iIntValue8 = num8.intValue();
                boolean z8 = iIntValue7 > 0 && iIntValue8 <= 0;
                boolean z9 = wVar.t;
                z = z9 && wVar.u && iIntValue8 > iIntValue7;
                if (z9 || z8) {
                    wVar.t = false;
                    wVar.u = false;
                    if (z) {
                        wVar.f72048i.invoke(in.swiggy.android.widget.multisizemxn.item.n.N(wVar.f72049j, iIntValue7, iIntValue8));
                    } else {
                        wVar.f72050k.invoke(num7, num8);
                    }
                }
                break;
            default:
                j0 j0Var = (j0) oVar;
                Integer num9 = (Integer) obj;
                int iIntValue9 = num9.intValue();
                Integer num10 = (Integer) obj2;
                int iIntValue10 = num10.intValue();
                boolean z10 = iIntValue9 > 0 && iIntValue10 <= 0;
                boolean z11 = j0Var.u;
                z = z11 && j0Var.v && iIntValue10 > iIntValue9;
                if (z11 || z10) {
                    j0Var.u = false;
                    j0Var.v = false;
                    if (z) {
                        j0Var.f71994l.invoke(in.swiggy.android.widget.multisizemxn.item.n.N(j0Var.f71995m, iIntValue9, iIntValue10));
                    } else {
                        j0Var.q.invoke(num9, num10);
                    }
                }
                break;
        }
        return Unit.f87273a;
    }
}
