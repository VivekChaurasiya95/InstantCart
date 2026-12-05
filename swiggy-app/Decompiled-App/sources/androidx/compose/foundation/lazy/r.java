package androidx.compose.foundation.lazy;

import android.os.Trace;
import androidx.activity.m0;
import androidx.compose.foundation.gestures.Orientation;
import androidx.compose.foundation.layout.a2;
import androidx.compose.foundation.lazy.layout.k0;
import androidx.compose.foundation.lazy.layout.l0;
import androidx.compose.foundation.lazy.layout.s0;
import androidx.compose.foundation.lazy.layout.t0;
import androidx.compose.foundation.o1;
import androidx.compose.runtime.h1;
import androidx.compose.runtime.s2;
import androidx.compose.runtime.w2;
import androidx.compose.ui.layout.a1;
import androidx.compose.ui.layout.b2;
import androidx.compose.ui.unit.LayoutDirection;
import java.util.ArrayList;
import java.util.List;
import kotlin.collections.CollectionsKt;
import kotlin.collections.EmptyList;
import kotlin.collections.p0;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.ranges.IntRange;

/* JADX INFO: loaded from: classes3.dex */
public final class r implements s0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ d0 f4128a;
    public final /* synthetic */ boolean b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ a2 f4129c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final /* synthetic */ Function0 f4130d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final /* synthetic */ androidx.compose.foundation.layout.j f4131e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final /* synthetic */ androidx.compose.foundation.layout.g f4132f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final /* synthetic */ kotlinx.coroutines.d0 f4133g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final /* synthetic */ androidx.compose.ui.graphics.g0 f4134h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final /* synthetic */ androidx.compose.foundation.lazy.layout.h f4135i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public final /* synthetic */ androidx.compose.ui.e f4136j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public final /* synthetic */ androidx.compose.ui.f f4137k;

    public r(d0 d0Var, boolean z, a2 a2Var, kotlin.reflect.h hVar, androidx.compose.foundation.layout.j jVar, androidx.compose.foundation.layout.g gVar, kotlinx.coroutines.d0 d0Var2, androidx.compose.ui.graphics.g0 g0Var, androidx.compose.foundation.lazy.layout.h hVar2, androidx.compose.ui.e eVar, androidx.compose.ui.f fVar) {
        this.f4128a = d0Var;
        this.b = z;
        this.f4129c = a2Var;
        this.f4130d = hVar;
        this.f4131e = jVar;
        this.f4132f = gVar;
        this.f4133g = d0Var2;
        this.f4134h = g0Var;
        this.f4135i = hVar2;
        this.f4136j = eVar;
        this.f4137k = fVar;
    }

    /* JADX WARN: Code duplicated, block: B:308:0x0708  */
    /* JADX WARN: Code duplicated, block: B:309:0x070d  */
    /* JADX WARN: Code duplicated, block: B:312:0x0717  */
    /* JADX WARN: Code duplicated, block: B:313:0x071c  */
    /* JADX WARN: Code duplicated, block: B:316:0x073f  */
    /* JADX WARN: Code duplicated, block: B:318:0x0747  */
    /* JADX WARN: Code duplicated, block: B:319:0x074e  */
    /* JADX WARN: Code duplicated, block: B:320:0x0751  */
    /* JADX WARN: Code duplicated, block: B:322:0x0759  */
    /* JADX WARN: Code duplicated, block: B:324:0x0761  */
    /* JADX WARN: Code duplicated, block: B:326:0x0769  */
    /* JADX WARN: Code duplicated, block: B:328:0x0774  */
    /* JADX WARN: Code duplicated, block: B:329:0x0777  */
    /* JADX WARN: Code duplicated, block: B:331:0x077f  */
    /* JADX WARN: Code duplicated, block: B:336:0x078d  */
    /* JADX WARN: Code duplicated, block: B:339:0x07ba  */
    /* JADX WARN: Code duplicated, block: B:340:0x07bf  */
    /* JADX WARN: Code duplicated, block: B:342:0x07c2  */
    /* JADX WARN: Code duplicated, block: B:343:0x07c7  */
    /* JADX WARN: Code duplicated, block: B:346:0x07ce  */
    /* JADX WARN: Code duplicated, block: B:348:0x07d3  */
    @Override // androidx.compose.foundation.lazy.layout.s0
    public final a1 a(t0 t0Var, long j2) {
        float fE;
        long j3;
        int i2;
        int i3;
        int i4;
        int i5;
        int i6;
        int i7;
        int i8;
        int i9;
        float f2;
        v vVar;
        int i10;
        List arrayList;
        float f3;
        int i11;
        List arrayList2;
        int i12;
        q qVar;
        int i13;
        ArrayList arrayList3;
        int i14;
        k0 k0Var;
        n nVar;
        float f4;
        float f5;
        boolean z;
        boolean z2;
        int i15;
        v vVar2;
        int i16;
        v vVar3;
        int i17;
        ArrayList arrayList4;
        v vVar4;
        Integer numValueOf;
        v vVar5;
        Integer numValueOf2;
        boolean z3;
        int iIntValue;
        int iIntValue2;
        Orientation orientation;
        u uVar;
        n nVar2;
        q qVar2;
        b2 b2Var;
        v vVar6;
        v vVar7;
        int i18;
        int[] iArr;
        int i19;
        t0 t0Var2;
        b2 b2Var2 = t0Var.b;
        d0 d0Var = this.f4128a;
        d0Var.t.getValue();
        boolean z4 = d0Var.b || b2Var2.M();
        boolean z5 = this.b;
        androidx.compose.foundation.t.c(j2, z5 ? Orientation.Vertical : Orientation.Horizontal);
        a2 a2Var = this.f4129c;
        int iS = z5 ? b2Var2.S(a2Var.b(b2Var2.getLayoutDirection())) : b2Var2.S(androidx.compose.foundation.layout.k.h(a2Var, b2Var2.getLayoutDirection()));
        int iS2 = z5 ? b2Var2.S(a2Var.c(b2Var2.getLayoutDirection())) : b2Var2.S(androidx.compose.foundation.layout.k.g(a2Var, b2Var2.getLayoutDirection()));
        int iS3 = b2Var2.S(a2Var.d());
        int iS4 = b2Var2.S(a2Var.a()) + iS3;
        int i20 = iS + iS2;
        int i21 = z5 ? iS4 : i20;
        int i22 = z5 ? iS3 : !z5 ? iS : iS2;
        int i23 = i21 - i22;
        long jI = androidx.compose.ui.unit.c.i(-i20, -iS4, j2);
        n nVar3 = (n) this.f4130d.invoke();
        d dVar = nVar3.f4102c;
        int i24 = androidx.compose.ui.unit.b.i(jI);
        int iH = androidx.compose.ui.unit.b.h(jI);
        ((s2) dVar.f3755a).j(i24);
        ((s2) dVar.b).j(iH);
        androidx.compose.foundation.layout.g gVar = this.f4132f;
        androidx.compose.foundation.layout.j jVar = this.f4131e;
        if (z5) {
            if (jVar == null) {
                throw defpackage.w.x("null verticalArrangement when isVertical == true");
            }
            fE = jVar.e();
        } else {
            if (gVar == null) {
                throw defpackage.w.x("null horizontalAlignment when isVertical == false");
            }
            fE = gVar.e();
        }
        int iS5 = b2Var2.S(fE);
        int iB = nVar3.b();
        long j4 = (((long) iS) << 32) | (((long) iS3) & 4294967295L);
        int iH2 = z5 ? androidx.compose.ui.unit.b.h(j2) - iS4 : androidx.compose.ui.unit.b.i(j2) - i20;
        int i25 = i22;
        q qVar3 = new q(jI, this.b, nVar3, t0Var, iB, iS5, this.f4136j, this.f4137k, i25, i23, j4, this.f4128a);
        int i26 = iB;
        androidx.compose.runtime.snapshots.f fVarD = androidx.compose.runtime.snapshots.q.d();
        Function1 function1E = fVarD != null ? fVarD.e() : null;
        androidx.compose.runtime.snapshots.f fVarG = androidx.compose.runtime.snapshots.q.g(fVarD);
        try {
            z zVar = d0Var.f3759e;
            int iA = zVar.a();
            int iE = l0.e(iA, nVar3, zVar.f4290e);
            if (iA != iE) {
                ((s2) zVar.b).j(iE);
                zVar.f4291f.b(iA);
            }
            int iB2 = zVar.b();
            androidx.compose.runtime.snapshots.q.j(fVarD, fVarG, function1E);
            List listD = l0.d(nVar3, d0Var.s, d0Var.p);
            float fFloatValue = (b2Var2.M() || !z4) ? d0Var.f3762h : ((Number) ((w2) ((androidx.compose.animation.core.j) d0Var.x.b).b).getValue()).floatValue();
            k0 k0Var2 = d0Var.o;
            boolean zM = b2Var2.M();
            h1 h1Var = d0Var.w;
            boolean z6 = d0Var.f3763i;
            if (i25 < 0) {
                androidx.compose.foundation.internal.a.a("invalid beforeContentPadding");
            }
            if (i23 < 0) {
                androidx.compose.foundation.internal.a.a("invalid afterContentPadding");
            }
            n nVar4 = qVar3.f4117c;
            boolean z7 = this.b;
            kotlinx.coroutines.d0 d0Var2 = this.f4133g;
            androidx.compose.ui.graphics.g0 g0Var = this.f4134h;
            int i27 = iB2;
            if (i26 <= 0) {
                int iK = androidx.compose.ui.unit.b.k(jI);
                int iJ = androidx.compose.ui.unit.b.j(jI);
                k0Var2.d(0, iK, iJ, new ArrayList(), nVar4.f4103d, qVar3, z7, zM, 1, z4, 0, 0, d0Var2, g0Var);
                if (!zM) {
                    long jB = k0Var2.b();
                    if (!androidx.compose.ui.unit.m.b(jB, 0L)) {
                        iK = androidx.compose.ui.unit.c.g((int) (jB >> 32), jI);
                        iJ = androidx.compose.ui.unit.c.f((int) (jB & 4294967295L), jI);
                    }
                }
                b2Var = b2Var2;
                nVar2 = nVar4;
                uVar = new u(null, 0, false, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, b2Var2.c0(androidx.compose.ui.unit.c.g(iK + i20, j2), androidx.compose.ui.unit.c.f(iJ + iS4, j2), p0.c(), new m0(28)), in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, false, d0Var2, t0Var, qVar3.f4119e, EmptyList.f87280a, -i25, iH2 + i23, 0, z7 ? Orientation.Vertical : Orientation.Horizontal, i23, iS5);
                qVar2 = qVar3;
            } else {
                int i28 = iH2;
                if (iE >= i26) {
                    iE = i26 - 1;
                    i27 = 0;
                }
                int iRound = Math.round(fFloatValue);
                int i29 = i27 - iRound;
                if (iE == 0 && i29 < 0) {
                    iRound += i29;
                    i29 = 0;
                }
                kotlin.collections.r rVar = new kotlin.collections.r();
                int i30 = iE;
                int i31 = -i25;
                int i32 = i31 + (iS5 < 0 ? iS5 : 0);
                float f6 = fFloatValue;
                int i33 = i29 + i32;
                int i34 = i30;
                int iMax = 0;
                while (true) {
                    j3 = qVar3.f4119e;
                    if (i33 >= 0 || i34 <= 0) {
                        break;
                    }
                    int i35 = iRound;
                    int i36 = i34 - 1;
                    v vVarJ = qVar3.J(i36, j3);
                    rVar.add(0, vVarJ);
                    iMax = Math.max(iMax, vVarJ.r);
                    i33 += vVarJ.q;
                    i34 = i36;
                    iRound = i35;
                }
                int i37 = iRound;
                if (i33 < i32) {
                    i2 = i37 - (i32 - i33);
                    i33 = i32;
                } else {
                    i2 = i37;
                }
                int i38 = i33 - i32;
                int i39 = i28 + i23;
                int i40 = i39 >= 0 ? i39 : 0;
                int i41 = iMax;
                int i42 = i38;
                int i43 = -i38;
                int i44 = i34;
                int i45 = 0;
                boolean z8 = false;
                while (i45 < rVar.size()) {
                    if (i43 >= i40) {
                        rVar.remove(i45);
                        z8 = true;
                    } else {
                        i44++;
                        i43 += ((v) rVar.get(i45)).q;
                        i45++;
                    }
                }
                int iMax2 = i41;
                int i46 = i44;
                boolean z9 = z8;
                while (i46 < i26 && (i43 < i40 || i43 <= 0 || rVar.isEmpty())) {
                    int i47 = i40;
                    v vVarJ2 = qVar3.J(i46, j3);
                    int i48 = i26;
                    int i49 = vVarJ2.q;
                    i43 += i49;
                    if (i43 <= i32) {
                        i19 = i32;
                        if (i46 != i48 - 1) {
                            i42 -= i49;
                            i34 = i46 + 1;
                            z9 = true;
                        }
                        i46++;
                        i40 = i47;
                        i32 = i19;
                        i26 = i48;
                    } else {
                        i19 = i32;
                    }
                    int iMax3 = Math.max(iMax2, vVarJ2.r);
                    rVar.addLast(vVarJ2);
                    iMax2 = iMax3;
                    i46++;
                    i40 = i47;
                    i32 = i19;
                    i26 = i48;
                }
                int i50 = i26;
                if (i43 < i28) {
                    int i51 = i28 - i43;
                    int i52 = i43 + i51;
                    int i53 = i42 - i51;
                    while (i53 < i25 && i34 > 0) {
                        int i54 = i34 - 1;
                        int i55 = i53;
                        v vVarJ3 = qVar3.J(i54, j3);
                        rVar.add(0, vVarJ3);
                        iMax2 = Math.max(iMax2, vVarJ3.r);
                        i53 = i55 + vVarJ3.q;
                        i34 = i54;
                        i52 = i52;
                    }
                    int i56 = i53;
                    int i57 = i52;
                    i3 = i2;
                    int i58 = i3 + i51;
                    if (i56 < 0) {
                        i4 = iMax2;
                        i5 = i34;
                        i6 = i58 + i56;
                        i7 = i57 + i56;
                        i8 = 0;
                    } else {
                        i4 = iMax2;
                        i5 = i34;
                        i8 = i56;
                        i7 = i57;
                        i6 = i58;
                    }
                } else {
                    i3 = i2;
                    i4 = iMax2;
                    i5 = i34;
                    i6 = i3;
                    i7 = i43;
                    i8 = i42;
                }
                int i59 = i4;
                if (Integer.signum(Math.round(f6)) != Integer.signum(i6) || Math.abs(Math.round(f6)) < Math.abs(i6)) {
                    i9 = i6;
                    f2 = f6;
                } else {
                    i9 = i6;
                    f2 = i9;
                }
                float f7 = f6 - f2;
                float f8 = in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO;
                if (zM && i9 > i3 && f7 <= in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO) {
                    f8 = (i9 - i3) + f7;
                }
                float f9 = f8;
                if (i8 < 0) {
                    androidx.compose.foundation.internal.a.a("negative currentFirstItemScrollOffset");
                }
                int i60 = -i8;
                v vVar8 = (v) rVar.first();
                if (i25 > 0 || iS5 < 0) {
                    int size = rVar.size();
                    v vVar9 = vVar8;
                    int i61 = 0;
                    while (i61 < size) {
                        int i62 = size;
                        int i63 = ((v) rVar.get(i61)).q;
                        if (i8 == 0 || i63 > i8 || i61 == rVar.size() - 1) {
                            break;
                        }
                        i8 -= i63;
                        i61++;
                        vVar9 = (v) rVar.get(i61);
                        size = i62;
                    }
                    vVar = vVar9;
                } else {
                    vVar = vVar8;
                }
                int i64 = i8;
                int iMax4 = Math.max(0, i5);
                int i65 = i5 - 1;
                if (iMax4 <= i65) {
                    List arrayList5 = null;
                    while (true) {
                        if (arrayList5 == null) {
                            arrayList5 = new ArrayList();
                        }
                        i10 = i46;
                        arrayList = arrayList5;
                        arrayList.add(qVar3.J(i65, j3));
                        if (i65 == iMax4) {
                            break;
                        }
                        i65--;
                        arrayList5 = arrayList;
                        i46 = i10;
                    }
                } else {
                    i10 = i46;
                    arrayList = null;
                }
                List list = listD;
                int size2 = list.size() - 1;
                if (size2 >= 0) {
                    while (true) {
                        int i66 = size2 - 1;
                        int iIntValue3 = ((Number) listD.get(size2)).intValue();
                        if (iIntValue3 < iMax4) {
                            if (arrayList == null) {
                                arrayList = new ArrayList();
                            }
                            arrayList.add(qVar3.J(iIntValue3, j3));
                        }
                        if (i66 < 0) {
                            break;
                        }
                        size2 = i66;
                    }
                }
                if (arrayList == null) {
                    arrayList = EmptyList.f87280a;
                }
                int size3 = arrayList.size();
                int iMax5 = i59;
                for (int i67 = 0; i67 < size3; i67++) {
                    iMax5 = Math.max(iMax5, ((v) arrayList.get(i67)).r);
                }
                int iMin = Math.min(((v) CollectionsKt.c0(rVar)).f4273a, i50 - 1);
                int i68 = ((v) CollectionsKt.c0(rVar)).f4273a + 1;
                if (i68 <= iMin) {
                    List arrayList6 = null;
                    while (true) {
                        if (arrayList6 == null) {
                            arrayList6 = new ArrayList();
                        }
                        f3 = f2;
                        i11 = iMax5;
                        arrayList2 = arrayList6;
                        arrayList2.add(qVar3.J(i68, j3));
                        if (i68 == iMin) {
                            break;
                        }
                        i68++;
                        arrayList6 = arrayList2;
                        iMax5 = i11;
                        f2 = f3;
                    }
                } else {
                    f3 = f2;
                    i11 = iMax5;
                    arrayList2 = null;
                }
                if (arrayList2 != null && ((v) CollectionsKt.c0(arrayList2)).f4273a > iMin) {
                    iMin = ((v) CollectionsKt.c0(arrayList2)).f4273a;
                }
                int size4 = list.size();
                int i69 = 0;
                while (i69 < size4) {
                    List list2 = listD;
                    int iIntValue4 = ((Number) listD.get(i69)).intValue();
                    if (iIntValue4 > iMin) {
                        if (arrayList2 == null) {
                            arrayList2 = new ArrayList();
                        }
                        arrayList2.add(qVar3.J(iIntValue4, j3));
                    }
                    i69++;
                    listD = list2;
                }
                if (arrayList2 == null) {
                    arrayList2 = EmptyList.f87280a;
                }
                int size5 = arrayList2.size();
                int iMax6 = i11;
                for (int i70 = 0; i70 < size5; i70++) {
                    iMax6 = Math.max(iMax6, ((v) arrayList2.get(i70)).r);
                }
                boolean z10 = Intrinsics.e(vVar, rVar.first()) && arrayList.isEmpty() && arrayList2.isEmpty();
                int iG = androidx.compose.ui.unit.c.g(z7 ? iMax6 : i7, jI);
                if (z7) {
                    iMax6 = i7;
                }
                int iF = androidx.compose.ui.unit.c.f(iMax6, jI);
                int i71 = z7 ? iF : iG;
                boolean z11 = i7 < Math.min(i71, i28);
                if (z11 && i60 != 0) {
                    androidx.compose.foundation.internal.a.c("non-zero itemsScrollOffset");
                }
                boolean z12 = z10;
                ArrayList arrayList7 = new ArrayList(arrayList2.size() + arrayList.size() + rVar.size());
                if (z11) {
                    if (!arrayList.isEmpty() || !arrayList2.isEmpty()) {
                        androidx.compose.foundation.internal.a.a("no extra items");
                    }
                    int size6 = rVar.size();
                    int[] iArr2 = new int[size6];
                    for (int i72 = 0; i72 < size6; i72++) {
                        iArr2[i72] = ((v) rVar.get(i72)).p;
                    }
                    int[] iArr3 = new int[size6];
                    if (z7) {
                        if (jVar == null) {
                            throw defpackage.w.x("null verticalArrangement when isVertical == true");
                        }
                        jVar.a(t0Var, i71, iArr2, iArr3);
                        iArr = iArr3;
                        i18 = 0;
                    } else {
                        if (gVar == null) {
                            throw defpackage.w.x("null horizontalArrangement when isVertical == false");
                        }
                        i18 = 0;
                        iArr = iArr3;
                        gVar.z(t0Var, i71, iArr2, LayoutDirection.Ltr, iArr);
                    }
                    IntRange intRangeZ = kotlin.collections.x.z(iArr);
                    int i73 = intRangeZ.b;
                    int i74 = intRangeZ.f87488c;
                    if ((i74 > 0 && i73 >= 0) || (i74 < 0 && i73 <= 0)) {
                        int i75 = i18;
                        while (true) {
                            int i76 = iArr[i75];
                            v vVar10 = (v) rVar.get(i75);
                            vVar10.m(i76, iG, iF);
                            arrayList7.add(vVar10);
                            if (i75 == i73) {
                                break;
                            }
                            i75 += i74;
                        }
                    }
                } else {
                    i28 = i28;
                    vVar = vVar;
                    int size7 = arrayList.size();
                    int i77 = i60;
                    for (int i78 = 0; i78 < size7; i78++) {
                        v vVar11 = (v) arrayList.get(i78);
                        i77 -= vVar11.q;
                        vVar11.m(i77, iG, iF);
                        arrayList7.add(vVar11);
                    }
                    int size8 = rVar.size();
                    int i79 = i60;
                    for (int i80 = 0; i80 < size8; i80++) {
                        v vVar12 = (v) rVar.get(i80);
                        vVar12.m(i79, iG, iF);
                        arrayList7.add(vVar12);
                        i79 += vVar12.q;
                    }
                    int size9 = arrayList2.size();
                    for (int i81 = 0; i81 < size9; i81++) {
                        v vVar13 = (v) arrayList2.get(i81);
                        vVar13.m(i79, iG, iF);
                        arrayList7.add(vVar13);
                        i79 += vVar13.q;
                    }
                }
                if (z6) {
                    i12 = i7;
                    qVar = qVar3;
                    i13 = iF;
                    arrayList3 = arrayList7;
                    i14 = i64;
                    k0Var = k0Var2;
                    nVar = nVar4;
                    f4 = f3;
                } else {
                    f4 = f3;
                    nVar = nVar4;
                    int i82 = i7;
                    i14 = i64;
                    k0Var = k0Var2;
                    k0Var.d((int) f4, iG, iF, arrayList7, nVar.f4103d, qVar3, z7, zM, 1, z4, i14, i82, d0Var2, g0Var);
                    i13 = iF;
                    arrayList3 = arrayList7;
                    qVar = qVar3;
                    i12 = i82;
                }
                if (zM) {
                    f5 = f4;
                    z = zM;
                } else {
                    long jB2 = k0Var.b();
                    f5 = f4;
                    z = zM;
                    if (!androidx.compose.ui.unit.m.b(jB2, 0L)) {
                        int i83 = z7 ? i13 : iG;
                        z2 = z7;
                        iG = androidx.compose.ui.unit.c.g(Math.max(iG, (int) (jB2 >> 32)), jI);
                        int iF2 = androidx.compose.ui.unit.c.f(Math.max(i13, (int) (jB2 & 4294967295L)), jI);
                        int i84 = z2 ? iF2 : iG;
                        if (i84 != i83) {
                            int size10 = arrayList3.size();
                            for (int i85 = 0; i85 < size10; i85++) {
                                v vVar14 = (v) arrayList3.get(i85);
                                vVar14.t = i84;
                                vVar14.v = vVar14.f4279h + i84;
                            }
                        }
                        i15 = iF2;
                    }
                    int i86 = iG;
                    vVar2 = (v) rVar.c();
                    if (vVar2 != null) {
                        i16 = vVar2.f4273a;
                    } else {
                        i16 = 0;
                    }
                    vVar3 = (v) rVar.f();
                    if (vVar3 != null) {
                        i17 = vVar3.f4273a;
                    } else {
                        i17 = 0;
                    }
                    nVar.b.getClass();
                    arrayList4 = arrayList3;
                    List listE = androidx.compose.foundation.lazy.layout.r.e(this.f4135i, i16, i17, arrayList4, androidx.collection.o.f2176a, i25, i86, i15, new o1(qVar, 4));
                    if (z12) {
                        vVar7 = (v) CollectionsKt.firstOrNull(arrayList4);
                        if (vVar7 != null) {
                            numValueOf = Integer.valueOf(vVar7.f4273a);
                        } else {
                            numValueOf = null;
                        }
                    } else {
                        vVar4 = (v) rVar.c();
                        if (vVar4 != null) {
                            numValueOf = Integer.valueOf(vVar4.f4273a);
                        } else {
                            numValueOf = null;
                        }
                    }
                    if (z12) {
                        vVar6 = (v) CollectionsKt.d0(arrayList4);
                        if (vVar6 != null) {
                            numValueOf2 = Integer.valueOf(vVar6.f4273a);
                        } else {
                            numValueOf2 = null;
                        }
                    } else {
                        vVar5 = (v) rVar.f();
                        if (vVar5 != null) {
                            numValueOf2 = Integer.valueOf(vVar5.f4273a);
                        } else {
                            numValueOf2 = null;
                        }
                    }
                    if (i10 >= i50 || i12 > i28) {
                        z3 = true;
                    } else {
                        z3 = false;
                    }
                    a1 a1VarC0 = b2Var2.c0(androidx.compose.ui.unit.c.g(i86 + i20, j2), androidx.compose.ui.unit.c.f(i15 + iS4, j2), p0.c(), new t(h1Var, arrayList4, listE, z, 0));
                    if (numValueOf != null) {
                        iIntValue = numValueOf.intValue();
                    } else {
                        iIntValue = 0;
                    }
                    if (numValueOf2 != null) {
                        iIntValue2 = numValueOf2.intValue();
                    } else {
                        iIntValue2 = 0;
                    }
                    List listG = l0.g(iIntValue, iIntValue2, arrayList4, listE);
                    if (z2) {
                        orientation = Orientation.Vertical;
                    } else {
                        orientation = Orientation.Horizontal;
                    }
                    nVar2 = nVar;
                    qVar2 = qVar;
                    b2Var = b2Var2;
                    uVar = new u(vVar, i14, z3, f5, a1VarC0, f9, z9, d0Var2, t0Var, qVar.f4119e, listG, i31, i39, i50, orientation, i23, iS5);
                }
                z2 = z7;
                i15 = i13;
                int i87 = iG;
                vVar2 = (v) rVar.c();
                if (vVar2 != null) {
                    i16 = vVar2.f4273a;
                } else {
                    i16 = 0;
                }
                vVar3 = (v) rVar.f();
                if (vVar3 != null) {
                    i17 = vVar3.f4273a;
                } else {
                    i17 = 0;
                }
                nVar.b.getClass();
                arrayList4 = arrayList3;
                List listE2 = androidx.compose.foundation.lazy.layout.r.e(this.f4135i, i16, i17, arrayList4, androidx.collection.o.f2176a, i25, i87, i15, new o1(qVar, 4));
                if (z12) {
                    vVar7 = (v) CollectionsKt.firstOrNull(arrayList4);
                    if (vVar7 != null) {
                        numValueOf = Integer.valueOf(vVar7.f4273a);
                    } else {
                        numValueOf = null;
                    }
                } else {
                    vVar4 = (v) rVar.c();
                    if (vVar4 != null) {
                        numValueOf = Integer.valueOf(vVar4.f4273a);
                    } else {
                        numValueOf = null;
                    }
                }
                if (z12) {
                    vVar6 = (v) CollectionsKt.d0(arrayList4);
                    if (vVar6 != null) {
                        numValueOf2 = Integer.valueOf(vVar6.f4273a);
                    } else {
                        numValueOf2 = null;
                    }
                } else {
                    vVar5 = (v) rVar.f();
                    if (vVar5 != null) {
                        numValueOf2 = Integer.valueOf(vVar5.f4273a);
                    } else {
                        numValueOf2 = null;
                    }
                }
                if (i10 >= i50) {
                    z3 = true;
                } else {
                    z3 = true;
                }
                a1 a1VarC1 = b2Var2.c0(androidx.compose.ui.unit.c.g(i87 + i20, j2), androidx.compose.ui.unit.c.f(i15 + iS4, j2), p0.c(), new t(h1Var, arrayList4, listE2, z, 0));
                if (numValueOf != null) {
                    iIntValue = numValueOf.intValue();
                } else {
                    iIntValue = 0;
                }
                if (numValueOf2 != null) {
                    iIntValue2 = numValueOf2.intValue();
                } else {
                    iIntValue2 = 0;
                }
                List listG2 = l0.g(iIntValue, iIntValue2, arrayList4, listE2);
                if (z2) {
                    orientation = Orientation.Vertical;
                } else {
                    orientation = Orientation.Horizontal;
                }
                nVar2 = nVar;
                qVar2 = qVar;
                b2Var = b2Var2;
                uVar = new u(vVar, i14, z3, f5, a1VarC1, f9, z9, d0Var2, t0Var, qVar.f4119e, listG2, i31, i39, i50, orientation, i23, iS5);
            }
            u uVar2 = uVar;
            d0Var.g(uVar2, b2Var.M(), false);
            Object obj = d0Var.f3756a;
            androidx.compose.foundation.lazy.layout.f fVar = obj instanceof androidx.compose.foundation.lazy.layout.f ? (androidx.compose.foundation.lazy.layout.f) obj : null;
            if (fVar == null) {
                return uVar2;
            }
            List list3 = uVar2.f4270k;
            Trace.beginSection("compose:lazy:cache_window:keepAroundItems");
            try {
                if (fVar.g() && !list3.isEmpty()) {
                    int i88 = ((v) CollectionsKt.U(list3)).f4273a;
                    int i89 = ((v) CollectionsKt.c0(list3)).f4273a;
                    int i90 = fVar.f3980j;
                    q qVar4 = qVar2;
                    while (true) {
                        t0Var2 = qVar4.f4118d;
                        if (i90 >= i88) {
                            break;
                        }
                        if (i90 >= 0 && i90 < nVar2.b()) {
                            t0Var2.a(i90);
                        }
                        i90++;
                    }
                    int i91 = i89 + 1;
                    int i92 = fVar.f3981k;
                    if (i91 <= i92) {
                        while (true) {
                            if (i91 >= 0 && i91 < nVar2.b()) {
                                t0Var2.a(i91);
                            }
                            if (i91 == i92) {
                                break;
                            }
                            i91++;
                        }
                    }
                }
                return uVar2;
            } finally {
                Trace.endSection();
            }
        } catch (Throwable th) {
            androidx.compose.runtime.snapshots.q.j(fVarD, fVarG, function1E);
            throw th;
        }
    }
}
