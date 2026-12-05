package androidx.compose.foundation.pager;

import android.os.Trace;
import androidx.compose.foundation.gestures.Orientation;
import androidx.compose.foundation.layout.a2;
import androidx.compose.foundation.lazy.layout.s0;
import androidx.compose.foundation.lazy.layout.t0;
import androidx.compose.foundation.lazy.layout.w0;
import androidx.compose.runtime.g1;
import androidx.compose.runtime.h1;
import androidx.compose.runtime.s2;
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
public final class y implements s0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ f0 f4429a;
    public final /* synthetic */ Orientation b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ a2 f4430c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final /* synthetic */ float f4431d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final /* synthetic */ l f4432e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final /* synthetic */ Function0 f4433f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final /* synthetic */ Function0 f4434g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final /* synthetic */ androidx.compose.ui.f f4435h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final /* synthetic */ int f4436i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public final /* synthetic */ androidx.compose.foundation.gestures.snapping.j f4437j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public final /* synthetic */ kotlinx.coroutines.d0 f4438k;

    public y(f0 f0Var, Orientation orientation, a2 a2Var, float f2, l lVar, kotlin.reflect.h hVar, Function0 function0, androidx.compose.ui.f fVar, int i2, androidx.compose.foundation.gestures.snapping.j jVar, kotlinx.coroutines.d0 d0Var) {
        this.f4429a = f0Var;
        this.b = orientation;
        this.f4430c = a2Var;
        this.f4431d = f2;
        this.f4432e = lVar;
        this.f4433f = hVar;
        this.f4434g = function0;
        this.f4435h = fVar;
        this.f4436i = i2;
        this.f4437j = jVar;
        this.f4438k = d0Var;
    }

    /* JADX WARN: Code duplicated, block: B:137:0x03b8  */
    /* JADX WARN: Code duplicated, block: B:141:0x03cc  */
    /* JADX WARN: Code duplicated, block: B:146:0x03e9 A[ADDED_TO_REGION] */
    /* JADX WARN: Code duplicated, block: B:154:0x0411  */
    /* JADX WARN: Code duplicated, block: B:156:0x0414  */
    /* JADX WARN: Code duplicated, block: B:159:0x043e A[LOOP:7: B:155:0x0412->B:159:0x043e, LOOP_END] */
    /* JADX WARN: Code duplicated, block: B:161:0x0458  */
    /* JADX WARN: Code duplicated, block: B:164:0x0478  */
    /* JADX WARN: Code duplicated, block: B:166:0x0486 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:167:0x0488  */
    /* JADX WARN: Code duplicated, block: B:169:0x04a8  */
    /* JADX WARN: Code duplicated, block: B:173:0x04bd  */
    /* JADX WARN: Code duplicated, block: B:176:0x04cc A[LOOP:9: B:175:0x04ca->B:176:0x04cc, LOOP_END] */
    /* JADX WARN: Code duplicated, block: B:179:0x04f6  */
    /* JADX WARN: Code duplicated, block: B:181:0x04fa  */
    /* JADX WARN: Code duplicated, block: B:184:0x0518 A[LOOP:10: B:180:0x04f8->B:184:0x0518, LOOP_END] */
    /* JADX WARN: Code duplicated, block: B:185:0x0524  */
    /* JADX WARN: Code duplicated, block: B:188:0x0534  */
    /* JADX WARN: Code duplicated, block: B:190:0x0544  */
    /* JADX WARN: Code duplicated, block: B:192:0x0548 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:193:0x054a  */
    /* JADX WARN: Code duplicated, block: B:195:0x0574  */
    /* JADX WARN: Code duplicated, block: B:197:0x0586  */
    /* JADX WARN: Code duplicated, block: B:201:0x05b3  */
    /* JADX WARN: Code duplicated, block: B:204:0x05c2 A[LOOP:12: B:203:0x05c0->B:204:0x05c2, LOOP_END] */
    /* JADX WARN: Code duplicated, block: B:212:0x05ea  */
    /* JADX WARN: Code duplicated, block: B:215:0x05ef  */
    /* JADX WARN: Code duplicated, block: B:217:0x05f3  */
    /* JADX WARN: Code duplicated, block: B:220:0x05fc  */
    /* JADX WARN: Code duplicated, block: B:223:0x0604  */
    /* JADX WARN: Code duplicated, block: B:225:0x0608  */
    /* JADX WARN: Code duplicated, block: B:228:0x0612  */
    /* JADX WARN: Code duplicated, block: B:229:0x0615  */
    /* JADX WARN: Code duplicated, block: B:234:0x0631  */
    /* JADX WARN: Code duplicated, block: B:237:0x064e  */
    /* JADX WARN: Code duplicated, block: B:242:0x065b  */
    /* JADX WARN: Code duplicated, block: B:245:0x066b A[LOOP:13: B:244:0x0669->B:245:0x066b, LOOP_END] */
    /* JADX WARN: Code duplicated, block: B:248:0x068d  */
    /* JADX WARN: Code duplicated, block: B:249:0x069e  */
    /* JADX WARN: Code duplicated, block: B:261:0x06e8  */
    /* JADX WARN: Code duplicated, block: B:263:0x0702 A[LOOP:19: B:262:0x0700->B:263:0x0702, LOOP_END] */
    /* JADX WARN: Code duplicated, block: B:266:0x0720 A[LOOP:20: B:265:0x071e->B:266:0x0720, LOOP_END] */
    /* JADX WARN: Code duplicated, block: B:269:0x073b A[LOOP:21: B:268:0x0739->B:269:0x073b, LOOP_END] */
    /* JADX WARN: Code duplicated, block: B:271:0x074e  */
    /* JADX WARN: Code duplicated, block: B:273:0x0752  */
    /* JADX WARN: Code duplicated, block: B:275:0x0762  */
    /* JADX WARN: Code duplicated, block: B:284:0x079b  */
    /* JADX WARN: Code duplicated, block: B:286:0x07a0  */
    /* JADX WARN: Code duplicated, block: B:288:0x07b0  */
    /* JADX WARN: Code duplicated, block: B:290:0x07c9  */
    /* JADX WARN: Code duplicated, block: B:294:0x07d9  */
    /* JADX WARN: Code duplicated, block: B:296:0x07de  */
    /* JADX WARN: Code duplicated, block: B:298:0x07ee  */
    /* JADX WARN: Code duplicated, block: B:300:0x0805  */
    /* JADX WARN: Code duplicated, block: B:304:0x0813  */
    /* JADX WARN: Code duplicated, block: B:305:0x0827  */
    /* JADX WARN: Code duplicated, block: B:307:0x0855  */
    /* JADX WARN: Code duplicated, block: B:310:0x087a  */
    /* JADX WARN: Code duplicated, block: B:312:0x087f A[LOOP:15: B:308:0x085a->B:312:0x087f, LOOP_END] */
    /* JADX WARN: Code duplicated, block: B:313:0x0886  */
    /* JADX WARN: Code duplicated, block: B:316:0x0896  */
    /* JADX WARN: Code duplicated, block: B:317:0x0899  */
    /* JADX WARN: Code duplicated, block: B:319:0x089c  */
    /* JADX WARN: Code duplicated, block: B:320:0x089e  */
    /* JADX WARN: Code duplicated, block: B:327:0x08d5  */
    /* JADX WARN: Code duplicated, block: B:372:0x0455 A[EDGE_INSN: B:372:0x0455->B:160:0x0455 BREAK  A[LOOP:7: B:155:0x0412->B:159:0x043e], SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:377:0x052c A[EDGE_INSN: B:377:0x052c->B:186:0x052c BREAK  A[LOOP:10: B:180:0x04f8->B:184:0x0518], SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:384:0x088c A[EDGE_INSN: B:384:0x088c->B:314:0x088c BREAK  A[LOOP:15: B:308:0x085a->B:312:0x087f], SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:387:0x0808 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:390:0x07cc A[SYNTHETIC] */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v118 */
    /* JADX WARN: Type inference failed for: r0v43, types: [java.util.ArrayList] */
    /* JADX WARN: Type inference failed for: r0v44 */
    /* JADX WARN: Type inference failed for: r0v45 */
    /* JADX WARN: Type inference failed for: r0v49 */
    /* JADX WARN: Type inference failed for: r0v50 */
    /* JADX WARN: Type inference failed for: r0v65, types: [kotlin.collections.EmptyList] */
    /* JADX WARN: Type inference failed for: r18v8, types: [java.util.List] */
    /* JADX WARN: Type inference failed for: r2v44, types: [java.util.ArrayList] */
    /* JADX WARN: Type inference failed for: r2v45 */
    /* JADX WARN: Type inference failed for: r2v55, types: [kotlin.collections.EmptyList] */
    /* JADX WARN: Type inference failed for: r55v7 */
    /* JADX WARN: Type inference failed for: r55v8, types: [java.util.List] */
    @Override // androidx.compose.foundation.lazy.layout.s0
    public final a1 a(t0 t0Var, long j2) {
        androidx.compose.ui.f fVar;
        int i2;
        int i3;
        int i4;
        int i5;
        int i6;
        long j3;
        int i7;
        int i8;
        int i9;
        i iVar;
        int i10;
        int size;
        int i11;
        int i12;
        i iVar2;
        int i13;
        int i14;
        int iMax;
        int i15;
        int i16;
        int i17;
        int i18;
        kotlin.collections.r rVar;
        int i19;
        int i20;
        long j4;
        i iVar3;
        int i21;
        int i22;
        ArrayList arrayList;
        List list;
        int size2;
        List arrayList2;
        int i23;
        List list2;
        List list3;
        int size3;
        int iMax2;
        int i24;
        int iMin;
        int i25;
        int i26;
        List list4;
        int i27;
        int i28;
        ArrayList arrayList3;
        int size4;
        List arrayList4;
        int i29;
        Orientation orientation;
        kotlin.collections.r rVar2;
        int i30;
        int i31;
        List list5;
        int size5;
        int iMax3;
        int i32;
        boolean z;
        Orientation orientation2;
        int i33;
        int iG;
        int iF;
        int i34;
        int i35;
        int i36;
        boolean z2;
        int i37;
        ArrayList arrayList5;
        int i38;
        b2 b2Var;
        kotlin.collections.r rVar3;
        ArrayList arrayList6;
        int size6;
        int i39;
        int i40;
        int size7;
        int i41;
        int i42;
        int size8;
        int i43;
        int size9;
        int i44;
        ArrayList arrayList7;
        i iVar4;
        ?? arrayList8;
        int size10;
        int i45;
        Object obj;
        kotlin.collections.r rVar4;
        ?? arrayList9;
        int size11;
        int i46;
        Object obj2;
        Object obj3;
        int i47;
        int i48;
        int i49;
        int i50;
        androidx.compose.foundation.gestures.snapping.j jVar;
        float f2;
        int size12;
        ArrayList arrayList10;
        i iVar5;
        float f3;
        int i51;
        Object obj4;
        float f4;
        i iVar6;
        int iA;
        int i52;
        float fC;
        boolean z3;
        z zVar;
        t0 t0Var2;
        int size13;
        int[] iArr;
        int i53;
        int[] iArr2;
        androidx.compose.foundation.layout.h hVar;
        kotlin.collections.r rVar5;
        int[] iArr3;
        int i54;
        int iIntValue;
        int i55;
        long j5;
        int i56;
        ArrayList arrayList11;
        int i57;
        int iIntValue2;
        ArrayList arrayList12;
        int i58;
        y yVar = this;
        b2 b2Var2 = t0Var.b;
        f0 f0Var = yVar.f4429a;
        f0Var.C.getValue();
        Orientation orientation3 = Orientation.Vertical;
        Orientation orientation4 = yVar.b;
        boolean z4 = orientation4 == orientation3;
        androidx.compose.foundation.t.c(j2, z4 ? orientation3 : Orientation.Horizontal);
        a2 a2Var = yVar.f4430c;
        int iS = z4 ? b2Var2.S(a2Var.b(b2Var2.getLayoutDirection())) : b2Var2.S(androidx.compose.foundation.layout.k.h(a2Var, b2Var2.getLayoutDirection()));
        int iS2 = z4 ? b2Var2.S(a2Var.c(b2Var2.getLayoutDirection())) : b2Var2.S(androidx.compose.foundation.layout.k.g(a2Var, b2Var2.getLayoutDirection()));
        int iS3 = b2Var2.S(a2Var.d());
        int iS4 = b2Var2.S(a2Var.a()) + iS3;
        int i59 = iS + iS2;
        int i60 = z4 ? iS4 : i59;
        if (z4) {
            iS2 = iS3;
        } else if (!z4) {
            iS2 = iS;
        }
        int i61 = i60 - iS2;
        boolean z5 = z4;
        long jI = androidx.compose.ui.unit.c.i(-i59, -iS4, j2);
        f0Var.n = t0Var;
        int iS5 = b2Var2.S(yVar.f4431d);
        int iH = z5 ? androidx.compose.ui.unit.b.h(j2) - iS4 : androidx.compose.ui.unit.b.i(j2) - i59;
        long j6 = (((long) iS) << 32) | (((long) iS3) & 4294967295L);
        int iA2 = yVar.f4432e.a(t0Var, iH);
        int i62 = iA2 < 0 ? 0 : iA2;
        int i63 = iH;
        androidx.compose.ui.unit.c.b(0, orientation4 == orientation3 ? androidx.compose.ui.unit.b.i(jI) : i62, 0, orientation4 != orientation3 ? androidx.compose.ui.unit.b.h(jI) : i62, 5);
        w wVar = (w) yVar.f4433f.invoke();
        int i64 = i63 + iS2 + i61;
        androidx.compose.foundation.gestures.snapping.j jVar2 = yVar.f4437j;
        androidx.compose.runtime.snapshots.f fVarD = androidx.compose.runtime.snapshots.q.d();
        long j7 = j6;
        Function1 function1E = fVarD != null ? fVarD.e() : null;
        androidx.compose.runtime.snapshots.f fVarG = androidx.compose.runtime.snapshots.q.g(fVarD);
        try {
            androidx.camera.view.c cVar = f0Var.f4370d;
            b2 b2Var3 = b2Var2;
            int iD = cVar.d();
            int iE = androidx.compose.foundation.lazy.layout.l0.e(iD, wVar, cVar.f1979e);
            if (iD != iE) {
                ((s2) ((g1) cVar.f1977c)).j(iE);
                ((w0) cVar.f1980f).b(iD);
            }
            cVar.d();
            float fK = f0Var.k();
            f0Var.n();
            int i65 = i62 + iS5;
            int iB = kotlin.math.c.b(jVar2.a(i64, i62, iS2, i61) - (fK * i65));
            androidx.compose.runtime.snapshots.q.j(fVarD, fVarG, function1E);
            List listD = androidx.compose.foundation.lazy.layout.l0.d(wVar, f0Var.A, f0Var.w);
            androidx.collection.b0 b0Var = androidx.collection.q.f2187a;
            androidx.collection.b0 b0Var2 = new androidx.collection.b0();
            int iIntValue3 = ((Number) yVar.f4434g.invoke()).intValue();
            h1 h1Var = f0Var.B;
            if (iS2 < 0) {
                androidx.compose.foundation.internal.a.a("negative beforeContentPadding");
            }
            if (i61 < 0) {
                androidx.compose.foundation.internal.a.a("negative afterContentPadding");
            }
            int i66 = i65 < 0 ? 0 : i65;
            int i67 = yVar.f4436i;
            if (i67 > iIntValue3) {
                i67 = iIntValue3;
            }
            w wVar2 = wVar;
            Orientation orientation5 = yVar.b;
            int i68 = i61;
            Orientation orientation6 = orientation5;
            long jB = androidx.compose.ui.unit.c.b(0, orientation5 == orientation3 ? androidx.compose.ui.unit.b.i(jI) : i62, 0, orientation5 != orientation3 ? androidx.compose.ui.unit.b.h(jI) : i62, 5);
            int i69 = iB;
            androidx.compose.foundation.gestures.snapping.j jVar3 = yVar.f4437j;
            int i70 = i62;
            int i71 = iE;
            kotlinx.coroutines.d0 d0Var = yVar.f4438k;
            if (iIntValue3 <= 0) {
                zVar = new z(EmptyList.f87280a, i70, iS5, i68, orientation6, -iS2, i63 + i68, i67, jVar3, b2Var3.c0(androidx.compose.ui.unit.c.g(androidx.compose.ui.unit.b.k(jI) + i59, j2), androidx.compose.ui.unit.c.f(androidx.compose.ui.unit.b.j(jI) + iS4, j2), p0.c(), new androidx.compose.foundation.lazy.grid.o(7)), d0Var, t0Var, jB);
                t0Var2 = t0Var;
            } else {
                List list6 = listD;
                int i72 = iS4;
                long j8 = jB;
                while (i71 > 0 && i69 > 0) {
                    i71--;
                    i69 -= i66;
                }
                int i73 = i69 * (-1);
                if (i71 >= iIntValue3) {
                    i71 = iIntValue3 - 1;
                    i73 = 0;
                }
                kotlin.collections.r rVar6 = new kotlin.collections.r();
                int i74 = -iS2;
                int i75 = (iS5 < 0 ? iS5 : 0) + i74;
                int i76 = i73 + i75;
                int iMax4 = 0;
                while (true) {
                    fVar = yVar.f4435h;
                    if (i76 >= 0 || i71 <= 0) {
                        break;
                    }
                    int i77 = i71 - 1;
                    int i78 = iIntValue3;
                    List list7 = list6;
                    int i79 = i64;
                    int i80 = i66;
                    int i81 = i68;
                    Orientation orientation7 = orientation6;
                    long j9 = j7;
                    w wVar3 = wVar2;
                    int i82 = i72;
                    int i83 = i70;
                    i iVarC = g.c(t0Var, i77, j8, wVar3, j9, orientation7, fVar, b2Var3.getLayoutDirection(), i83, b0Var2);
                    rVar6.add(0, iVarC);
                    iMax4 = Math.max(iMax4, iVarC.f4390h);
                    int i84 = i76 + i80;
                    i66 = i80;
                    i71 = i77;
                    wVar2 = wVar3;
                    j7 = j9;
                    orientation6 = orientation7;
                    i70 = i83;
                    i72 = i82;
                    iS2 = iS2;
                    i68 = i81;
                    i63 = i63;
                    i64 = i79;
                    list6 = list7;
                    h1Var = h1Var;
                    yVar = this;
                    i76 = i84;
                    iIntValue3 = i78;
                }
                int i85 = iIntValue3;
                List list8 = list6;
                int i86 = i64;
                h1 h1Var2 = h1Var;
                int i87 = i66;
                androidx.compose.ui.f fVar2 = fVar;
                int i88 = iS2;
                int i89 = i68;
                int i90 = i63;
                Orientation orientation8 = orientation6;
                long j10 = j7;
                int i91 = i67;
                int i92 = i70;
                int i93 = i76;
                int i94 = i72;
                w wVar4 = wVar2;
                int i95 = i93;
                if (i95 < i75) {
                    i95 = i75;
                }
                int i96 = i95 - i75;
                int i97 = i89;
                int i98 = i90 + i97;
                int i99 = i98 < 0 ? 0 : i98;
                int i100 = i87;
                int i101 = i71;
                int i102 = i101;
                int i103 = -i96;
                int i104 = 0;
                boolean z6 = false;
                while (i104 < rVar6.size()) {
                    if (i103 >= i99) {
                        rVar6.remove(i104);
                        z6 = true;
                    } else {
                        i101++;
                        i103 += i100;
                        i104++;
                    }
                }
                int iMax5 = iMax4;
                int i105 = i103;
                boolean z7 = z6;
                int i106 = i101;
                int i107 = i96;
                while (true) {
                    i2 = i85;
                    if (i106 >= i2) {
                        int i108 = i100;
                        int i109 = i105;
                        i3 = i108;
                        i4 = i109;
                        break;
                    }
                    if (i105 >= i99 && i105 > 0 && !rVar6.isEmpty()) {
                        i4 = i105;
                        i3 = i100;
                        break;
                    }
                    int i110 = i100;
                    int i111 = i105;
                    int i112 = i99;
                    i85 = i2;
                    int i113 = i97;
                    long j11 = j8;
                    int i114 = i90;
                    int i115 = iMax5;
                    i iVarC2 = g.c(t0Var, i106, j11, wVar4, j10, orientation8, fVar2, b2Var3.getLayoutDirection(), i92, b0Var2);
                    int i116 = i106;
                    int i117 = i85 - 1;
                    j8 = j11;
                    int i118 = i111 + (i116 == i117 ? i92 : i110);
                    if (i118 > i75 || i116 == i117) {
                        int iMax6 = Math.max(i115, iVarC2.f4390h);
                        rVar6.addLast(iVarC2);
                        i115 = iMax6;
                    } else {
                        i107 -= i110;
                        i102 = i116 + 1;
                        z7 = true;
                    }
                    i106 = i116 + 1;
                    iMax5 = i115;
                    i100 = i110;
                    i97 = i113;
                    i90 = i114;
                    i105 = i118;
                    i99 = i112;
                }
                int i119 = i2;
                int i120 = i90;
                if (i4 < i120) {
                    int i121 = i120 - i4;
                    int i122 = i4 + i121;
                    int i123 = i107 - i121;
                    int i124 = i88;
                    while (i123 < i124 && i102 > 0) {
                        i102--;
                        i iVarC3 = g.c(t0Var, i102, j8, wVar4, j10, orientation8, fVar2, b2Var3.getLayoutDirection(), i92, b0Var2);
                        rVar6.add(0, iVarC3);
                        iMax5 = Math.max(iMax5, iVarC3.f4390h);
                        i124 = i124;
                        i120 = i120;
                        i123 += i3;
                        i106 = i106;
                    }
                    i5 = i106;
                    i107 = i123;
                    i6 = i120;
                    i7 = i124;
                    j3 = j8;
                    if (i107 < 0) {
                        i4 = i122 + i107;
                        i8 = 0;
                    } else {
                        i4 = i122;
                    }
                    if (i8 < 0) {
                        androidx.compose.foundation.internal.a.a("invalid currentFirstPageScrollOffset");
                    }
                    i9 = -i8;
                    iVar = (i) rVar6.first();
                    int i125 = iMax5;
                    i10 = iS5;
                    if (i7 <= 0 || i10 < 0) {
                        int i126 = i8;
                        size = rVar6.size();
                        i11 = i126;
                        i12 = 0;
                        while (i12 < size && i11 != 0 && i3 <= i11 && i12 != rVar6.size() - 1) {
                            i11 -= i3;
                            i12++;
                            iVar = (i) rVar6.get(i12);
                        }
                        iVar2 = iVar;
                        i13 = i11;
                    } else {
                        i13 = i8;
                        iVar2 = iVar;
                    }
                    i14 = i91;
                    iMax = Math.max(0, i102 - i14);
                    i15 = i102 - 1;
                    if (iMax <= i15) {
                        arrayList12 = null;
                        while (true) {
                            if (arrayList12 == null) {
                                arrayList12 = new ArrayList();
                            }
                            i16 = i10;
                            i17 = i3;
                            i18 = i7;
                            i19 = i4;
                            iVar3 = iVar2;
                            i21 = iMax;
                            i58 = i15;
                            arrayList = arrayList12;
                            i22 = i9;
                            j4 = j3;
                            rVar = rVar6;
                            i20 = i14;
                            arrayList.add(g.c(t0Var, i58, j4, wVar4, j10, orientation8, fVar2, b2Var3.getLayoutDirection(), i92, b0Var2));
                            if (i58 != i21) {
                                break;
                            }
                            int i127 = i58 - 1;
                            j3 = j4;
                            arrayList12 = arrayList;
                            iMax = i21;
                            i14 = i20;
                            rVar6 = rVar;
                            i3 = i17;
                            i9 = i22;
                            i4 = i19;
                            i7 = i18;
                            i15 = i127;
                            iVar2 = iVar3;
                            i10 = i16;
                        }
                    } else {
                        i16 = i10;
                        i17 = i3;
                        i18 = i7;
                        rVar = rVar6;
                        i19 = i4;
                        i20 = i14;
                        j4 = j3;
                        iVar3 = iVar2;
                        i21 = iMax;
                        i22 = i9;
                        arrayList = null;
                    }
                    list = list8;
                    List list9 = list;
                    size2 = list9.size();
                    arrayList2 = arrayList;
                    i23 = 0;
                    while (i23 < size2) {
                        List list10 = list;
                        iIntValue2 = ((Number) list.get(i23)).intValue();
                        if (iIntValue2 >= i21) {
                            if (arrayList2 == null) {
                                arrayList2 = new ArrayList();
                            }
                            List list11 = arrayList2;
                            list11.add(g.c(t0Var, iIntValue2, j4, wVar4, j10, orientation8, fVar2, b2Var3.getLayoutDirection(), i92, b0Var2));
                            arrayList2 = list11;
                        }
                        i23++;
                        list = list10;
                        size2 = size2;
                        i21 = i21;
                    }
                    list2 = list;
                    if (arrayList2 == null) {
                        arrayList2 = EmptyList.f87280a;
                    }
                    list3 = arrayList2;
                    iMax2 = i125;
                    i24 = 0;
                    for (size3 = list3.size(); i24 < size3; size3 = size3) {
                        iMax2 = Math.max(iMax2, ((i) list3.get(i24)).f4390h);
                        i24++;
                    }
                    int i128 = ((i) rVar.last()).f4384a;
                    iMin = Math.min(i20, (i119 - i128) - 1) + i128;
                    i25 = i128 + 1;
                    if (i25 <= iMin) {
                        arrayList11 = null;
                        while (true) {
                            if (arrayList11 == null) {
                                arrayList11 = new ArrayList();
                            }
                            i27 = i20;
                            arrayList3 = arrayList11;
                            i26 = iMax2;
                            list4 = list3;
                            i28 = iMin;
                            i57 = i25;
                            arrayList3.add(g.c(t0Var, i57, j4, wVar4, j10, orientation8, fVar2, b2Var3.getLayoutDirection(), i92, b0Var2));
                            if (i57 != i28) {
                                break;
                            }
                            i25 = i57 + 1;
                            iMin = i28;
                            iMax2 = i26;
                            list3 = list4;
                            arrayList11 = arrayList3;
                            i20 = i27;
                        }
                    } else {
                        i26 = iMax2;
                        list4 = list3;
                        i27 = i20;
                        i28 = iMin;
                        arrayList3 = null;
                    }
                    size4 = list9.size();
                    arrayList4 = arrayList3;
                    i29 = 0;
                    while (i29 < size4) {
                        iIntValue = ((Number) list2.get(i29)).intValue();
                        int i129 = size4;
                        if (i28 + 1 <= iIntValue) {
                            i56 = i119;
                            if (iIntValue < i56) {
                                if (arrayList4 == null) {
                                    arrayList4 = new ArrayList();
                                }
                                int i130 = i28;
                                List list12 = arrayList4;
                                i28 = i130;
                                list2 = list2;
                                i55 = i56;
                                i iVarC4 = g.c(t0Var, iIntValue, j4, wVar4, j10, orientation8, fVar2, b2Var3.getLayoutDirection(), i92, b0Var2);
                                orientation8 = orientation8;
                                i17 = i17;
                                j5 = j4;
                                list12.add(iVarC4);
                                arrayList4 = list12;
                            } else {
                                i55 = i56;
                            }
                            i29++;
                            fVar2 = fVar2;
                            j4 = j5;
                            rVar = rVar;
                            i17 = i17;
                            orientation8 = orientation8;
                            i119 = i55;
                            size4 = i129;
                            i28 = i28;
                            list2 = list2;
                        } else {
                            i55 = i119;
                        }
                        j5 = j4;
                        i29++;
                        fVar2 = fVar2;
                        j4 = j5;
                        rVar = rVar;
                        i17 = i17;
                        orientation8 = orientation8;
                        i119 = i55;
                        size4 = i129;
                        i28 = i28;
                        list2 = list2;
                    }
                    orientation = orientation8;
                    rVar2 = rVar;
                    i30 = i17;
                    i31 = i119;
                    long j12 = j4;
                    if (arrayList4 == null) {
                        arrayList4 = EmptyList.f87280a;
                    }
                    list5 = arrayList4;
                    size5 = list5.size();
                    iMax3 = i26;
                    for (i32 = 0; i32 < size5; i32++) {
                        iMax3 = Math.max(iMax3, ((i) list5.get(i32)).f4390h);
                    }
                    if (!Intrinsics.e(iVar3, rVar2.first()) && list4.isEmpty() && list5.isEmpty()) {
                        z = true;
                    } else {
                        z = false;
                    }
                    orientation2 = Orientation.Vertical;
                    if (orientation == orientation2) {
                        i33 = iMax3;
                    } else {
                        i33 = i19;
                    }
                    iG = androidx.compose.ui.unit.c.g(i33, jI);
                    if (orientation == orientation2) {
                        iMax3 = i19;
                    }
                    iF = androidx.compose.ui.unit.c.f(iMax3, jI);
                    if (orientation == orientation2) {
                        i34 = iF;
                    } else {
                        i34 = iG;
                    }
                    i35 = i6;
                    i36 = i19;
                    if (i36 < Math.min(i34, i35)) {
                        z2 = true;
                    } else {
                        z2 = false;
                    }
                    if (z2 || i22 == 0) {
                        i37 = i22;
                    } else {
                        StringBuilder sb = new StringBuilder("non-zero pagesScrollOffset=");
                        i37 = i22;
                        sb.append(i37);
                        androidx.compose.foundation.internal.a.c(sb.toString());
                    }
                    i38 = i37;
                    arrayList5 = new ArrayList(list5.size() + list4.size() + rVar2.size());
                    if (z2) {
                        if (list4.isEmpty() || !list5.isEmpty()) {
                            androidx.compose.foundation.internal.a.a("No extra pages");
                        }
                        size13 = rVar2.size();
                        iArr = new int[size13];
                        for (i53 = 0; i53 < size13; i53++) {
                            iArr[i53] = i92;
                        }
                        iArr2 = new int[size13];
                        arrayList6 = arrayList5;
                        b2Var = b2Var3;
                        rVar5 = rVar2;
                        hVar = new androidx.compose.foundation.layout.h(b2Var3.n0(i16), false, null);
                        if (orientation == Orientation.Vertical) {
                            hVar.a(t0Var, i34, iArr, iArr2);
                            iArr3 = iArr2;
                        } else {
                            iArr3 = iArr2;
                            hVar.z(t0Var, i34, iArr, LayoutDirection.Ltr, iArr3);
                        }
                        IntRange intRangeZ = kotlin.collections.x.z(iArr3);
                        int i131 = intRangeZ.b;
                        i54 = intRangeZ.f87488c;
                        if ((i54 <= 0 && i131 >= 0) || (i54 < 0 && i131 <= 0)) {
                            int i132 = 0;
                            while (true) {
                                int i133 = iArr3[i132];
                                rVar3 = rVar5;
                                int i134 = i54;
                                i iVar7 = (i) rVar3.get(i132);
                                iVar7.b(i133, iG, iF);
                                arrayList6.add(iVar7);
                                if (i132 == i131) {
                                    break;
                                }
                                i132 += i134;
                                i54 = i134;
                                rVar5 = rVar3;
                            }
                        }
                    } else {
                        orientation = orientation;
                        b2Var = b2Var3;
                        i35 = i35;
                        z = z;
                        rVar3 = rVar2;
                        arrayList6 = arrayList5;
                        size6 = list4.size();
                        i39 = i38;
                        for (i40 = 0; i40 < size6; i40++) {
                            i iVar8 = (i) list4.get(i40);
                            i39 -= i65;
                            iVar8.b(i39, iG, iF);
                            arrayList6.add(iVar8);
                        }
                        size7 = rVar3.size();
                        i41 = i38;
                        for (i42 = 0; i42 < size7; i42++) {
                            i iVar9 = (i) rVar3.get(i42);
                            iVar9.b(i41, iG, iF);
                            arrayList6.add(iVar9);
                            i41 += i65;
                        }
                        size8 = list5.size();
                        for (i43 = 0; i43 < size8; i43++) {
                            i iVar10 = (i) list5.get(i43);
                            iVar10.b(i41, iG, iF);
                            arrayList6.add(iVar10);
                            i41 += i65;
                        }
                    }
                    if (z) {
                        arrayList7 = arrayList6;
                    } else {
                        ArrayList arrayList13 = new ArrayList(arrayList6.size());
                        size9 = arrayList6.size();
                        i44 = 0;
                        while (i44 < size9) {
                            Object obj5 = arrayList6.get(i44);
                            int i135 = size9;
                            iVar4 = (i) obj5;
                            int i136 = i44;
                            List list13 = list4;
                            if (iVar4.f4384a < ((i) rVar3.first()).f4384a && iVar4.f4384a <= ((i) rVar3.last()).f4384a) {
                                arrayList13.add(obj5);
                            }
                            i44 = i136 + 1;
                            size9 = i135;
                            list4 = list13;
                        }
                        arrayList7 = arrayList13;
                    }
                    if (list4.isEmpty()) {
                        arrayList8 = EmptyList.f87280a;
                    } else {
                        arrayList8 = new ArrayList(arrayList6.size());
                        size10 = arrayList6.size();
                        i45 = 0;
                        while (i45 < size10) {
                            obj = arrayList6.get(i45);
                            int i137 = size10;
                            kotlin.collections.r rVar7 = rVar3;
                            if (((i) obj).f4384a < ((i) rVar3.first()).f4384a) {
                                arrayList8.add(obj);
                            }
                            i45++;
                            size10 = i137;
                            rVar3 = rVar7;
                        }
                    }
                    rVar4 = rVar3;
                    if (list5.isEmpty()) {
                        arrayList9 = EmptyList.f87280a;
                    } else {
                        arrayList9 = new ArrayList(arrayList6.size());
                        size11 = arrayList6.size();
                        i46 = 0;
                        arrayList8 = arrayList8;
                        while (i46 < size11) {
                            obj2 = arrayList6.get(i46);
                            ?? r55 = arrayList8;
                            if (((i) obj2).f4384a > ((i) rVar4.last()).f4384a) {
                                arrayList9.add(obj2);
                            }
                            i46++;
                            arrayList8 = r55;
                        }
                    }
                    ?? r56 = arrayList8;
                    if (arrayList7.isEmpty()) {
                        arrayList10 = arrayList7;
                        iVar5 = iVar3;
                        i47 = iG;
                        i48 = i18;
                        i49 = i97;
                        i50 = i86;
                        jVar = jVar3;
                        obj3 = null;
                    } else {
                        Object obj6 = arrayList7.get(0);
                        obj3 = obj6;
                        i47 = iG;
                        i48 = i18;
                        i49 = i97;
                        i50 = i86;
                        jVar = jVar3;
                        f2 = -Math.abs(((i) obj6).f4392j - jVar.a(i50, i92, i48, i49));
                        size12 = arrayList7.size() - 1;
                        if (1 <= size12) {
                            f3 = f2;
                            i51 = 1;
                            while (true) {
                                obj4 = arrayList7.get(i51);
                                arrayList10 = arrayList7;
                                iVar5 = iVar3;
                                f4 = -Math.abs(((i) obj4).f4392j - jVar.a(i50, i92, i48, i49));
                                if (Float.compare(f3, f4) < 0) {
                                    f3 = f4;
                                    obj3 = obj4;
                                }
                                if (i51 != size12) {
                                    break;
                                }
                                i51++;
                                arrayList7 = arrayList10;
                                iVar3 = iVar5;
                            }
                        } else {
                            arrayList10 = arrayList7;
                            iVar5 = iVar3;
                        }
                    }
                    iVar6 = (i) obj3;
                    iA = jVar.a(i50, i92, i48, i49);
                    if (iVar6 != null) {
                        i52 = iVar6.f4392j;
                    } else {
                        i52 = 0;
                    }
                    if (i30 == 0) {
                        fC = in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO;
                    } else {
                        fC = kotlin.ranges.r.c((iA - i52) / i30, -0.5f, 0.5f);
                    }
                    a1 a1VarC0 = b2Var.c0(androidx.compose.ui.unit.c.g(i47 + i59, j2), androidx.compose.ui.unit.c.f(iF + i94, j2), p0.c(), new p(1, h1Var2, arrayList6));
                    if (i5 >= i31 || i36 > i35) {
                        z3 = true;
                    } else {
                        z3 = false;
                    }
                    b2Var3 = b2Var;
                    zVar = new z(arrayList10, i92, i16, i49, orientation, i74, i98, i27, iVar5, iVar6, fC, i13, z3, jVar, a1VarC0, z7, r56, arrayList9, d0Var, t0Var, j12);
                    t0Var2 = t0Var;
                } else {
                    i5 = i106;
                    i6 = i120;
                    j3 = j8;
                    i7 = i88;
                }
                i8 = i107;
                if (i8 < 0) {
                    androidx.compose.foundation.internal.a.a("invalid currentFirstPageScrollOffset");
                }
                i9 = -i8;
                iVar = (i) rVar6.first();
                int i1210 = iMax5;
                i10 = iS5;
                if (i7 <= 0) {
                    int i1211 = i8;
                    size = rVar6.size();
                    i11 = i1211;
                    i12 = 0;
                    while (i12 < size) {
                        i11 -= i3;
                        i12++;
                        iVar = (i) rVar6.get(i12);
                    }
                    iVar2 = iVar;
                    i13 = i11;
                } else {
                    int i1212 = i8;
                    size = rVar6.size();
                    i11 = i1212;
                    i12 = 0;
                    while (i12 < size) {
                        i11 -= i3;
                        i12++;
                        iVar = (i) rVar6.get(i12);
                    }
                    iVar2 = iVar;
                    i13 = i11;
                }
                i14 = i91;
                iMax = Math.max(0, i102 - i14);
                i15 = i102 - 1;
                if (iMax <= i15) {
                    arrayList12 = null;
                    while (true) {
                        if (arrayList12 == null) {
                            arrayList12 = new ArrayList();
                        }
                        i16 = i10;
                        i17 = i3;
                        i18 = i7;
                        i19 = i4;
                        iVar3 = iVar2;
                        i21 = iMax;
                        i58 = i15;
                        arrayList = arrayList12;
                        i22 = i9;
                        j4 = j3;
                        rVar = rVar6;
                        i20 = i14;
                        arrayList.add(g.c(t0Var, i58, j4, wVar4, j10, orientation8, fVar2, b2Var3.getLayoutDirection(), i92, b0Var2));
                        if (i58 != i21) {
                            break;
                            break;
                        }
                        int i1213 = i58 - 1;
                        j3 = j4;
                        arrayList12 = arrayList;
                        iMax = i21;
                        i14 = i20;
                        rVar6 = rVar;
                        i3 = i17;
                        i9 = i22;
                        i4 = i19;
                        i7 = i18;
                        i15 = i1213;
                        iVar2 = iVar3;
                        i10 = i16;
                    }
                } else {
                    i16 = i10;
                    i17 = i3;
                    i18 = i7;
                    rVar = rVar6;
                    i19 = i4;
                    i20 = i14;
                    j4 = j3;
                    iVar3 = iVar2;
                    i21 = iMax;
                    i22 = i9;
                    arrayList = null;
                }
                list = list8;
                List list14 = list;
                size2 = list14.size();
                arrayList2 = arrayList;
                i23 = 0;
                while (i23 < size2) {
                    List list15 = list;
                    iIntValue2 = ((Number) list.get(i23)).intValue();
                    if (iIntValue2 >= i21) {
                        if (arrayList2 == null) {
                            arrayList2 = new ArrayList();
                        }
                        List list16 = arrayList2;
                        list16.add(g.c(t0Var, iIntValue2, j4, wVar4, j10, orientation8, fVar2, b2Var3.getLayoutDirection(), i92, b0Var2));
                        arrayList2 = list16;
                    }
                    i23++;
                    list = list15;
                    size2 = size2;
                    i21 = i21;
                }
                list2 = list;
                if (arrayList2 == null) {
                    arrayList2 = EmptyList.f87280a;
                }
                list3 = arrayList2;
                iMax2 = i1210;
                i24 = 0;
                while (i24 < size3) {
                    iMax2 = Math.max(iMax2, ((i) list3.get(i24)).f4390h);
                    i24++;
                }
                int i1214 = ((i) rVar.last()).f4384a;
                iMin = Math.min(i20, (i119 - i1214) - 1) + i1214;
                i25 = i1214 + 1;
                if (i25 <= iMin) {
                    arrayList11 = null;
                    while (true) {
                        if (arrayList11 == null) {
                            arrayList11 = new ArrayList();
                        }
                        i27 = i20;
                        arrayList3 = arrayList11;
                        i26 = iMax2;
                        list4 = list3;
                        i28 = iMin;
                        i57 = i25;
                        arrayList3.add(g.c(t0Var, i57, j4, wVar4, j10, orientation8, fVar2, b2Var3.getLayoutDirection(), i92, b0Var2));
                        if (i57 != i28) {
                            break;
                            break;
                        }
                        i25 = i57 + 1;
                        iMin = i28;
                        iMax2 = i26;
                        list3 = list4;
                        arrayList11 = arrayList3;
                        i20 = i27;
                    }
                } else {
                    i26 = iMax2;
                    list4 = list3;
                    i27 = i20;
                    i28 = iMin;
                    arrayList3 = null;
                }
                size4 = list14.size();
                arrayList4 = arrayList3;
                i29 = 0;
                while (i29 < size4) {
                    iIntValue = ((Number) list2.get(i29)).intValue();
                    int i1215 = size4;
                    if (i28 + 1 <= iIntValue) {
                        i56 = i119;
                        if (iIntValue < i56) {
                            if (arrayList4 == null) {
                                arrayList4 = new ArrayList();
                            }
                            int i138 = i28;
                            List list17 = arrayList4;
                            i28 = i138;
                            list2 = list2;
                            i55 = i56;
                            i iVarC5 = g.c(t0Var, iIntValue, j4, wVar4, j10, orientation8, fVar2, b2Var3.getLayoutDirection(), i92, b0Var2);
                            orientation8 = orientation8;
                            i17 = i17;
                            j5 = j4;
                            list17.add(iVarC5);
                            arrayList4 = list17;
                        } else {
                            i55 = i56;
                        }
                        i29++;
                        fVar2 = fVar2;
                        j4 = j5;
                        rVar = rVar;
                        i17 = i17;
                        orientation8 = orientation8;
                        i119 = i55;
                        size4 = i1215;
                        i28 = i28;
                        list2 = list2;
                    } else {
                        i55 = i119;
                    }
                    j5 = j4;
                    i29++;
                    fVar2 = fVar2;
                    j4 = j5;
                    rVar = rVar;
                    i17 = i17;
                    orientation8 = orientation8;
                    i119 = i55;
                    size4 = i1215;
                    i28 = i28;
                    list2 = list2;
                }
                orientation = orientation8;
                rVar2 = rVar;
                i30 = i17;
                i31 = i119;
                long j13 = j4;
                if (arrayList4 == null) {
                    arrayList4 = EmptyList.f87280a;
                }
                list5 = arrayList4;
                size5 = list5.size();
                iMax3 = i26;
                while (i32 < size5) {
                    iMax3 = Math.max(iMax3, ((i) list5.get(i32)).f4390h);
                }
                if (!Intrinsics.e(iVar3, rVar2.first())) {
                    z = false;
                } else {
                    z = false;
                }
                orientation2 = Orientation.Vertical;
                if (orientation == orientation2) {
                    i33 = iMax3;
                } else {
                    i33 = i19;
                }
                iG = androidx.compose.ui.unit.c.g(i33, jI);
                if (orientation == orientation2) {
                    iMax3 = i19;
                }
                iF = androidx.compose.ui.unit.c.f(iMax3, jI);
                if (orientation == orientation2) {
                    i34 = iF;
                } else {
                    i34 = iG;
                }
                i35 = i6;
                i36 = i19;
                if (i36 < Math.min(i34, i35)) {
                    z2 = true;
                } else {
                    z2 = false;
                }
                if (z2) {
                    i37 = i22;
                } else {
                    i37 = i22;
                }
                i38 = i37;
                arrayList5 = new ArrayList(list5.size() + list4.size() + rVar2.size());
                if (z2) {
                    if (list4.isEmpty()) {
                        androidx.compose.foundation.internal.a.a("No extra pages");
                    } else {
                        androidx.compose.foundation.internal.a.a("No extra pages");
                    }
                    size13 = rVar2.size();
                    iArr = new int[size13];
                    while (i53 < size13) {
                        iArr[i53] = i92;
                    }
                    iArr2 = new int[size13];
                    arrayList6 = arrayList5;
                    b2Var = b2Var3;
                    rVar5 = rVar2;
                    hVar = new androidx.compose.foundation.layout.h(b2Var3.n0(i16), false, null);
                    if (orientation == Orientation.Vertical) {
                        hVar.a(t0Var, i34, iArr, iArr2);
                        iArr3 = iArr2;
                    } else {
                        iArr3 = iArr2;
                        hVar.z(t0Var, i34, iArr, LayoutDirection.Ltr, iArr3);
                    }
                    IntRange intRangeZ2 = kotlin.collections.x.z(iArr3);
                    int i139 = intRangeZ2.b;
                    i54 = intRangeZ2.f87488c;
                    rVar3 = i54 <= 0 ? rVar5 : rVar5;
                } else {
                    orientation = orientation;
                    b2Var = b2Var3;
                    i35 = i35;
                    z = z;
                    rVar3 = rVar2;
                    arrayList6 = arrayList5;
                    size6 = list4.size();
                    i39 = i38;
                    while (i40 < size6) {
                        i iVar11 = (i) list4.get(i40);
                        i39 -= i65;
                        iVar11.b(i39, iG, iF);
                        arrayList6.add(iVar11);
                    }
                    size7 = rVar3.size();
                    i41 = i38;
                    while (i42 < size7) {
                        i iVar12 = (i) rVar3.get(i42);
                        iVar12.b(i41, iG, iF);
                        arrayList6.add(iVar12);
                        i41 += i65;
                    }
                    size8 = list5.size();
                    while (i43 < size8) {
                        i iVar13 = (i) list5.get(i43);
                        iVar13.b(i41, iG, iF);
                        arrayList6.add(iVar13);
                        i41 += i65;
                    }
                }
                if (z) {
                    arrayList7 = arrayList6;
                } else {
                    ArrayList arrayList14 = new ArrayList(arrayList6.size());
                    size9 = arrayList6.size();
                    i44 = 0;
                    while (i44 < size9) {
                        Object obj7 = arrayList6.get(i44);
                        int i1310 = size9;
                        iVar4 = (i) obj7;
                        int i1311 = i44;
                        List list18 = list4;
                        if (iVar4.f4384a < ((i) rVar3.first()).f4384a) {
                        }
                        i44 = i1311 + 1;
                        size9 = i1310;
                        list4 = list18;
                    }
                    arrayList7 = arrayList14;
                }
                if (list4.isEmpty()) {
                    arrayList8 = EmptyList.f87280a;
                } else {
                    arrayList8 = new ArrayList(arrayList6.size());
                    size10 = arrayList6.size();
                    i45 = 0;
                    while (i45 < size10) {
                        obj = arrayList6.get(i45);
                        int i1312 = size10;
                        kotlin.collections.r rVar8 = rVar3;
                        if (((i) obj).f4384a < ((i) rVar3.first()).f4384a) {
                            arrayList8.add(obj);
                        }
                        i45++;
                        size10 = i1312;
                        rVar3 = rVar8;
                    }
                }
                rVar4 = rVar3;
                if (list5.isEmpty()) {
                    arrayList9 = EmptyList.f87280a;
                } else {
                    arrayList9 = new ArrayList(arrayList6.size());
                    size11 = arrayList6.size();
                    i46 = 0;
                    arrayList8 = arrayList8;
                    while (i46 < size11) {
                        obj2 = arrayList6.get(i46);
                        ?? r57 = arrayList8;
                        if (((i) obj2).f4384a > ((i) rVar4.last()).f4384a) {
                            arrayList9.add(obj2);
                        }
                        i46++;
                        arrayList8 = r57;
                    }
                }
                ?? r58 = arrayList8;
                if (arrayList7.isEmpty()) {
                    arrayList10 = arrayList7;
                    iVar5 = iVar3;
                    i47 = iG;
                    i48 = i18;
                    i49 = i97;
                    i50 = i86;
                    jVar = jVar3;
                    obj3 = null;
                } else {
                    Object obj8 = arrayList7.get(0);
                    obj3 = obj8;
                    i47 = iG;
                    i48 = i18;
                    i49 = i97;
                    i50 = i86;
                    jVar = jVar3;
                    f2 = -Math.abs(((i) obj8).f4392j - jVar.a(i50, i92, i48, i49));
                    size12 = arrayList7.size() - 1;
                    if (1 <= size12) {
                        f3 = f2;
                        i51 = 1;
                        while (true) {
                            obj4 = arrayList7.get(i51);
                            arrayList10 = arrayList7;
                            iVar5 = iVar3;
                            f4 = -Math.abs(((i) obj4).f4392j - jVar.a(i50, i92, i48, i49));
                            if (Float.compare(f3, f4) < 0) {
                                f3 = f4;
                                obj3 = obj4;
                            }
                            if (i51 != size12) {
                                break;
                                break;
                            }
                            i51++;
                            arrayList7 = arrayList10;
                            iVar3 = iVar5;
                        }
                    } else {
                        arrayList10 = arrayList7;
                        iVar5 = iVar3;
                    }
                }
                iVar6 = (i) obj3;
                iA = jVar.a(i50, i92, i48, i49);
                if (iVar6 != null) {
                    i52 = iVar6.f4392j;
                } else {
                    i52 = 0;
                }
                if (i30 == 0) {
                    fC = in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO;
                } else {
                    fC = kotlin.ranges.r.c((iA - i52) / i30, -0.5f, 0.5f);
                }
                a1 a1VarC1 = b2Var.c0(androidx.compose.ui.unit.c.g(i47 + i59, j2), androidx.compose.ui.unit.c.f(iF + i94, j2), p0.c(), new p(1, h1Var2, arrayList6));
                if (i5 >= i31) {
                    z3 = true;
                } else {
                    z3 = true;
                }
                b2Var3 = b2Var;
                zVar = new z(arrayList10, i92, i16, i49, orientation, i74, i98, i27, iVar5, iVar6, fC, i13, z3, jVar, a1VarC1, z7, r58, arrayList9, d0Var, t0Var, j13);
                t0Var2 = t0Var;
            }
            f0Var.h(zVar, b2Var3.M(), false);
            o oVar = f0Var.v;
            List list19 = zVar.f4439a;
            Trace.beginSection("compose:pager:cache_window:keepAroundItems");
            try {
                if (oVar.g() && !list19.isEmpty()) {
                    int i140 = ((i) CollectionsKt.U(list19)).f4384a;
                    int i141 = ((i) CollectionsKt.c0(list19)).f4384a;
                    for (int i142 = oVar.f3980j; i142 < i140; i142++) {
                        t0Var2.a(i142);
                    }
                    int i143 = i141 + 1;
                    int i144 = oVar.f3981k;
                    if (i143 <= i144) {
                        while (true) {
                            t0Var2.a(i143);
                            if (i143 == i144) {
                                break;
                            }
                            i143++;
                        }
                    }
                }
                return zVar;
            } finally {
                Trace.endSection();
            }
        } catch (Throwable th) {
            androidx.compose.runtime.snapshots.q.j(fVarD, fVarG, function1E);
            throw th;
        }
    }
}
