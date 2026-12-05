package androidx.compose.ui.layout;

import androidx.compose.foundation.layout.FlowLayoutOverflow$OverflowType;
import androidx.compose.foundation.layout.LayoutOrientation;
import androidx.compose.foundation.layout.z2;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.collections.EmptyList;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Ref$ObjectRef;

/* JADX INFO: loaded from: classes3.dex */
public final class e1 implements z0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final androidx.compose.foundation.layout.y0 f7626a;

    public e1(androidx.compose.foundation.layout.y0 y0Var) {
        this.f7626a = y0Var;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof e1) && Intrinsics.e(this.f7626a, ((e1) obj).f7626a);
    }

    public final int hashCode() {
        return this.f7626a.hashCode();
    }

    @Override // androidx.compose.ui.layout.z0
    public final int maxIntrinsicHeight(w wVar, List list, int i2) {
        ArrayList arrayListS = androidx.camera.core.impl.utils.p.s(wVar);
        androidx.compose.foundation.layout.y0 y0Var = this.f7626a;
        androidx.compose.foundation.layout.w0 w0Var = y0Var.f3687f;
        List list2 = (List) CollectionsKt.W(1, arrayListS);
        y0 y0Var2 = list2 != null ? (y0) CollectionsKt.firstOrNull(list2) : null;
        List list3 = (List) CollectionsKt.W(2, arrayListS);
        w0Var.b(y0Var2, list3 != null ? (y0) CollectionsKt.firstOrNull(list3) : null, androidx.compose.ui.unit.c.b(0, i2, 0, 0, 13));
        List list4 = (List) CollectionsKt.firstOrNull(arrayListS);
        if (list4 == null) {
            list4 = EmptyList.f87280a;
        }
        return androidx.compose.foundation.layout.y0.a(list4, i2, wVar.S(y0Var.f3684c), wVar.S(y0Var.f3686e), y0Var.f3687f);
    }

    @Override // androidx.compose.ui.layout.z0
    public final int maxIntrinsicWidth(w wVar, List list, int i2) {
        ArrayList arrayListS = androidx.camera.core.impl.utils.p.s(wVar);
        androidx.compose.foundation.layout.y0 y0Var = this.f7626a;
        androidx.compose.foundation.layout.w0 w0Var = y0Var.f3687f;
        List list2 = (List) CollectionsKt.W(1, arrayListS);
        y0 y0Var2 = list2 != null ? (y0) CollectionsKt.firstOrNull(list2) : null;
        List list3 = (List) CollectionsKt.W(2, arrayListS);
        w0Var.b(y0Var2, list3 != null ? (y0) CollectionsKt.firstOrNull(list3) : null, androidx.compose.ui.unit.c.b(0, 0, 0, i2, 7));
        List list4 = (List) CollectionsKt.firstOrNull(arrayListS);
        if (list4 == null) {
            list4 = EmptyList.f87280a;
        }
        int iS = wVar.S(y0Var.f3684c);
        int size = list4.size();
        int i3 = 0;
        int iMax = 0;
        int i4 = 0;
        int i5 = 0;
        while (i3 < size) {
            int iO = ((y0) list4.get(i3)).O(i2) + iS;
            int i6 = i3 + 1;
            if (i6 - i4 == Integer.MAX_VALUE || i6 == list4.size()) {
                iMax = Math.max(iMax, (i5 + iO) - iS);
                i4 = i3;
                i5 = 0;
            } else {
                i5 += iO;
            }
            i3 = i6;
        }
        return iMax;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // androidx.compose.ui.layout.z0
    /* JADX INFO: renamed from: measure-3p2s80s */
    public final a1 mo3measure3p2s80s(b1 b1Var, List list, long j2) {
        y0 y0Var;
        androidx.collection.n nVar;
        androidx.camera.camera2.internal.compat.workaround.a aVar;
        androidx.compose.foundation.layout.p0 p0VarA;
        char c2;
        androidx.collection.n nVar2;
        Integer num;
        androidx.collection.n nVar3;
        androidx.camera.camera2.internal.compat.workaround.a aVar2;
        int i2;
        Integer numValueOf;
        long jA;
        long jA2;
        ArrayList arrayListS = androidx.camera.core.impl.utils.p.s(b1Var);
        final androidx.compose.foundation.layout.y0 y0Var2 = this.f7626a;
        final androidx.compose.foundation.layout.w0 w0Var = y0Var2.f3687f;
        final int i3 = 0;
        if (arrayListS.isEmpty() || (androidx.compose.ui.unit.b.h(j2) == 0 && w0Var.f3661a != FlowLayoutOverflow$OverflowType.Visible)) {
            return b1Var.c0(0, 0, kotlin.collections.p0.c(), new androidx.activity.m0(18));
        }
        List list2 = (List) CollectionsKt.U(arrayListS);
        if (list2.isEmpty()) {
            return b1Var.c0(0, 0, kotlin.collections.p0.c(), new androidx.activity.m0(19));
        }
        final int i4 = 1;
        List list3 = (List) CollectionsKt.W(1, arrayListS);
        y0 y0Var3 = list3 != null ? (y0) CollectionsKt.firstOrNull(list3) : null;
        List list4 = (List) CollectionsKt.W(2, arrayListS);
        y0 y0Var4 = list4 != null ? (y0) CollectionsKt.firstOrNull(list4) : null;
        list2.size();
        w0Var.getClass();
        LayoutOrientation layoutOrientation = LayoutOrientation.Horizontal;
        long jG = androidx.compose.foundation.layout.c.g(androidx.compose.foundation.layout.c.c(10, androidx.compose.foundation.layout.c.b(j2, layoutOrientation)), layoutOrientation);
        if (y0Var3 != null) {
            z2.j(y0Var3, y0Var2, jG, new Function1() { // from class: androidx.compose.foundation.layout.u0
                @Override // kotlin.jvm.functions.Function1
                public final Object invoke(Object obj) {
                    int iK0;
                    int iK1;
                    int i5 = i3;
                    int iM0 = 0;
                    y0 y0Var5 = y0Var2;
                    w0 w0Var2 = w0Var;
                    androidx.compose.ui.layout.t1 t1Var = (androidx.compose.ui.layout.t1) obj;
                    switch (i5) {
                        case 0:
                            if (t1Var != null) {
                                y0Var5.getClass();
                                iM0 = t1Var.m0();
                                iK0 = t1Var.k0();
                            } else {
                                iK0 = 0;
                            }
                            w0Var2.f3665f = new androidx.collection.n(androidx.collection.n.a(iM0, iK0));
                            w0Var2.f3662c = t1Var;
                            break;
                        default:
                            if (t1Var != null) {
                                y0Var5.getClass();
                                iM0 = t1Var.m0();
                                iK1 = t1Var.k0();
                            } else {
                                iK1 = 0;
                            }
                            w0Var2.f3666g = new androidx.collection.n(androidx.collection.n.a(iM0, iK1));
                            w0Var2.f3664e = t1Var;
                            break;
                    }
                    return Unit.f87273a;
                }
            });
            w0Var.b = y0Var3;
        }
        if (y0Var4 != null) {
            z2.j(y0Var4, y0Var2, jG, new Function1() { // from class: androidx.compose.foundation.layout.u0
                @Override // kotlin.jvm.functions.Function1
                public final Object invoke(Object obj) {
                    int iK0;
                    int iK1;
                    int i5 = i4;
                    int iM0 = 0;
                    y0 y0Var5 = y0Var2;
                    w0 w0Var2 = w0Var;
                    androidx.compose.ui.layout.t1 t1Var = (androidx.compose.ui.layout.t1) obj;
                    switch (i5) {
                        case 0:
                            if (t1Var != null) {
                                y0Var5.getClass();
                                iM0 = t1Var.m0();
                                iK0 = t1Var.k0();
                            } else {
                                iK0 = 0;
                            }
                            w0Var2.f3665f = new androidx.collection.n(androidx.collection.n.a(iM0, iK0));
                            w0Var2.f3662c = t1Var;
                            break;
                        default:
                            if (t1Var != null) {
                                y0Var5.getClass();
                                iM0 = t1Var.m0();
                                iK1 = t1Var.k0();
                            } else {
                                iK1 = 0;
                            }
                            w0Var2.f3666g = new androidx.collection.n(androidx.collection.n.a(iM0, iK1));
                            w0Var2.f3664e = t1Var;
                            break;
                    }
                    return Unit.f87273a;
                }
            });
            w0Var.f3663d = y0Var4;
        }
        Iterator it = list2.iterator();
        float f2 = y0Var2.f3684c;
        float f3 = y0Var2.f3686e;
        long jB = androidx.compose.foundation.layout.c.b(j2, layoutOrientation);
        androidx.compose.foundation.layout.w0 w0Var2 = y0Var2.f3687f;
        androidx.compose.runtime.collection.c cVar = new androidx.compose.runtime.collection.c(new a1[16]);
        int i5 = androidx.compose.ui.unit.b.i(jB);
        int iK = androidx.compose.ui.unit.b.k(jB);
        int iH = androidx.compose.ui.unit.b.h(jB);
        androidx.collection.b0 b0Var = androidx.collection.q.f2187a;
        androidx.collection.b0 b0Var2 = new androidx.collection.b0();
        ArrayList arrayList = new ArrayList();
        int iCeil = (int) Math.ceil(b1Var.v0(f2));
        int iCeil2 = (int) Math.ceil(b1Var.v0(f3));
        long jA3 = androidx.compose.ui.unit.c.a(0, i5, 0, iH);
        long jG2 = androidx.compose.foundation.layout.c.g(androidx.compose.foundation.layout.c.c(14, jA3), layoutOrientation);
        Ref$ObjectRef ref$ObjectRef = new Ref$ObjectRef();
        if (it.hasNext()) {
            try {
                y0Var = (y0) it.next();
            } catch (IndexOutOfBoundsException unused) {
                y0Var = null;
            }
        } else {
            y0Var = null;
        }
        if (y0Var != null) {
            if (androidx.compose.foundation.layout.n1.d(androidx.compose.foundation.layout.n1.c(y0Var)) == in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO) {
                androidx.compose.foundation.layout.n1.c(y0Var);
                t1 t1VarR = y0Var.R(jG2);
                ref$ObjectRef.f87429a = t1VarR;
                jA2 = androidx.collection.n.a(t1VarR.m0(), t1VarR.k0());
            } else {
                int iH2 = y0Var.H(Integer.MAX_VALUE);
                jA2 = androidx.collection.n.a(iH2, y0Var.y(iH2));
            }
            nVar = new androidx.collection.n(jA2);
        } else {
            it = it;
            nVar = null;
        }
        Integer numValueOf2 = nVar != null ? Integer.valueOf((int) (nVar.f2172a >> 32)) : null;
        Integer numValueOf3 = nVar != null ? Integer.valueOf((int) (nVar.f2172a & 4294967295L)) : null;
        androidx.collection.a0 a0Var = new androidx.collection.a0();
        y0 y0Var5 = y0Var;
        androidx.collection.a0 a0Var2 = new androidx.collection.a0();
        androidx.collection.c0 c0Var = new androidx.collection.c0();
        ArrayList arrayList2 = arrayList;
        androidx.compose.foundation.layout.q0 q0Var = new androidx.compose.foundation.layout.q0(w0Var2, jB, iCeil, iCeil2);
        androidx.collection.n nVar4 = nVar;
        androidx.camera.camera2.internal.compat.workaround.a aVarB = q0Var.b(it.hasNext(), 0, androidx.collection.n.a(i5, iH), nVar4, 0, 0, 0, false, false);
        Integer num2 = numValueOf3;
        if (aVarB.b) {
            aVar = aVarB;
            p0VarA = q0Var.a(aVar, nVar4 != null, -1, 0, i5, 0);
        } else {
            aVar = aVarB;
            p0VarA = null;
        }
        int i6 = i5;
        androidx.compose.foundation.layout.y0 y0Var6 = y0Var2;
        int i7 = iK;
        androidx.camera.camera2.internal.compat.workaround.a aVar3 = aVar;
        int i8 = 0;
        int i9 = 0;
        int i10 = 0;
        int i11 = 0;
        int i12 = 0;
        int i13 = iH;
        int i14 = 0;
        while (true) {
            y0 y0Var7 = y0Var5;
            if (aVar3.b || y0Var7 == null) {
                break;
            }
            numValueOf2.getClass();
            int iIntValue = numValueOf2.intValue();
            num2.getClass();
            int iIntValue2 = num2.intValue();
            androidx.collection.c0 c0Var2 = c0Var;
            int i15 = i9 + iIntValue;
            int iMax = Math.max(i8, iIntValue2);
            int i16 = i6 - iIntValue;
            int i17 = i14 + 1;
            w0Var2.getClass();
            arrayList2.add(y0Var7);
            b0Var2.i(i14, ref$ObjectRef.f87429a);
            y0Var7.m();
            int i18 = i17 - i10;
            if (it.hasNext()) {
                try {
                    y0Var5 = (y0) it.next();
                } catch (IndexOutOfBoundsException unused2) {
                    y0Var5 = null;
                }
            } else {
                y0Var5 = null;
            }
            ref$ObjectRef.f87429a = null;
            if (y0Var5 != null) {
                if (androidx.compose.foundation.layout.n1.d(androidx.compose.foundation.layout.n1.c(y0Var5)) == in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO) {
                    androidx.compose.foundation.layout.n1.c(y0Var5);
                    t1 t1VarR2 = y0Var5.R(jG2);
                    ref$ObjectRef.f87429a = t1VarR2;
                    jA = androidx.collection.n.a(t1VarR2.m0(), t1VarR2.k0());
                } else {
                    int iH3 = y0Var5.H(Integer.MAX_VALUE);
                    jA = androidx.collection.n.a(iH3, y0Var5.y(iH3));
                }
                nVar2 = new androidx.collection.n(jA);
            } else {
                jG2 = jG2;
                nVar2 = null;
            }
            Integer numValueOf4 = nVar2 != null ? Integer.valueOf(((int) (nVar2.f2172a >> 32)) + iCeil) : null;
            Integer numValueOf5 = nVar2 != null ? Integer.valueOf((int) (nVar2.f2172a & 4294967295L)) : null;
            boolean zHasNext = it.hasNext();
            int i19 = i11;
            long jA4 = androidx.collection.n.a(i16, i13);
            if (nVar2 == null) {
                num = numValueOf5;
                nVar3 = null;
            } else {
                numValueOf4.getClass();
                int iIntValue3 = numValueOf4.intValue();
                numValueOf5.getClass();
                num = numValueOf5;
                nVar3 = new androidx.collection.n(androidx.collection.n.a(iIntValue3, num.intValue()));
            }
            androidx.camera.camera2.internal.compat.workaround.a aVarB2 = q0Var.b(zHasNext, i18, jA4, nVar3, i19, i12, iMax, false, false);
            if (aVarB2.f1032a) {
                int iMin = Math.min(Math.max(i7, i15), i5);
                int i20 = i12 + iMax;
                aVar2 = aVarB2;
                androidx.compose.foundation.layout.p0 p0VarA2 = q0Var.a(aVar2, nVar2 != null, i19, i20, i16, i18);
                a0Var2.a(iMax);
                i13 = (iH - i20) - iCeil2;
                a0Var.a(i17);
                numValueOf = numValueOf4 != null ? Integer.valueOf(numValueOf4.intValue() - iCeil) : null;
                i11 = i19 + 1;
                i12 = i20 + iCeil2;
                i7 = iMin;
                i2 = i5;
                i10 = i17;
                i8 = 0;
                i15 = 0;
                p0VarA = p0VarA2;
            } else {
                aVar2 = aVarB2;
                i2 = i16;
                i8 = iMax;
                numValueOf = numValueOf4;
                i11 = i19;
            }
            int i21 = i15;
            c0Var = c0Var2;
            num2 = num;
            numValueOf2 = numValueOf;
            jG2 = jG2;
            i9 = i21;
            i14 = i17;
            aVar3 = aVar2;
            i6 = i2;
        }
        androidx.collection.c0 c0Var3 = c0Var;
        if (p0VarA != null) {
            long j3 = p0VarA.f3616a;
            arrayList2.add((y0) p0VarA.f3617c);
            b0Var2.i(arrayList2.size() - 1, (t1) p0VarA.f3618d);
            int i22 = a0Var.b - 1;
            if (p0VarA.b) {
                a0Var2.g(i22, Math.max(a0Var2.c(i22), (int) (j3 & 4294967295L)));
                a0Var.g(i22, a0Var.d() + 1);
            } else {
                a0Var2.a((int) (j3 & 4294967295L));
                a0Var.a(a0Var.d() + 1);
            }
        }
        int size = arrayList2.size();
        t1[] t1VarArr = new t1[size];
        for (int i23 = 0; i23 < size; i23++) {
            t1VarArr[i23] = b0Var2.b(i23);
        }
        int i24 = a0Var.b;
        int[] iArr = new int[i24];
        int[] iArr2 = new int[i24];
        int[] iArr3 = a0Var.f2098a;
        int iMax2 = i7;
        int i25 = 0;
        int i26 = 0;
        int i27 = 0;
        while (i26 < i24) {
            int i28 = iArr3[i26];
            int iC = a0Var2.c(i26);
            androidx.collection.c0 c0Var4 = c0Var3;
            if (c0Var4.c(i26)) {
                c2 = 65535;
            } else {
                c2 = 65535;
                iC = androidx.compose.ui.unit.b.h(jA3) == Integer.MAX_VALUE ? Integer.MAX_VALUE : androidx.compose.ui.unit.b.h(jA3) - i27;
            }
            int[] iArr4 = iArr3;
            androidx.compose.foundation.layout.y0 y0Var8 = y0Var6;
            ArrayList arrayList3 = arrayList2;
            a1 a1VarI = androidx.compose.foundation.layout.k.i(y0Var8, iMax2, androidx.compose.ui.unit.b.j(jA3), androidx.compose.ui.unit.b.i(jA3), iC, iCeil, b1Var, arrayList3, t1VarArr, i25, i28, iArr, i26);
            arrayList2 = arrayList3;
            int width = a1VarI.getWidth();
            int height = a1VarI.getHeight();
            iArr2[i26] = height;
            i27 += height;
            iMax2 = Math.max(iMax2, width);
            cVar.b(a1VarI);
            i26++;
            y0Var6 = y0Var8;
            i25 = i28;
            iArr3 = iArr4;
            a0Var2 = a0Var2;
            c0Var3 = c0Var4;
        }
        androidx.compose.foundation.layout.y0 y0Var9 = y0Var6;
        if (cVar.f6311c == 0) {
            iMax2 = 0;
            i27 = 0;
        }
        androidx.compose.foundation.layout.j jVar = y0Var9.b;
        int iS = ((cVar.f6311c - 1) * b1Var.S(jVar.e())) + i27;
        int iJ = androidx.compose.ui.unit.b.j(jB);
        int iH4 = androidx.compose.ui.unit.b.h(jB);
        if (iS < iJ) {
            iS = iJ;
        }
        if (iS <= iH4) {
            iH4 = iS;
        }
        jVar.a(b1Var, iH4, iArr2, iArr);
        int iK2 = androidx.compose.ui.unit.b.k(jB);
        int i29 = androidx.compose.ui.unit.b.i(jB);
        if (iMax2 < iK2) {
            iMax2 = iK2;
        }
        if (iMax2 <= i29) {
            i29 = iMax2;
        }
        return b1Var.c0(i29, iH4, kotlin.collections.p0.c(), new androidx.compose.foundation.o1(cVar, 3));
    }

    @Override // androidx.compose.ui.layout.z0
    public final int minIntrinsicHeight(w wVar, List list, int i2) {
        ArrayList arrayListS = androidx.camera.core.impl.utils.p.s(wVar);
        androidx.compose.foundation.layout.y0 y0Var = this.f7626a;
        androidx.compose.foundation.layout.w0 w0Var = y0Var.f3687f;
        List list2 = (List) CollectionsKt.W(1, arrayListS);
        y0 y0Var2 = list2 != null ? (y0) CollectionsKt.firstOrNull(list2) : null;
        List list3 = (List) CollectionsKt.W(2, arrayListS);
        w0Var.b(y0Var2, list3 != null ? (y0) CollectionsKt.firstOrNull(list3) : null, androidx.compose.ui.unit.c.b(0, i2, 0, 0, 13));
        List list4 = (List) CollectionsKt.firstOrNull(arrayListS);
        if (list4 == null) {
            list4 = EmptyList.f87280a;
        }
        return androidx.compose.foundation.layout.y0.a(list4, i2, wVar.S(y0Var.f3684c), wVar.S(y0Var.f3686e), y0Var.f3687f);
    }

    /* JADX WARN: Code duplicated, block: B:135:0x0272  */
    /* JADX WARN: Code duplicated, block: B:150:0x0271 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:25:0x0096  */
    /* JADX WARN: Multi-variable type inference failed */
    @Override // androidx.compose.ui.layout.z0
    public final int minIntrinsicWidth(w wVar, List list, int i2) {
        int i3;
        long jA;
        int i4;
        FlowLayoutOverflow$OverflowType flowLayoutOverflow$OverflowType;
        ArrayList arrayListS = androidx.camera.core.impl.utils.p.s(wVar);
        androidx.compose.foundation.layout.y0 y0Var = this.f7626a;
        androidx.compose.foundation.layout.w0 w0Var = y0Var.f3687f;
        int i5 = 1;
        List list2 = (List) CollectionsKt.W(1, arrayListS);
        y0 y0Var2 = list2 != null ? (y0) CollectionsKt.firstOrNull(list2) : null;
        List list3 = (List) CollectionsKt.W(2, arrayListS);
        int i6 = 0;
        w0Var.b(y0Var2, list3 != null ? (y0) CollectionsKt.firstOrNull(list3) : null, androidx.compose.ui.unit.c.b(0, 0, 0, i2, 7));
        List list4 = (List) CollectionsKt.firstOrNull(arrayListS);
        if (list4 == null) {
            list4 = EmptyList.f87280a;
        }
        int iS = wVar.S(y0Var.f3684c);
        int iS2 = wVar.S(y0Var.f3686e);
        androidx.compose.foundation.layout.w0 w0Var2 = y0Var.f3687f;
        if (list4.isEmpty()) {
            return 0;
        }
        int size = list4.size();
        int[] iArr = new int[size];
        int size2 = list4.size();
        int[] iArr2 = new int[size2];
        List list5 = list4;
        int size3 = list5.size();
        for (int i7 = 0; i7 < size3; i7++) {
            y0 y0Var3 = (y0) list4.get(i7);
            int iH = y0Var3.H(i2);
            iArr[i7] = iH;
            iArr2[i7] = y0Var3.y(iH);
        }
        int i8 = Integer.MAX_VALUE;
        if (Integer.MAX_VALUE >= list4.size() || !((flowLayoutOverflow$OverflowType = w0Var2.f3661a) == FlowLayoutOverflow$OverflowType.ExpandIndicator || flowLayoutOverflow$OverflowType == FlowLayoutOverflow$OverflowType.ExpandOrCollapseIndicator)) {
            if (Integer.MAX_VALUE >= list4.size()) {
                w0Var2.getClass();
                i3 = w0Var2.f3661a == FlowLayoutOverflow$OverflowType.ExpandOrCollapseIndicator ? 1 : 0;
            }
        }
        int iMin = Math.min(Integer.MAX_VALUE - i3, list4.size());
        int i9 = 0;
        for (int i10 = 0; i10 < size; i10++) {
            i9 += iArr[i10];
        }
        int size4 = ((list4.size() - 1) * iS) + i9;
        if (size2 == 0) {
            retrofit2.b.a();
            return 0;
        }
        int i11 = iArr2[0];
        int i12 = size2 - 1;
        if (1 <= i12) {
            int i13 = 1;
            while (true) {
                int i14 = iArr2[i13];
                if (i11 < i14) {
                    i11 = i14;
                }
                if (i13 == i12) {
                    break;
                }
                i13++;
            }
        }
        if (size == 0) {
            retrofit2.b.a();
            return 0;
        }
        int i15 = iArr[0];
        int i16 = size - 1;
        if (1 <= i16) {
            int i17 = 1;
            while (true) {
                int i18 = iArr[i17];
                if (i15 < i18) {
                    i15 = i18;
                }
                if (i17 == i16) {
                    break;
                }
                i17++;
            }
        }
        int i19 = size4;
        while (i15 <= i19 && i11 != i2) {
            size4 = (i15 + i19) / 2;
            if (list4.isEmpty()) {
                jA = androidx.collection.n.a(i6, i6);
                iArr2 = iArr2;
            } else {
                int i20 = i8;
                androidx.compose.foundation.layout.q0 q0Var = new androidx.compose.foundation.layout.q0(w0Var2, androidx.compose.ui.unit.c.a(i6, size4, i6, i8), iS, iS2);
                y0 y0Var4 = (y0) CollectionsKt.W(i6, list4);
                int i21 = y0Var4 != null ? iArr2[i6] : i6;
                int i22 = y0Var4 != null ? iArr[i6] : i6;
                iArr2 = iArr2;
                int i23 = 0;
                if (q0Var.b(list4.size() > i5 ? i5 : 0, 0, androidx.collection.n.a(size4, i20), y0Var4 == null ? null : new androidx.collection.n(androidx.collection.n.a(i22, i21)), 0, 0, 0, false, false).b) {
                    androidx.collection.n nVarA = w0Var2.a(0, 0, y0Var4 != null);
                    jA = androidx.collection.n.a(nVarA != null ? (int) (nVarA.f2172a & 4294967295L) : 0, 0);
                } else {
                    int size5 = list5.size();
                    int i24 = size4;
                    int i25 = 0;
                    int i26 = 0;
                    int i27 = 0;
                    int i28 = 0;
                    int i29 = 0;
                    while (true) {
                        if (i27 >= size5) {
                            list4 = list4;
                            iArr = iArr;
                            i15 = i15;
                            break;
                        }
                        int i30 = i24 - i22;
                        int i31 = i27 + 1;
                        int iMax = Math.max(i26, i21);
                        y0 y0Var5 = (y0) CollectionsKt.W(i31, list4);
                        i21 = y0Var5 != null ? iArr2[i31] : 0;
                        int i32 = y0Var5 != null ? iArr[i31] + iS : 0;
                        iArr = iArr;
                        int i33 = i31 - i28;
                        int i34 = i25;
                        androidx.camera.camera2.internal.compat.workaround.a aVarB = q0Var.b(i27 + 2 < list4.size(), i33, androidx.collection.n.a(i30, Integer.MAX_VALUE), y0Var5 == null ? null : new androidx.collection.n(androidx.collection.n.a(i32, i21)), i34, i23, iMax, false, false);
                        if (aVarB.f1032a) {
                            int i35 = iMax + iS2 + i23;
                            androidx.compose.foundation.layout.p0 p0VarA = q0Var.a(aVarB, y0Var5 != null, i34, i35, i30, i33);
                            i4 = i32 - iS;
                            i25 = i34 + 1;
                            if (aVarB.b) {
                                if (p0VarA != null) {
                                    long j2 = p0VarA.f3616a;
                                    if (!p0VarA.b) {
                                        i35 = ((int) (j2 & 4294967295L)) + iS2 + i35;
                                    }
                                }
                                i23 = i35;
                                i29 = i31;
                                break;
                            }
                            i24 = size4;
                            i28 = i31;
                            i23 = i35;
                            i26 = 0;
                        } else {
                            i24 = i30;
                            i25 = i34;
                            i26 = iMax;
                            i4 = i32;
                        }
                        i29 = i31;
                        list4 = list4;
                        iArr = iArr;
                        i22 = i4;
                        i15 = i15;
                        i27 = i29;
                    }
                    jA = androidx.collection.n.a(i23 - iS2, i29);
                }
                i11 = (int) (jA >> 32);
                int i36 = (int) (jA & 4294967295L);
                if (i11 <= i2 || i36 < iMin) {
                    i15 = size4 + 1;
                    if (i15 > i19) {
                        return i15;
                    }
                    i5 = 1;
                    i6 = 0;
                    i8 = Integer.MAX_VALUE;
                } else {
                    if (i11 >= i2) {
                        return size4;
                    }
                    i19 = size4 - 1;
                    i15 = i15;
                    i5 = 1;
                    i6 = 0;
                    i8 = Integer.MAX_VALUE;
                }
            }
            i15 = i15;
            i11 = (int) (jA >> 32);
            int i37 = (int) (jA & 4294967295L);
            if (i11 <= i2) {
            }
            i15 = size4 + 1;
            if (i15 > i19) {
                return i15;
            }
            i5 = 1;
            i6 = 0;
            i8 = Integer.MAX_VALUE;
        }
        return size4;
    }

    public final String toString() {
        return "MultiContentMeasurePolicyImpl(measurePolicy=" + this.f7626a + ')';
    }
}
