package androidx.navigation3.runtime;

import androidx.collection.q0;
import androidx.compose.foundation.layout.a0;
import androidx.compose.foundation.layout.n2;
import androidx.compose.foundation.layout.y;
import androidx.compose.foundation.layout.z;
import androidx.compose.material.r0;
import androidx.compose.material.x4;
import androidx.compose.runtime.h1;
import androidx.compose.runtime.i0;
import androidx.compose.runtime.j;
import androidx.compose.runtime.l;
import androidx.compose.runtime.m;
import androidx.compose.runtime.y2;
import androidx.compose.ui.n;
import androidx.compose.ui.platform.i1;
import androidx.compose.ui.q;
import androidx.compose.ui.text.input.h0;
import in.swiggy.android.widget.grid.dish.first.compose.e0;
import in.swiggy.android.widget.menu.combo.item.compose.kit.k;
import java.util.ArrayList;
import java.util.List;
import java.util.ListIterator;
import java.util.RandomAccess;
import java.util.Set;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;

/* JADX INFO: loaded from: classes3.dex */
public final /* synthetic */ class a implements kotlin.jvm.functions.c {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f11114a;
    public final /* synthetic */ Object b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ Object f11115c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final /* synthetic */ Object f11116d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final /* synthetic */ Object f11117e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final /* synthetic */ Object f11118f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final /* synthetic */ Object f11119g;

    public /* synthetic */ a(Set set, Object obj, Set set2, h1 h1Var, List list, g gVar) {
        this.f11114a = 0;
        this.b = set;
        this.f11116d = obj;
        this.f11115c = set2;
        this.f11117e = h1Var;
        this.f11118f = list;
        this.f11119g = gVar;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r2v13, types: [java.util.List] */
    /* JADX WARN: Type inference failed for: r2v14, types: [java.util.List] */
    /* JADX WARN: Type inference failed for: r2v21, types: [java.util.ArrayList] */
    @Override // kotlin.jvm.functions.c
    public final Object invoke(Object obj, Object obj2, Object obj3) {
        ?? O;
        in.swiggy.android.widget.menu.combo.item.compose.g gVar;
        int iFloatValue;
        int i2 = this.f11114a;
        Object obj4 = this.f11116d;
        Object obj5 = this.f11119g;
        Object obj6 = this.f11118f;
        Object obj7 = this.f11117e;
        Object obj8 = this.f11115c;
        Object obj9 = this.b;
        int i3 = 1;
        switch (i2) {
            case 0:
                Set set = (Set) obj9;
                Set set2 = (Set) obj8;
                h1 h1Var = (h1) obj7;
                List list = (List) obj6;
                g gVar2 = (g) obj5;
                m mVar = (m) obj2;
                int iIntValue = ((Integer) obj3).intValue();
                i0 i0Var = (i0) mVar;
                if (i0Var.Z(iIntValue & 1, (iIntValue & 17) != 16)) {
                    boolean zI = i0Var.i(set);
                    Object obj10 = this.f11116d;
                    boolean zI2 = i0Var.i(obj10) | zI | i0Var.i(set2) | i0Var.g(h1Var);
                    Object objU = i0Var.U();
                    if (zI2 || objU == l.f6605a) {
                        androidx.compose.animation.core.a aVar = new androidx.compose.animation.core.a(set, obj10, set2, h1Var, 3);
                        i0Var.t0(aVar);
                        objU = aVar;
                    }
                    j.e(obj10, (Function1) objU, i0Var);
                    i0Var.j0(358947325);
                    if (list instanceof RandomAccess) {
                        q0 q0Var = new q0(list.size());
                        O = new ArrayList(list.size());
                        int size = list.size();
                        for (int i4 = 0; i4 < size; i4++) {
                            Object obj11 = list.get(i4);
                            if (q0Var.a(obj11)) {
                                O.add(obj11);
                            }
                        }
                    } else {
                        O = CollectionsKt.O(list);
                    }
                    if (!O.isEmpty()) {
                        ListIterator listIterator = O.listIterator(O.size());
                        while (listIterator.hasPrevious()) {
                            gVar2 = new g(gVar2, androidx.compose.runtime.internal.g.d(-330823412, new androidx.compose.foundation.contextmenu.i(i3, (h) listIterator.previous(), gVar2), i0Var));
                        }
                    }
                    i0Var.s(false);
                    gVar2.a(i0Var, 0);
                } else {
                    i0Var.c0();
                }
                break;
            case 1:
                k kVar = (k) obj9;
                Function0 function0 = (Function0) obj8;
                Function0 function1 = (Function0) obj4;
                Function0 function2 = (Function0) obj7;
                Function0 function3 = (Function0) obj6;
                Function0 function4 = (Function0) obj5;
                y yVar = (y) obj;
                m mVar2 = (m) obj2;
                int iIntValue2 = ((Integer) obj3).intValue();
                yVar.getClass();
                if ((iIntValue2 & 6) == 0) {
                    iIntValue2 |= ((i0) mVar2).g(yVar) ? 4 : 2;
                }
                i0 i0Var2 = (i0) mVar2;
                if (i0Var2.Z(iIntValue2 & 1, (iIntValue2 & 19) != 18)) {
                    float fD = yVar.d();
                    i0Var2.j0(451099401);
                    androidx.compose.ui.unit.d dVar = (androidx.compose.ui.unit.d) i0Var2.k(i1.f8066h);
                    Float f2 = kVar.o;
                    Float f3 = kVar.p;
                    if (f2 == null || f3 == null) {
                        gVar = new in.swiggy.android.widget.menu.combo.item.compose.g(kVar.f75021m, dVar.n0(kVar.f75019k), dVar.n0(kVar.f75020l), kVar.n);
                        i0Var2.s(false);
                    } else {
                        int iS = dVar.S(fD);
                        int iS2 = dVar.S(32.0f);
                        if (kVar.q) {
                            if (980 <= iS && iS < 1001) {
                                iS = 1000;
                            }
                            iFloatValue = iS - iS2;
                        } else {
                            iFloatValue = (int) (f2.floatValue() * (iS - iS2));
                        }
                        if (iFloatValue < 0) {
                            iFloatValue = 0;
                        }
                        int iFloatValue2 = (int) (f3.floatValue() * iFloatValue);
                        if (iFloatValue2 < 0) {
                            iFloatValue2 = 0;
                        }
                        gVar = new in.swiggy.android.widget.menu.combo.item.compose.g(iFloatValue, dVar.n0(iFloatValue), dVar.n0(iFloatValue2), iFloatValue2);
                        i0Var2.s(false);
                    }
                    in.swiggy.android.widget.menu.combo.item.compose.g gVar3 = gVar;
                    q qVarE = n2.e(n.b, 1.0f);
                    a0 a0VarA = z.a(androidx.compose.foundation.layout.k.f3587c, androidx.compose.ui.b.f6890m, i0Var2, 0);
                    int iHashCode = Long.hashCode(i0Var2.T);
                    androidx.compose.runtime.internal.k kVarM = i0Var2.m();
                    q qVarD = androidx.compose.ui.j.d(i0Var2, qVarE);
                    androidx.compose.ui.node.g.N0.getClass();
                    Function0 function5 = androidx.compose.ui.node.f.b;
                    i0Var2.n0();
                    if (i0Var2.S) {
                        i0Var2.l(function5);
                    } else {
                        i0Var2.w0();
                    }
                    j.r(i0Var2, a0VarA, androidx.compose.ui.node.f.f7797g);
                    j.r(i0Var2, kVarM, androidx.compose.ui.node.f.f7796f);
                    j.r(i0Var2, Integer.valueOf(iHashCode), androidx.compose.ui.node.f.f7800j);
                    j.q(i0Var2, androidx.compose.ui.node.f.f7801k);
                    j.r(i0Var2, qVarD, androidx.compose.ui.node.f.f7794d);
                    if (kVar.r) {
                        i0Var2.j0(815906114);
                        in.swiggy.android.feature.fingerprint.e.c(kVar, gVar3, function0, function1, function2, function3, function4, i0Var2, 0);
                        i0Var2.s(false);
                    } else {
                        i0Var2.j0(816308990);
                        in.swiggy.android.feature.fingerprint.e.p(kVar, gVar3, function0, function1, function2, function3, function4, i0Var2, 0);
                        i0Var2.s(false);
                    }
                    i0Var2.j0(816733876);
                    in.swiggy.android.feature.fingerprint.e.l(kVar.B, i0Var2, 0);
                    i0Var2.s(false);
                    i0Var2.s(true);
                } else {
                    i0Var2.c0();
                }
                break;
            default:
                androidx.compose.foundation.interaction.l lVar = (androidx.compose.foundation.interaction.l) obj9;
                androidx.compose.foundation.shape.f fVar = (androidx.compose.foundation.shape.f) obj8;
                r0 r0Var = (r0) obj4;
                h1 h1Var2 = (h1) obj7;
                in.swiggy.android.widget.rating.item.compose.kit.d dVar2 = (in.swiggy.android.widget.rating.item.compose.kit.d) obj6;
                y2 y2Var = (y2) obj5;
                Function2 function6 = (Function2) obj;
                m mVar3 = (m) obj2;
                int iIntValue3 = ((Integer) obj3).intValue();
                function6.getClass();
                if ((iIntValue3 & 6) == 0) {
                    iIntValue3 |= ((i0) mVar3).i(function6) ? 4 : 2;
                }
                i0 i0Var3 = (i0) mVar3;
                if (i0Var3.Z(iIntValue3 & 1, (iIntValue3 & 19) != 18)) {
                    x4.f6075a.b((String) h1Var2.getValue(), function6, true, h0.f8512a, lVar, androidx.compose.runtime.internal.g.d(85550099, new e0(26, dVar2, y2Var), i0Var3), null, fVar, r0Var, null, androidx.compose.runtime.internal.g.d(-66658713, new in.swiggy.android.widget.page.section.navigator.compose.c(7, lVar, r0Var, fVar), i0Var3), i0Var3, ((iIntValue3 << 3) & 112) | 12807552, 10048);
                } else {
                    i0Var3.c0();
                }
                break;
        }
        return Unit.f87273a;
    }

    public /* synthetic */ a(Object obj, Object obj2, Object obj3, Object obj4, Object obj5, Object obj6, int i2) {
        this.f11114a = i2;
        this.b = obj;
        this.f11115c = obj2;
        this.f11116d = obj3;
        this.f11117e = obj4;
        this.f11118f = obj5;
        this.f11119g = obj6;
    }
}
