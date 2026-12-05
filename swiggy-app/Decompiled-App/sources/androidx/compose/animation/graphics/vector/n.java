package androidx.compose.animation.graphics.vector;

import androidx.compose.animation.core.b0;
import androidx.compose.animation.core.l0;
import androidx.compose.animation.core.l1;
import androidx.compose.animation.core.m0;
import androidx.compose.runtime.i0;
import in.swiggy.android.widget.compose.kit.d2;
import in.swiggy.android.widget.compose.kit.h0;
import java.util.ArrayList;
import java.util.Map;
import kotlin.Pair;

/* JADX INFO: loaded from: classes3.dex */
public final /* synthetic */ class n implements kotlin.jvm.functions.c {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f2769a = 1;
    public final /* synthetic */ int b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ Object f2770c;

    public /* synthetic */ n(int i2, Map map) {
        this.b = i2;
        this.f2770c = map;
    }

    @Override // kotlin.jvm.functions.c
    public final Object invoke(Object obj, Object obj2, Object obj3) {
        l1 l1Var;
        ArrayList arrayList;
        m0 m0Var;
        int i2 = this.f2769a;
        Object obj4 = this.f2770c;
        int i3 = this.b;
        switch (i2) {
            case 0:
                l1 l1Var2 = (l1) obj;
                ((Integer) obj3).getClass();
                i0 i0Var = (i0) ((androidx.compose.runtime.m) obj2);
                i0Var.j0(431650961);
                ArrayList arrayList2 = ((o) obj4).f2771a;
                ArrayList arrayList3 = new ArrayList(arrayList2.size());
                int size = arrayList2.size();
                int i4 = 0;
                while (i4 < size) {
                    y yVar = (y) arrayList2.get(i4);
                    Integer numValueOf = Integer.valueOf(yVar.f2789a);
                    int i5 = yVar.b;
                    p pVar = yVar.f2792e;
                    if (pVar instanceof t) {
                        l0 l0Var = new l0();
                        l0Var.f2591a = i5;
                        ArrayList arrayList4 = ((t) pVar).b;
                        int size2 = arrayList4.size();
                        int i6 = 0;
                        while (i6 < size2) {
                            k kVar = (k) arrayList4.get(i6);
                            l0Var.a((int) (kVar.f2762a * i5), kVar.b).b = kVar.f2763c;
                            i6++;
                            l1Var2 = l1Var2;
                            arrayList2 = arrayList2;
                        }
                        l1Var = l1Var2;
                        arrayList = arrayList2;
                        m0Var = new m0(l0Var);
                    } else {
                        l1Var = l1Var2;
                        arrayList = arrayList2;
                        if (!(pVar instanceof s)) {
                            throw new RuntimeException("Unexpected value type: " + pVar);
                        }
                        l0 l0Var2 = new l0();
                        l0Var2.f2591a = i5;
                        ArrayList arrayList5 = ((s) pVar).b;
                        int size3 = arrayList5.size();
                        int i7 = 0;
                        while (i7 < size3) {
                            k kVar2 = (k) arrayList5.get(i7);
                            l0Var2.a((int) (i5 * kVar2.f2762a), kVar2.b).b = kVar2.f2763c;
                            i7++;
                            arrayList5 = arrayList5;
                        }
                        m0Var = new m0(l0Var2);
                    }
                    m0 m0Var2 = m0Var;
                    int i8 = yVar.f2790c;
                    Object objF = m0Var2;
                    if (i8 != 0) {
                        objF = androidx.compose.animation.core.c.f(i8 == -1 ? Integer.MAX_VALUE : i8 + 1, m0Var2, yVar.f2791d, 0L, 8);
                    }
                    arrayList3.add(new Pair(numValueOf, objF));
                    i4++;
                    l1Var2 = l1Var;
                    arrayList2 = arrayList;
                }
                l1 l1Var3 = l1Var2;
                b0 iVar = new i(arrayList3);
                if (!((Boolean) l1Var3.a()).booleanValue()) {
                    iVar = new w(iVar, i3);
                }
                i0Var.s(false);
                return iVar;
            default:
                Map map = (Map) obj4;
                ((Integer) obj2).getClass();
                h0 h0Var = (h0) obj3;
                ((androidx.compose.foundation.lazy.grid.v) obj).getClass();
                h0Var.getClass();
                String str = h0Var.f69895h;
                if (i3 == 1) {
                    i3 = 1;
                } else {
                    map.get(new d2(str));
                }
                return new androidx.compose.foundation.lazy.grid.b(androidx.compose.foundation.lazy.grid.n.a(i3));
        }
    }

    public /* synthetic */ n(o oVar, int i2) {
        this.f2770c = oVar;
        this.b = i2;
    }
}
