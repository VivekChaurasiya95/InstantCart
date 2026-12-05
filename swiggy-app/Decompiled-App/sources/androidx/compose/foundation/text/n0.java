package androidx.compose.foundation.text;

import androidx.compose.runtime.w2;
import androidx.compose.ui.unit.LayoutDirection;
import java.util.List;
import kotlin.Pair;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes.dex */
public final class n0 implements androidx.compose.ui.layout.z0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ i1 f4982a;
    public final /* synthetic */ Function1 b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ androidx.compose.ui.text.input.y f4983c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final /* synthetic */ androidx.compose.ui.text.input.r f4984d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final /* synthetic */ androidx.compose.ui.unit.d f4985e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final /* synthetic */ int f4986f;

    public n0(i1 i1Var, Function1 function1, androidx.compose.ui.text.input.y yVar, androidx.compose.ui.text.input.r rVar, androidx.compose.ui.unit.d dVar, int i2) {
        this.f4982a = i1Var;
        this.b = function1;
        this.f4983c = yVar;
        this.f4984d = rVar;
        this.f4985e = dVar;
        this.f4986f = i2;
    }

    @Override // androidx.compose.ui.layout.z0
    public final int maxIntrinsicWidth(androidx.compose.ui.layout.w wVar, List list, int i2) {
        i1 i1Var = this.f4982a;
        i1Var.f4756a.a(wVar.getLayoutDirection());
        androidx.compose.runtime.internal.b bVar = i1Var.f4756a.f5014j;
        if (bVar != null) {
            return t0.m(bVar.b());
        }
        defpackage.e.f("layoutIntrinsics must be called first");
        return 0;
    }

    /* JADX WARN: Code duplicated, block: B:75:0x01c5  */
    /* JADX WARN: Code duplicated, block: B:77:0x01c9  */
    /* JADX WARN: Code duplicated, block: B:78:0x01cc  */
    /* JADX WARN: Code duplicated, block: B:80:0x01ea  */
    /* JADX WARN: Code duplicated, block: B:83:0x01f2  */
    /* JADX WARN: Code duplicated, block: B:84:0x01fd  */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r14v1 */
    /* JADX WARN: Type inference failed for: r14v2, types: [androidx.compose.ui.layout.c0] */
    /* JADX WARN: Type inference failed for: r14v6 */
    @Override // androidx.compose.ui.layout.z0
    /* JADX INFO: renamed from: measure-3p2s80s */
    public final androidx.compose.ui.layout.a1 mo3measure3p2s80s(androidx.compose.ui.layout.b1 b1Var, List list, long j2) {
        androidx.compose.ui.text.x0 x0Var;
        LayoutDirection layoutDirection;
        androidx.compose.ui.layout.a1 a1Var;
        androidx.compose.ui.text.x0 x0Var2;
        int i2;
        n0 n0Var;
        int iM;
        ?? r14;
        i1 i1Var = this.f4982a;
        androidx.compose.runtime.snapshots.f fVarD = androidx.compose.runtime.snapshots.q.d();
        Function1 function1E = fVarD != null ? fVarD.e() : null;
        androidx.compose.runtime.snapshots.f fVarG = androidx.compose.runtime.snapshots.q.g(fVarD);
        try {
            m2 m2VarD = i1Var.d();
            androidx.compose.runtime.snapshots.q.j(fVarD, fVarG, function1E);
            androidx.compose.ui.text.x0 x0Var3 = m2VarD != null ? m2VarD.f4920a : null;
            p1 p1Var = i1Var.f4756a;
            LayoutDirection layoutDirection2 = b1Var.getLayoutDirection();
            int i3 = p1Var.f5010f;
            boolean z = p1Var.f5009e;
            int i4 = p1Var.f5007c;
            if (x0Var3 != null) {
                androidx.compose.ui.text.x xVar = x0Var3.b;
                androidx.compose.ui.text.w0 w0Var = x0Var3.f8700a;
                androidx.compose.ui.text.h hVar = p1Var.f5006a;
                androidx.compose.ui.text.b1 b1Var2 = p1Var.b;
                List list2 = p1Var.f5013i;
                a1Var = null;
                androidx.compose.ui.unit.d dVar = p1Var.f5011g;
                androidx.compose.ui.text.font.h hVar2 = p1Var.f5012h;
                androidx.compose.ui.text.x0 x0Var4 = x0Var3;
                if (!xVar.f8693a.a()) {
                    androidx.compose.ui.text.h hVar3 = w0Var.f8684a;
                    long j3 = w0Var.f8692j;
                    if (Intrinsics.e(hVar3, hVar) && w0Var.b.d(b1Var2) && Intrinsics.e(w0Var.f8685c, list2) && w0Var.f8686d == i4 && w0Var.f8687e == z && w0Var.f8688f == i3 && Intrinsics.e(w0Var.f8689g, dVar)) {
                        layoutDirection = layoutDirection2;
                        if (w0Var.f8690h == layoutDirection && Intrinsics.e(w0Var.f8691i, hVar2) && androidx.compose.ui.unit.b.k(j2) == androidx.compose.ui.unit.b.k(j3) && ((!z && i3 != 2) || (androidx.compose.ui.unit.b.i(j2) == androidx.compose.ui.unit.b.i(j3) && androidx.compose.ui.unit.b.h(j2) == androidx.compose.ui.unit.b.h(j3)))) {
                            x0Var = x0Var4;
                            x0Var2 = new androidx.compose.ui.text.x0(new androidx.compose.ui.text.w0(w0Var.f8684a, p1Var.b, w0Var.f8685c, w0Var.f8686d, w0Var.f8687e, w0Var.f8688f, w0Var.f8689g, w0Var.f8690h, w0Var.f8691i, j2), xVar, androidx.compose.ui.unit.c.d(j2, (((long) t0.m(xVar.f8696e)) & 4294967295L) | (((long) t0.m(xVar.f8695d)) << 32)));
                        }
                    } else {
                        j2 = j2;
                        x0Var = x0Var4;
                        layoutDirection = layoutDirection2;
                    }
                    long j4 = x0Var2.f8701c;
                    Integer numValueOf = Integer.valueOf((int) (j4 >> 32));
                    Integer numValueOf2 = Integer.valueOf((int) (j4 & 4294967295L));
                    int iIntValue = numValueOf.intValue();
                    int iIntValue2 = numValueOf2.intValue();
                    if (Intrinsics.e(x0Var, x0Var2)) {
                        i2 = 0;
                        n0Var = this;
                    } else {
                        if (m2VarD != null) {
                            r14 = m2VarD.f4921c;
                        } else {
                            r14 = a1Var;
                        }
                        ((w2) i1Var.f4763i).setValue(new m2(x0Var2, r14));
                        i2 = 0;
                        i1Var.p = false;
                        n0Var = this;
                        n0Var.b.invoke(x0Var2);
                        t0.o(i1Var, n0Var.f4983c, n0Var.f4984d);
                    }
                    if (n0Var.f4986f == 1) {
                        iM = t0.m(x0Var2.b.b(i2));
                    } else {
                        iM = i2;
                    }
                    ((w2) i1Var.f4761g).setValue(new androidx.compose.ui.unit.g(n0Var.f4985e.n0(iM)));
                    return b1Var.c0(iIntValue, iIntValue2, kotlin.collections.p0.g(new Pair(androidx.compose.ui.layout.b.f7615a, Integer.valueOf(Math.round(x0Var2.f8702d))), new Pair(androidx.compose.ui.layout.b.b, Integer.valueOf(Math.round(x0Var2.f8703e)))), new androidx.activity.n0(29));
                }
                layoutDirection = layoutDirection2;
                x0Var = x0Var4;
            } else {
                j2 = j2;
                x0Var = x0Var3;
                layoutDirection = layoutDirection2;
                a1Var = null;
            }
            p1Var.a(layoutDirection);
            int iK = androidx.compose.ui.unit.b.k(j2);
            int i5 = ((z || i3 == 2) && androidx.compose.ui.unit.b.e(j2)) ? androidx.compose.ui.unit.b.i(j2) : Integer.MAX_VALUE;
            int i6 = (z || i3 != 2) ? i4 : 1;
            if (iK != i5) {
                androidx.compose.runtime.internal.b bVar = p1Var.f5014j;
                if (bVar == null) {
                    defpackage.e.f("layoutIntrinsics must be called first");
                    return a1Var;
                }
                i5 = kotlin.ranges.r.d(t0.m(bVar.b()), iK, i5);
            }
            androidx.compose.runtime.internal.b bVar2 = p1Var.f5014j;
            if (bVar2 == null) {
                defpackage.e.f("layoutIntrinsics must be called first");
                return a1Var;
            }
            androidx.compose.ui.text.x xVar2 = new androidx.compose.ui.text.x(bVar2, com.facebook.appevents.f.r(0, i5, 0, androidx.compose.ui.unit.b.h(j2)), i6, p1Var.f5010f);
            x0Var2 = new androidx.compose.ui.text.x0(new androidx.compose.ui.text.w0(p1Var.f5006a, p1Var.b, p1Var.f5013i, p1Var.f5007c, p1Var.f5009e, p1Var.f5010f, p1Var.f5011g, layoutDirection, p1Var.f5012h, j2), xVar2, androidx.compose.ui.unit.c.d(j2, (((long) t0.m(xVar2.f8695d)) << 32) | (((long) t0.m(xVar2.f8696e)) & 4294967295L)));
            long j5 = x0Var2.f8701c;
            Integer numValueOf3 = Integer.valueOf((int) (j5 >> 32));
            Integer numValueOf4 = Integer.valueOf((int) (j5 & 4294967295L));
            int iIntValue3 = numValueOf3.intValue();
            int iIntValue4 = numValueOf4.intValue();
            if (Intrinsics.e(x0Var, x0Var2)) {
                if (m2VarD != null) {
                    r14 = m2VarD.f4921c;
                } else {
                    r14 = a1Var;
                }
                ((w2) i1Var.f4763i).setValue(new m2(x0Var2, r14));
                i2 = 0;
                i1Var.p = false;
                n0Var = this;
                n0Var.b.invoke(x0Var2);
                t0.o(i1Var, n0Var.f4983c, n0Var.f4984d);
            } else {
                i2 = 0;
                n0Var = this;
            }
            if (n0Var.f4986f == 1) {
                iM = t0.m(x0Var2.b.b(i2));
            } else {
                iM = i2;
            }
            ((w2) i1Var.f4761g).setValue(new androidx.compose.ui.unit.g(n0Var.f4985e.n0(iM)));
            return b1Var.c0(iIntValue3, iIntValue4, kotlin.collections.p0.g(new Pair(androidx.compose.ui.layout.b.f7615a, Integer.valueOf(Math.round(x0Var2.f8702d))), new Pair(androidx.compose.ui.layout.b.b, Integer.valueOf(Math.round(x0Var2.f8703e)))), new androidx.activity.n0(29));
        } catch (Throwable th) {
            androidx.compose.runtime.snapshots.q.j(fVarD, fVarG, function1E);
            throw th;
        }
    }
}
