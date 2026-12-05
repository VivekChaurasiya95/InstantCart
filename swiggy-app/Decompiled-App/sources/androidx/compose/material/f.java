package androidx.compose.material;

import com.newrelic.agent.android.sessionReplay.compose.ComposeSessionReplayConstants;
import in.swiggy.android.tejas.commons.events.grid.model.EntityTileTextContainer;
import java.util.ArrayList;
import java.util.List;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Ref$IntRef;

/* JADX INFO: loaded from: classes3.dex */
public final class f implements androidx.compose.ui.layout.z0 {
    public static final f b = new f(0);

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static final f f5570c = new f(1);

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f5571a;

    public /* synthetic */ f(int i2) {
        this.f5571a = i2;
    }

    public static final void c(ArrayList arrayList, Ref$IntRef ref$IntRef, androidx.compose.ui.layout.b1 b1Var, ArrayList arrayList2, ArrayList arrayList3, Ref$IntRef ref$IntRef2, ArrayList arrayList4, Ref$IntRef ref$IntRef3, Ref$IntRef ref$IntRef4) {
        if (!arrayList.isEmpty()) {
            ref$IntRef.f87427a = b1Var.S(12.0f) + ref$IntRef.f87427a;
        }
        arrayList.add(0, CollectionsKt.E0(arrayList2));
        arrayList3.add(Integer.valueOf(ref$IntRef2.f87427a));
        arrayList4.add(Integer.valueOf(ref$IntRef.f87427a));
        ref$IntRef.f87427a += ref$IntRef2.f87427a;
        ref$IntRef3.f87427a = Math.max(ref$IntRef3.f87427a, ref$IntRef4.f87427a);
        arrayList2.clear();
        ref$IntRef4.f87427a = 0;
        ref$IntRef2.f87427a = 0;
    }

    /* JADX WARN: Code duplicated, block: B:127:0x0308  */
    /* JADX WARN: Code duplicated, block: B:135:0x0320  */
    /* JADX WARN: Code duplicated, block: B:144:0x033f  */
    @Override // androidx.compose.ui.layout.z0
    /* JADX INFO: renamed from: measure-3p2s80s */
    public final androidx.compose.ui.layout.a1 mo3measure3p2s80s(androidx.compose.ui.layout.b1 b1Var, List list, long j2) {
        Object obj;
        Object obj2;
        int iIntValue;
        int iIntValue2;
        int iIntValue3;
        ArrayList arrayList;
        int iS;
        int iMax;
        long j3 = j2;
        float f2 = 8.0f;
        int i2 = 0;
        switch (this.f5571a) {
            case 0:
                List list2 = list;
                int size = list2.size();
                int i3 = 0;
                while (true) {
                    if (i3 < size) {
                        obj = list.get(i3);
                        if (!Intrinsics.e(androidx.compose.ui.layout.f0.e((androidx.compose.ui.layout.y0) obj), EntityTileTextContainer.TITLE)) {
                            i3++;
                        }
                    } else {
                        obj = null;
                    }
                }
                androidx.compose.ui.layout.y0 y0Var = (androidx.compose.ui.layout.y0) obj;
                androidx.compose.ui.layout.t1 t1VarR = y0Var != null ? y0Var.R(androidx.compose.ui.unit.b.b(j3, 0, 0, 0, 0, 11)) : null;
                int size2 = list2.size();
                int i4 = 0;
                while (true) {
                    if (i4 < size2) {
                        obj2 = list.get(i4);
                        if (!Intrinsics.e(androidx.compose.ui.layout.f0.e((androidx.compose.ui.layout.y0) obj2), ComposeSessionReplayConstants.HtmlElements.INPUT_TYPE_TEXT)) {
                            i4++;
                        }
                    } else {
                        obj2 = null;
                    }
                }
                androidx.compose.ui.layout.y0 y0Var2 = (androidx.compose.ui.layout.y0) obj2;
                androidx.compose.ui.layout.t1 t1VarR2 = y0Var2 != null ? y0Var2.R(androidx.compose.ui.unit.b.b(j2, 0, 0, 0, 0, 11)) : null;
                int iMax2 = Math.max(t1VarR != null ? t1VarR.f7711a : 0, t1VarR2 != null ? t1VarR2.f7711a : 0);
                if (t1VarR == null) {
                    iIntValue = 0;
                } else {
                    int iG0 = t1VarR.g0(androidx.compose.ui.layout.b.f7615a);
                    Integer numValueOf = iG0 == Integer.MIN_VALUE ? null : Integer.valueOf(iG0);
                    if (numValueOf != null) {
                        iIntValue = numValueOf.intValue();
                    } else {
                        iIntValue = 0;
                    }
                }
                if (t1VarR == null) {
                    iIntValue2 = 0;
                } else {
                    int iG1 = t1VarR.g0(androidx.compose.ui.layout.b.b);
                    Integer numValueOf2 = iG1 == Integer.MIN_VALUE ? null : Integer.valueOf(iG1);
                    if (numValueOf2 != null) {
                        iIntValue2 = numValueOf2.intValue();
                    } else {
                        iIntValue2 = 0;
                    }
                }
                int iB0 = b1Var.B0(j.f5666c) - iIntValue;
                if (t1VarR2 == null) {
                    iIntValue3 = 0;
                } else {
                    int iG2 = t1VarR2.g0(androidx.compose.ui.layout.b.f7615a);
                    Integer numValueOf3 = iG2 == Integer.MIN_VALUE ? null : Integer.valueOf(iG2);
                    if (numValueOf3 != null) {
                        iIntValue3 = numValueOf3.intValue();
                    } else {
                        iIntValue3 = 0;
                    }
                }
                int iB1 = t1VarR == null ? b1Var.B0(j.f5668e) : b1Var.B0(j.f5667d);
                int i5 = t1VarR != null ? t1VarR.b + iB0 : 0;
                int i6 = t1VarR == null ? iB1 - iIntValue3 : (iIntValue2 == 0 ? i5 - iIntValue3 : (iB0 + iIntValue2) - iIntValue3) + iB1;
                if (t1VarR2 != null) {
                    int i7 = t1VarR2.b;
                    i2 = iIntValue2 == 0 ? (i7 + iB1) - iIntValue3 : ((i7 + iB1) - iIntValue3) - ((t1VarR != null ? t1VarR.b : 0) - iIntValue2);
                }
                return b1Var.c0(iMax2, i5 + i2, kotlin.collections.p0.c(), new e(t1VarR, iB0, t1VarR2, i6, 0));
            case 1:
                ArrayList arrayList2 = new ArrayList(list.size());
                int size3 = list.size();
                int iG3 = Integer.MIN_VALUE;
                int iG4 = Integer.MIN_VALUE;
                int iMax3 = 0;
                for (int i8 = 0; i8 < size3; i8++) {
                    androidx.compose.ui.layout.t1 t1VarR3 = ((androidx.compose.ui.layout.y0) list.get(i8)).R(j3);
                    arrayList2.add(t1VarR3);
                    androidx.compose.ui.layout.s sVar = androidx.compose.ui.layout.b.f7615a;
                    if (t1VarR3.g0(sVar) != Integer.MIN_VALUE && (iG3 == Integer.MIN_VALUE || t1VarR3.g0(sVar) < iG3)) {
                        iG3 = t1VarR3.g0(sVar);
                    }
                    androidx.compose.ui.layout.s sVar2 = androidx.compose.ui.layout.b.b;
                    if (t1VarR3.g0(sVar2) != Integer.MIN_VALUE && (iG4 == Integer.MIN_VALUE || t1VarR3.g0(sVar2) > iG4)) {
                        iG4 = t1VarR3.g0(sVar2);
                    }
                    iMax3 = Math.max(iMax3, t1VarR3.b);
                }
                int iMax4 = Math.max(b1Var.S((iG3 == iG4 || !(iG3 != Integer.MIN_VALUE && iG4 != Integer.MIN_VALUE)) ? 48.0f : 68.0f), iMax3);
                return b1Var.c0(androidx.compose.ui.unit.b.i(j3), iMax4, kotlin.collections.p0.c(), new x3(arrayList2, iMax4, 0));
            case 2:
                ArrayList arrayList3 = new ArrayList();
                ArrayList arrayList4 = new ArrayList();
                ArrayList arrayList5 = new ArrayList();
                Ref$IntRef ref$IntRef = new Ref$IntRef();
                Ref$IntRef ref$IntRef2 = new Ref$IntRef();
                ArrayList arrayList6 = new ArrayList();
                Ref$IntRef ref$IntRef3 = new Ref$IntRef();
                Ref$IntRef ref$IntRef4 = new Ref$IntRef();
                long jB = androidx.compose.ui.unit.c.b(0, androidx.compose.ui.unit.b.i(j2), 0, 0, 13);
                int size4 = list.size();
                while (i2 < size4) {
                    androidx.compose.ui.layout.t1 t1VarR4 = ((androidx.compose.ui.layout.y0) list.get(i2)).R(jB);
                    if (!arrayList6.isEmpty()) {
                        ArrayList arrayList7 = arrayList3;
                        if (b1Var.S(f2) + ref$IntRef3.f87427a + t1VarR4.f7711a <= androidx.compose.ui.unit.b.i(j2)) {
                            arrayList3 = arrayList7;
                        } else {
                            arrayList3 = arrayList7;
                            c(arrayList3, ref$IntRef2, b1Var, arrayList6, arrayList4, ref$IntRef4, arrayList5, ref$IntRef, ref$IntRef3);
                        }
                    }
                    if (!arrayList6.isEmpty()) {
                        ref$IntRef3.f87427a = b1Var.S(8.0f) + ref$IntRef3.f87427a;
                    }
                    arrayList6.add(t1VarR4);
                    ref$IntRef3.f87427a += t1VarR4.f7711a;
                    ref$IntRef4.f87427a = Math.max(ref$IntRef4.f87427a, t1VarR4.b);
                    i2++;
                    f2 = 8.0f;
                    arrayList3 = arrayList3;
                    jB = jB;
                }
                ArrayList arrayList8 = arrayList3;
                if (arrayList6.isEmpty()) {
                    arrayList = arrayList8;
                } else {
                    arrayList = arrayList8;
                    c(arrayList, ref$IntRef2, b1Var, arrayList6, arrayList4, ref$IntRef4, arrayList5, ref$IntRef, ref$IntRef3);
                }
                int i9 = androidx.compose.ui.unit.b.i(j2) != Integer.MAX_VALUE ? androidx.compose.ui.unit.b.i(j2) : Math.max(ref$IntRef.f87427a, androidx.compose.ui.unit.b.k(j2));
                return b1Var.c0(i9, Math.max(ref$IntRef2.f87427a, androidx.compose.ui.unit.b.j(j2)), kotlin.collections.p0.c(), new g(arrayList, b1Var, i9, arrayList5, 0));
            default:
                int size5 = list.size();
                int i10 = 0;
                while (i10 < size5) {
                    androidx.compose.ui.layout.y0 y0Var3 = (androidx.compose.ui.layout.y0) list.get(i10);
                    if (Intrinsics.e(androidx.compose.ui.layout.f0.e(y0Var3), "action")) {
                        androidx.compose.ui.layout.t1 t1VarR5 = y0Var3.R(j3);
                        int i11 = (androidx.compose.ui.unit.b.i(j3) - t1VarR5.f7711a) - b1Var.S(8.0f);
                        int iK = androidx.compose.ui.unit.b.k(j3);
                        if (i11 < iK) {
                            i11 = iK;
                        }
                        int size6 = list.size();
                        int i12 = 0;
                        while (i12 < size6) {
                            androidx.compose.ui.layout.y0 y0Var4 = (androidx.compose.ui.layout.y0) list.get(i12);
                            if (Intrinsics.e(androidx.compose.ui.layout.f0.e(y0Var4), ComposeSessionReplayConstants.HtmlElements.INPUT_TYPE_TEXT)) {
                                androidx.compose.ui.layout.t1 t1VarR6 = y0Var4.R(androidx.compose.ui.unit.b.b(j3, 0, i11, 0, 0, 9));
                                androidx.compose.ui.layout.s sVar3 = androidx.compose.ui.layout.b.f7615a;
                                int iG5 = t1VarR6.g0(sVar3);
                                int iG6 = t1VarR6.g0(androidx.compose.ui.layout.b.b);
                                boolean z = iG5 == iG6 || !(iG5 != Integer.MIN_VALUE && iG6 != Integer.MIN_VALUE);
                                int i13 = androidx.compose.ui.unit.b.i(j2) - t1VarR5.f7711a;
                                if (z) {
                                    iMax = Math.max(b1Var.S(48.0f), t1VarR5.b);
                                    iS = (iMax - t1VarR6.b) / 2;
                                    int iG7 = t1VarR5.g0(sVar3);
                                    if (iG7 != Integer.MIN_VALUE) {
                                        i2 = (iG5 + iS) - iG7;
                                    }
                                } else {
                                    iS = b1Var.S(30.0f) - iG5;
                                    iMax = Math.max(b1Var.S(68.0f), t1VarR6.b + iS);
                                    i2 = (iMax - t1VarR5.b) / 2;
                                }
                                return b1Var.c0(androidx.compose.ui.unit.b.i(j2), iMax, kotlin.collections.p0.c(), new w3(t1VarR6, iS, t1VarR5, i13, i2));
                            }
                            i12++;
                            j3 = j2;
                        }
                        androidx.compose.ui.util.a.c("Collection contains no element matching the predicate.");
                        androidx.work.impl.model.p.e();
                        return null;
                    }
                    i10++;
                    j3 = j2;
                }
                androidx.compose.ui.util.a.c("Collection contains no element matching the predicate.");
                androidx.work.impl.model.p.e();
                return null;
        }
    }
}
