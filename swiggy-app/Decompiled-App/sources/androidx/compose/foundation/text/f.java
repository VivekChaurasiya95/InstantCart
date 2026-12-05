package androidx.compose.foundation.text;

import java.util.ArrayList;
import java.util.List;
import java.util.Map;
import kotlin.Pair;
import kotlin.collections.EmptyList;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes3.dex */
public abstract class f {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final Pair f4696a;

    static {
        EmptyList emptyList = EmptyList.f87280a;
        f4696a = new Pair(emptyList, emptyList);
    }

    public static final void a(androidx.compose.ui.text.h hVar, List list, androidx.compose.runtime.m mVar, int i2) {
        androidx.compose.runtime.i0 i0Var = (androidx.compose.runtime.i0) mVar;
        i0Var.l0(-1794596951);
        int i3 = (i2 & 6) == 0 ? (i0Var.g(hVar) ? 4 : 2) | i2 : i2;
        if ((i2 & 48) == 0) {
            i3 |= i0Var.i(list) ? 32 : 16;
        }
        if (i0Var.Z(i3 & 1, (i3 & 19) != 18)) {
            int size = list.size();
            for (int i4 = 0; i4 < size; i4++) {
                androidx.compose.ui.text.f fVar = (androidx.compose.ui.text.f) list.get(i4);
                kotlin.jvm.functions.c cVar = (kotlin.jvm.functions.c) fVar.f8400a;
                int i5 = fVar.b;
                int i6 = fVar.f8401c;
                Object objU = i0Var.U();
                if (objU == androidx.compose.runtime.l.f6605a) {
                    objU = e.f4691a;
                    i0Var.t0(objU);
                }
                androidx.compose.ui.layout.z0 z0Var = (androidx.compose.ui.layout.z0) objU;
                int iHashCode = Long.hashCode(i0Var.T);
                androidx.compose.runtime.internal.k kVarM = i0Var.m();
                androidx.compose.ui.q qVarD = androidx.compose.ui.j.d(i0Var, androidx.compose.ui.n.b);
                androidx.compose.ui.node.g.N0.getClass();
                Function0 function0 = androidx.compose.ui.node.f.b;
                i0Var.n0();
                if (i0Var.S) {
                    i0Var.l(function0);
                } else {
                    i0Var.w0();
                }
                androidx.compose.runtime.j.r(i0Var, z0Var, androidx.compose.ui.node.f.f7797g);
                androidx.compose.runtime.j.r(i0Var, kVarM, androidx.compose.ui.node.f.f7796f);
                androidx.compose.runtime.j.r(i0Var, Integer.valueOf(iHashCode), androidx.compose.ui.node.f.f7800j);
                androidx.compose.runtime.j.q(i0Var, androidx.compose.ui.node.f.f7801k);
                androidx.compose.runtime.j.r(i0Var, qVarD, androidx.compose.ui.node.f.f7794d);
                cVar.invoke(hVar.subSequence(i5, i6).b, i0Var, 0);
                i0Var.s(true);
            }
        } else {
            i0Var.c0();
        }
        androidx.compose.runtime.y1 y1VarW = i0Var.w();
        if (y1VarW != null) {
            y1VarW.f6839d = new androidx.compose.animation.core.i1(hVar, list, i2, 7);
        }
    }

    public static final boolean b(androidx.compose.ui.text.h hVar) {
        int length = hVar.b.length();
        List list = hVar.f8469a;
        if (list != null) {
            int size = list.size();
            for (int i2 = 0; i2 < size; i2++) {
                androidx.compose.ui.text.f fVar = (androidx.compose.ui.text.f) list.get(i2);
                if ((fVar.f8400a instanceof androidx.compose.ui.text.u0) && Intrinsics.e("androidx.compose.foundation.text.inlineContent", fVar.f8402d) && androidx.compose.ui.text.i.c(0, length, fVar.b, fVar.f8401c)) {
                    return true;
                }
            }
        }
        return false;
    }

    public static final Pair c(androidx.compose.ui.text.h hVar, Map map) {
        if (map == null || map.isEmpty()) {
            return f4696a;
        }
        List listB = hVar.b(0, hVar.b.length(), "androidx.compose.foundation.text.inlineContent");
        ArrayList arrayList = new ArrayList();
        ArrayList arrayList2 = new ArrayList();
        int size = listB.size();
        for (int i2 = 0; i2 < size; i2++) {
            androidx.compose.ui.text.f fVar = (androidx.compose.ui.text.f) listB.get(i2);
            Object obj = fVar.f8400a;
            int i3 = fVar.f8401c;
            int i4 = fVar.b;
            b1 b1Var = (b1) map.get(obj);
            if (b1Var != null) {
                arrayList.add(new androidx.compose.ui.text.f(b1Var.f4572a, i4, i3));
                arrayList2.add(new androidx.compose.ui.text.f(b1Var.b, i4, i3));
            }
        }
        return new Pair(arrayList, arrayList2);
    }
}
