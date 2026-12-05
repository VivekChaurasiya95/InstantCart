package androidx.compose.foundation.lazy.grid;

import android.os.Trace;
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
import androidx.compose.ui.graphics.g0;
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
import kotlin.ranges.IntRange;
import kotlinx.coroutines.d0;

/* JADX INFO: loaded from: classes3.dex */
public final class m implements s0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ y f3830a;
    public final /* synthetic */ a2 b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ Function0 f3831c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final /* synthetic */ c f3832d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final /* synthetic */ androidx.compose.foundation.layout.j f3833e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final /* synthetic */ d0 f3834f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final /* synthetic */ g0 f3835g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final /* synthetic */ androidx.compose.foundation.lazy.layout.h f3836h;

    public m(y yVar, a2 a2Var, kotlin.reflect.h hVar, c cVar, androidx.compose.foundation.layout.j jVar, androidx.compose.foundation.layout.g gVar, d0 d0Var, g0 g0Var, androidx.compose.foundation.lazy.layout.h hVar2) {
        this.f3830a = yVar;
        this.b = a2Var;
        this.f3831c = hVar;
        this.f3832d = cVar;
        this.f3833e = jVar;
        this.f3834f = d0Var;
        this.f3835g = g0Var;
        this.f3836h = hVar2;
    }

    /* JADX WARN: Code duplicated, block: B:151:0x0421  */
    /* JADX WARN: Code duplicated, block: B:159:0x0462  */
    /* JADX WARN: Code duplicated, block: B:163:0x0477  */
    /* JADX WARN: Code duplicated, block: B:205:0x052f A[LOOP:8: B:188:0x04dd->B:205:0x052f, LOOP_END] */
    /* JADX WARN: Code duplicated, block: B:207:0x053b  */
    /* JADX WARN: Code duplicated, block: B:210:0x0542  */
    /* JADX WARN: Code duplicated, block: B:213:0x054d  */
    /* JADX WARN: Code duplicated, block: B:232:0x05bd  */
    /* JADX WARN: Code duplicated, block: B:237:0x05d1  */
    /* JADX WARN: Code duplicated, block: B:242:0x05dd  */
    /* JADX WARN: Code duplicated, block: B:244:0x05e8  */
    /* JADX WARN: Code duplicated, block: B:246:0x05f2 A[ADDED_TO_REGION] */
    /* JADX WARN: Code duplicated, block: B:253:0x0618  */
    /* JADX WARN: Code duplicated, block: B:256:0x0624  */
    /* JADX WARN: Code duplicated, block: B:257:0x0627  */
    /* JADX WARN: Code duplicated, block: B:264:0x063e A[LOOP:14: B:263:0x063c->B:264:0x063e, LOOP_END] */
    /* JADX WARN: Code duplicated, block: B:267:0x0656  */
    /* JADX WARN: Code duplicated, block: B:272:0x0663  */
    /* JADX WARN: Code duplicated, block: B:275:0x0671 A[LOOP:15: B:274:0x066f->B:275:0x0671, LOOP_END] */
    /* JADX WARN: Code duplicated, block: B:278:0x0682  */
    /* JADX WARN: Code duplicated, block: B:286:0x06ae A[LOOP:17: B:285:0x06ac->B:286:0x06ae, LOOP_END] */
    /* JADX WARN: Code duplicated, block: B:288:0x06ba A[LOOP:16: B:284:0x0698->B:288:0x06ba, LOOP_END] */
    /* JADX WARN: Code duplicated, block: B:290:0x06c3  */
    /* JADX WARN: Code duplicated, block: B:292:0x06ca  */
    /* JADX WARN: Code duplicated, block: B:294:0x06d7  */
    /* JADX WARN: Code duplicated, block: B:298:0x06f3 A[LOOP:19: B:295:0x06d9->B:298:0x06f3, LOOP_END] */
    /* JADX WARN: Code duplicated, block: B:301:0x06ff  */
    /* JADX WARN: Code duplicated, block: B:303:0x0713 A[LOOP:21: B:302:0x0711->B:303:0x0713, LOOP_END] */
    /* JADX WARN: Code duplicated, block: B:307:0x0731 A[LOOP:22: B:306:0x072f->B:307:0x0731, LOOP_END] */
    /* JADX WARN: Code duplicated, block: B:311:0x0769  */
    /* JADX WARN: Code duplicated, block: B:313:0x0777  */
    /* JADX WARN: Code duplicated, block: B:315:0x078f  */
    /* JADX WARN: Code duplicated, block: B:317:0x0796 A[LOOP:18: B:316:0x0794->B:317:0x0796, LOOP_END] */
    /* JADX WARN: Code duplicated, block: B:320:0x07ab  */
    /* JADX WARN: Code duplicated, block: B:324:0x07da  */
    /* JADX WARN: Code duplicated, block: B:328:0x07e1  */
    /* JADX WARN: Code duplicated, block: B:395:0x0540 A[EDGE_INSN: B:395:0x0540->B:209:0x0540 BREAK  A[LOOP:8: B:188:0x04dd->B:205:0x052f], SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:407:0x06be A[EDGE_INSN: B:407:0x06be->B:289:0x06be BREAK  A[LOOP:16: B:284:0x0698->B:288:0x06ba], SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:410:0x06f6 A[EDGE_INSN: B:410:0x06f6->B:299:0x06f6 BREAK  A[LOOP:19: B:295:0x06d9->B:298:0x06f3], SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:415:0x0607 A[ADDED_TO_REGION, EDGE_INSN: B:415:0x0607->B:250:0x0607 BREAK  A[LOOP:23: B:243:0x05e6->B:249:0x05fc], REMOVE, SYNTHETIC] */
    @Override // androidx.compose.foundation.lazy.layout.s0
    public final a1 a(t0 t0Var, long j2) {
        com.airbnb.lottie.network.f fVar;
        int iC;
        int iB;
        b2 b2Var;
        y yVar;
        boolean z;
        int i2;
        int i3;
        int i4;
        int i5;
        int size;
        List list;
        int i6;
        List list2;
        int i7;
        float f2;
        i iVar;
        List arrayList;
        int size2;
        List arrayList2;
        int i8;
        int size3;
        int i9;
        r rVar;
        int i10;
        int i11;
        int iF;
        List listJ0;
        boolean z2;
        int size4;
        int i12;
        int length;
        ArrayList arrayList3;
        int size5;
        int size6;
        int i13;
        int i14;
        List list3;
        int size7;
        int i15;
        q[] qVarArrA;
        int length2;
        int i16;
        int i17;
        int i18;
        int i19;
        int i20;
        int i21;
        boolean z3;
        p pVar;
        l lVar;
        long jB;
        int iF2;
        int size8;
        int i22;
        int size9;
        int[] iArr;
        int i23;
        int[] iArr2;
        int i24;
        int i25;
        int i26;
        int[] iArr3;
        q[] qVarArrA2;
        int length3;
        int i27;
        int iIntValue;
        int i28;
        List list4;
        k kVar;
        q qVar;
        int iIntValue2;
        x xVar;
        q qVar2;
        b2 b2Var2 = t0Var.b;
        y yVar2 = this.f3830a;
        yVar2.s.getValue();
        boolean z4 = yVar2.b || b2Var2.M();
        Orientation orientation = Orientation.Vertical;
        androidx.compose.foundation.t.c(j2, orientation);
        LayoutDirection layoutDirection = b2Var2.getLayoutDirection();
        a2 a2Var = this.b;
        int iS = b2Var2.S(a2Var.b(layoutDirection));
        int iS2 = b2Var2.S(a2Var.c(b2Var2.getLayoutDirection()));
        int iS3 = b2Var2.S(a2Var.d());
        int iS4 = b2Var2.S(a2Var.a()) + iS3;
        int i29 = iS2 + iS;
        int i30 = iS4 - iS3;
        long jI = androidx.compose.ui.unit.c.i(-i29, -iS4, j2);
        i iVar2 = (i) this.f3831c.invoke();
        x xVar2 = iVar2.b.f3812a;
        c cVar = this.f3832d;
        if (cVar.f3792d != null && androidx.compose.ui.unit.b.c(cVar.b, jI) && cVar.f3791c == b2Var2.l0()) {
            fVar = cVar.f3792d;
            fVar.getClass();
        } else {
            cVar.b = jI;
            cVar.f3791c = b2Var2.l0();
            fVar = (com.airbnb.lottie.network.f) cVar.f3790a.invoke(t0Var, new androidx.compose.ui.unit.b(jI));
            cVar.f3792d = fVar;
        }
        com.airbnb.lottie.network.f fVar2 = fVar;
        int length4 = ((int[]) fVar2.b).length;
        if (length4 != xVar2.f3879i) {
            xVar2.f3879i = length4;
            ArrayList arrayList4 = xVar2.b;
            arrayList4.clear();
            arrayList4.add(new u(0, 0));
            xVar2.f3873c = 0;
            xVar2.f3874d = 0;
            xVar2.f3875e = 0;
            xVar2.f3876f = -1;
            xVar2.f3877g.clear();
        }
        androidx.compose.foundation.layout.j jVar = this.f3833e;
        if (jVar == null) {
            throw defpackage.w.x("null verticalArrangement when isVertical == true");
        }
        int iS5 = b2Var2.S(jVar.e());
        int iB2 = iVar2.b();
        int iH = androidx.compose.ui.unit.b.h(j2) - iS4;
        k kVar2 = new k(iVar2, t0Var, iS5, this.f3830a, iS3, i30, (((long) iS) << 32) | (((long) iS3) & 4294967295L));
        l lVar2 = new l(fVar2, iB2, iS5, kVar2, xVar2);
        x xVar3 = (x) lVar2.f3829f;
        androidx.activity.compose.i iVar3 = new androidx.activity.compose.i(13, xVar2, lVar2);
        o1 o1Var = new o1(xVar2, 6);
        androidx.compose.runtime.snapshots.f fVarD = androidx.compose.runtime.snapshots.q.d();
        Function1 function1E = fVarD != null ? fVarD.e() : null;
        androidx.compose.runtime.snapshots.f fVarG = androidx.compose.runtime.snapshots.q.g(fVarD);
        try {
            androidx.compose.foundation.lazy.z zVar = yVar2.f3882d;
            x xVar4 = xVar3;
            int iA = zVar.a();
            int iE = l0.e(iA, iVar2, zVar.f4290e);
            if (iA != iE) {
                ((s2) zVar.b).j(iE);
                zVar.f4291f.b(iA);
            }
            if (iE < iB2 || iB2 <= 0) {
                iC = xVar2.c(iE);
                iB = zVar.b();
            } else {
                iC = xVar2.c(iB2 - 1);
                iB = 0;
            }
            androidx.compose.runtime.snapshots.q.j(fVarD, fVarG, function1E);
            List listD = l0.d(iVar2, yVar2.q, yVar2.n);
            float fFloatValue = (b2Var2.M() || !z4) ? yVar2.f3885g : ((Number) ((w2) ((androidx.compose.animation.core.j) yVar2.v.b).b).getValue()).floatValue();
            k0 k0Var = yVar2.f3891m;
            boolean zM = b2Var2.M();
            p pVar2 = yVar2.f3881c;
            h1 h1Var = yVar2.r;
            if (iS3 < 0) {
                androidx.compose.foundation.internal.a.a("negative beforeContentPadding");
            }
            if (i30 < 0) {
                androidx.compose.foundation.internal.a.a("negative afterContentPadding");
            }
            i iVar4 = kVar2.f3817c;
            d0 d0Var = this.f3834f;
            int i31 = iC;
            g0 g0Var = this.f3835g;
            float f3 = fFloatValue;
            if (iB2 <= 0) {
                int iK = androidx.compose.ui.unit.b.k(jI);
                int iJ = androidx.compose.ui.unit.b.j(jI);
                k0Var.d(0, iK, iJ, new ArrayList(), iVar4.f3815c, kVar2, true, zM, length4, z4, 0, 0, d0Var, g0Var);
                if (!zM) {
                    long jB2 = k0Var.b();
                    if (!androidx.compose.ui.unit.m.b(jB2, 0L)) {
                        iK = androidx.compose.ui.unit.c.g((int) (jB2 >> 32), jI);
                        iJ = androidx.compose.ui.unit.c.f((int) (jB2 & 4294967295L), jI);
                    }
                }
                yVar = yVar2;
                b2Var = b2Var2;
                pVar = new p(null, 0, false, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, b2Var2.c0(androidx.compose.ui.unit.c.g(iK + i29, j2), androidx.compose.ui.unit.c.f(iJ + iS4, j2), p0.c(), new o(0)), in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, false, d0Var, t0Var, length4, iVar3, o1Var, EmptyList.f87280a, -iS3, iH + i30, 0, orientation, i30, iS5);
                lVar = lVar2;
            } else {
                b2Var = b2Var2;
                yVar = yVar2;
                k kVar3 = kVar2;
                int i32 = iS5;
                androidx.activity.compose.i iVar5 = iVar3;
                l lVar3 = lVar2;
                int iRound = Math.round(f3);
                int i33 = iB - iRound;
                if (i31 == 0 && i33 < 0) {
                    iRound += i33;
                    i33 = 0;
                }
                kotlin.collections.r rVar2 = new kotlin.collections.r();
                int i34 = -iS3;
                int i35 = i34 + (i32 < 0 ? i32 : 0);
                int i36 = i33 + i35;
                while (i36 < 0 && i31 > 0) {
                    int i37 = i34;
                    int i38 = i31 - 1;
                    int i39 = i32;
                    l lVar4 = lVar3;
                    androidx.activity.compose.i iVar6 = iVar5;
                    r rVarD = lVar4.d(i38);
                    i31 = i38;
                    rVar2.add(0, rVarD);
                    i36 += rVarD.f3867g;
                    iVar5 = iVar6;
                    i34 = i37;
                    lVar3 = lVar4;
                    i32 = i39;
                }
                int i40 = i34;
                int i41 = i32;
                l lVar5 = lVar3;
                androidx.activity.compose.i iVar7 = iVar5;
                if (i36 < i35) {
                    iRound -= i35 - i36;
                    i36 = i35;
                }
                int i42 = iRound;
                int i43 = i36 - i35;
                int i44 = iH + i30;
                int i45 = i44 >= 0 ? i44 : 0;
                int i46 = -i43;
                int i47 = i43;
                int i48 = i31;
                int i49 = 0;
                boolean z5 = false;
                while (i49 < rVar2.size()) {
                    if (i46 >= i45) {
                        rVar2.remove(i49);
                        z5 = true;
                    } else {
                        i48++;
                        i46 += ((r) rVar2.get(i49)).f3867g;
                        i49++;
                    }
                }
                boolean z6 = z5;
                int i50 = i48;
                while (true) {
                    if (i50 >= iB2 || (i46 >= i45 && i46 > 0 && !rVar2.isEmpty())) {
                        z = z6;
                        break;
                    }
                    int i51 = i45;
                    r rVarD2 = lVar5.d(i50);
                    z = z6;
                    int i52 = rVarD2.f3867g;
                    q[] qVarArr = rVarD2.b;
                    int i53 = i50;
                    if (qVarArr.length == 0) {
                        break;
                    }
                    i46 += i52;
                    if (i46 > i35 || ((q) kotlin.collections.x.H(qVarArr)).f3850a == iB2 - 1) {
                        rVar2.addLast(rVarD2);
                        z6 = z;
                    } else {
                        i47 -= i52;
                        i31 = i53 + 1;
                        z6 = true;
                    }
                    i50 = i53 + 1;
                    i45 = i51;
                }
                if (i46 < iH) {
                    int i54 = iH - i46;
                    i46 += i54;
                    int i55 = i47 - i54;
                    while (i55 < iS3 && i31 > 0) {
                        int i56 = i31 - 1;
                        int i57 = i54;
                        r rVarD3 = lVar5.d(i56);
                        rVar2.add(0, rVarD3);
                        i55 += rVarD3.f3867g;
                        i54 = i57;
                        i31 = i56;
                    }
                    int i58 = i55;
                    i2 = i42 + i54;
                    if (i58 < 0) {
                        i2 += i58;
                        i46 += i58;
                        i3 = 0;
                    } else {
                        i3 = i58;
                    }
                } else {
                    i2 = i42;
                    i3 = i47;
                }
                float f4 = (Integer.signum(Math.round(f3)) != Integer.signum(i2) || Math.abs(Math.round(f3)) < Math.abs(i2)) ? f3 : i2;
                float f5 = f3 - f4;
                float f6 = in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO;
                if (zM && i2 > i42 && f5 <= in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO) {
                    f6 = (i2 - i42) + f5;
                }
                float f7 = f6;
                if (i3 < 0) {
                    androidx.compose.foundation.internal.a.a("negative initial offset");
                }
                int i59 = -i3;
                r rVar3 = (r) rVar2.c();
                int i60 = (rVar3 == null || (qVar2 = (q) kotlin.collections.x.y(rVar3.b)) == null) ? 0 : qVar2.f3850a;
                int i61 = i3;
                r rVar4 = (r) rVar2.f();
                if (rVar4 != null) {
                    q[] qVarArr2 = rVar4.b;
                    i4 = i59;
                    q qVar3 = qVarArr2.length == 0 ? null : qVarArr2[qVarArr2.length - 1];
                    i5 = qVar3 != null ? qVar3.f3850a : 0;
                    List list5 = listD;
                    size = list5.size();
                    list = null;
                    i6 = 0;
                    while (i6 < size) {
                        int i62 = size;
                        iIntValue2 = ((Number) listD.get(i6)).intValue();
                        if (iIntValue2 >= 0 || iIntValue2 >= i60) {
                            xVar = xVar4;
                        } else {
                            xVar = xVar4;
                            int i63 = xVar.f3879i;
                            int iE2 = xVar.e(iIntValue2);
                            q qVarJ = kVar3.J(iIntValue2, 0, iE2, kVar3.f3819e, lVar5.a(0, iE2));
                            List arrayList5 = list == null ? new ArrayList() : list;
                            arrayList5.add(qVarJ);
                            list = arrayList5;
                        }
                        i6++;
                        xVar4 = xVar;
                        size = i62;
                        i60 = i60;
                    }
                    int i64 = i60;
                    x xVar5 = xVar4;
                    if (list == null) {
                        list = EmptyList.f87280a;
                    }
                    list2 = list;
                    if (zM || pVar2 == null) {
                        i7 = i5;
                        f2 = f4;
                        iVar = iVar4;
                        arrayList = null;
                    } else {
                        List list6 = pVar2.f3849m;
                        if (list6.isEmpty()) {
                            i7 = i5;
                            f2 = f4;
                            iVar = iVar4;
                            arrayList = null;
                        } else {
                            int size10 = list6.size();
                            while (true) {
                                size10--;
                                if (-1 >= size10) {
                                    qVar = null;
                                    break;
                                }
                                if (((q) list6.get(size10)).f3850a > i5 && (size10 == 0 || ((q) list6.get(size10 - 1)).f3850a <= i5)) {
                                    qVar = (q) list6.get(size10);
                                    break;
                                }
                            }
                            q qVar4 = (q) CollectionsKt.c0(list6);
                            r rVar5 = (r) CollectionsKt.d0(rVar2);
                            int i65 = rVar5 != null ? rVar5.f3862a + 1 : 0;
                            if (qVar != null) {
                                int i66 = qVar.f3850a;
                                i7 = i5;
                                int iMin = Math.min(qVar4.f3850a, iB2 - 1);
                                if (i66 <= iMin) {
                                    arrayList = null;
                                    while (true) {
                                        if (arrayList != null) {
                                            iVar = iVar4;
                                            int size11 = arrayList.size();
                                            f2 = f4;
                                            int i67 = 0;
                                            while (true) {
                                                if (i67 < size11) {
                                                    int i68 = i67;
                                                    q[] qVarArr3 = ((r) arrayList.get(i67)).b;
                                                    List list7 = arrayList;
                                                    int length5 = qVarArr3.length;
                                                    int i69 = 0;
                                                    while (true) {
                                                        if (i69 < length5) {
                                                            int i70 = i69;
                                                            if (qVarArr3[i70].f3850a == i66) {
                                                                arrayList = list7;
                                                            } else {
                                                                i69 = i70 + 1;
                                                            }
                                                        } else {
                                                            i67 = i68 + 1;
                                                            arrayList = list7;
                                                        }
                                                    }
                                                }
                                                if (i66 != iMin) {
                                                    break;
                                                }
                                                i66++;
                                                iVar4 = iVar;
                                                f4 = f2;
                                            }
                                        } else {
                                            f2 = f4;
                                            iVar = iVar4;
                                        }
                                        List list8 = arrayList;
                                        arrayList = list8 == null ? new ArrayList() : list8;
                                        r rVarD4 = lVar5.d(i65);
                                        i65++;
                                        arrayList.add(rVarD4);
                                        if (i66 != iMin) {
                                            break;
                                            break;
                                        }
                                        i66++;
                                        iVar4 = iVar;
                                        f4 = f2;
                                    }
                                }
                            } else {
                                i7 = i5;
                            }
                            f2 = f4;
                            iVar = iVar4;
                            arrayList = null;
                        }
                    }
                    if (arrayList == null) {
                        arrayList = EmptyList.f87280a;
                    }
                    size2 = list5.size();
                    arrayList2 = null;
                    i8 = 0;
                    while (i8 < size2) {
                        iIntValue = ((Number) listD.get(i8)).intValue();
                        if (i7 + 1 <= iIntValue || iIntValue >= iB2) {
                            i28 = size2;
                            list4 = listD;
                        } else {
                            if (zM) {
                                int size12 = arrayList.size();
                                i28 = size2;
                                int i71 = 0;
                                while (true) {
                                    if (i71 < size12) {
                                        int i72 = i71;
                                        q[] qVarArr4 = ((r) arrayList.get(i71)).b;
                                        list4 = listD;
                                        int length6 = qVarArr4.length;
                                        int i73 = 0;
                                        while (true) {
                                            if (i73 < length6) {
                                                int i74 = i73;
                                                if (qVarArr4[i74].f3850a != iIntValue) {
                                                    i73 = i74 + 1;
                                                }
                                            } else {
                                                i71 = i72 + 1;
                                                listD = list4;
                                            }
                                        }
                                    }
                                }
                            } else {
                                i28 = size2;
                            }
                            list4 = listD;
                            int i75 = xVar5.f3879i;
                            int iE3 = xVar5.e(iIntValue);
                            kVar = kVar3;
                            q qVarJ2 = kVar.J(iIntValue, 0, iE3, kVar3.f3819e, lVar5.a(0, iE3));
                            if (arrayList2 == null) {
                                arrayList2 = new ArrayList();
                            }
                            arrayList2.add(qVarJ2);
                            i8++;
                            size2 = i28;
                            listD = list4;
                            kVar3 = kVar;
                        }
                        kVar = kVar3;
                        i8++;
                        size2 = i28;
                        listD = list4;
                        kVar3 = kVar;
                    }
                    k kVar4 = kVar3;
                    if (arrayList2 == null) {
                        arrayList2 = EmptyList.f87280a;
                    }
                    if (iS3 > 0 || i41 < 0) {
                        size3 = rVar2.size();
                        i9 = i61;
                        rVar = rVar3;
                        i10 = 0;
                        while (i10 < size3) {
                            int i76 = ((r) rVar2.get(i10)).f3867g;
                            if (i9 != 0 || i76 > i9 || i10 == rVar2.size() - 1) {
                                break;
                            }
                            i9 -= i76;
                            i10++;
                            rVar = (r) rVar2.get(i10);
                        }
                    } else {
                        i9 = i61;
                        rVar = rVar3;
                    }
                    i11 = androidx.compose.ui.unit.b.i(jI);
                    iF = androidx.compose.ui.unit.c.f(i46, jI);
                    listJ0 = rVar2;
                    if (!arrayList.isEmpty()) {
                        listJ0 = CollectionsKt.j0(arrayList, rVar2);
                    }
                    if (i46 < Math.min(iF, iH)) {
                        z2 = true;
                    } else {
                        z2 = false;
                    }
                    if (z2 && i4 != 0) {
                        androidx.compose.foundation.internal.a.c("non-zero firstLineScrollOffset");
                    }
                    size4 = listJ0.size();
                    int i77 = i9;
                    length = 0;
                    for (i12 = 0; i12 < size4; i12++) {
                        length += ((r) listJ0.get(i12)).b.length;
                    }
                    arrayList3 = new ArrayList(length);
                    if (z2) {
                        if (list2.isEmpty() || !arrayList2.isEmpty()) {
                            androidx.compose.foundation.internal.a.a("no items");
                        }
                        size9 = listJ0.size();
                        iArr = new int[size9];
                        for (i23 = 0; i23 < size9; i23++) {
                            iArr[i23] = ((r) listJ0.get(i23)).f3866f;
                        }
                        iArr2 = new int[size9];
                        if (jVar != null) {
                            throw defpackage.w.x("null verticalArrangement");
                        }
                        jVar.a(t0Var, iF, iArr, iArr2);
                        IntRange intRangeZ = kotlin.collections.x.z(iArr2);
                        i24 = intRangeZ.b;
                        i25 = intRangeZ.f87488c;
                        if ((i25 > 0 && i24 >= 0) || (i25 < 0 && i24 <= 0)) {
                            i26 = 0;
                            while (true) {
                                iArr3 = iArr2;
                                qVarArrA2 = ((r) listJ0.get(i26)).a(iArr2[i26], i11, iF);
                                length3 = qVarArrA2.length;
                                i27 = 0;
                                while (i27 < length3) {
                                    int i78 = i27;
                                    arrayList3.add(qVarArrA2[i78]);
                                    i27 = i78 + 1;
                                }
                                if (i26 == i24) {
                                    break;
                                }
                                i26 += i25;
                                iArr2 = iArr3;
                            }
                        }
                    } else {
                        size5 = list2.size() - 1;
                        if (size5 >= 0) {
                            i17 = i4;
                            while (true) {
                                i18 = size5 - 1;
                                q qVar5 = (q) list2.get(size5);
                                i17 -= qVar5.o;
                                qVar5.e(i17, 0, i11, iF);
                                arrayList3.add(qVar5);
                                if (i18 < 0) {
                                    break;
                                }
                                size5 = i18;
                            }
                        }
                        size6 = listJ0.size();
                        i13 = i4;
                        i14 = 0;
                        list3 = listJ0;
                        while (i14 < size6) {
                            r rVar6 = (r) list3.get(i14);
                            int i79 = size6;
                            qVarArrA = rVar6.a(i13, i11, iF);
                            List list9 = list3;
                            length2 = qVarArrA.length;
                            i16 = 0;
                            while (i16 < length2) {
                                int i80 = i16;
                                arrayList3.add(qVarArrA[i80]);
                                i16 = i80 + 1;
                            }
                            i13 += rVar6.f3867g;
                            i14++;
                            size6 = i79;
                            list3 = list9;
                        }
                        size7 = arrayList2.size();
                        for (i15 = 0; i15 < size7; i15++) {
                            q qVar6 = (q) arrayList2.get(i15);
                            qVar6.e(i13, 0, i11, iF);
                            arrayList3.add(qVar6);
                            i13 += qVar6.o;
                        }
                    }
                    i iVar8 = iVar;
                    k0Var.d((int) f2, i11, iF, arrayList3, iVar8.f3815c, kVar4, true, zM, length4, z4, i77, i46, d0Var, g0Var);
                    if (zM) {
                        i19 = i46;
                    } else {
                        jB = k0Var.b();
                        i19 = i46;
                        if (!androidx.compose.ui.unit.m.b(jB, 0L)) {
                            i11 = androidx.compose.ui.unit.c.g(Math.max(i11, (int) (jB >> 32)), jI);
                            iF2 = androidx.compose.ui.unit.c.f(Math.max(iF, (int) (jB & 4294967295L)), jI);
                            if (iF2 != iF) {
                                size8 = arrayList3.size();
                                for (i22 = 0; i22 < size8; i22++) {
                                    q qVar7 = (q) arrayList3.get(i22);
                                    qVar7.p = iF2;
                                    qVar7.r = qVar7.f3854f + iF2;
                                }
                            }
                            i20 = iF2;
                        }
                        int i81 = i11;
                        iVar8.b.getClass();
                        i21 = i7;
                        List listE = androidx.compose.foundation.lazy.layout.r.e(this.f3836h, i64, i21, arrayList3, androidx.collection.o.f2176a, iS3, i81, i20, new androidx.activity.compose.i(14, lVar5, kVar4));
                        if (i21 == iB2 - 1 || i19 > iH) {
                            z3 = true;
                        } else {
                            z3 = false;
                        }
                        lVar = lVar5;
                        pVar = new p(rVar, i77, z3, f2, b2Var.c0(androidx.compose.ui.unit.c.g(i81 + i29, j2), androidx.compose.ui.unit.c.f(i20 + iS4, j2), p0.c(), new androidx.compose.foundation.lazy.t(h1Var, arrayList3, listE, zM, 1)), f7, z, d0Var, t0Var, length4, iVar7, o1Var, l0.g(i64, i21, arrayList3, listE), i40, i44, iB2, Orientation.Vertical, i30, i41);
                    }
                    i20 = iF;
                    int i82 = i11;
                    iVar8.b.getClass();
                    i21 = i7;
                    List listE2 = androidx.compose.foundation.lazy.layout.r.e(this.f3836h, i64, i21, arrayList3, androidx.collection.o.f2176a, iS3, i82, i20, new androidx.activity.compose.i(14, lVar5, kVar4));
                    if (i21 == iB2 - 1) {
                        z3 = true;
                    } else {
                        z3 = true;
                    }
                    lVar = lVar5;
                    pVar = new p(rVar, i77, z3, f2, b2Var.c0(androidx.compose.ui.unit.c.g(i82 + i29, j2), androidx.compose.ui.unit.c.f(i20 + iS4, j2), p0.c(), new androidx.compose.foundation.lazy.t(h1Var, arrayList3, listE2, zM, 1)), f7, z, d0Var, t0Var, length4, iVar7, o1Var, l0.g(i64, i21, arrayList3, listE2), i40, i44, iB2, Orientation.Vertical, i30, i41);
                } else {
                    i4 = i59;
                }
                List list10 = listD;
                size = list10.size();
                list = null;
                i6 = 0;
                while (i6 < size) {
                    int i610 = size;
                    iIntValue2 = ((Number) listD.get(i6)).intValue();
                    if (iIntValue2 >= 0) {
                        xVar = xVar4;
                    } else {
                        xVar = xVar4;
                    }
                    i6++;
                    xVar4 = xVar;
                    size = i610;
                    i60 = i60;
                }
                int i611 = i60;
                x xVar6 = xVar4;
                if (list == null) {
                    list = EmptyList.f87280a;
                }
                list2 = list;
                if (zM) {
                    i7 = i5;
                    f2 = f4;
                    iVar = iVar4;
                    arrayList = null;
                } else {
                    i7 = i5;
                    f2 = f4;
                    iVar = iVar4;
                    arrayList = null;
                }
                if (arrayList == null) {
                    arrayList = EmptyList.f87280a;
                }
                size2 = list10.size();
                arrayList2 = null;
                i8 = 0;
                while (i8 < size2) {
                    iIntValue = ((Number) listD.get(i8)).intValue();
                    if (i7 + 1 <= iIntValue) {
                        i28 = size2;
                        list4 = listD;
                        kVar = kVar3;
                    } else {
                        i28 = size2;
                        list4 = listD;
                        kVar = kVar3;
                    }
                    i8++;
                    size2 = i28;
                    listD = list4;
                    kVar3 = kVar;
                }
                k kVar5 = kVar3;
                if (arrayList2 == null) {
                    arrayList2 = EmptyList.f87280a;
                }
                if (iS3 > 0) {
                    size3 = rVar2.size();
                    i9 = i61;
                    rVar = rVar3;
                    i10 = 0;
                    while (i10 < size3) {
                        int i710 = ((r) rVar2.get(i10)).f3867g;
                        if (i9 != 0) {
                            break;
                            break;
                        }
                        break;
                        break;
                    }
                }
                size3 = rVar2.size();
                i9 = i61;
                rVar = rVar3;
                i10 = 0;
                while (i10 < size3) {
                    int i711 = ((r) rVar2.get(i10)).f3867g;
                    if (i9 != 0) {
                        break;
                    }
                    break;
                }
                i11 = androidx.compose.ui.unit.b.i(jI);
                iF = androidx.compose.ui.unit.c.f(i46, jI);
                listJ0 = rVar2;
                if (!arrayList.isEmpty()) {
                    listJ0 = CollectionsKt.j0(arrayList, rVar2);
                }
                if (i46 < Math.min(iF, iH)) {
                    z2 = true;
                } else {
                    z2 = false;
                }
                if (z2) {
                    androidx.compose.foundation.internal.a.c("non-zero firstLineScrollOffset");
                }
                size4 = listJ0.size();
                int i712 = i9;
                length = 0;
                while (i12 < size4) {
                    length += ((r) listJ0.get(i12)).b.length;
                }
                arrayList3 = new ArrayList(length);
                if (z2) {
                    if (list2.isEmpty()) {
                        androidx.compose.foundation.internal.a.a("no items");
                    } else {
                        androidx.compose.foundation.internal.a.a("no items");
                    }
                    size9 = listJ0.size();
                    iArr = new int[size9];
                    while (i23 < size9) {
                        iArr[i23] = ((r) listJ0.get(i23)).f3866f;
                    }
                    iArr2 = new int[size9];
                    if (jVar != null) {
                        throw defpackage.w.x("null verticalArrangement");
                    }
                    jVar.a(t0Var, iF, iArr, iArr2);
                    IntRange intRangeZ2 = kotlin.collections.x.z(iArr2);
                    i24 = intRangeZ2.b;
                    i25 = intRangeZ2.f87488c;
                    if (i25 > 0) {
                        i26 = 0;
                        while (true) {
                            iArr3 = iArr2;
                            qVarArrA2 = ((r) listJ0.get(i26)).a(iArr2[i26], i11, iF);
                            length3 = qVarArrA2.length;
                            i27 = 0;
                            while (i27 < length3) {
                                int i713 = i27;
                                arrayList3.add(qVarArrA2[i713]);
                                i27 = i713 + 1;
                            }
                            if (i26 == i24) {
                                break;
                                break;
                            }
                            i26 += i25;
                            iArr2 = iArr3;
                        }
                    } else {
                        i26 = 0;
                        while (true) {
                            iArr3 = iArr2;
                            qVarArrA2 = ((r) listJ0.get(i26)).a(iArr2[i26], i11, iF);
                            length3 = qVarArrA2.length;
                            i27 = 0;
                            while (i27 < length3) {
                                int i714 = i27;
                                arrayList3.add(qVarArrA2[i714]);
                                i27 = i714 + 1;
                            }
                            if (i26 == i24) {
                                break;
                                break;
                            }
                            i26 += i25;
                            iArr2 = iArr3;
                        }
                    }
                } else {
                    size5 = list2.size() - 1;
                    if (size5 >= 0) {
                        i17 = i4;
                        while (true) {
                            i18 = size5 - 1;
                            q qVar8 = (q) list2.get(size5);
                            i17 -= qVar8.o;
                            qVar8.e(i17, 0, i11, iF);
                            arrayList3.add(qVar8);
                            if (i18 < 0) {
                                break;
                                break;
                            }
                            size5 = i18;
                        }
                    }
                    size6 = listJ0.size();
                    i13 = i4;
                    i14 = 0;
                    list3 = listJ0;
                    while (i14 < size6) {
                        r rVar7 = (r) list3.get(i14);
                        int i715 = size6;
                        qVarArrA = rVar7.a(i13, i11, iF);
                        List list11 = list3;
                        length2 = qVarArrA.length;
                        i16 = 0;
                        while (i16 < length2) {
                            int i83 = i16;
                            arrayList3.add(qVarArrA[i83]);
                            i16 = i83 + 1;
                        }
                        i13 += rVar7.f3867g;
                        i14++;
                        size6 = i715;
                        list3 = list11;
                    }
                    size7 = arrayList2.size();
                    while (i15 < size7) {
                        q qVar9 = (q) arrayList2.get(i15);
                        qVar9.e(i13, 0, i11, iF);
                        arrayList3.add(qVar9);
                        i13 += qVar9.o;
                    }
                }
                i iVar9 = iVar;
                k0Var.d((int) f2, i11, iF, arrayList3, iVar9.f3815c, kVar5, true, zM, length4, z4, i712, i46, d0Var, g0Var);
                if (zM) {
                    jB = k0Var.b();
                    i19 = i46;
                    if (!androidx.compose.ui.unit.m.b(jB, 0L)) {
                        i11 = androidx.compose.ui.unit.c.g(Math.max(i11, (int) (jB >> 32)), jI);
                        iF2 = androidx.compose.ui.unit.c.f(Math.max(iF, (int) (jB & 4294967295L)), jI);
                        if (iF2 != iF) {
                            size8 = arrayList3.size();
                            while (i22 < size8) {
                                q qVar10 = (q) arrayList3.get(i22);
                                qVar10.p = iF2;
                                qVar10.r = qVar10.f3854f + iF2;
                            }
                        }
                        i20 = iF2;
                    }
                    int i84 = i11;
                    iVar9.b.getClass();
                    i21 = i7;
                    List listE3 = androidx.compose.foundation.lazy.layout.r.e(this.f3836h, i611, i21, arrayList3, androidx.collection.o.f2176a, iS3, i84, i20, new androidx.activity.compose.i(14, lVar5, kVar5));
                    if (i21 == iB2 - 1) {
                        z3 = true;
                    } else {
                        z3 = true;
                    }
                    lVar = lVar5;
                    pVar = new p(rVar, i712, z3, f2, b2Var.c0(androidx.compose.ui.unit.c.g(i84 + i29, j2), androidx.compose.ui.unit.c.f(i20 + iS4, j2), p0.c(), new androidx.compose.foundation.lazy.t(h1Var, arrayList3, listE3, zM, 1)), f7, z, d0Var, t0Var, length4, iVar7, o1Var, l0.g(i611, i21, arrayList3, listE3), i40, i44, iB2, Orientation.Vertical, i30, i41);
                } else {
                    i19 = i46;
                }
                i20 = iF;
                int i85 = i11;
                iVar9.b.getClass();
                i21 = i7;
                List listE4 = androidx.compose.foundation.lazy.layout.r.e(this.f3836h, i611, i21, arrayList3, androidx.collection.o.f2176a, iS3, i85, i20, new androidx.activity.compose.i(14, lVar5, kVar5));
                if (i21 == iB2 - 1) {
                    z3 = true;
                } else {
                    z3 = true;
                }
                lVar = lVar5;
                pVar = new p(rVar, i712, z3, f2, b2Var.c0(androidx.compose.ui.unit.c.g(i85 + i29, j2), androidx.compose.ui.unit.c.f(i20 + iS4, j2), p0.c(), new androidx.compose.foundation.lazy.t(h1Var, arrayList3, listE4, zM, 1)), f7, z, d0Var, t0Var, length4, iVar7, o1Var, l0.g(i611, i21, arrayList3, listE4), i40, i44, iB2, Orientation.Vertical, i30, i41);
            }
            y yVar3 = yVar;
            yVar3.g(pVar, b2Var.M(), false);
            Object obj = yVar3.f3880a;
            androidx.compose.foundation.lazy.layout.f fVar3 = obj instanceof androidx.compose.foundation.lazy.layout.f ? (androidx.compose.foundation.lazy.layout.f) obj : null;
            if (fVar3 == null) {
                return pVar;
            }
            List list12 = pVar.f3849m;
            Trace.beginSection("compose:lazy:cache_window:keepAroundItems");
            try {
                if (fVar3.g() && !list12.isEmpty()) {
                    q qVar11 = (q) CollectionsKt.U(list12);
                    Orientation orientation2 = Orientation.Vertical;
                    Orientation orientation3 = pVar.q;
                    int i86 = orientation3 == orientation2 ? qVar11.u : qVar11.v;
                    q qVar12 = (q) CollectionsKt.c0(list12);
                    int i87 = orientation3 == orientation2 ? qVar12.u : qVar12.v;
                    int i88 = fVar3.f3980j;
                    while (i88 < i86) {
                        l lVar6 = lVar;
                        lVar6.d(i88);
                        i88++;
                        lVar = lVar6;
                    }
                    l lVar7 = lVar;
                    int i89 = i87 + 1;
                    int i90 = fVar3.f3981k;
                    if (i89 <= i90) {
                        while (true) {
                            lVar7.d(i89);
                            if (i89 == i90) {
                                break;
                            }
                            i89++;
                        }
                    }
                }
                return pVar;
            } finally {
                Trace.endSection();
            }
        } catch (Throwable th) {
            androidx.compose.runtime.snapshots.q.j(fVarD, fVarG, function1E);
            throw th;
        }
    }
}
