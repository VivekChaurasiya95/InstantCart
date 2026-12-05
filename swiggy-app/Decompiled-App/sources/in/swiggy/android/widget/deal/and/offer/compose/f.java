package in.swiggy.android.widget.deal.and.offer.compose;

import androidx.compose.foundation.pager.a0;
import androidx.compose.runtime.i0;
import androidx.compose.runtime.w0;
import in.swiggy.android.widget.compose.kit.y;
import in.swiggy.android.widget.deal.and.offer.compose.kit.t;
import in.swiggy.android.widget.deal.and.offer.compose.kit.u;
import java.util.ArrayList;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;

/* JADX INFO: loaded from: classes8.dex */
public final /* synthetic */ class f implements kotlin.jvm.functions.d {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f70052a;
    public final /* synthetic */ ArrayList b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ y f70053c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final /* synthetic */ t f70054d;

    public /* synthetic */ f(ArrayList arrayList, y yVar, t tVar, int i2) {
        this.f70052a = i2;
        this.b = arrayList;
        this.f70053c = yVar;
        this.f70054d = tVar;
    }

    @Override // kotlin.jvm.functions.d
    public final Object invoke(Object obj, Object obj2, Object obj3, Object obj4) {
        int i2 = this.f70052a;
        w0 w0Var = androidx.compose.runtime.l.f6605a;
        a0 a0Var = (a0) obj;
        switch (i2) {
            case 0:
                final int iIntValue = ((Integer) obj2).intValue();
                int iIntValue2 = ((Integer) obj4).intValue();
                a0Var.getClass();
                final ArrayList arrayList = this.b;
                u uVar = (u) arrayList.get(iIntValue);
                i0 i0Var = (i0) ((androidx.compose.runtime.m) obj3);
                final y yVar = this.f70053c;
                boolean zG = i0Var.g(yVar);
                final t tVar = this.f70054d;
                boolean zI = ((((iIntValue2 & 112) ^ 48) > 32 && i0Var.e(iIntValue)) || (iIntValue2 & 48) == 32) | zG | i0Var.i(tVar) | i0Var.i(arrayList);
                Object objU = i0Var.U();
                if (zI || objU == w0Var) {
                    final int i3 = 0;
                    Function0 function0 = new Function0() { // from class: in.swiggy.android.widget.deal.and.offer.compose.m
                        @Override // kotlin.jvm.functions.Function0
                        public final Object invoke() {
                            int i4 = i3;
                            int i5 = iIntValue;
                            ArrayList arrayList2 = arrayList;
                            t tVar2 = tVar;
                            y yVar2 = yVar;
                            switch (i4) {
                                case 0:
                                    yVar2.f69998a.invoke(new in.swiggy.android.widget.deal.and.offer.compose.kit.j(tVar2.f70155a, ((u) arrayList2.get(i5)).f70158a));
                                    break;
                                default:
                                    yVar2.f69998a.invoke(new in.swiggy.android.widget.deal.and.offer.compose.kit.j(tVar2.f70155a, ((u) arrayList2.get(i5)).f70158a));
                                    break;
                            }
                            return Unit.f87273a;
                        }
                    };
                    i0Var.t0(function0);
                    objU = function0;
                }
                r.s(uVar, (Function0) objU, i0Var, 8);
                break;
            default:
                final int iIntValue3 = ((Integer) obj2).intValue();
                int iIntValue4 = ((Integer) obj4).intValue();
                a0Var.getClass();
                final ArrayList arrayList2 = this.b;
                u uVar2 = (u) arrayList2.get(iIntValue3);
                i0 i0Var2 = (i0) ((androidx.compose.runtime.m) obj3);
                final y yVar2 = this.f70053c;
                boolean zG2 = i0Var2.g(yVar2);
                final t tVar2 = this.f70054d;
                boolean zI2 = i0Var2.i(tVar2) | zG2 | i0Var2.i(arrayList2) | ((((iIntValue4 & 112) ^ 48) > 32 && i0Var2.e(iIntValue3)) || (iIntValue4 & 48) == 32);
                Object objU2 = i0Var2.U();
                if (zI2 || objU2 == w0Var) {
                    final int i4 = 1;
                    Function0 function1 = new Function0() { // from class: in.swiggy.android.widget.deal.and.offer.compose.m
                        @Override // kotlin.jvm.functions.Function0
                        public final Object invoke() {
                            int i5 = i4;
                            int i6 = iIntValue3;
                            ArrayList arrayList3 = arrayList2;
                            t tVar3 = tVar2;
                            y yVar3 = yVar2;
                            switch (i5) {
                                case 0:
                                    yVar3.f69998a.invoke(new in.swiggy.android.widget.deal.and.offer.compose.kit.j(tVar3.f70155a, ((u) arrayList3.get(i6)).f70158a));
                                    break;
                                default:
                                    yVar3.f69998a.invoke(new in.swiggy.android.widget.deal.and.offer.compose.kit.j(tVar3.f70155a, ((u) arrayList3.get(i6)).f70158a));
                                    break;
                            }
                            return Unit.f87273a;
                        }
                    };
                    i0Var2.t0(function1);
                    objU2 = function1;
                }
                r.n(uVar2, (Function0) objU2, i0Var2, 8);
                break;
        }
        return Unit.f87273a;
    }
}
