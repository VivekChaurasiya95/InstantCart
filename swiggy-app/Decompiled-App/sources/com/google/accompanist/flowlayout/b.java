package com.google.accompanist.flowlayout;

import androidx.compose.foundation.layout.j;
import androidx.compose.ui.layout.a1;
import androidx.compose.ui.layout.b1;
import androidx.compose.ui.layout.s1;
import androidx.compose.ui.layout.t1;
import androidx.compose.ui.layout.w;
import androidx.compose.ui.layout.y0;
import androidx.compose.ui.layout.z0;
import androidx.compose.ui.unit.LayoutDirection;
import androidx.work.impl.model.p;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.collections.a0;
import kotlin.collections.p0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Ref$IntRef;

/* JADX INFO: loaded from: classes3.dex */
public final class b implements z0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ LayoutOrientation f16552a;
    public final /* synthetic */ SizeMode b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ MainAxisAlignment f16553c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final /* synthetic */ MainAxisAlignment f16554d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final /* synthetic */ FlowCrossAxisAlignment f16555e;

    public b(LayoutOrientation layoutOrientation, SizeMode sizeMode, MainAxisAlignment mainAxisAlignment, MainAxisAlignment mainAxisAlignment2, FlowCrossAxisAlignment flowCrossAxisAlignment) {
        this.f16552a = layoutOrientation;
        this.b = sizeMode;
        this.f16553c = mainAxisAlignment;
        this.f16554d = mainAxisAlignment2;
        this.f16555e = flowCrossAxisAlignment;
    }

    public static final void c(ArrayList arrayList, Ref$IntRef ref$IntRef, b1 b1Var, ArrayList arrayList2, ArrayList arrayList3, Ref$IntRef ref$IntRef2, ArrayList arrayList4, Ref$IntRef ref$IntRef3, Ref$IntRef ref$IntRef4) {
        if (!arrayList.isEmpty()) {
            ref$IntRef.f87427a = b1Var.S(in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO) + ref$IntRef.f87427a;
        }
        arrayList.add(CollectionsKt.E0(arrayList2));
        arrayList3.add(Integer.valueOf(ref$IntRef2.f87427a));
        arrayList4.add(Integer.valueOf(ref$IntRef.f87427a));
        ref$IntRef.f87427a += ref$IntRef2.f87427a;
        ref$IntRef3.f87427a = Math.max(ref$IntRef3.f87427a, ref$IntRef4.f87427a);
        arrayList2.clear();
        ref$IntRef4.f87427a = 0;
        ref$IntRef2.f87427a = 0;
    }

    @Override // androidx.compose.ui.layout.z0
    public final int maxIntrinsicHeight(w wVar, List list, int i2) {
        return super.maxIntrinsicHeight(wVar, list, i2);
    }

    @Override // androidx.compose.ui.layout.z0
    public final int maxIntrinsicWidth(w wVar, List list, int i2) {
        return super.maxIntrinsicWidth(wVar, list, i2);
    }

    @Override // androidx.compose.ui.layout.z0
    /* JADX INFO: renamed from: measure-3p2s80s */
    public final a1 mo3measure3p2s80s(final b1 b1Var, List list, long j2) {
        Ref$IntRef ref$IntRef;
        final ArrayList arrayList;
        ArrayList arrayList2;
        b1 b1Var2 = b1Var;
        b1Var2.getClass();
        list.getClass();
        ArrayList arrayList3 = new ArrayList();
        final ArrayList arrayList4 = new ArrayList();
        final ArrayList arrayList5 = new ArrayList();
        Ref$IntRef ref$IntRef2 = new Ref$IntRef();
        Ref$IntRef ref$IntRef3 = new Ref$IntRef();
        ArrayList arrayList6 = new ArrayList();
        Ref$IntRef ref$IntRef4 = new Ref$IntRef();
        Ref$IntRef ref$IntRef5 = new Ref$IntRef();
        LayoutOrientation layoutOrientation = LayoutOrientation.Horizontal;
        LayoutOrientation layoutOrientation2 = this.f16552a;
        int iK = layoutOrientation2 == layoutOrientation ? androidx.compose.ui.unit.b.k(j2) : androidx.compose.ui.unit.b.j(j2);
        int i2 = layoutOrientation2 == layoutOrientation ? androidx.compose.ui.unit.b.i(j2) : androidx.compose.ui.unit.b.h(j2);
        int iJ = layoutOrientation2 == layoutOrientation ? androidx.compose.ui.unit.b.j(j2) : androidx.compose.ui.unit.b.k(j2);
        long jB = layoutOrientation2 == layoutOrientation ? androidx.compose.ui.unit.c.b(0, i2, 0, 0, 13) : androidx.compose.ui.unit.c.b(0, 0, 0, i2, 7);
        int i3 = iJ;
        long j3 = jB;
        Iterator it = list.iterator();
        while (it.hasNext()) {
            ArrayList arrayList7 = arrayList3;
            t1 t1VarR = ((y0) it.next()).R(j3);
            int i4 = i3;
            if (arrayList6.isEmpty()) {
                arrayList2 = arrayList7;
            } else {
                Ref$IntRef ref$IntRef6 = ref$IntRef3;
                if ((layoutOrientation2 == LayoutOrientation.Horizontal ? t1VarR.f7711a : t1VarR.b) + b1Var2.S(in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO) + ref$IntRef4.f87427a <= i2) {
                    ref$IntRef3 = ref$IntRef6;
                    arrayList2 = arrayList7;
                } else {
                    ref$IntRef3 = ref$IntRef6;
                    arrayList2 = arrayList7;
                    c(arrayList2, ref$IntRef3, b1Var2, arrayList6, arrayList4, ref$IntRef5, arrayList5, ref$IntRef2, ref$IntRef4);
                }
            }
            ArrayList arrayList8 = arrayList2;
            if (!arrayList6.isEmpty()) {
                ref$IntRef4.f87427a = b1Var2.S(in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO) + ref$IntRef4.f87427a;
            }
            arrayList6.add(t1VarR);
            int i5 = ref$IntRef4.f87427a;
            Ref$IntRef ref$IntRef7 = ref$IntRef3;
            LayoutOrientation layoutOrientation3 = LayoutOrientation.Horizontal;
            ref$IntRef4.f87427a = (layoutOrientation2 == layoutOrientation3 ? t1VarR.f7711a : t1VarR.b) + i5;
            ref$IntRef5.f87427a = Math.max(ref$IntRef5.f87427a, layoutOrientation2 == layoutOrientation3 ? t1VarR.b : t1VarR.f7711a);
            b1Var2 = b1Var;
            i3 = i4;
            ref$IntRef3 = ref$IntRef7;
            arrayList3 = arrayList8;
        }
        ArrayList arrayList9 = arrayList3;
        Ref$IntRef ref$IntRef8 = ref$IntRef3;
        int i6 = i3;
        if (arrayList6.isEmpty()) {
            ref$IntRef = ref$IntRef8;
            arrayList = arrayList9;
        } else {
            ref$IntRef = ref$IntRef8;
            arrayList = arrayList9;
            c(arrayList, ref$IntRef, b1Var, arrayList6, arrayList4, ref$IntRef5, arrayList5, ref$IntRef2, ref$IntRef4);
        }
        if (i2 == Integer.MAX_VALUE || this.b != SizeMode.Expand) {
            i2 = Math.max(ref$IntRef2.f87427a, iK);
        }
        final int i7 = i2;
        int iMax = Math.max(ref$IntRef.f87427a, i6);
        LayoutOrientation layoutOrientation4 = LayoutOrientation.Horizontal;
        final LayoutOrientation layoutOrientation5 = this.f16552a;
        int i8 = layoutOrientation5 == layoutOrientation4 ? i7 : iMax;
        int i9 = layoutOrientation5 == layoutOrientation4 ? iMax : i7;
        final MainAxisAlignment mainAxisAlignment = this.f16554d;
        final FlowCrossAxisAlignment flowCrossAxisAlignment = this.f16555e;
        final MainAxisAlignment mainAxisAlignment2 = this.f16553c;
        return b1Var.c0(i8, i9, p0.c(), new Function1<s1, Unit>() { // from class: com.google.accompanist.flowlayout.FlowKt$Flow$1$measure$1
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(1);
            }

            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                int i10;
                b1 b1Var3;
                LayoutOrientation layoutOrientation6;
                int iIntValue;
                s1 s1Var = (s1) obj;
                s1Var.getClass();
                ArrayList arrayList10 = arrayList;
                int i11 = 0;
                for (Object obj2 : arrayList10) {
                    int i12 = i11 + 1;
                    if (i11 < 0) {
                        a0.p();
                        throw null;
                    }
                    List list2 = (List) obj2;
                    int size = list2.size();
                    int[] iArr = new int[size];
                    int i13 = 0;
                    while (true) {
                        i10 = 1;
                        b1Var3 = b1Var;
                        layoutOrientation6 = layoutOrientation5;
                        if (i13 >= size) {
                            break;
                        }
                        t1 t1Var = (t1) list2.get(i13);
                        iArr[i13] = (layoutOrientation6 == LayoutOrientation.Horizontal ? t1Var.f7711a : t1Var.b) + (i13 < list2.size() - 1 ? b1Var3.S(in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO) : 0);
                        i13++;
                    }
                    int i14 = 0;
                    j arrangement = i11 < arrayList10.size() - 1 ? mainAxisAlignment2.getArrangement() : mainAxisAlignment.getArrangement();
                    int[] iArr2 = new int[size];
                    for (int i15 = 0; i15 < size; i15++) {
                        iArr2[i15] = 0;
                    }
                    arrangement.a(b1Var3, i7, iArr, iArr2);
                    int i16 = 0;
                    for (Object obj3 : list2) {
                        int i17 = i16 + 1;
                        if (i16 < 0) {
                            a0.p();
                            throw null;
                        }
                        t1 t1Var2 = (t1) obj3;
                        int i18 = a.f16551a[flowCrossAxisAlignment.ordinal()];
                        if (i18 != i10) {
                            ArrayList arrayList11 = arrayList4;
                            if (i18 == 2) {
                                iIntValue = ((Number) arrayList11.get(i11)).intValue() - (layoutOrientation6 == LayoutOrientation.Horizontal ? t1Var2.b : t1Var2.f7711a);
                            } else {
                                if (i18 != 3) {
                                    p.j();
                                    return null;
                                }
                                long jB2 = com.facebook.appevents.cloudbridge.c.b(i14, ((Number) arrayList11.get(i11)).intValue() - (layoutOrientation6 == LayoutOrientation.Horizontal ? t1Var2.b : t1Var2.f7711a));
                                LayoutDirection layoutDirection = LayoutDirection.Ltr;
                                iIntValue = (int) (((((long) Math.round(1.0f * (((int) (jB2 & 4294967295L)) / 2.0f))) & 4294967295L) | (((long) Math.round((((int) (jB2 >> 32)) / 2.0f) * 1.0f)) << 32)) & 4294967295L);
                            }
                        } else {
                            iIntValue = 0;
                        }
                        LayoutOrientation layoutOrientation7 = LayoutOrientation.Horizontal;
                        ArrayList arrayList12 = arrayList5;
                        if (layoutOrientation6 == layoutOrientation7) {
                            s1Var.f(t1Var2, iArr2[i16], ((Number) arrayList12.get(i11)).intValue() + iIntValue, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO);
                        } else {
                            s1Var.f(t1Var2, ((Number) arrayList12.get(i11)).intValue() + iIntValue, iArr2[i16], in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO);
                        }
                        i16 = i17;
                        i10 = 1;
                        i14 = 0;
                    }
                    i11 = i12;
                }
                return Unit.f87273a;
            }
        });
    }

    @Override // androidx.compose.ui.layout.z0
    public final int minIntrinsicHeight(w wVar, List list, int i2) {
        return super.minIntrinsicHeight(wVar, list, i2);
    }

    @Override // androidx.compose.ui.layout.z0
    public final int minIntrinsicWidth(w wVar, List list, int i2) {
        return super.minIntrinsicWidth(wVar, list, i2);
    }
}
