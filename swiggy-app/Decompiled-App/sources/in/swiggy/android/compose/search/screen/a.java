package in.swiggy.android.compose.search.screen;

import androidx.compose.animation.core.w1;
import androidx.compose.foundation.layout.n1;
import androidx.compose.foundation.layout.n2;
import androidx.compose.foundation.layout.r1;
import androidx.compose.foundation.layout.z2;
import androidx.compose.runtime.h1;
import androidx.compose.runtime.i0;
import androidx.compose.runtime.w0;
import androidx.compose.runtime.w2;
import androidx.compose.runtime.y1;
import androidx.compose.runtime.y2;
import androidx.compose.ui.graphics.u0;
import androidx.compose.ui.layout.j1;
import androidx.compose.ui.layout.z0;
import androidx.compose.ui.platform.i1;
import com.google.mlkit.common.MlKitException;
import com.google.mlkit.vision.barcode.common.Barcode;
import com.newrelic.agent.android.util.Streams;
import in.swiggy.android.compose.search.core.b1;
import in.swiggy.android.compose.search.core.c1;
import in.swiggy.android.compose.search.core.d1;
import in.swiggy.android.compose.search.core.e1;
import in.swiggy.android.compose.search.core.f1;
import in.swiggy.android.compose.search.result.filters.q0;
import in.swiggy.android.compose.search.result.filters.t0;
import in.swiggy.android.compose.search.result.l0;
import in.swiggy.android.compose.search.result.overlays.p0;
import in.swiggy.android.compose.search.result.overlays.r0;
import in.swiggy.android.widget.compose.kit.h0;
import java.util.Collection;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.WeakHashMap;
import kotlin.Unit;
import kotlin.coroutines.EmptyCoroutineContext;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes5.dex */
public abstract class a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final androidx.compose.runtime.internal.f f37280a = new androidx.compose.runtime.internal.f(new androidx.compose.foundation.contextmenu.b(20), false, -346868327);
    public static final androidx.compose.runtime.internal.f b = new androidx.compose.runtime.internal.f(new androidx.compose.foundation.contextmenu.b(21), false, -1657099645);

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static final androidx.compose.animation.core.x f37281c = new androidx.compose.animation.core.x(22);

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public static final androidx.compose.animation.core.x f37282d = new androidx.compose.animation.core.x(23);

    public static final void a(f1 f1Var, List list, in.swiggy.android.compose.search.suggestion.r rVar, in.swiggy.android.widget.compose.factory.a aVar, Function0 function0, Function0 function1, androidx.compose.ui.q qVar, androidx.compose.runtime.m mVar, int i2) {
        i0 i0Var = (i0) mVar;
        i0Var.l0(186598615);
        int i3 = (i0Var.i(f1Var) ? 4 : 2) | i2 | (i0Var.i(list) ? 32 : 16) | (i0Var.g(rVar) ? 256 : 128);
        if ((i2 & 3072) == 0) {
            i3 |= i0Var.i(aVar) ? Barcode.FORMAT_PDF417 : 1024;
        }
        int i4 = i3 | (i0Var.i(function0) ? 16384 : 8192) | (i0Var.i(function1) ? 131072 : Streams.DEFAULT_BUFFER_SIZE);
        if (i0Var.Z(i4 & 1, (599187 & i4) != 599186)) {
            e1 e1Var = f1Var.b;
            if (Intrinsics.e(e1Var, b1.f36082a)) {
                i0Var.j0(-1067346505);
                int i5 = (i4 >> 3) & 14;
                int i6 = i4 >> 6;
                in.swiggy.android.discovery.viewmodels.l.i(list, aVar, function0, function1, qVar, i0Var, (i6 & 7168) | i5 | (i6 & 112) | (i6 & 896) | 24576, 0);
                i0Var = i0Var;
                i0Var.s(false);
            } else if (Intrinsics.e(e1Var, d1.f36088a)) {
                i0Var.j0(-1067337144);
                in.swiggy.android.discovery.services.b0.j(rVar, aVar, function0, qVar, i0Var, ((i4 >> 6) & 1022) | 3072, 0);
                i0Var.s(false);
            } else {
                if (!Intrinsics.e(e1Var, c1.f36085a)) {
                    throw defpackage.w.y(-1067348031, i0Var, false);
                }
                i0Var.j0(-1067329573);
                i0Var.s(false);
            }
        } else {
            i0Var.c0();
        }
        y1 y1VarW = i0Var.w();
        if (y1VarW != null) {
            y1VarW.f6839d = new androidx.navigation3.ui.h(f1Var, list, rVar, aVar, function0, function1, qVar, i2, 3);
        }
    }

    public static final void b(Map map, Map map2, androidx.compose.foundation.lazy.d0 d0Var, e1 e1Var, boolean z, boolean z2, androidx.compose.runtime.m mVar, int i2) {
        int i3;
        d0Var.getClass();
        e1Var.getClass();
        i0 i0Var = (i0) mVar;
        i0Var.l0(-470612836);
        if ((i2 & 6) == 0) {
            i3 = (i0Var.i(map) ? 4 : 2) | i2;
        } else {
            i3 = i2;
        }
        if ((i2 & 48) == 0) {
            i3 |= i0Var.i(map2) ? 32 : 16;
        }
        if ((i2 & 384) == 0) {
            i3 |= i0Var.g(d0Var) ? 256 : 128;
        }
        if ((i2 & 3072) == 0) {
            i3 |= (i2 & 4096) == 0 ? i0Var.g(e1Var) : i0Var.i(e1Var) ? 2048 : 1024;
        }
        if ((i2 & 24576) == 0) {
            i3 |= i0Var.h(z) ? 16384 : 8192;
        }
        if ((196608 & i2) == 0) {
            i3 |= i0Var.h(z2) ? 131072 : Streams.DEFAULT_BUFFER_SIZE;
        }
        if (i0Var.Z(i3 & 1, (74899 & i3) != 74898)) {
            int i4 = i3 >> 6;
            Object objU = i0Var.U();
            w0 w0Var = androidx.compose.runtime.l.f6605a;
            if (objU == w0Var) {
                objU = androidx.compose.runtime.t.p("idle");
                i0Var.t0(objU);
            }
            h1 h1Var = (h1) objU;
            boolean z3 = (((i4 & 14) ^ 6) > 4 && i0Var.g(d0Var)) || (i4 & 6) == 4;
            Object objU2 = i0Var.U();
            if (z3 || objU2 == w0Var) {
                objU2 = new SearchJankStatsKt$rememberLazyListScrollDirection$1$1(d0Var, h1Var, null);
                i0Var.t0(objU2);
            }
            androidx.compose.runtime.j.g(i0Var, d0Var, (Function2) objU2);
            String str = (String) h1Var.getValue();
            boolean z4 = ((i3 & 7168) == 2048 || ((i3 & 4096) != 0 && i0Var.g(e1Var))) | ((i3 & 896) == 256);
            Object objU3 = i0Var.U();
            if (z4 || objU3 == w0Var) {
                objU3 = androidx.compose.runtime.t.h(new h(e1Var, z, z2, d0Var));
                i0Var.t0(objU3);
            }
            in.swiggy.android.perfmetrics.i.a("explore_compose", map, (String) ((y2) objU3).getValue(), str, map2, i0Var, ((i3 << 3) & 112) | 6 | ((i3 << 9) & 57344), 0);
        } else {
            i0Var.c0();
        }
        y1 y1VarW = i0Var.w();
        if (y1VarW != null) {
            y1VarW.f6839d = new i(map, map2, d0Var, e1Var, z, z2, i2, 0);
        }
    }

    public static final void c(androidx.compose.ui.q qVar, androidx.compose.runtime.m mVar, int i2) {
        i0 i0Var = (i0) mVar;
        i0Var.l0(1316876830);
        int i3 = (i0Var.g(qVar) ? 4 : 2) | i2;
        if (i0Var.Z(i3 & 1, (i3 & 3) != 2)) {
            androidx.compose.ui.q qVarE = n2.e(qVar, 1.0f);
            WeakHashMap weakHashMap = androidx.compose.foundation.layout.y2.v;
            androidx.compose.ui.q qVarN = z2.n(qVarE, com.moengage.core.internal.utils.a.q(i0Var).f3696e);
            i0Var.j0(468356887);
            in.swiggy.android.dls.compose.theme.w wVar = (in.swiggy.android.dls.compose.theme.w) i0Var.k(in.swiggy.android.dls.compose.theme.i0.b);
            i0Var.s(false);
            androidx.compose.foundation.layout.r.a(androidx.compose.foundation.p.d(qVarN, wVar.Q1(), androidx.compose.ui.graphics.i0.b), i0Var, 0);
        } else {
            i0Var.c0();
        }
        y1 y1VarW = i0Var.w();
        if (y1VarW != null) {
            y1VarW.f6839d = new in.swiggy.address.formV2.ui.e0(qVar, i2, 4);
        }
    }

    /* JADX WARN: Code duplicated, block: B:206:0x0349 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:207:0x034b  */
    /* JADX WARN: Code duplicated, block: B:208:0x034e  */
    /* JADX WARN: Code duplicated, block: B:221:0x03a9  */
    /* JADX WARN: Code duplicated, block: B:222:0x03ae  */
    /* JADX WARN: Code duplicated, block: B:224:0x03b2  */
    /* JADX WARN: Code duplicated, block: B:225:0x03b5  */
    /* JADX WARN: Code duplicated, block: B:228:0x03dc  */
    /* JADX WARN: Code duplicated, block: B:231:0x03eb  */
    /* JADX WARN: Code duplicated, block: B:234:0x0412  */
    /* JADX WARN: Code duplicated, block: B:248:0x0442  */
    /* JADX WARN: Code duplicated, block: B:251:0x0457 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:252:0x0459  */
    /* JADX WARN: Code duplicated, block: B:253:0x045e  */
    /* JADX WARN: Code duplicated, block: B:256:0x046f  */
    /* JADX WARN: Code duplicated, block: B:257:0x0471  */
    /* JADX WARN: Code duplicated, block: B:266:0x0489  */
    /* JADX WARN: Code duplicated, block: B:278:0x04ac  */
    /* JADX WARN: Code duplicated, block: B:283:0x04b8  */
    /* JADX WARN: Code duplicated, block: B:289:0x050c  */
    /* JADX WARN: Code duplicated, block: B:292:0x055e  */
    /* JADX WARN: Code duplicated, block: B:293:0x0562  */
    /* JADX WARN: Code duplicated, block: B:296:0x05a5  */
    /* JADX WARN: Code duplicated, block: B:301:0x05b8  */
    /* JADX WARN: Code duplicated, block: B:306:0x05c2  */
    /* JADX WARN: Code duplicated, block: B:311:0x0607  */
    /* JADX WARN: Code duplicated, block: B:315:0x0621  */
    /* JADX WARN: Code duplicated, block: B:318:0x0658  */
    /* JADX WARN: Code duplicated, block: B:319:0x065c  */
    /* JADX WARN: Code duplicated, block: B:323:0x069c  */
    /* JADX WARN: Code duplicated, block: B:327:0x06b7  */
    /* JADX WARN: Code duplicated, block: B:330:0x06e8  */
    /* JADX WARN: Code duplicated, block: B:331:0x06ec  */
    /* JADX WARN: Code duplicated, block: B:334:0x072c  */
    /* JADX WARN: Code duplicated, block: B:337:0x07af  */
    /* JADX WARN: Code duplicated, block: B:339:0x07bb  */
    /* JADX WARN: Code duplicated, block: B:341:0x07c7  */
    /* JADX WARN: Code duplicated, block: B:342:0x07d4  */
    /* JADX WARN: Code duplicated, block: B:345:0x07ef  */
    /* JADX WARN: Code duplicated, block: B:349:0x0846  */
    /* JADX WARN: Code duplicated, block: B:350:0x084a  */
    /* JADX WARN: Code duplicated, block: B:353:0x088e  */
    /* JADX WARN: Code duplicated, block: B:356:0x0893  */
    /* JADX WARN: Code duplicated, block: B:357:0x0895  */
    /* JADX WARN: Code duplicated, block: B:361:0x08b0  */
    /* JADX WARN: Code duplicated, block: B:362:0x08b5  */
    /* JADX WARN: Code duplicated, block: B:365:0x08c3  */
    /* JADX WARN: Code duplicated, block: B:366:0x08ce  */
    /* JADX WARN: Code duplicated, block: B:369:0x08f7  */
    /* JADX WARN: Code duplicated, block: B:370:0x08fb  */
    /* JADX WARN: Code duplicated, block: B:373:0x0929  */
    /* JADX WARN: Code duplicated, block: B:374:0x096d  */
    /* JADX WARN: Code duplicated, block: B:376:0x0978  */
    /* JADX WARN: Code duplicated, block: B:377:0x09dc  */
    /* JADX WARN: Code duplicated, block: B:379:0x09fa  */
    /* JADX WARN: Code duplicated, block: B:380:0x09fc  */
    /* JADX WARN: Code duplicated, block: B:383:0x0a05 A[ADDED_TO_REGION] */
    /* JADX WARN: Code duplicated, block: B:384:0x0a07  */
    /* JADX WARN: Code duplicated, block: B:387:0x0a16  */
    /* JADX WARN: Code duplicated, block: B:388:0x0a18  */
    /* JADX WARN: Code duplicated, block: B:391:0x0a1f A[ADDED_TO_REGION] */
    /* JADX WARN: Code duplicated, block: B:392:0x0a21  */
    /* JADX WARN: Code duplicated, block: B:395:0x0a56  */
    /* JADX WARN: Code duplicated, block: B:397:0x0a6e  */
    /* JADX WARN: Code duplicated, block: B:399:0x0a7e A[ADDED_TO_REGION] */
    /* JADX WARN: Code duplicated, block: B:446:0x0b76  */
    /* JADX WARN: Code duplicated, block: B:450:0x0b97 A[ADDED_TO_REGION] */
    /* JADX WARN: Code duplicated, block: B:451:0x0b99  */
    /* JADX WARN: Code duplicated, block: B:454:0x0bb1 A[ADDED_TO_REGION] */
    /* JADX WARN: Code duplicated, block: B:455:0x0bb3  */
    /* JADX WARN: Code duplicated, block: B:458:0x0bcd  */
    /* JADX WARN: Code duplicated, block: B:460:0x0bd3  */
    /* JADX WARN: Code duplicated, block: B:466:0x0be7 A[ADDED_TO_REGION] */
    /* JADX WARN: Code duplicated, block: B:467:0x0be9  */
    /* JADX WARN: Code duplicated, block: B:470:0x0bff  */
    /* JADX WARN: Code duplicated, block: B:472:0x0c05  */
    /* JADX WARN: Code duplicated, block: B:478:0x0c14 A[ADDED_TO_REGION] */
    /* JADX WARN: Code duplicated, block: B:479:0x0c16  */
    /* JADX WARN: Code duplicated, block: B:482:0x0c4c  */
    /* JADX WARN: Code duplicated, block: B:485:0x0c60  */
    /* JADX WARN: Code duplicated, block: B:490:0x0c7b  */
    /* JADX WARN: Code duplicated, block: B:493:0x0c88  */
    /* JADX WARN: Code duplicated, block: B:496:0x0c92  */
    /* JADX WARN: Code duplicated, block: B:500:0x0caa  */
    /* JADX WARN: Code duplicated, block: B:503:0x0cb5  */
    /* JADX WARN: Code duplicated, block: B:506:0x0cbf  */
    /* JADX WARN: Code duplicated, block: B:510:0x0cd5  */
    /* JADX WARN: Code duplicated, block: B:513:0x0cea  */
    /* JADX WARN: Code duplicated, block: B:516:0x0d23  */
    /* JADX WARN: Code duplicated, block: B:519:0x0d50  */
    /* JADX WARN: Code duplicated, block: B:521:0x0d5a  */
    /* JADX WARN: Code duplicated, block: B:523:0x0d7a A[ADDED_TO_REGION] */
    /* JADX WARN: Code duplicated, block: B:524:0x0d7c  */
    /* JADX WARN: Code duplicated, block: B:527:0x0da2  */
    /* JADX WARN: Code duplicated, block: B:529:0x0dd8  */
    /* JADX WARN: Code duplicated, block: B:532:0x0df4  */
    /* JADX WARN: Code duplicated, block: B:534:0x0e00  */
    /* JADX WARN: Code duplicated, block: B:536:0x0e0a  */
    /* JADX WARN: Code duplicated, block: B:537:0x0e16  */
    /* JADX WARN: Code duplicated, block: B:539:0x0e2e  */
    /* JADX WARN: Code duplicated, block: B:542:0x0e67 A[ADDED_TO_REGION] */
    /* JADX WARN: Code duplicated, block: B:543:0x0e69  */
    /* JADX WARN: Code duplicated, block: B:546:0x0e87 A[ADDED_TO_REGION] */
    /* JADX WARN: Code duplicated, block: B:547:0x0e89  */
    /* JADX WARN: Code duplicated, block: B:550:0x0efb A[ADDED_TO_REGION] */
    /* JADX WARN: Code duplicated, block: B:551:0x0efd  */
    /* JADX WARN: Code duplicated, block: B:554:0x0f1a A[ADDED_TO_REGION] */
    /* JADX WARN: Code duplicated, block: B:555:0x0f1c  */
    /* JADX WARN: Code duplicated, block: B:558:0x0f4a  */
    /* JADX WARN: Code duplicated, block: B:561:0x0f55  */
    /* JADX WARN: Code duplicated, block: B:565:0x0f71  */
    /* JADX WARN: Code duplicated, block: B:573:0x0c73 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:574:? A[LOOP:0: B:483:0x0c5a->B:574:?, LOOP_END, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:575:0x0cb3 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:576:0x0cd1 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:577:? A[LOOP:1: B:504:0x0cb9->B:577:?, LOOP_END, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:578:0x0ca4 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:579:0x0c84 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:580:? A[LOOP:2: B:494:0x0c8c->B:580:?, LOOP_END, SYNTHETIC] */
    public static final void d(final f1 f1Var, final List list, final in.swiggy.android.compose.search.suggestion.r rVar, final List list2, final in.swiggy.android.widget.compose.factory.a aVar, final androidx.compose.ui.focus.r rVar2, final Function1 function1, final Function0 function0, final in.swiggy.android.compose.search.result.filters.a aVar2, final d dVar, androidx.compose.ui.q qVar, final boolean z, final h0 h0Var, final in.swiggy.android.compose.search.result.loading.g gVar, final q0 q0Var, final t0 t0Var, final in.swiggy.android.compose.search.result.overlays.f fVar, final in.swiggy.android.compose.search.result.overlays.f0 f0Var, final r0 r0Var, final boolean z2, final Function1 function2, final in.swiggy.android.compose.search.result.overlays.e0 e0Var, final in.swiggy.android.compose.search.result.overlays.n nVar, final Function0 function3, final Function1 function4, final Function0 function5, final in.swiggy.android.compose.search.result.actions.d dVar2, final in.swiggy.android.compose.search.result.veg.f fVar2, final Function0 function6, final Function1 function7, final Function0 function8, in.swiggy.android.compose.search.cart.e eVar, final boolean z3, final Boolean bool, in.swiggy.android.compose.mrocart.t tVar, in.swiggy.android.compose.mrocart.x xVar, final String str, final Function0 function9, final Function2 function10, final e1 e1Var, final Map map, final Map map2, final boolean z4, androidx.compose.runtime.m mVar, final int i2) {
        in.swiggy.android.compose.mrocart.x xVar2;
        in.swiggy.android.compose.mrocart.t tVar2;
        i0 i0Var;
        androidx.compose.ui.q qVar2;
        boolean z5;
        boolean zH;
        Object objU;
        float f2;
        androidx.compose.animation.core.b bVar;
        c1 c1Var;
        w wVarG;
        final f fVar3;
        in.swiggy.android.compose.search.result.f0 f0VarB;
        in.swiggy.android.compose.search.result.t tVarB;
        boolean z6;
        h1 h1VarW;
        h1 h1VarW2;
        Object objU2;
        h1 h1Var;
        Object objU3;
        h1 h1Var2;
        androidx.compose.ui.unit.d dVar3;
        y2 y2Var;
        Object objU4;
        h1 h1Var3;
        boolean z7;
        Object objU5;
        boolean z8;
        boolean z9;
        boolean z10;
        float f3;
        androidx.compose.animation.core.x xVar3;
        y2 y2VarA;
        boolean zH2;
        Object searchScreenKt$SearchScreen$11$1;
        androidx.compose.animation.core.b bVar2;
        androidx.compose.animation.core.x xVar4;
        f1 f1Var2;
        Function0 function0B;
        androidx.compose.ui.q qVarD;
        boolean zI;
        Object objU6;
        Function0 function0B2;
        boolean zI2;
        Object objU7;
        boolean zI3;
        Object objU8;
        Function0 function0B3;
        Object objU9;
        int i3;
        int i4;
        int i5;
        f1 f1Var3;
        c1 c1Var2;
        int i6;
        byte b2;
        Function0 function0B4;
        in.swiggy.android.compose.search.result.f0 f0VarB2;
        boolean zI4;
        Object objU10;
        w0 w0Var;
        androidx.compose.ui.q qVarB;
        Object objU11;
        h1 h1Var4;
        Function0 function0B5;
        int i7;
        w wVar;
        int i8;
        Object obj;
        in.swiggy.android.compose.search.result.f0 f0Var2;
        final Function1 function11;
        int i9;
        int i10;
        boolean z11;
        Object objU12;
        w0 w0Var2;
        boolean z12;
        Object objU13;
        int i11;
        Float fE;
        androidx.compose.ui.unit.d dVar4;
        y2 y2Var2;
        boolean z13;
        final int i12;
        boolean zG;
        Object objU14;
        boolean zG2;
        Object objU15;
        boolean zG3;
        Object objU16;
        boolean zG4;
        Object objU17;
        androidx.compose.foundation.layout.w wVar2;
        in.swiggy.android.compose.search.result.f0 f0Var3;
        w wVar3;
        androidx.compose.ui.g gVar2;
        boolean zG5;
        Object objU18;
        int iV0;
        boolean zE;
        Object objU19;
        boolean zE2;
        Object objU20;
        boolean zE3;
        Object objU21;
        boolean zE4;
        Object objU22;
        List list3;
        boolean z14;
        Iterator it;
        boolean z15;
        Iterator it2;
        boolean z16;
        boolean z17;
        in.swiggy.android.compose.search.result.f0 f0VarB3;
        in.swiggy.android.compose.search.result.f0 f0VarB4;
        boolean z18;
        long jQ1;
        boolean zBooleanValue;
        in.swiggy.android.compose.search.cart.e eVar2 = eVar;
        f1Var.getClass();
        list.getClass();
        rVar.getClass();
        list2.getClass();
        aVar.getClass();
        rVar2.getClass();
        function1.getClass();
        function0.getClass();
        aVar2.getClass();
        i0 i0Var2 = (i0) mVar;
        i0Var2.l0(556566514);
        int i13 = i2 | (i0Var2.i(f1Var) ? 4 : 2) | (i0Var2.i(list) ? 32 : 16) | (i0Var2.g(rVar) ? 256 : 128) | (i0Var2.i(list2) ? 2048 : 1024) | (i0Var2.i(aVar) ? 16384 : 8192) | (i0Var2.i(function1) ? 1048576 : 524288) | (i0Var2.i(function0) ? 8388608 : 4194304) | (i0Var2.i(aVar2) ? 67108864 : 33554432) | (i0Var2.g(dVar) ? 536870912 : 268435456);
        int i14 = 6 | (i0Var2.h(z) ? 32 : 16) | (i0Var2.g(h0Var) ? 256 : 128) | (i0Var2.g(gVar) ? 2048 : 1024) | (i0Var2.g(q0Var) ? 16384 : 8192) | (i0Var2.g(t0Var) ? 131072 : 65536) | (i0Var2.g(fVar) ? 1048576 : 524288) | (i0Var2.g(f0Var) ? 8388608 : 4194304) | (i0Var2.i(r0Var) ? 67108864 : 33554432) | (i0Var2.h(z2) ? 536870912 : 268435456);
        int i15 = (i0Var2.i(function2) ? 4 : 2) | (i0Var2.g(e0Var) ? 32 : 16) | (i0Var2.i(nVar) ? 256 : 128) | (i0Var2.i(function3) ? 2048 : 1024) | (i0Var2.i(function4) ? 16384 : 8192) | (i0Var2.i(function5) ? 131072 : 65536) | (i0Var2.g(dVar2) ? 1048576 : 524288) | (i0Var2.g(fVar2) ? 8388608 : 4194304) | (i0Var2.i(function6) ? 67108864 : 33554432) | (i0Var2.i(function7) ? 536870912 : 268435456);
        int i16 = 100958208 | (i0Var2.i(function8) ? 4 : 2) | (i0Var2.g(eVar2) ? 32 : 16) | (i0Var2.h(z3) ? 256 : 128) | (i0Var2.g(bool) ? 2048 : 1024) | (i0Var2.i(tVar) ? 16384 : 8192) | (i0Var2.i(xVar) ? 131072 : 65536) | (i0Var2.g(str) ? 1048576 : 524288) | (i0Var2.i(function9) ? 8388608 : 4194304) | (i0Var2.g(e1Var) ? 536870912 : 268435456);
        int i17 = (i0Var2.i(map) ? 4 : 2) | (i0Var2.i(map2) ? 32 : 16) | (i0Var2.h(z4) ? 256 : 128);
        if (i0Var2.Z(i13 & 1, ((i13 & 306783379) == 306783378 && (i14 & 306783379) == 306783378 && (i15 & 306783379) == 306783378 && (i16 & 306783379) == 306783378 && (i17 & 147) == 146) ? false : true)) {
            i0Var2.e0();
            int i18 = i2 & 1;
            androidx.compose.ui.n nVar2 = androidx.compose.ui.n.b;
            if (i18 == 0 || i0Var2.F()) {
                qVar2 = nVar2;
            } else {
                i0Var2.c0();
                qVar2 = qVar;
            }
            i0Var2.t();
            int i19 = i13 & 3670016;
            boolean z19 = i19 == 1048576;
            Object objU23 = i0Var2.U();
            w0 w0Var3 = androidx.compose.runtime.l.f6605a;
            if (z19 || objU23 == w0Var3) {
                objU23 = new in.swiggy.address.formV2.ui.common.d(9, function1);
                i0Var2.t0(objU23);
            }
            coil3.svg.internal.a.a(false, (Function0) objU23, i0Var2, 0, 1);
            int i20 = i13 >> 18;
            h1 h1VarW3 = androidx.compose.runtime.t.w(function1, i0Var2);
            Object objU24 = i0Var2.U();
            if (objU24 == w0Var3) {
                objU24 = androidx.compose.runtime.j.l(EmptyCoroutineContext.f87364a, i0Var2);
                i0Var2.t0(objU24);
            }
            kotlinx.coroutines.d0 d0Var = (kotlinx.coroutines.d0) objU24;
            if (f1Var.f36100f) {
                androidx.compose.ui.r rVar3 = (androidx.compose.ui.r) d0Var.getCoroutineContext().get(androidx.compose.ui.b.p);
                z5 = Intrinsics.c(rVar3 != null ? Float.valueOf(rVar3.u()) : null, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO) ? false : true;
                zH = i0Var2.h(z5);
                objU = i0Var2.U();
                if (zH || objU == w0Var3) {
                    if (z5) {
                        f2 = -1000.0f;
                    } else {
                        f2 = in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO;
                    }
                    objU = androidx.compose.animation.core.c.a(f2);
                    i0Var2.t0(objU);
                }
                bVar = (androidx.compose.animation.core.b) objU;
                in.swiggy.android.compose.search.result.f0 f0VarB5 = f1Var.b();
                e1 e1VarC = f1Var.c();
                c1Var = c1.f36085a;
                wVarG = v.g(f0VarB5, Intrinsics.e(e1VarC, c1Var), q0Var, dVar, i0Var2, ((i14 >> 6) & 896) | (i20 & 7168));
                fVar3 = wVarG.b;
                androidx.compose.foundation.lazy.d0 d0VarA = wVarG.a();
                e1 e1VarC2 = f1Var.c();
                in.swiggy.android.compose.search.result.f0 f0VarB6 = f1Var.b();
                boolean z20 = (f0VarB6 == null && f0VarB6.f36595f) || f1Var.f36102h;
                f0VarB = f1Var.b();
                if (f0VarB != null) {
                    tVarB = f0VarB.b();
                } else {
                    tVarB = null;
                }
                if (tVarB != null) {
                    z6 = true;
                } else {
                    z6 = false;
                }
                b(map, map2, d0VarA, e1VarC2, z20, z6, r20, i17 & 126);
                h1VarW = androidx.compose.runtime.t.w(f0Var, i0Var2);
                h1 h1VarW4 = androidx.compose.runtime.t.w(function2, i0Var2);
                int i21 = (i15 >> 3) & 14;
                h1VarW2 = androidx.compose.runtime.t.w(e0Var, i0Var2);
                objU2 = i0Var2.U();
                if (objU2 == w0Var3) {
                    objU2 = androidx.compose.runtime.t.p(null);
                    i0Var2.t0(objU2);
                }
                h1Var = (h1) objU2;
                objU3 = i0Var2.U();
                if (objU3 == w0Var3) {
                    objU3 = androidx.compose.runtime.t.p(null);
                    i0Var2.t0(objU3);
                }
                h1Var2 = (h1) objU3;
                dVar3 = (androidx.compose.ui.unit.d) i0Var2.k(i1.c());
                y2Var = (y2) i0Var2.k(in.swiggy.android.widget.compose.kit.d0.f69864a);
                objU4 = i0Var2.U();
                if (objU4 == w0Var3) {
                    objU4 = androidx.compose.runtime.t.p(eVar2.b);
                    i0Var2.t0(objU4);
                }
                h1Var3 = (h1) objU4;
                in.swiggy.dls.componentkit.basecrouton.models.i iVar = eVar2.b;
                z7 = (((i16 & 112) ^ 48) <= 32 && i0Var2.i(eVar2)) || (i16 & 48) == 32;
                objU5 = i0Var2.U();
                if (z7 || objU5 == w0Var3) {
                    objU5 = new SearchScreenKt$SearchScreen$10$1(eVar2, h1Var3, null);
                    i0Var2.t0(objU5);
                }
                androidx.compose.runtime.j.g(i0Var2, iVar, (Function2) objU5);
                if (dVar.a()) {
                    if (bool != null) {
                        zBooleanValue = bool.booleanValue();
                    } else {
                        zBooleanValue = ((Boolean) ((w2) fVar3.f37326j).getValue()).booleanValue();
                    }
                    if (zBooleanValue) {
                        z8 = true;
                    } else {
                        z8 = false;
                    }
                } else {
                    z8 = true;
                }
                if (!Intrinsics.e(f1Var.c(), c1Var) && z3 && tVar.f33806a && z8 && xVar != null) {
                    z9 = true;
                } else {
                    z9 = false;
                }
                if (Intrinsics.e(f1Var.c(), c1Var) || !z3 || tVar.f33806a || !eVar2.b() || !z8 || g(h1Var3) == null) {
                    z10 = false;
                } else {
                    z10 = true;
                }
                if (!z9 || z10) {
                    f3 = 94.0f;
                } else {
                    f3 = 16.0f;
                }
                xVar3 = f37281c;
                y2VarA = androidx.compose.animation.core.e.a(f3, androidx.compose.animation.core.c.i(MlKitException.LOW_LIGHT_AUTO_EXPOSURE_COMPUTATION_FAILURE, 0, xVar3, 2), "Search back to top cart clearance", i0Var2, 432, 8);
                Boolean boolValueOf = Boolean.valueOf(f1Var.f36100f);
                Boolean boolValueOf2 = Boolean.valueOf(z5);
                zH2 = i0Var2.h(z5) | i0Var2.i(bVar) | i0Var2.i(f1Var) | i0Var2.g(h1VarW3);
                Object objU25 = i0Var2.U();
                if (!zH2 || objU25 == w0Var3) {
                    bVar2 = bVar;
                    xVar4 = xVar3;
                    f1Var2 = f1Var;
                    searchScreenKt$SearchScreen$11$1 = new SearchScreenKt$SearchScreen$11$1(z5, bVar2, f1Var2, h1VarW3, null);
                    i0Var2.t0(searchScreenKt$SearchScreen$11$1);
                } else {
                    bVar2 = bVar;
                    xVar4 = xVar3;
                    f1Var2 = f1Var;
                    searchScreenKt$SearchScreen$11$1 = objU25;
                }
                androidx.compose.runtime.j.h(bVar2, boolValueOf, boolValueOf2, (Function2) searchScreenKt$SearchScreen$11$1, i0Var2);
                androidx.compose.ui.q qVarJ = in.swiggy.android.widget.compose.kit.e.j(n2.d(qVar2), "search_screen");
                androidx.compose.ui.g gVar3 = androidx.compose.ui.b.f6879a;
                z0 z0VarD = androidx.compose.foundation.layout.r.d(gVar3, false);
                int iHashCode = Long.hashCode(androidx.compose.runtime.t.k(i0Var2));
                androidx.compose.runtime.internal.k kVarD = i0Var2.D();
                androidx.compose.ui.q qVarD2 = androidx.compose.ui.j.d(i0Var2, qVarJ);
                androidx.compose.ui.node.g.N0.getClass();
                function0B = androidx.compose.ui.node.f.b();
                i0Var2.n0();
                if (i0Var2.H()) {
                    i0Var2.l(function0B);
                } else {
                    i0Var2.w0();
                }
                androidx.compose.runtime.j.r(i0Var2, z0VarD, androidx.compose.ui.node.f.d());
                androidx.compose.runtime.j.r(i0Var2, kVarD, androidx.compose.ui.node.f.f());
                androidx.compose.runtime.j.r(i0Var2, Integer.valueOf(iHashCode), androidx.compose.ui.node.f.c());
                androidx.compose.runtime.j.q(i0Var2, androidx.compose.ui.node.f.a());
                androidx.compose.runtime.j.r(i0Var2, qVarD2, androidx.compose.ui.node.f.e());
                h(e1Var, f1Var2.d(), i0Var2, (i16 >> 27) & 14);
                androidx.compose.ui.q qVarD3 = n2.d(r33);
                if (Intrinsics.e(f1Var2.c(), r47)) {
                    i0Var2.j0(1661421904);
                    f0VarB4 = f1Var2.b();
                    if (f0VarB4 == null && f0VarB4.f36595f) {
                        z18 = true;
                    } else {
                        z18 = false;
                    }
                    if (!z18 || f1Var2.f36102h) {
                        i0Var2.j0(1661667858);
                        i0Var2.j0(468356887);
                        in.swiggy.android.dls.compose.theme.w wVar4 = (in.swiggy.android.dls.compose.theme.w) i0Var2.k(in.swiggy.android.dls.compose.theme.i0.b);
                        i0Var2.s(false);
                        jQ1 = wVar4.Q1();
                        i0Var2.v();
                    } else {
                        i0Var2.j0(1661773072);
                        i0Var2.j0(468356887);
                        in.swiggy.android.dls.compose.theme.w wVar5 = (in.swiggy.android.dls.compose.theme.w) i0Var2.k(in.swiggy.android.dls.compose.theme.i0.b);
                        i0Var2.s(false);
                        jQ1 = wVar5.r0();
                        i0Var2.v();
                    }
                    qVarD = androidx.compose.foundation.p.d(nVar2, jQ1, androidx.compose.ui.graphics.i0.b);
                    i0Var2.v();
                } else {
                    i0Var2.j0(-916220812);
                    i0Var2.v();
                    qVarD = r33;
                }
                androidx.compose.ui.q qVarThen = qVarD3.then(qVarD);
                zI = i0Var2.i(bVar2);
                objU6 = i0Var2.U();
                if (zI || objU6 == w0Var3) {
                    objU6 = new in.swiggy.android.compose.search.result.overlays.g(bVar2, 4);
                    i0Var2.t0(objU6);
                }
                androidx.compose.ui.q qVarH = androidx.compose.ui.graphics.i0.h(qVarThen, (Function1) objU6);
                androidx.compose.ui.e eVar3 = androidx.compose.ui.b.f6890m;
                androidx.compose.foundation.layout.d dVar5 = androidx.compose.foundation.layout.k.f3587c;
                androidx.compose.foundation.layout.a0 a0VarA = androidx.compose.foundation.layout.z.a(dVar5, eVar3, i0Var2, 0);
                int iHashCode2 = Long.hashCode(androidx.compose.runtime.t.k(i0Var2));
                androidx.compose.runtime.internal.k kVarD2 = i0Var2.D();
                androidx.compose.ui.q qVarD4 = androidx.compose.ui.j.d(i0Var2, qVarH);
                function0B2 = androidx.compose.ui.node.f.b();
                i0Var2.n0();
                if (i0Var2.H()) {
                    i0Var2.l(function0B2);
                } else {
                    i0Var2.w0();
                }
                androidx.compose.runtime.j.r(i0Var2, a0VarA, androidx.compose.ui.node.f.d());
                androidx.compose.runtime.j.r(i0Var2, kVarD2, androidx.compose.ui.node.f.f());
                androidx.compose.runtime.j.r(i0Var2, Integer.valueOf(iHashCode2), androidx.compose.ui.node.f.c());
                androidx.compose.runtime.j.q(i0Var2, androidx.compose.ui.node.f.a());
                androidx.compose.runtime.j.r(i0Var2, qVarD4, androidx.compose.ui.node.f.e());
                androidx.compose.ui.q qVarJ2 = in.swiggy.android.widget.compose.kit.e.j(n2.e(r33, 1.0f), "food_disc_toolbar_container");
                zI2 = i0Var2.i(fVar3);
                objU7 = i0Var2.U();
                if (zI2 || objU7 == w0Var3) {
                    final int i22 = 0;
                    objU7 = new Function1() { // from class: in.swiggy.android.compose.search.screen.x
                        @Override // kotlin.jvm.functions.Function1
                        public final Object invoke(Object obj2) {
                            int i23 = i22;
                            f fVar4 = fVar3;
                            switch (i23) {
                                case 0:
                                    fVar4.f((int) (((androidx.compose.ui.unit.m) obj2).f8737a & 4294967295L));
                                    return Unit.f87273a;
                                case 1:
                                    androidx.compose.ui.graphics.w0 w0Var4 = (androidx.compose.ui.graphics.w0) obj2;
                                    w0Var4.getClass();
                                    w0Var4.G(-fVar4.a());
                                    return Unit.f87273a;
                                default:
                                    ((androidx.compose.ui.unit.d) obj2).getClass();
                                    return new androidx.compose.ui.unit.k(((long) (-((int) fVar4.a()))) & 4294967295L);
                            }
                        }
                    };
                    i0Var2.t0(objU7);
                }
                androidx.compose.ui.q qVarH2 = androidx.compose.ui.layout.f0.h(qVarJ2, (Function1) objU7);
                zI3 = i0Var2.i(fVar3);
                objU8 = i0Var2.U();
                if (zI3 || objU8 == w0Var3) {
                    final int i23 = 1;
                    objU8 = new Function1() { // from class: in.swiggy.android.compose.search.screen.x
                        @Override // kotlin.jvm.functions.Function1
                        public final Object invoke(Object obj2) {
                            int i24 = i23;
                            f fVar4 = fVar3;
                            switch (i24) {
                                case 0:
                                    fVar4.f((int) (((androidx.compose.ui.unit.m) obj2).f8737a & 4294967295L));
                                    return Unit.f87273a;
                                case 1:
                                    androidx.compose.ui.graphics.w0 w0Var4 = (androidx.compose.ui.graphics.w0) obj2;
                                    w0Var4.getClass();
                                    w0Var4.G(-fVar4.a());
                                    return Unit.f87273a;
                                default:
                                    ((androidx.compose.ui.unit.d) obj2).getClass();
                                    return new androidx.compose.ui.unit.k(((long) (-((int) fVar4.a()))) & 4294967295L);
                            }
                        }
                    };
                    i0Var2.t0(objU8);
                }
                androidx.compose.ui.q qVarH3 = androidx.compose.ui.graphics.i0.h(qVarH2, (Function1) objU8);
                androidx.compose.foundation.layout.a0 a0VarA2 = androidx.compose.foundation.layout.z.a(dVar5, eVar3, i0Var2, 0);
                int iHashCode3 = Long.hashCode(androidx.compose.runtime.t.k(i0Var2));
                androidx.compose.runtime.internal.k kVarD3 = i0Var2.D();
                androidx.compose.ui.q qVarD5 = androidx.compose.ui.j.d(i0Var2, qVarH3);
                function0B3 = androidx.compose.ui.node.f.b();
                i0Var2.n0();
                if (i0Var2.H()) {
                    i0Var2.l(function0B3);
                } else {
                    i0Var2.w0();
                }
                androidx.compose.runtime.j.r(i0Var2, a0VarA2, androidx.compose.ui.node.f.d());
                androidx.compose.runtime.j.r(i0Var2, kVarD3, androidx.compose.ui.node.f.f());
                androidx.compose.runtime.j.r(i0Var2, Integer.valueOf(iHashCode3), androidx.compose.ui.node.f.c());
                androidx.compose.runtime.j.q(i0Var2, androidx.compose.ui.node.f.a());
                androidx.compose.runtime.j.r(i0Var2, qVarD5, androidx.compose.ui.node.f.e());
                boolean z21 = !list.isEmpty();
                in.swiggy.android.compose.search.result.overlays.o oVarB = nVar.b();
                objU9 = i0Var2.U();
                if (objU9 == w0Var3) {
                    objU9 = new androidx.compose.foundation.text.n(19, h1Var);
                    i0Var2.t0(objU9);
                }
                i3 = (i13 & 14) | 1572864;
                i4 = i13 >> 3;
                i5 = i4 & 458752;
                f1Var3 = f1Var2;
                i(f1Var3, z21, gVar, z4, rVar2, function1, (Function1) objU9, oVarB, function3, function5, fVar2, function6, function7, function8, i0Var2, i3 | ((i14 >> 3) & 896) | ((i17 << 3) & 7168) | 24576 | i5 | ((i15 << 15) & 234881024) | ((i15 << 12) & 1879048192), ((i16 << 9) & 7168) | ((i15 >> 21) & 1022));
                i0Var = i0Var2;
                if (function10 == null) {
                    c1Var2 = c1Var;
                    if (Intrinsics.e(f1Var3.c(), c1Var2)) {
                        i0Var.j0(1542678126);
                        f0VarB3 = f1Var3.b();
                        if (f0VarB3 == null) {
                            i0Var.j0(578381651);
                            i0Var.v();
                            i6 = i13;
                        } else {
                            i0Var.j0(578381652);
                            i6 = i13;
                            in.swiggy.android.dish.dishviewmodels.s.f(f0VarB3, function1, null, i0Var, (i6 >> 15) & 112);
                            i0Var.v();
                        }
                    }
                    i0Var.v();
                    i0Var.u();
                    androidx.compose.ui.q qVarJ3 = in.swiggy.android.widget.compose.kit.e.j(n2.e(r33, 1.0f).then(new r1(1.0f, true)), "controller_root_fragment");
                    WeakHashMap weakHashMap = androidx.compose.foundation.layout.y2.v;
                    androidx.compose.ui.q qVarJ4 = androidx.compose.foundation.layout.c.j(qVarJ3, z2.l(com.moengage.core.internal.utils.a.q(i0Var).f3696e));
                    b2 = 0;
                    z0 z0VarD2 = androidx.compose.foundation.layout.r.d(gVar3, false);
                    int iHashCode4 = Long.hashCode(androidx.compose.runtime.t.k(i0Var));
                    androidx.compose.runtime.internal.k kVarD4 = i0Var.D();
                    androidx.compose.ui.q qVarD6 = androidx.compose.ui.j.d(i0Var, qVarJ4);
                    function0B4 = androidx.compose.ui.node.f.b();
                    i0Var.n0();
                    if (i0Var.H()) {
                        i0Var.l(function0B4);
                    } else {
                        i0Var.w0();
                    }
                    androidx.compose.runtime.j.r(i0Var, z0VarD2, androidx.compose.ui.node.f.d());
                    androidx.compose.runtime.j.r(i0Var, kVarD4, androidx.compose.ui.node.f.f());
                    androidx.compose.runtime.j.r(i0Var, Integer.valueOf(iHashCode4), androidx.compose.ui.node.f.c());
                    androidx.compose.runtime.j.q(i0Var, androidx.compose.ui.node.f.a());
                    androidx.compose.runtime.j.r(i0Var, qVarD6, androidx.compose.ui.node.f.e());
                    f0VarB2 = f1Var3.b();
                    androidx.compose.ui.q qVarJ5 = in.swiggy.android.widget.compose.kit.e.j(n2.d(r33), "frame_layout_search");
                    zI4 = i0Var.i(fVar3);
                    objU10 = i0Var.U();
                    if (zI4) {
                        w0Var = w0Var3;
                    } else {
                        w0Var = w0Var3;
                        if (objU10 == w0Var) {
                        }
                        androidx.compose.ui.q qVarF = n1.f(qVarJ5, (Function1) objU10);
                        if (Intrinsics.e(f1Var3.c(), c1Var2)) {
                            qVarB = androidx.compose.ui.draw.n.b(r33);
                        } else {
                            qVarB = r33;
                        }
                        androidx.compose.ui.q qVarThen2 = qVarF.then(qVarB);
                        objU11 = i0Var.U();
                        if (objU11 == w0Var) {
                            h1Var4 = h1Var2;
                            objU11 = new androidx.compose.foundation.text.n(20, h1Var4);
                            i0Var.t0(objU11);
                        } else {
                            h1Var4 = h1Var2;
                        }
                        androidx.compose.ui.q qVarB2 = j1.b(qVarThen2, (Function1) objU11);
                        z0 z0VarD3 = androidx.compose.foundation.layout.r.d(gVar3, false);
                        int iHashCode5 = Long.hashCode(androidx.compose.runtime.t.k(i0Var));
                        androidx.compose.runtime.internal.k kVarD5 = i0Var.D();
                        androidx.compose.ui.q qVarD7 = androidx.compose.ui.j.d(i0Var, qVarB2);
                        function0B5 = androidx.compose.ui.node.f.b();
                        i0Var.n0();
                        if (i0Var.H()) {
                            i0Var.l(function0B5);
                        } else {
                            i0Var.w0();
                        }
                        androidx.compose.runtime.j.r(i0Var, z0VarD3, androidx.compose.ui.node.f.d());
                        androidx.compose.runtime.j.r(i0Var, kVarD5, androidx.compose.ui.node.f.f());
                        androidx.compose.runtime.j.r(i0Var, Integer.valueOf(iHashCode5), androidx.compose.ui.node.f.c());
                        androidx.compose.runtime.j.q(i0Var, androidx.compose.ui.node.f.a());
                        androidx.compose.runtime.j.r(i0Var, qVarD7, androidx.compose.ui.node.f.e());
                        if (function10 != null) {
                            i0Var.j0(623229296);
                            androidx.compose.runtime.j.a(v.f37435a.c(androidx.compose.ui.unit.g.a(((androidx.compose.ui.unit.g) y2VarA.getValue()).f8729a)), androidx.compose.runtime.internal.g.d(1258655343, new androidx.compose.material.c(function10, 6, b2), i0Var), i0Var, 56);
                            i0Var.v();
                            i7 = 6;
                            w0Var2 = w0Var;
                            i11 = i6;
                            wVar = wVarG;
                            i9 = i19;
                            i8 = i20;
                            i10 = 1048576;
                            obj = null;
                            f0Var2 = f0VarB2;
                            function11 = function1;
                        } else if (Intrinsics.e(f1Var3.c(), c1Var2)) {
                            i0Var.j0(623561337);
                            int i24 = i14 << 18;
                            i7 = 6;
                            i8 = i20;
                            w0 w0Var4 = w0Var;
                            obj = null;
                            v.f(f0VarB2, f1Var3.f36102h, wVarG, list2, aVar, function1, null, z, h0Var, gVar, q0Var, t0Var, aVar2, i0Var, (i6 & 64512) | i5 | (29360128 & i24) | (i24 & 234881024) | (i24 & 1879048192), (i20 & 896) | ((i14 >> 12) & 126) | 512, 64);
                            f0Var2 = f0VarB2;
                            wVar = wVarG;
                            function11 = function1;
                            i0Var = i0Var;
                            i0Var.v();
                            i9 = i19;
                            i11 = i6;
                            w0Var2 = w0Var4;
                            i10 = 1048576;
                        } else {
                            i7 = 6;
                            w0 w0Var5 = w0Var;
                            int i25 = i6;
                            wVar = wVarG;
                            i8 = i20;
                            obj = null;
                            f0Var2 = f0VarB2;
                            function11 = function1;
                            i0Var.j0(624413992);
                            i9 = i19;
                            i10 = 1048576;
                            if (i9 == 1048576) {
                                z11 = true;
                            } else {
                                z11 = false;
                            }
                            objU12 = i0Var.U();
                            w0Var2 = w0Var5;
                            if (z11 || objU12 == w0Var2) {
                                objU12 = new in.swiggy.address.formV2.ui.common.d(11, function11);
                                i0Var.t0(objU12);
                            }
                            Function0 function12 = (Function0) objU12;
                            if (i9 == 1048576) {
                                z12 = true;
                            } else {
                                z12 = false;
                            }
                            objU13 = i0Var.U();
                            if (z12 || objU13 == w0Var2) {
                                objU13 = new in.swiggy.address.formV2.ui.common.d(12, function11);
                                i0Var.t0(objU13);
                            }
                            i11 = i25;
                            a(f1Var, list, rVar, aVar, function12, (Function0) objU13, n2.d(r33), i0Var, i3 | (i11 & 112) | (i11 & 896) | (i4 & 7168));
                            i0Var = i0Var;
                            i0Var.v();
                        }
                        if (r0Var == 0) {
                            i0Var.j0(625040005);
                            i0Var.v();
                            f0Var2 = f0Var2;
                            i11 = i11;
                            dVar4 = dVar3;
                            y2Var2 = y2Var;
                            z13 = true;
                        } else {
                            i0Var.j0(625040006);
                            fE = e(h1Var);
                            Float f4 = f(h1Var4);
                            if (fE != null || f4 == null) {
                                dVar4 = dVar3;
                                y2Var2 = y2Var;
                                z13 = true;
                                i0Var.j0(-1505273378);
                            } else {
                                i0Var.j0(-1487005357);
                                float fO0 = dVar3.o0(fE.floatValue() - f4.floatValue()) + 12.0f;
                                boolean zI5 = (i9 == i10) | i0Var.i(r0Var);
                                Object objU26 = i0Var.U();
                                if (zI5 || objU26 == w0Var2) {
                                    objU26 = new l0(10, function11, r0Var);
                                    i0Var.t0(objU26);
                                }
                                Function1 function13 = (Function1) objU26;
                                boolean zI6 = (i9 == i10) | i0Var.i(r0Var);
                                Object objU27 = i0Var.U();
                                if (zI6 || objU27 == w0Var2) {
                                    final int i26 = 2;
                                    objU27 = new Function0() { // from class: in.swiggy.android.compose.search.screen.y
                                        @Override // kotlin.jvm.functions.Function0
                                        public final Object invoke() {
                                            int i27 = i26;
                                            r0 r0Var2 = r0Var;
                                            Function1 function14 = function11;
                                            switch (i27) {
                                                case 0:
                                                    function14.invoke(new in.swiggy.android.compose.search.core.z(r0Var2));
                                                    break;
                                                case 1:
                                                    function14.invoke(new in.swiggy.android.compose.search.core.y(r0Var2));
                                                    break;
                                                default:
                                                    function14.invoke(new in.swiggy.android.compose.search.core.x(r0Var2));
                                                    break;
                                            }
                                            return Unit.f87273a;
                                        }
                                    };
                                    i0Var.t0(objU27);
                                }
                                Function0 function14 = (Function0) objU27;
                                boolean zI7 = (i9 == i10) | i0Var.i(r0Var);
                                Object objU28 = i0Var.U();
                                if (zI7 || objU28 == w0Var2) {
                                    i12 = 0;
                                    objU28 = new Function0() { // from class: in.swiggy.android.compose.search.screen.y
                                        @Override // kotlin.jvm.functions.Function0
                                        public final Object invoke() {
                                            int i27 = i12;
                                            r0 r0Var2 = r0Var;
                                            Function1 function15 = function11;
                                            switch (i27) {
                                                case 0:
                                                    function15.invoke(new in.swiggy.android.compose.search.core.z(r0Var2));
                                                    break;
                                                case 1:
                                                    function15.invoke(new in.swiggy.android.compose.search.core.y(r0Var2));
                                                    break;
                                                default:
                                                    function15.invoke(new in.swiggy.android.compose.search.core.x(r0Var2));
                                                    break;
                                            }
                                            return Unit.f87273a;
                                        }
                                    };
                                    i0Var.t0(objU28);
                                } else {
                                    i12 = 0;
                                }
                                Function0 function15 = (Function0) objU28;
                                int i27 = (i9 == i10 ? 1 : i12) | (i0Var.i(r0Var) ? 1 : 0);
                                Object objU29 = i0Var.U();
                                if (i27 != 0 || objU29 == w0Var2) {
                                    final int i28 = 1;
                                    objU29 = new Function0() { // from class: in.swiggy.android.compose.search.screen.y
                                        @Override // kotlin.jvm.functions.Function0
                                        public final Object invoke() {
                                            int i29 = i28;
                                            r0 r0Var2 = r0Var;
                                            Function1 function16 = function11;
                                            switch (i29) {
                                                case 0:
                                                    function16.invoke(new in.swiggy.android.compose.search.core.z(r0Var2));
                                                    break;
                                                case 1:
                                                    function16.invoke(new in.swiggy.android.compose.search.core.y(r0Var2));
                                                    break;
                                                default:
                                                    function16.invoke(new in.swiggy.android.compose.search.core.x(r0Var2));
                                                    break;
                                            }
                                            return Unit.f87273a;
                                        }
                                    };
                                    i0Var.t0(objU29);
                                }
                                Function0 function16 = (Function0) objU29;
                                boolean zG6 = i0Var.g(y2Var) | i0Var.g(h1VarW4) | i0Var.i(r0Var);
                                Object objU30 = i0Var.U();
                                if (zG6 || objU30 == w0Var2) {
                                    objU30 = new in.swiggy.android.accounts.components.ui.header.m(26, y2Var, r0Var, h1VarW4);
                                    i0Var.t0(objU30);
                                }
                                z13 = true;
                                dVar4 = dVar3;
                                y2Var2 = y2Var;
                                i0 i0Var3 = i0Var;
                                p0.f(r0Var, z2, function13, function14, function15, function16, (Function0) objU30, n1.h(in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, fO0, 1, in.swiggy.android.widget.compose.kit.e.j(n2.d(r33), "next_query_prediction_view")), i0Var3, (i14 >> 24) & 112);
                                i0Var = i0Var3;
                            }
                            i0Var.v();
                            i0Var.v();
                        }
                        zG = i0Var.g(h1VarW3);
                        objU14 = i0Var.U();
                        if (zG || objU14 == w0Var2) {
                            objU14 = new androidx.compose.foundation.lazy.o(20, h1VarW3);
                            i0Var.t0(objU14);
                        }
                        Function0 function17 = (Function0) objU14;
                        zG2 = i0Var.g(h1VarW3);
                        objU15 = i0Var.U();
                        if (zG2 || objU15 == w0Var2) {
                            objU15 = new androidx.compose.foundation.lazy.o(21, h1VarW3);
                            i0Var.t0(objU15);
                        }
                        Function0 function18 = (Function0) objU15;
                        int i29 = (i15 & 112) ^ 48;
                        zG3 = i0Var.g(h1VarW2) | (((i29 > 32 || !i0Var.i(e0Var)) && (i15 & 48) != 32) ? false : z13) | i0Var.g(h1VarW3);
                        objU16 = i0Var.U();
                        if (zG3 || objU16 == w0Var2) {
                            objU16 = new androidx.compose.foundation.i(21, e0Var, h1VarW2, h1VarW3);
                            i0Var.t0(objU16);
                        }
                        Function1 function19 = (Function1) objU16;
                        zG4 = i0Var.g(y2Var2) | i0Var.g(h1VarW2) | (((i29 > 32 || !i0Var.i(e0Var)) && (i15 & 48) != 32) ? false : z13);
                        objU17 = i0Var.U();
                        if (zG4 || objU17 == w0Var2) {
                            objU17 = new in.swiggy.android.accounts.components.ui.header.m(27, y2Var2, e0Var, h1VarW2);
                            i0Var.t0(objU17);
                        }
                        androidx.compose.ui.g gVar4 = androidx.compose.ui.b.f6885h;
                        wVar2 = androidx.compose.foundation.layout.w.f3660a;
                        in.swiggy.android.compose.search.result.overlays.d0.a(e0Var, function17, function18, function19, (Function0) objU17, androidx.compose.foundation.layout.k.o(wVar2.a(r33, gVar4), in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, dVar4.o0(e0Var.b()), 7), i0Var, i21);
                        i0Var.u();
                        if (function10 == null) {
                            i0Var.j0(-2088958782);
                            list3 = list2;
                            for (Object obj2 : list3) {
                                if (((h0) obj2).a().getValue() instanceof in.swiggy.android.widget.primary.filters.compose.kit.l) {
                                    obj = obj2;
                                    break;
                                }
                            }
                            h0 h0Var2 = (h0) obj;
                            z14 = list3 instanceof Collection;
                            if (!z14 && list3.isEmpty()) {
                                z15 = false;
                                break;
                            }
                            it = list3.iterator();
                            while (true) {
                                if (it.hasNext()) {
                                    if (((h0) it.next()).a().getValue() instanceof in.swiggy.android.widget.primary.filters.compose.kit.l) {
                                        z15 = z13;
                                        break;
                                    }
                                } else {
                                    z15 = false;
                                    break;
                                }
                            }
                            if (!z14 && list3.isEmpty()) {
                                z16 = false;
                                break;
                            }
                            it2 = list3.iterator();
                            while (true) {
                                if (it2.hasNext()) {
                                    if (((h0) it2.next()).a().getValue() instanceof in.swiggy.android.widget.primary.filters.compose.kit.l) {
                                        z16 = z13;
                                        break;
                                    }
                                } else {
                                    z16 = false;
                                    break;
                                }
                            }
                            if (z16 || !((Boolean) wVar.f37444j.a().getValue()).booleanValue()) {
                                z17 = false;
                            } else {
                                z17 = z13;
                            }
                            Function1 function20 = function11;
                            w wVar6 = wVar;
                            i0 i0Var4 = i0Var;
                            in.swiggy.android.compose.search.result.f0 f0Var4 = f0Var2;
                            v.d(f0Var4, wVar6, aVar2, function20, q0Var, t0Var, h0Var2, aVar, z15, z17, i0Var4, 512 | (i8 & 896) | ((i11 >> 9) & 7168) | (i14 & 57344) | (i14 & 458752) | ((i11 << 9) & 29360128));
                            f0Var3 = f0Var4;
                            wVar3 = wVar6;
                            i0Var = i0Var4;
                        } else {
                            f0Var3 = f0Var2;
                            wVar3 = wVar;
                            i0Var.j0(-2109535342);
                        }
                        i0Var.v();
                        gVar2 = androidx.compose.ui.b.f6885h;
                        in.swiggy.android.compose.search.result.actions.c.a(dVar2, in.swiggy.android.widget.compose.kit.e.j(com.facebook.appevents.codeless.i.L(wVar2.a(r8, gVar2), 18.0f), "crouton_view"), i0Var, (i15 >> 18) & 14);
                        if (f0Var == null) {
                            i0Var.j0(-2086692094);
                        } else {
                            i0Var.j0(-2086692093);
                            boolean zB = f0Var.b();
                            zG5 = i0Var.g(y2Var2) | i0Var.g(h1VarW) | i0Var.g(f0Var);
                            objU18 = i0Var.U();
                            if (zG5 || objU18 == w0Var2) {
                                objU18 = new in.swiggy.android.accounts.components.ui.header.m(28, y2Var2, f0Var, h1VarW);
                                i0Var.t0(objU18);
                            }
                            i0 i0Var5 = i0Var;
                            in.swiggy.android.compose.search.result.overlays.a.a(f0Var, zB, function0, (Function0) objU18, in.swiggy.android.widget.compose.kit.e.j(wVar2.a(r8, gVar2), "toast_view"), i0Var5, (i11 >> 15) & 896);
                            i0Var = i0Var5;
                        }
                        i0Var.v();
                        if (function10 == null) {
                            i0Var.j0(-2086036753);
                            androidx.compose.runtime.j.a(v.f37435a.c(androidx.compose.ui.unit.g.a(((androidx.compose.ui.unit.g) y2VarA.getValue()).f8729a)), androidx.compose.runtime.internal.g.d(-182524578, new androidx.compose.foundation.text.contextmenu.provider.d(f0Var3, wVar3, fVar, function1, 12), i0Var), i0Var, 56);
                        } else {
                            i0Var.j0(-2109535342);
                        }
                        i0Var.v();
                        i0Var.u();
                        i0Var.u();
                        if (Intrinsics.e(f1Var.c(), c1Var2)) {
                            i0Var.j0(1672899623);
                            if (tVar.f33806a) {
                                i0Var.j0(1648789590);
                            } else {
                                i0Var.j0(-915866514);
                                if (str == null) {
                                    i0Var.j0(1672909139);
                                    i0Var.v();
                                } else {
                                    i0Var.j0(1672909140);
                                    in.swiggy.android.compose.search.cart.d.a(str, function9, i0Var, i7 | ((i16 >> 15) & 896));
                                    i0Var.v();
                                }
                            }
                            i0Var.v();
                            iV0 = (int) ((androidx.compose.ui.unit.d) i0Var.k(i1.c())).v0(94.0f);
                            androidx.compose.ui.q qVarE = n2.e(z2.k(wVar2.a(r8, gVar2)), 1.0f);
                            androidx.compose.animation.core.x xVar5 = xVar4;
                            w1 w1VarI = androidx.compose.animation.core.c.i(MlKitException.LOW_LIGHT_AUTO_EXPOSURE_COMPUTATION_FAILURE, 0, xVar5, 2);
                            zE = i0Var.e(iV0);
                            objU19 = i0Var.U();
                            if (zE || objU19 == w0Var2) {
                                objU19 = new in.swiggy.android.cappingsdk.data.dao.b(iV0, 2);
                                i0Var.t0(objU19);
                            }
                            androidx.compose.animation.f0 f0VarP = androidx.compose.animation.c0.p(w1VarI, (Function1) objU19);
                            w1 w1VarI2 = androidx.compose.animation.core.c.i(MlKitException.LOW_LIGHT_AUTO_EXPOSURE_COMPUTATION_FAILURE, 0, xVar5, 2);
                            zE2 = i0Var.e(iV0);
                            objU20 = i0Var.U();
                            if (zE2 || objU20 == w0Var2) {
                                objU20 = new in.swiggy.android.cappingsdk.data.dao.b(iV0, 2);
                                i0Var.t0(objU20);
                            }
                            androidx.compose.animation.o.d(z9, qVarE, f0VarP, androidx.compose.animation.c0.s(w1VarI2, (Function1) objU20), null, androidx.compose.runtime.internal.g.d(-2042442599, new androidx.compose.foundation.gestures.v(xVar, 15), i0Var), i0Var, 196608, 16);
                            androidx.compose.ui.q qVarK = z2.k(wVar2.a(r33, gVar2));
                            i0Var.j0(1043118094);
                            in.swiggy.android.dls.compose.theme.d0 d0Var2 = (in.swiggy.android.dls.compose.theme.d0) i0Var.k(in.swiggy.android.dls.compose.theme.e0.f44707a);
                            i0Var.s(false);
                            d0Var2.getClass();
                            androidx.compose.ui.q qVarE2 = n2.e(androidx.compose.foundation.layout.k.o(qVarK, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, 8.0f, 7), 1.0f);
                            w1 w1VarI3 = androidx.compose.animation.core.c.i(MlKitException.LOW_LIGHT_AUTO_EXPOSURE_COMPUTATION_FAILURE, 0, xVar5, 2);
                            zE3 = i0Var.e(iV0);
                            objU21 = i0Var.U();
                            if (zE3 || objU21 == w0Var2) {
                                objU21 = new in.swiggy.android.cappingsdk.data.dao.b(iV0, 2);
                                i0Var.t0(objU21);
                            }
                            androidx.compose.animation.f0 f0VarP2 = androidx.compose.animation.c0.p(w1VarI3, (Function1) objU21);
                            w1 w1VarI4 = androidx.compose.animation.core.c.i(MlKitException.LOW_LIGHT_AUTO_EXPOSURE_COMPUTATION_FAILURE, 0, xVar5, 2);
                            zE4 = i0Var.e(iV0);
                            objU22 = i0Var.U();
                            if (zE4 || objU22 == w0Var2) {
                                objU22 = new in.swiggy.android.cappingsdk.data.dao.b(iV0, 2);
                                i0Var.t0(objU22);
                            }
                            eVar2 = eVar;
                            androidx.compose.animation.o.d(z10, qVarE2, f0VarP2, androidx.compose.animation.c0.s(w1VarI4, (Function1) objU22), null, androidx.compose.runtime.internal.g.d(-1291763006, new androidx.compose.foundation.contextmenu.i(15, h1Var3, eVar2), i0Var), i0Var, 196608, 16);
                        } else {
                            eVar2 = eVar;
                            i0Var.j0(1648789590);
                        }
                        i0Var.v();
                        tVar2 = tVar;
                        if (xVar == null && tVar2.f33808d) {
                            i0Var.j0(1675101460);
                            xVar2 = xVar;
                            in.swiggy.android.compose.mrocart.s.a(xVar2, i0Var, ((i16 >> 15) & 14) | 8);
                        } else {
                            xVar2 = xVar;
                            i0Var.j0(1648789590);
                        }
                        i0Var.v();
                        c(wVar2.a(r8, gVar2), i0Var, 0);
                        in.swiggy.android.compose.search.result.overlays.l.b(nVar.c(), nVar.d(), function4, com.facebook.appevents.codeless.i.L(n2.d(r8), 100.0f), i0Var, ((i15 >> 6) & 896) | 3072);
                        i0Var.u();
                    }
                    final int i30 = 2;
                    objU10 = new Function1() { // from class: in.swiggy.android.compose.search.screen.x
                        @Override // kotlin.jvm.functions.Function1
                        public final Object invoke(Object obj3) {
                            int i210 = i30;
                            f fVar4 = fVar3;
                            switch (i210) {
                                case 0:
                                    fVar4.f((int) (((androidx.compose.ui.unit.m) obj3).f8737a & 4294967295L));
                                    return Unit.f87273a;
                                case 1:
                                    androidx.compose.ui.graphics.w0 w0Var6 = (androidx.compose.ui.graphics.w0) obj3;
                                    w0Var6.getClass();
                                    w0Var6.G(-fVar4.a());
                                    return Unit.f87273a;
                                default:
                                    ((androidx.compose.ui.unit.d) obj3).getClass();
                                    return new androidx.compose.ui.unit.k(((long) (-((int) fVar4.a()))) & 4294967295L);
                            }
                        }
                    };
                    i0Var.t0(objU10);
                    androidx.compose.ui.q qVarF2 = n1.f(qVarJ5, (Function1) objU10);
                    if (Intrinsics.e(f1Var3.c(), c1Var2)) {
                        qVarB = androidx.compose.ui.draw.n.b(r33);
                    } else {
                        qVarB = r33;
                    }
                    androidx.compose.ui.q qVarThen3 = qVarF2.then(qVarB);
                    objU11 = i0Var.U();
                    if (objU11 == w0Var) {
                        h1Var4 = h1Var2;
                        objU11 = new androidx.compose.foundation.text.n(20, h1Var4);
                        i0Var.t0(objU11);
                    } else {
                        h1Var4 = h1Var2;
                    }
                    androidx.compose.ui.q qVarB3 = j1.b(qVarThen3, (Function1) objU11);
                    z0 z0VarD4 = androidx.compose.foundation.layout.r.d(gVar3, false);
                    int iHashCode6 = Long.hashCode(androidx.compose.runtime.t.k(i0Var));
                    androidx.compose.runtime.internal.k kVarD6 = i0Var.D();
                    androidx.compose.ui.q qVarD8 = androidx.compose.ui.j.d(i0Var, qVarB3);
                    function0B5 = androidx.compose.ui.node.f.b();
                    i0Var.n0();
                    if (i0Var.H()) {
                        i0Var.l(function0B5);
                    } else {
                        i0Var.w0();
                    }
                    androidx.compose.runtime.j.r(i0Var, z0VarD4, androidx.compose.ui.node.f.d());
                    androidx.compose.runtime.j.r(i0Var, kVarD6, androidx.compose.ui.node.f.f());
                    androidx.compose.runtime.j.r(i0Var, Integer.valueOf(iHashCode6), androidx.compose.ui.node.f.c());
                    androidx.compose.runtime.j.q(i0Var, androidx.compose.ui.node.f.a());
                    androidx.compose.runtime.j.r(i0Var, qVarD8, androidx.compose.ui.node.f.e());
                    if (function10 != null) {
                        i0Var.j0(623229296);
                        androidx.compose.runtime.j.a(v.f37435a.c(androidx.compose.ui.unit.g.a(((androidx.compose.ui.unit.g) y2VarA.getValue()).f8729a)), androidx.compose.runtime.internal.g.d(1258655343, new androidx.compose.material.c(function10, 6, b2), i0Var), i0Var, 56);
                        i0Var.v();
                        i7 = 6;
                        w0Var2 = w0Var;
                        i11 = i6;
                        wVar = wVarG;
                        i9 = i19;
                        i8 = i20;
                        i10 = 1048576;
                        obj = null;
                        f0Var2 = f0VarB2;
                        function11 = function1;
                    } else if (Intrinsics.e(f1Var3.c(), c1Var2)) {
                        i0Var.j0(623561337);
                        int i210 = i14 << 18;
                        i7 = 6;
                        i8 = i20;
                        w0 w0Var6 = w0Var;
                        obj = null;
                        v.f(f0VarB2, f1Var3.f36102h, wVarG, list2, aVar, function1, null, z, h0Var, gVar, q0Var, t0Var, aVar2, i0Var, (i6 & 64512) | i5 | (29360128 & i210) | (i210 & 234881024) | (i210 & 1879048192), (i20 & 896) | ((i14 >> 12) & 126) | 512, 64);
                        f0Var2 = f0VarB2;
                        wVar = wVarG;
                        function11 = function1;
                        i0Var = i0Var;
                        i0Var.v();
                        i9 = i19;
                        i11 = i6;
                        w0Var2 = w0Var6;
                        i10 = 1048576;
                    } else {
                        i7 = 6;
                        w0 w0Var7 = w0Var;
                        int i211 = i6;
                        wVar = wVarG;
                        i8 = i20;
                        obj = null;
                        f0Var2 = f0VarB2;
                        function11 = function1;
                        i0Var.j0(624413992);
                        i9 = i19;
                        i10 = 1048576;
                        if (i9 == 1048576) {
                            z11 = true;
                        } else {
                            z11 = false;
                        }
                        objU12 = i0Var.U();
                        w0Var2 = w0Var7;
                        if (z11) {
                            objU12 = new in.swiggy.address.formV2.ui.common.d(11, function11);
                            i0Var.t0(objU12);
                        } else {
                            objU12 = new in.swiggy.address.formV2.ui.common.d(11, function11);
                            i0Var.t0(objU12);
                        }
                        Function0 function110 = (Function0) objU12;
                        if (i9 == 1048576) {
                            z12 = true;
                        } else {
                            z12 = false;
                        }
                        objU13 = i0Var.U();
                        if (z12) {
                            objU13 = new in.swiggy.address.formV2.ui.common.d(12, function11);
                            i0Var.t0(objU13);
                        } else {
                            objU13 = new in.swiggy.address.formV2.ui.common.d(12, function11);
                            i0Var.t0(objU13);
                        }
                        i11 = i211;
                        a(f1Var, list, rVar, aVar, function110, (Function0) objU13, n2.d(r33), i0Var, i3 | (i11 & 112) | (i11 & 896) | (i4 & 7168));
                        i0Var = i0Var;
                        i0Var.v();
                    }
                    if (r0Var == 0) {
                        i0Var.j0(625040005);
                        i0Var.v();
                        f0Var2 = f0Var2;
                        i11 = i11;
                        dVar4 = dVar3;
                        y2Var2 = y2Var;
                        z13 = true;
                    } else {
                        i0Var.j0(625040006);
                        fE = e(h1Var);
                        Float f5 = f(h1Var4);
                        if (fE != null) {
                            dVar4 = dVar3;
                            y2Var2 = y2Var;
                            z13 = true;
                            i0Var.j0(-1505273378);
                        } else {
                            dVar4 = dVar3;
                            y2Var2 = y2Var;
                            z13 = true;
                            i0Var.j0(-1505273378);
                        }
                        i0Var.v();
                        i0Var.v();
                    }
                    zG = i0Var.g(h1VarW3);
                    objU14 = i0Var.U();
                    if (zG) {
                        objU14 = new androidx.compose.foundation.lazy.o(20, h1VarW3);
                        i0Var.t0(objU14);
                    } else {
                        objU14 = new androidx.compose.foundation.lazy.o(20, h1VarW3);
                        i0Var.t0(objU14);
                    }
                    Function0 function111 = (Function0) objU14;
                    zG2 = i0Var.g(h1VarW3);
                    objU15 = i0Var.U();
                    if (zG2) {
                        objU15 = new androidx.compose.foundation.lazy.o(21, h1VarW3);
                        i0Var.t0(objU15);
                    } else {
                        objU15 = new androidx.compose.foundation.lazy.o(21, h1VarW3);
                        i0Var.t0(objU15);
                    }
                    Function0 function112 = (Function0) objU15;
                    int i212 = (i15 & 112) ^ 48;
                    zG3 = i0Var.g(h1VarW2) | (((i212 > 32 || !i0Var.i(e0Var)) && (i15 & 48) != 32) ? false : z13) | i0Var.g(h1VarW3);
                    objU16 = i0Var.U();
                    if (zG3) {
                        objU16 = new androidx.compose.foundation.i(21, e0Var, h1VarW2, h1VarW3);
                        i0Var.t0(objU16);
                    } else {
                        objU16 = new androidx.compose.foundation.i(21, e0Var, h1VarW2, h1VarW3);
                        i0Var.t0(objU16);
                    }
                    Function1 function113 = (Function1) objU16;
                    zG4 = i0Var.g(y2Var2) | i0Var.g(h1VarW2) | (((i212 > 32 || !i0Var.i(e0Var)) && (i15 & 48) != 32) ? false : z13);
                    objU17 = i0Var.U();
                    if (zG4) {
                        objU17 = new in.swiggy.android.accounts.components.ui.header.m(27, y2Var2, e0Var, h1VarW2);
                        i0Var.t0(objU17);
                    } else {
                        objU17 = new in.swiggy.android.accounts.components.ui.header.m(27, y2Var2, e0Var, h1VarW2);
                        i0Var.t0(objU17);
                    }
                    androidx.compose.ui.g gVar5 = androidx.compose.ui.b.f6885h;
                    wVar2 = androidx.compose.foundation.layout.w.f3660a;
                    in.swiggy.android.compose.search.result.overlays.d0.a(e0Var, function111, function112, function113, (Function0) objU17, androidx.compose.foundation.layout.k.o(wVar2.a(r33, gVar5), in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, dVar4.o0(e0Var.b()), 7), i0Var, i21);
                    i0Var.u();
                    if (function10 == null) {
                        i0Var.j0(-2088958782);
                        list3 = list2;
                        while (r1.hasNext()) {
                            if (((h0) obj2).a().getValue() instanceof in.swiggy.android.widget.primary.filters.compose.kit.l) {
                                obj = obj2;
                                break;
                            }
                        }
                        h0 h0Var3 = (h0) obj;
                        z14 = list3 instanceof Collection;
                        if (!z14) {
                            it = list3.iterator();
                            while (true) {
                                if (it.hasNext()) {
                                    if (((h0) it.next()).a().getValue() instanceof in.swiggy.android.widget.primary.filters.compose.kit.l) {
                                        z15 = z13;
                                        break;
                                    }
                                } else {
                                    z15 = false;
                                    break;
                                }
                            }
                        } else {
                            it = list3.iterator();
                            while (true) {
                                if (it.hasNext()) {
                                    if (((h0) it.next()).a().getValue() instanceof in.swiggy.android.widget.primary.filters.compose.kit.l) {
                                        z15 = z13;
                                        break;
                                    }
                                } else {
                                    z15 = false;
                                    break;
                                }
                            }
                        }
                        if (!z14) {
                            it2 = list3.iterator();
                            while (true) {
                                if (it2.hasNext()) {
                                    if (((h0) it2.next()).a().getValue() instanceof in.swiggy.android.widget.primary.filters.compose.kit.l) {
                                        z16 = z13;
                                        break;
                                    }
                                } else {
                                    z16 = false;
                                    break;
                                }
                            }
                        } else {
                            it2 = list3.iterator();
                            while (true) {
                                if (it2.hasNext()) {
                                    if (((h0) it2.next()).a().getValue() instanceof in.swiggy.android.widget.primary.filters.compose.kit.l) {
                                        z16 = z13;
                                        break;
                                    }
                                } else {
                                    z16 = false;
                                    break;
                                }
                            }
                        }
                        if (z16) {
                            z17 = false;
                        } else {
                            z17 = false;
                        }
                        Function1 function21 = function11;
                        w wVar7 = wVar;
                        i0 i0Var6 = i0Var;
                        in.swiggy.android.compose.search.result.f0 f0Var5 = f0Var2;
                        v.d(f0Var5, wVar7, aVar2, function21, q0Var, t0Var, h0Var3, aVar, z15, z17, i0Var6, 512 | (i8 & 896) | ((i11 >> 9) & 7168) | (i14 & 57344) | (i14 & 458752) | ((i11 << 9) & 29360128));
                        f0Var3 = f0Var5;
                        wVar3 = wVar7;
                        i0Var = i0Var6;
                    } else {
                        f0Var3 = f0Var2;
                        wVar3 = wVar;
                        i0Var.j0(-2109535342);
                    }
                    i0Var.v();
                    gVar2 = androidx.compose.ui.b.f6885h;
                    in.swiggy.android.compose.search.result.actions.c.a(dVar2, in.swiggy.android.widget.compose.kit.e.j(com.facebook.appevents.codeless.i.L(wVar2.a(r8, gVar2), 18.0f), "crouton_view"), i0Var, (i15 >> 18) & 14);
                    if (f0Var == null) {
                        i0Var.j0(-2086692094);
                    } else {
                        i0Var.j0(-2086692093);
                        boolean zB2 = f0Var.b();
                        zG5 = i0Var.g(y2Var2) | i0Var.g(h1VarW) | i0Var.g(f0Var);
                        objU18 = i0Var.U();
                        if (zG5) {
                            objU18 = new in.swiggy.android.accounts.components.ui.header.m(28, y2Var2, f0Var, h1VarW);
                            i0Var.t0(objU18);
                        } else {
                            objU18 = new in.swiggy.android.accounts.components.ui.header.m(28, y2Var2, f0Var, h1VarW);
                            i0Var.t0(objU18);
                        }
                        i0 i0Var7 = i0Var;
                        in.swiggy.android.compose.search.result.overlays.a.a(f0Var, zB2, function0, (Function0) objU18, in.swiggy.android.widget.compose.kit.e.j(wVar2.a(r8, gVar2), "toast_view"), i0Var7, (i11 >> 15) & 896);
                        i0Var = i0Var7;
                    }
                    i0Var.v();
                    if (function10 == null) {
                        i0Var.j0(-2086036753);
                        androidx.compose.runtime.j.a(v.f37435a.c(androidx.compose.ui.unit.g.a(((androidx.compose.ui.unit.g) y2VarA.getValue()).f8729a)), androidx.compose.runtime.internal.g.d(-182524578, new androidx.compose.foundation.text.contextmenu.provider.d(f0Var3, wVar3, fVar, function1, 12), i0Var), i0Var, 56);
                    } else {
                        i0Var.j0(-2109535342);
                    }
                    i0Var.v();
                    i0Var.u();
                    i0Var.u();
                    if (Intrinsics.e(f1Var.c(), c1Var2)) {
                        i0Var.j0(1672899623);
                        if (tVar.f33806a) {
                            i0Var.j0(-915866514);
                            if (str == null) {
                                i0Var.j0(1672909139);
                                i0Var.v();
                            } else {
                                i0Var.j0(1672909140);
                                in.swiggy.android.compose.search.cart.d.a(str, function9, i0Var, i7 | ((i16 >> 15) & 896));
                                i0Var.v();
                            }
                        } else {
                            i0Var.j0(1648789590);
                        }
                        i0Var.v();
                        iV0 = (int) ((androidx.compose.ui.unit.d) i0Var.k(i1.c())).v0(94.0f);
                        androidx.compose.ui.q qVarE3 = n2.e(z2.k(wVar2.a(r8, gVar2)), 1.0f);
                        androidx.compose.animation.core.x xVar6 = xVar4;
                        w1 w1VarI5 = androidx.compose.animation.core.c.i(MlKitException.LOW_LIGHT_AUTO_EXPOSURE_COMPUTATION_FAILURE, 0, xVar6, 2);
                        zE = i0Var.e(iV0);
                        objU19 = i0Var.U();
                        if (zE) {
                            objU19 = new in.swiggy.android.cappingsdk.data.dao.b(iV0, 2);
                            i0Var.t0(objU19);
                        } else {
                            objU19 = new in.swiggy.android.cappingsdk.data.dao.b(iV0, 2);
                            i0Var.t0(objU19);
                        }
                        androidx.compose.animation.f0 f0VarP3 = androidx.compose.animation.c0.p(w1VarI5, (Function1) objU19);
                        w1 w1VarI6 = androidx.compose.animation.core.c.i(MlKitException.LOW_LIGHT_AUTO_EXPOSURE_COMPUTATION_FAILURE, 0, xVar6, 2);
                        zE2 = i0Var.e(iV0);
                        objU20 = i0Var.U();
                        if (zE2) {
                            objU20 = new in.swiggy.android.cappingsdk.data.dao.b(iV0, 2);
                            i0Var.t0(objU20);
                        } else {
                            objU20 = new in.swiggy.android.cappingsdk.data.dao.b(iV0, 2);
                            i0Var.t0(objU20);
                        }
                        androidx.compose.animation.o.d(z9, qVarE3, f0VarP3, androidx.compose.animation.c0.s(w1VarI6, (Function1) objU20), null, androidx.compose.runtime.internal.g.d(-2042442599, new androidx.compose.foundation.gestures.v(xVar, 15), i0Var), i0Var, 196608, 16);
                        androidx.compose.ui.q qVarK2 = z2.k(wVar2.a(r33, gVar2));
                        i0Var.j0(1043118094);
                        in.swiggy.android.dls.compose.theme.d0 d0Var3 = (in.swiggy.android.dls.compose.theme.d0) i0Var.k(in.swiggy.android.dls.compose.theme.e0.f44707a);
                        i0Var.s(false);
                        d0Var3.getClass();
                        androidx.compose.ui.q qVarE4 = n2.e(androidx.compose.foundation.layout.k.o(qVarK2, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, 8.0f, 7), 1.0f);
                        w1 w1VarI7 = androidx.compose.animation.core.c.i(MlKitException.LOW_LIGHT_AUTO_EXPOSURE_COMPUTATION_FAILURE, 0, xVar6, 2);
                        zE3 = i0Var.e(iV0);
                        objU21 = i0Var.U();
                        if (zE3) {
                            objU21 = new in.swiggy.android.cappingsdk.data.dao.b(iV0, 2);
                            i0Var.t0(objU21);
                        } else {
                            objU21 = new in.swiggy.android.cappingsdk.data.dao.b(iV0, 2);
                            i0Var.t0(objU21);
                        }
                        androidx.compose.animation.f0 f0VarP4 = androidx.compose.animation.c0.p(w1VarI7, (Function1) objU21);
                        w1 w1VarI8 = androidx.compose.animation.core.c.i(MlKitException.LOW_LIGHT_AUTO_EXPOSURE_COMPUTATION_FAILURE, 0, xVar6, 2);
                        zE4 = i0Var.e(iV0);
                        objU22 = i0Var.U();
                        if (zE4) {
                            objU22 = new in.swiggy.android.cappingsdk.data.dao.b(iV0, 2);
                            i0Var.t0(objU22);
                        } else {
                            objU22 = new in.swiggy.android.cappingsdk.data.dao.b(iV0, 2);
                            i0Var.t0(objU22);
                        }
                        eVar2 = eVar;
                        androidx.compose.animation.o.d(z10, qVarE4, f0VarP4, androidx.compose.animation.c0.s(w1VarI8, (Function1) objU22), null, androidx.compose.runtime.internal.g.d(-1291763006, new androidx.compose.foundation.contextmenu.i(15, h1Var3, eVar2), i0Var), i0Var, 196608, 16);
                    } else {
                        eVar2 = eVar;
                        i0Var.j0(1648789590);
                    }
                    i0Var.v();
                    tVar2 = tVar;
                    if (xVar == null) {
                        xVar2 = xVar;
                        i0Var.j0(1648789590);
                    } else {
                        xVar2 = xVar;
                        i0Var.j0(1648789590);
                    }
                    i0Var.v();
                    c(wVar2.a(r8, gVar2), i0Var, 0);
                    in.swiggy.android.compose.search.result.overlays.l.b(nVar.c(), nVar.d(), function4, com.facebook.appevents.codeless.i.L(n2.d(r8), 100.0f), i0Var, ((i15 >> 6) & 896) | 3072);
                    i0Var.u();
                } else {
                    c1Var2 = c1Var;
                }
                i6 = i13;
                i0Var.j0(563678786);
                i0Var.v();
                i0Var.u();
                androidx.compose.ui.q qVarJ6 = in.swiggy.android.widget.compose.kit.e.j(n2.e(r33, 1.0f).then(new r1(1.0f, true)), "controller_root_fragment");
                WeakHashMap weakHashMap2 = androidx.compose.foundation.layout.y2.v;
                androidx.compose.ui.q qVarJ7 = androidx.compose.foundation.layout.c.j(qVarJ6, z2.l(com.moengage.core.internal.utils.a.q(i0Var).f3696e));
                b2 = 0;
                z0 z0VarD5 = androidx.compose.foundation.layout.r.d(gVar3, false);
                int iHashCode7 = Long.hashCode(androidx.compose.runtime.t.k(i0Var));
                androidx.compose.runtime.internal.k kVarD7 = i0Var.D();
                androidx.compose.ui.q qVarD9 = androidx.compose.ui.j.d(i0Var, qVarJ7);
                function0B4 = androidx.compose.ui.node.f.b();
                i0Var.n0();
                if (i0Var.H()) {
                    i0Var.l(function0B4);
                } else {
                    i0Var.w0();
                }
                androidx.compose.runtime.j.r(i0Var, z0VarD5, androidx.compose.ui.node.f.d());
                androidx.compose.runtime.j.r(i0Var, kVarD7, androidx.compose.ui.node.f.f());
                androidx.compose.runtime.j.r(i0Var, Integer.valueOf(iHashCode7), androidx.compose.ui.node.f.c());
                androidx.compose.runtime.j.q(i0Var, androidx.compose.ui.node.f.a());
                androidx.compose.runtime.j.r(i0Var, qVarD9, androidx.compose.ui.node.f.e());
                f0VarB2 = f1Var3.b();
                androidx.compose.ui.q qVarJ8 = in.swiggy.android.widget.compose.kit.e.j(n2.d(r33), "frame_layout_search");
                zI4 = i0Var.i(fVar3);
                objU10 = i0Var.U();
                if (zI4) {
                    w0Var = w0Var3;
                    if (objU10 == w0Var) {
                    }
                    androidx.compose.ui.q qVarF3 = n1.f(qVarJ8, (Function1) objU10);
                    if (Intrinsics.e(f1Var3.c(), c1Var2)) {
                        qVarB = androidx.compose.ui.draw.n.b(r33);
                    } else {
                        qVarB = r33;
                    }
                    androidx.compose.ui.q qVarThen4 = qVarF3.then(qVarB);
                    objU11 = i0Var.U();
                    if (objU11 == w0Var) {
                        h1Var4 = h1Var2;
                        objU11 = new androidx.compose.foundation.text.n(20, h1Var4);
                        i0Var.t0(objU11);
                    } else {
                        h1Var4 = h1Var2;
                    }
                    androidx.compose.ui.q qVarB4 = j1.b(qVarThen4, (Function1) objU11);
                    z0 z0VarD6 = androidx.compose.foundation.layout.r.d(gVar3, false);
                    int iHashCode8 = Long.hashCode(androidx.compose.runtime.t.k(i0Var));
                    androidx.compose.runtime.internal.k kVarD8 = i0Var.D();
                    androidx.compose.ui.q qVarD10 = androidx.compose.ui.j.d(i0Var, qVarB4);
                    function0B5 = androidx.compose.ui.node.f.b();
                    i0Var.n0();
                    if (i0Var.H()) {
                        i0Var.l(function0B5);
                    } else {
                        i0Var.w0();
                    }
                    androidx.compose.runtime.j.r(i0Var, z0VarD6, androidx.compose.ui.node.f.d());
                    androidx.compose.runtime.j.r(i0Var, kVarD8, androidx.compose.ui.node.f.f());
                    androidx.compose.runtime.j.r(i0Var, Integer.valueOf(iHashCode8), androidx.compose.ui.node.f.c());
                    androidx.compose.runtime.j.q(i0Var, androidx.compose.ui.node.f.a());
                    androidx.compose.runtime.j.r(i0Var, qVarD10, androidx.compose.ui.node.f.e());
                    if (function10 != null) {
                        i0Var.j0(623229296);
                        androidx.compose.runtime.j.a(v.f37435a.c(androidx.compose.ui.unit.g.a(((androidx.compose.ui.unit.g) y2VarA.getValue()).f8729a)), androidx.compose.runtime.internal.g.d(1258655343, new androidx.compose.material.c(function10, 6, b2), i0Var), i0Var, 56);
                        i0Var.v();
                        i7 = 6;
                        w0Var2 = w0Var;
                        i11 = i6;
                        wVar = wVarG;
                        i9 = i19;
                        i8 = i20;
                        i10 = 1048576;
                        obj = null;
                        f0Var2 = f0VarB2;
                        function11 = function1;
                    } else if (Intrinsics.e(f1Var3.c(), c1Var2)) {
                        i0Var.j0(623561337);
                        int i213 = i14 << 18;
                        i7 = 6;
                        i8 = i20;
                        w0 w0Var8 = w0Var;
                        obj = null;
                        v.f(f0VarB2, f1Var3.f36102h, wVarG, list2, aVar, function1, null, z, h0Var, gVar, q0Var, t0Var, aVar2, i0Var, (i6 & 64512) | i5 | (29360128 & i213) | (i213 & 234881024) | (i213 & 1879048192), (i20 & 896) | ((i14 >> 12) & 126) | 512, 64);
                        f0Var2 = f0VarB2;
                        wVar = wVarG;
                        function11 = function1;
                        i0Var = i0Var;
                        i0Var.v();
                        i9 = i19;
                        i11 = i6;
                        w0Var2 = w0Var8;
                        i10 = 1048576;
                    } else {
                        i7 = 6;
                        w0 w0Var9 = w0Var;
                        int i214 = i6;
                        wVar = wVarG;
                        i8 = i20;
                        obj = null;
                        f0Var2 = f0VarB2;
                        function11 = function1;
                        i0Var.j0(624413992);
                        i9 = i19;
                        i10 = 1048576;
                        if (i9 == 1048576) {
                            z11 = true;
                        } else {
                            z11 = false;
                        }
                        objU12 = i0Var.U();
                        w0Var2 = w0Var9;
                        if (z11) {
                            objU12 = new in.swiggy.address.formV2.ui.common.d(11, function11);
                            i0Var.t0(objU12);
                        } else {
                            objU12 = new in.swiggy.address.formV2.ui.common.d(11, function11);
                            i0Var.t0(objU12);
                        }
                        Function0 function114 = (Function0) objU12;
                        if (i9 == 1048576) {
                            z12 = true;
                        } else {
                            z12 = false;
                        }
                        objU13 = i0Var.U();
                        if (z12) {
                            objU13 = new in.swiggy.address.formV2.ui.common.d(12, function11);
                            i0Var.t0(objU13);
                        } else {
                            objU13 = new in.swiggy.address.formV2.ui.common.d(12, function11);
                            i0Var.t0(objU13);
                        }
                        i11 = i214;
                        a(f1Var, list, rVar, aVar, function114, (Function0) objU13, n2.d(r33), i0Var, i3 | (i11 & 112) | (i11 & 896) | (i4 & 7168));
                        i0Var = i0Var;
                        i0Var.v();
                    }
                    if (r0Var == 0) {
                        i0Var.j0(625040005);
                        i0Var.v();
                        f0Var2 = f0Var2;
                        i11 = i11;
                        dVar4 = dVar3;
                        y2Var2 = y2Var;
                        z13 = true;
                    } else {
                        i0Var.j0(625040006);
                        fE = e(h1Var);
                        Float f6 = f(h1Var4);
                        if (fE != null) {
                            dVar4 = dVar3;
                            y2Var2 = y2Var;
                            z13 = true;
                            i0Var.j0(-1505273378);
                        } else {
                            dVar4 = dVar3;
                            y2Var2 = y2Var;
                            z13 = true;
                            i0Var.j0(-1505273378);
                        }
                        i0Var.v();
                        i0Var.v();
                    }
                    zG = i0Var.g(h1VarW3);
                    objU14 = i0Var.U();
                    if (zG) {
                        objU14 = new androidx.compose.foundation.lazy.o(20, h1VarW3);
                        i0Var.t0(objU14);
                    } else {
                        objU14 = new androidx.compose.foundation.lazy.o(20, h1VarW3);
                        i0Var.t0(objU14);
                    }
                    Function0 function115 = (Function0) objU14;
                    zG2 = i0Var.g(h1VarW3);
                    objU15 = i0Var.U();
                    if (zG2) {
                        objU15 = new androidx.compose.foundation.lazy.o(21, h1VarW3);
                        i0Var.t0(objU15);
                    } else {
                        objU15 = new androidx.compose.foundation.lazy.o(21, h1VarW3);
                        i0Var.t0(objU15);
                    }
                    Function0 function116 = (Function0) objU15;
                    int i215 = (i15 & 112) ^ 48;
                    zG3 = i0Var.g(h1VarW2) | (((i215 > 32 || !i0Var.i(e0Var)) && (i15 & 48) != 32) ? false : z13) | i0Var.g(h1VarW3);
                    objU16 = i0Var.U();
                    if (zG3) {
                        objU16 = new androidx.compose.foundation.i(21, e0Var, h1VarW2, h1VarW3);
                        i0Var.t0(objU16);
                    } else {
                        objU16 = new androidx.compose.foundation.i(21, e0Var, h1VarW2, h1VarW3);
                        i0Var.t0(objU16);
                    }
                    Function1 function117 = (Function1) objU16;
                    zG4 = i0Var.g(y2Var2) | i0Var.g(h1VarW2) | (((i215 > 32 || !i0Var.i(e0Var)) && (i15 & 48) != 32) ? false : z13);
                    objU17 = i0Var.U();
                    if (zG4) {
                        objU17 = new in.swiggy.android.accounts.components.ui.header.m(27, y2Var2, e0Var, h1VarW2);
                        i0Var.t0(objU17);
                    } else {
                        objU17 = new in.swiggy.android.accounts.components.ui.header.m(27, y2Var2, e0Var, h1VarW2);
                        i0Var.t0(objU17);
                    }
                    androidx.compose.ui.g gVar6 = androidx.compose.ui.b.f6885h;
                    wVar2 = androidx.compose.foundation.layout.w.f3660a;
                    in.swiggy.android.compose.search.result.overlays.d0.a(e0Var, function115, function116, function117, (Function0) objU17, androidx.compose.foundation.layout.k.o(wVar2.a(r33, gVar6), in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, dVar4.o0(e0Var.b()), 7), i0Var, i21);
                    i0Var.u();
                    if (function10 == null) {
                        i0Var.j0(-2088958782);
                        list3 = list2;
                        while (r1.hasNext()) {
                            if (((h0) obj2).a().getValue() instanceof in.swiggy.android.widget.primary.filters.compose.kit.l) {
                                obj = obj2;
                                break;
                            }
                        }
                        h0 h0Var4 = (h0) obj;
                        z14 = list3 instanceof Collection;
                        if (!z14) {
                            it = list3.iterator();
                            while (true) {
                                if (it.hasNext()) {
                                    if (((h0) it.next()).a().getValue() instanceof in.swiggy.android.widget.primary.filters.compose.kit.l) {
                                        z15 = z13;
                                        break;
                                    }
                                } else {
                                    z15 = false;
                                    break;
                                }
                            }
                        } else {
                            it = list3.iterator();
                            while (true) {
                                if (it.hasNext()) {
                                    if (((h0) it.next()).a().getValue() instanceof in.swiggy.android.widget.primary.filters.compose.kit.l) {
                                        z15 = z13;
                                        break;
                                    }
                                } else {
                                    z15 = false;
                                    break;
                                }
                            }
                        }
                        if (!z14) {
                            it2 = list3.iterator();
                            while (true) {
                                if (it2.hasNext()) {
                                    if (((h0) it2.next()).a().getValue() instanceof in.swiggy.android.widget.primary.filters.compose.kit.l) {
                                        z16 = z13;
                                        break;
                                    }
                                } else {
                                    z16 = false;
                                    break;
                                }
                            }
                        } else {
                            it2 = list3.iterator();
                            while (true) {
                                if (it2.hasNext()) {
                                    if (((h0) it2.next()).a().getValue() instanceof in.swiggy.android.widget.primary.filters.compose.kit.l) {
                                        z16 = z13;
                                        break;
                                    }
                                } else {
                                    z16 = false;
                                    break;
                                }
                            }
                        }
                        if (z16) {
                            z17 = false;
                        } else {
                            z17 = false;
                        }
                        Function1 function22 = function11;
                        w wVar8 = wVar;
                        i0 i0Var8 = i0Var;
                        in.swiggy.android.compose.search.result.f0 f0Var6 = f0Var2;
                        v.d(f0Var6, wVar8, aVar2, function22, q0Var, t0Var, h0Var4, aVar, z15, z17, i0Var8, 512 | (i8 & 896) | ((i11 >> 9) & 7168) | (i14 & 57344) | (i14 & 458752) | ((i11 << 9) & 29360128));
                        f0Var3 = f0Var6;
                        wVar3 = wVar8;
                        i0Var = i0Var8;
                    } else {
                        f0Var3 = f0Var2;
                        wVar3 = wVar;
                        i0Var.j0(-2109535342);
                    }
                    i0Var.v();
                    gVar2 = androidx.compose.ui.b.f6885h;
                    in.swiggy.android.compose.search.result.actions.c.a(dVar2, in.swiggy.android.widget.compose.kit.e.j(com.facebook.appevents.codeless.i.L(wVar2.a(r8, gVar2), 18.0f), "crouton_view"), i0Var, (i15 >> 18) & 14);
                    if (f0Var == null) {
                        i0Var.j0(-2086692094);
                    } else {
                        i0Var.j0(-2086692093);
                        boolean zB3 = f0Var.b();
                        zG5 = i0Var.g(y2Var2) | i0Var.g(h1VarW) | i0Var.g(f0Var);
                        objU18 = i0Var.U();
                        if (zG5) {
                            objU18 = new in.swiggy.android.accounts.components.ui.header.m(28, y2Var2, f0Var, h1VarW);
                            i0Var.t0(objU18);
                        } else {
                            objU18 = new in.swiggy.android.accounts.components.ui.header.m(28, y2Var2, f0Var, h1VarW);
                            i0Var.t0(objU18);
                        }
                        i0 i0Var9 = i0Var;
                        in.swiggy.android.compose.search.result.overlays.a.a(f0Var, zB3, function0, (Function0) objU18, in.swiggy.android.widget.compose.kit.e.j(wVar2.a(r8, gVar2), "toast_view"), i0Var9, (i11 >> 15) & 896);
                        i0Var = i0Var9;
                    }
                    i0Var.v();
                    if (function10 == null) {
                        i0Var.j0(-2086036753);
                        androidx.compose.runtime.j.a(v.f37435a.c(androidx.compose.ui.unit.g.a(((androidx.compose.ui.unit.g) y2VarA.getValue()).f8729a)), androidx.compose.runtime.internal.g.d(-182524578, new androidx.compose.foundation.text.contextmenu.provider.d(f0Var3, wVar3, fVar, function1, 12), i0Var), i0Var, 56);
                    } else {
                        i0Var.j0(-2109535342);
                    }
                    i0Var.v();
                    i0Var.u();
                    i0Var.u();
                    if (Intrinsics.e(f1Var.c(), c1Var2)) {
                        i0Var.j0(1672899623);
                        if (tVar.f33806a) {
                            i0Var.j0(-915866514);
                            if (str == null) {
                                i0Var.j0(1672909139);
                                i0Var.v();
                            } else {
                                i0Var.j0(1672909140);
                                in.swiggy.android.compose.search.cart.d.a(str, function9, i0Var, i7 | ((i16 >> 15) & 896));
                                i0Var.v();
                            }
                        } else {
                            i0Var.j0(1648789590);
                        }
                        i0Var.v();
                        iV0 = (int) ((androidx.compose.ui.unit.d) i0Var.k(i1.c())).v0(94.0f);
                        androidx.compose.ui.q qVarE5 = n2.e(z2.k(wVar2.a(r8, gVar2)), 1.0f);
                        androidx.compose.animation.core.x xVar7 = xVar4;
                        w1 w1VarI9 = androidx.compose.animation.core.c.i(MlKitException.LOW_LIGHT_AUTO_EXPOSURE_COMPUTATION_FAILURE, 0, xVar7, 2);
                        zE = i0Var.e(iV0);
                        objU19 = i0Var.U();
                        if (zE) {
                            objU19 = new in.swiggy.android.cappingsdk.data.dao.b(iV0, 2);
                            i0Var.t0(objU19);
                        } else {
                            objU19 = new in.swiggy.android.cappingsdk.data.dao.b(iV0, 2);
                            i0Var.t0(objU19);
                        }
                        androidx.compose.animation.f0 f0VarP5 = androidx.compose.animation.c0.p(w1VarI9, (Function1) objU19);
                        w1 w1VarI10 = androidx.compose.animation.core.c.i(MlKitException.LOW_LIGHT_AUTO_EXPOSURE_COMPUTATION_FAILURE, 0, xVar7, 2);
                        zE2 = i0Var.e(iV0);
                        objU20 = i0Var.U();
                        if (zE2) {
                            objU20 = new in.swiggy.android.cappingsdk.data.dao.b(iV0, 2);
                            i0Var.t0(objU20);
                        } else {
                            objU20 = new in.swiggy.android.cappingsdk.data.dao.b(iV0, 2);
                            i0Var.t0(objU20);
                        }
                        androidx.compose.animation.o.d(z9, qVarE5, f0VarP5, androidx.compose.animation.c0.s(w1VarI10, (Function1) objU20), null, androidx.compose.runtime.internal.g.d(-2042442599, new androidx.compose.foundation.gestures.v(xVar, 15), i0Var), i0Var, 196608, 16);
                        androidx.compose.ui.q qVarK3 = z2.k(wVar2.a(r33, gVar2));
                        i0Var.j0(1043118094);
                        in.swiggy.android.dls.compose.theme.d0 d0Var4 = (in.swiggy.android.dls.compose.theme.d0) i0Var.k(in.swiggy.android.dls.compose.theme.e0.f44707a);
                        i0Var.s(false);
                        d0Var4.getClass();
                        androidx.compose.ui.q qVarE6 = n2.e(androidx.compose.foundation.layout.k.o(qVarK3, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, 8.0f, 7), 1.0f);
                        w1 w1VarI11 = androidx.compose.animation.core.c.i(MlKitException.LOW_LIGHT_AUTO_EXPOSURE_COMPUTATION_FAILURE, 0, xVar7, 2);
                        zE3 = i0Var.e(iV0);
                        objU21 = i0Var.U();
                        if (zE3) {
                            objU21 = new in.swiggy.android.cappingsdk.data.dao.b(iV0, 2);
                            i0Var.t0(objU21);
                        } else {
                            objU21 = new in.swiggy.android.cappingsdk.data.dao.b(iV0, 2);
                            i0Var.t0(objU21);
                        }
                        androidx.compose.animation.f0 f0VarP6 = androidx.compose.animation.c0.p(w1VarI11, (Function1) objU21);
                        w1 w1VarI12 = androidx.compose.animation.core.c.i(MlKitException.LOW_LIGHT_AUTO_EXPOSURE_COMPUTATION_FAILURE, 0, xVar7, 2);
                        zE4 = i0Var.e(iV0);
                        objU22 = i0Var.U();
                        if (zE4) {
                            objU22 = new in.swiggy.android.cappingsdk.data.dao.b(iV0, 2);
                            i0Var.t0(objU22);
                        } else {
                            objU22 = new in.swiggy.android.cappingsdk.data.dao.b(iV0, 2);
                            i0Var.t0(objU22);
                        }
                        eVar2 = eVar;
                        androidx.compose.animation.o.d(z10, qVarE6, f0VarP6, androidx.compose.animation.c0.s(w1VarI12, (Function1) objU22), null, androidx.compose.runtime.internal.g.d(-1291763006, new androidx.compose.foundation.contextmenu.i(15, h1Var3, eVar2), i0Var), i0Var, 196608, 16);
                    } else {
                        eVar2 = eVar;
                        i0Var.j0(1648789590);
                    }
                    i0Var.v();
                    tVar2 = tVar;
                    if (xVar == null) {
                        xVar2 = xVar;
                        i0Var.j0(1648789590);
                    } else {
                        xVar2 = xVar;
                        i0Var.j0(1648789590);
                    }
                    i0Var.v();
                    c(wVar2.a(r8, gVar2), i0Var, 0);
                    in.swiggy.android.compose.search.result.overlays.l.b(nVar.c(), nVar.d(), function4, com.facebook.appevents.codeless.i.L(n2.d(r8), 100.0f), i0Var, ((i15 >> 6) & 896) | 3072);
                    i0Var.u();
                } else {
                    w0Var = w0Var3;
                }
                final int i31 = 2;
                objU10 = new Function1() { // from class: in.swiggy.android.compose.search.screen.x
                    @Override // kotlin.jvm.functions.Function1
                    public final Object invoke(Object obj3) {
                        int i216 = i31;
                        f fVar4 = fVar3;
                        switch (i216) {
                            case 0:
                                fVar4.f((int) (((androidx.compose.ui.unit.m) obj3).f8737a & 4294967295L));
                                return Unit.f87273a;
                            case 1:
                                androidx.compose.ui.graphics.w0 w0Var10 = (androidx.compose.ui.graphics.w0) obj3;
                                w0Var10.getClass();
                                w0Var10.G(-fVar4.a());
                                return Unit.f87273a;
                            default:
                                ((androidx.compose.ui.unit.d) obj3).getClass();
                                return new androidx.compose.ui.unit.k(((long) (-((int) fVar4.a()))) & 4294967295L);
                        }
                    }
                };
                i0Var.t0(objU10);
                androidx.compose.ui.q qVarF4 = n1.f(qVarJ8, (Function1) objU10);
                if (Intrinsics.e(f1Var3.c(), c1Var2)) {
                    qVarB = androidx.compose.ui.draw.n.b(r33);
                } else {
                    qVarB = r33;
                }
                androidx.compose.ui.q qVarThen5 = qVarF4.then(qVarB);
                objU11 = i0Var.U();
                if (objU11 == w0Var) {
                    h1Var4 = h1Var2;
                    objU11 = new androidx.compose.foundation.text.n(20, h1Var4);
                    i0Var.t0(objU11);
                } else {
                    h1Var4 = h1Var2;
                }
                androidx.compose.ui.q qVarB5 = j1.b(qVarThen5, (Function1) objU11);
                z0 z0VarD7 = androidx.compose.foundation.layout.r.d(gVar3, false);
                int iHashCode9 = Long.hashCode(androidx.compose.runtime.t.k(i0Var));
                androidx.compose.runtime.internal.k kVarD9 = i0Var.D();
                androidx.compose.ui.q qVarD11 = androidx.compose.ui.j.d(i0Var, qVarB5);
                function0B5 = androidx.compose.ui.node.f.b();
                i0Var.n0();
                if (i0Var.H()) {
                    i0Var.l(function0B5);
                } else {
                    i0Var.w0();
                }
                androidx.compose.runtime.j.r(i0Var, z0VarD7, androidx.compose.ui.node.f.d());
                androidx.compose.runtime.j.r(i0Var, kVarD9, androidx.compose.ui.node.f.f());
                androidx.compose.runtime.j.r(i0Var, Integer.valueOf(iHashCode9), androidx.compose.ui.node.f.c());
                androidx.compose.runtime.j.q(i0Var, androidx.compose.ui.node.f.a());
                androidx.compose.runtime.j.r(i0Var, qVarD11, androidx.compose.ui.node.f.e());
                if (function10 != null) {
                    i0Var.j0(623229296);
                    androidx.compose.runtime.j.a(v.f37435a.c(androidx.compose.ui.unit.g.a(((androidx.compose.ui.unit.g) y2VarA.getValue()).f8729a)), androidx.compose.runtime.internal.g.d(1258655343, new androidx.compose.material.c(function10, 6, b2), i0Var), i0Var, 56);
                    i0Var.v();
                    i7 = 6;
                    w0Var2 = w0Var;
                    i11 = i6;
                    wVar = wVarG;
                    i9 = i19;
                    i8 = i20;
                    i10 = 1048576;
                    obj = null;
                    f0Var2 = f0VarB2;
                    function11 = function1;
                } else if (Intrinsics.e(f1Var3.c(), c1Var2)) {
                    i0Var.j0(623561337);
                    int i216 = i14 << 18;
                    i7 = 6;
                    i8 = i20;
                    w0 w0Var10 = w0Var;
                    obj = null;
                    v.f(f0VarB2, f1Var3.f36102h, wVarG, list2, aVar, function1, null, z, h0Var, gVar, q0Var, t0Var, aVar2, i0Var, (i6 & 64512) | i5 | (29360128 & i216) | (i216 & 234881024) | (i216 & 1879048192), (i20 & 896) | ((i14 >> 12) & 126) | 512, 64);
                    f0Var2 = f0VarB2;
                    wVar = wVarG;
                    function11 = function1;
                    i0Var = i0Var;
                    i0Var.v();
                    i9 = i19;
                    i11 = i6;
                    w0Var2 = w0Var10;
                    i10 = 1048576;
                } else {
                    i7 = 6;
                    w0 w0Var11 = w0Var;
                    int i217 = i6;
                    wVar = wVarG;
                    i8 = i20;
                    obj = null;
                    f0Var2 = f0VarB2;
                    function11 = function1;
                    i0Var.j0(624413992);
                    i9 = i19;
                    i10 = 1048576;
                    if (i9 == 1048576) {
                        z11 = true;
                    } else {
                        z11 = false;
                    }
                    objU12 = i0Var.U();
                    w0Var2 = w0Var11;
                    if (z11) {
                        objU12 = new in.swiggy.address.formV2.ui.common.d(11, function11);
                        i0Var.t0(objU12);
                    } else {
                        objU12 = new in.swiggy.address.formV2.ui.common.d(11, function11);
                        i0Var.t0(objU12);
                    }
                    Function0 function118 = (Function0) objU12;
                    if (i9 == 1048576) {
                        z12 = true;
                    } else {
                        z12 = false;
                    }
                    objU13 = i0Var.U();
                    if (z12) {
                        objU13 = new in.swiggy.address.formV2.ui.common.d(12, function11);
                        i0Var.t0(objU13);
                    } else {
                        objU13 = new in.swiggy.address.formV2.ui.common.d(12, function11);
                        i0Var.t0(objU13);
                    }
                    i11 = i217;
                    a(f1Var, list, rVar, aVar, function118, (Function0) objU13, n2.d(r33), i0Var, i3 | (i11 & 112) | (i11 & 896) | (i4 & 7168));
                    i0Var = i0Var;
                    i0Var.v();
                }
                if (r0Var == 0) {
                    i0Var.j0(625040005);
                    i0Var.v();
                    f0Var2 = f0Var2;
                    i11 = i11;
                    dVar4 = dVar3;
                    y2Var2 = y2Var;
                    z13 = true;
                } else {
                    i0Var.j0(625040006);
                    fE = e(h1Var);
                    Float f7 = f(h1Var4);
                    if (fE != null) {
                        dVar4 = dVar3;
                        y2Var2 = y2Var;
                        z13 = true;
                        i0Var.j0(-1505273378);
                    } else {
                        dVar4 = dVar3;
                        y2Var2 = y2Var;
                        z13 = true;
                        i0Var.j0(-1505273378);
                    }
                    i0Var.v();
                    i0Var.v();
                }
                zG = i0Var.g(h1VarW3);
                objU14 = i0Var.U();
                if (zG) {
                    objU14 = new androidx.compose.foundation.lazy.o(20, h1VarW3);
                    i0Var.t0(objU14);
                } else {
                    objU14 = new androidx.compose.foundation.lazy.o(20, h1VarW3);
                    i0Var.t0(objU14);
                }
                Function0 function119 = (Function0) objU14;
                zG2 = i0Var.g(h1VarW3);
                objU15 = i0Var.U();
                if (zG2) {
                    objU15 = new androidx.compose.foundation.lazy.o(21, h1VarW3);
                    i0Var.t0(objU15);
                } else {
                    objU15 = new androidx.compose.foundation.lazy.o(21, h1VarW3);
                    i0Var.t0(objU15);
                }
                Function0 function1110 = (Function0) objU15;
                int i218 = (i15 & 112) ^ 48;
                zG3 = i0Var.g(h1VarW2) | (((i218 > 32 || !i0Var.i(e0Var)) && (i15 & 48) != 32) ? false : z13) | i0Var.g(h1VarW3);
                objU16 = i0Var.U();
                if (zG3) {
                    objU16 = new androidx.compose.foundation.i(21, e0Var, h1VarW2, h1VarW3);
                    i0Var.t0(objU16);
                } else {
                    objU16 = new androidx.compose.foundation.i(21, e0Var, h1VarW2, h1VarW3);
                    i0Var.t0(objU16);
                }
                Function1 function1111 = (Function1) objU16;
                zG4 = i0Var.g(y2Var2) | i0Var.g(h1VarW2) | (((i218 > 32 || !i0Var.i(e0Var)) && (i15 & 48) != 32) ? false : z13);
                objU17 = i0Var.U();
                if (zG4) {
                    objU17 = new in.swiggy.android.accounts.components.ui.header.m(27, y2Var2, e0Var, h1VarW2);
                    i0Var.t0(objU17);
                } else {
                    objU17 = new in.swiggy.android.accounts.components.ui.header.m(27, y2Var2, e0Var, h1VarW2);
                    i0Var.t0(objU17);
                }
                androidx.compose.ui.g gVar7 = androidx.compose.ui.b.f6885h;
                wVar2 = androidx.compose.foundation.layout.w.f3660a;
                in.swiggy.android.compose.search.result.overlays.d0.a(e0Var, function119, function1110, function1111, (Function0) objU17, androidx.compose.foundation.layout.k.o(wVar2.a(r33, gVar7), in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, dVar4.o0(e0Var.b()), 7), i0Var, i21);
                i0Var.u();
                if (function10 == null) {
                    i0Var.j0(-2088958782);
                    list3 = list2;
                    while (r1.hasNext()) {
                        if (((h0) obj2).a().getValue() instanceof in.swiggy.android.widget.primary.filters.compose.kit.l) {
                            obj = obj2;
                            break;
                        }
                    }
                    h0 h0Var5 = (h0) obj;
                    z14 = list3 instanceof Collection;
                    if (!z14) {
                        it = list3.iterator();
                        while (true) {
                            if (it.hasNext()) {
                                if (((h0) it.next()).a().getValue() instanceof in.swiggy.android.widget.primary.filters.compose.kit.l) {
                                    z15 = z13;
                                    break;
                                }
                            } else {
                                z15 = false;
                                break;
                            }
                        }
                    } else {
                        it = list3.iterator();
                        while (true) {
                            if (it.hasNext()) {
                                if (((h0) it.next()).a().getValue() instanceof in.swiggy.android.widget.primary.filters.compose.kit.l) {
                                    z15 = z13;
                                    break;
                                }
                            } else {
                                z15 = false;
                                break;
                            }
                        }
                    }
                    if (!z14) {
                        it2 = list3.iterator();
                        while (true) {
                            if (it2.hasNext()) {
                                if (((h0) it2.next()).a().getValue() instanceof in.swiggy.android.widget.primary.filters.compose.kit.l) {
                                    z16 = z13;
                                    break;
                                }
                            } else {
                                z16 = false;
                                break;
                            }
                        }
                    } else {
                        it2 = list3.iterator();
                        while (true) {
                            if (it2.hasNext()) {
                                if (((h0) it2.next()).a().getValue() instanceof in.swiggy.android.widget.primary.filters.compose.kit.l) {
                                    z16 = z13;
                                    break;
                                }
                            } else {
                                z16 = false;
                                break;
                            }
                        }
                    }
                    if (z16) {
                        z17 = false;
                    } else {
                        z17 = false;
                    }
                    Function1 function23 = function11;
                    w wVar9 = wVar;
                    i0 i0Var10 = i0Var;
                    in.swiggy.android.compose.search.result.f0 f0Var7 = f0Var2;
                    v.d(f0Var7, wVar9, aVar2, function23, q0Var, t0Var, h0Var5, aVar, z15, z17, i0Var10, 512 | (i8 & 896) | ((i11 >> 9) & 7168) | (i14 & 57344) | (i14 & 458752) | ((i11 << 9) & 29360128));
                    f0Var3 = f0Var7;
                    wVar3 = wVar9;
                    i0Var = i0Var10;
                } else {
                    f0Var3 = f0Var2;
                    wVar3 = wVar;
                    i0Var.j0(-2109535342);
                }
                i0Var.v();
                gVar2 = androidx.compose.ui.b.f6885h;
                in.swiggy.android.compose.search.result.actions.c.a(dVar2, in.swiggy.android.widget.compose.kit.e.j(com.facebook.appevents.codeless.i.L(wVar2.a(r8, gVar2), 18.0f), "crouton_view"), i0Var, (i15 >> 18) & 14);
                if (f0Var == null) {
                    i0Var.j0(-2086692094);
                } else {
                    i0Var.j0(-2086692093);
                    boolean zB4 = f0Var.b();
                    zG5 = i0Var.g(y2Var2) | i0Var.g(h1VarW) | i0Var.g(f0Var);
                    objU18 = i0Var.U();
                    if (zG5) {
                        objU18 = new in.swiggy.android.accounts.components.ui.header.m(28, y2Var2, f0Var, h1VarW);
                        i0Var.t0(objU18);
                    } else {
                        objU18 = new in.swiggy.android.accounts.components.ui.header.m(28, y2Var2, f0Var, h1VarW);
                        i0Var.t0(objU18);
                    }
                    i0 i0Var11 = i0Var;
                    in.swiggy.android.compose.search.result.overlays.a.a(f0Var, zB4, function0, (Function0) objU18, in.swiggy.android.widget.compose.kit.e.j(wVar2.a(r8, gVar2), "toast_view"), i0Var11, (i11 >> 15) & 896);
                    i0Var = i0Var11;
                }
                i0Var.v();
                if (function10 == null) {
                    i0Var.j0(-2086036753);
                    androidx.compose.runtime.j.a(v.f37435a.c(androidx.compose.ui.unit.g.a(((androidx.compose.ui.unit.g) y2VarA.getValue()).f8729a)), androidx.compose.runtime.internal.g.d(-182524578, new androidx.compose.foundation.text.contextmenu.provider.d(f0Var3, wVar3, fVar, function1, 12), i0Var), i0Var, 56);
                } else {
                    i0Var.j0(-2109535342);
                }
                i0Var.v();
                i0Var.u();
                i0Var.u();
                if (Intrinsics.e(f1Var.c(), c1Var2)) {
                    i0Var.j0(1672899623);
                    if (tVar.f33806a) {
                        i0Var.j0(-915866514);
                        if (str == null) {
                            i0Var.j0(1672909139);
                            i0Var.v();
                        } else {
                            i0Var.j0(1672909140);
                            in.swiggy.android.compose.search.cart.d.a(str, function9, i0Var, i7 | ((i16 >> 15) & 896));
                            i0Var.v();
                        }
                    } else {
                        i0Var.j0(1648789590);
                    }
                    i0Var.v();
                    iV0 = (int) ((androidx.compose.ui.unit.d) i0Var.k(i1.c())).v0(94.0f);
                    androidx.compose.ui.q qVarE7 = n2.e(z2.k(wVar2.a(r8, gVar2)), 1.0f);
                    androidx.compose.animation.core.x xVar8 = xVar4;
                    w1 w1VarI13 = androidx.compose.animation.core.c.i(MlKitException.LOW_LIGHT_AUTO_EXPOSURE_COMPUTATION_FAILURE, 0, xVar8, 2);
                    zE = i0Var.e(iV0);
                    objU19 = i0Var.U();
                    if (zE) {
                        objU19 = new in.swiggy.android.cappingsdk.data.dao.b(iV0, 2);
                        i0Var.t0(objU19);
                    } else {
                        objU19 = new in.swiggy.android.cappingsdk.data.dao.b(iV0, 2);
                        i0Var.t0(objU19);
                    }
                    androidx.compose.animation.f0 f0VarP7 = androidx.compose.animation.c0.p(w1VarI13, (Function1) objU19);
                    w1 w1VarI14 = androidx.compose.animation.core.c.i(MlKitException.LOW_LIGHT_AUTO_EXPOSURE_COMPUTATION_FAILURE, 0, xVar8, 2);
                    zE2 = i0Var.e(iV0);
                    objU20 = i0Var.U();
                    if (zE2) {
                        objU20 = new in.swiggy.android.cappingsdk.data.dao.b(iV0, 2);
                        i0Var.t0(objU20);
                    } else {
                        objU20 = new in.swiggy.android.cappingsdk.data.dao.b(iV0, 2);
                        i0Var.t0(objU20);
                    }
                    androidx.compose.animation.o.d(z9, qVarE7, f0VarP7, androidx.compose.animation.c0.s(w1VarI14, (Function1) objU20), null, androidx.compose.runtime.internal.g.d(-2042442599, new androidx.compose.foundation.gestures.v(xVar, 15), i0Var), i0Var, 196608, 16);
                    androidx.compose.ui.q qVarK4 = z2.k(wVar2.a(r33, gVar2));
                    i0Var.j0(1043118094);
                    in.swiggy.android.dls.compose.theme.d0 d0Var5 = (in.swiggy.android.dls.compose.theme.d0) i0Var.k(in.swiggy.android.dls.compose.theme.e0.f44707a);
                    i0Var.s(false);
                    d0Var5.getClass();
                    androidx.compose.ui.q qVarE8 = n2.e(androidx.compose.foundation.layout.k.o(qVarK4, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, 8.0f, 7), 1.0f);
                    w1 w1VarI15 = androidx.compose.animation.core.c.i(MlKitException.LOW_LIGHT_AUTO_EXPOSURE_COMPUTATION_FAILURE, 0, xVar8, 2);
                    zE3 = i0Var.e(iV0);
                    objU21 = i0Var.U();
                    if (zE3) {
                        objU21 = new in.swiggy.android.cappingsdk.data.dao.b(iV0, 2);
                        i0Var.t0(objU21);
                    } else {
                        objU21 = new in.swiggy.android.cappingsdk.data.dao.b(iV0, 2);
                        i0Var.t0(objU21);
                    }
                    androidx.compose.animation.f0 f0VarP8 = androidx.compose.animation.c0.p(w1VarI15, (Function1) objU21);
                    w1 w1VarI16 = androidx.compose.animation.core.c.i(MlKitException.LOW_LIGHT_AUTO_EXPOSURE_COMPUTATION_FAILURE, 0, xVar8, 2);
                    zE4 = i0Var.e(iV0);
                    objU22 = i0Var.U();
                    if (zE4) {
                        objU22 = new in.swiggy.android.cappingsdk.data.dao.b(iV0, 2);
                        i0Var.t0(objU22);
                    } else {
                        objU22 = new in.swiggy.android.cappingsdk.data.dao.b(iV0, 2);
                        i0Var.t0(objU22);
                    }
                    eVar2 = eVar;
                    androidx.compose.animation.o.d(z10, qVarE8, f0VarP8, androidx.compose.animation.c0.s(w1VarI16, (Function1) objU22), null, androidx.compose.runtime.internal.g.d(-1291763006, new androidx.compose.foundation.contextmenu.i(15, h1Var3, eVar2), i0Var), i0Var, 196608, 16);
                } else {
                    eVar2 = eVar;
                    i0Var.j0(1648789590);
                }
                i0Var.v();
                tVar2 = tVar;
                if (xVar == null) {
                    xVar2 = xVar;
                    i0Var.j0(1648789590);
                } else {
                    xVar2 = xVar;
                    i0Var.j0(1648789590);
                }
                i0Var.v();
                c(wVar2.a(r8, gVar2), i0Var, 0);
                in.swiggy.android.compose.search.result.overlays.l.b(nVar.c(), nVar.d(), function4, com.facebook.appevents.codeless.i.L(n2.d(r8), 100.0f), i0Var, ((i15 >> 6) & 896) | 3072);
                i0Var.u();
            }
            zH = i0Var2.h(z5);
            objU = i0Var2.U();
            if (zH) {
                if (z5) {
                    f2 = -1000.0f;
                } else {
                    f2 = in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO;
                }
                objU = androidx.compose.animation.core.c.a(f2);
                i0Var2.t0(objU);
            } else {
                if (z5) {
                    f2 = -1000.0f;
                } else {
                    f2 = in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO;
                }
                objU = androidx.compose.animation.core.c.a(f2);
                i0Var2.t0(objU);
            }
            bVar = (androidx.compose.animation.core.b) objU;
            in.swiggy.android.compose.search.result.f0 f0VarB7 = f1Var.b();
            e1 e1VarC3 = f1Var.c();
            c1Var = c1.f36085a;
            wVarG = v.g(f0VarB7, Intrinsics.e(e1VarC3, c1Var), q0Var, dVar, i0Var2, ((i14 >> 6) & 896) | (i20 & 7168));
            fVar3 = wVarG.b;
            androidx.compose.foundation.lazy.d0 d0VarA2 = wVarG.a();
            e1 e1VarC4 = f1Var.c();
            in.swiggy.android.compose.search.result.f0 f0VarB8 = f1Var.b();
            if (f0VarB8 == null) {
            }
            f0VarB = f1Var.b();
            if (f0VarB != null) {
                tVarB = f0VarB.b();
            } else {
                tVarB = null;
            }
            if (tVarB != null) {
                z6 = true;
            } else {
                z6 = false;
            }
            b(map, map2, d0VarA2, e1VarC4, z20, z6, r20, i17 & 126);
            h1VarW = androidx.compose.runtime.t.w(f0Var, i0Var2);
            h1 h1VarW5 = androidx.compose.runtime.t.w(function2, i0Var2);
            int i219 = (i15 >> 3) & 14;
            h1VarW2 = androidx.compose.runtime.t.w(e0Var, i0Var2);
            objU2 = i0Var2.U();
            if (objU2 == w0Var3) {
                objU2 = androidx.compose.runtime.t.p(null);
                i0Var2.t0(objU2);
            }
            h1Var = (h1) objU2;
            objU3 = i0Var2.U();
            if (objU3 == w0Var3) {
                objU3 = androidx.compose.runtime.t.p(null);
                i0Var2.t0(objU3);
            }
            h1Var2 = (h1) objU3;
            dVar3 = (androidx.compose.ui.unit.d) i0Var2.k(i1.c());
            y2Var = (y2) i0Var2.k(in.swiggy.android.widget.compose.kit.d0.f69864a);
            objU4 = i0Var2.U();
            if (objU4 == w0Var3) {
                objU4 = androidx.compose.runtime.t.p(eVar2.b);
                i0Var2.t0(objU4);
            }
            h1Var3 = (h1) objU4;
            in.swiggy.dls.componentkit.basecrouton.models.i iVar2 = eVar2.b;
            if (((i16 & 112) ^ 48) <= 32) {
            }
            objU5 = i0Var2.U();
            if (z7) {
                objU5 = new SearchScreenKt$SearchScreen$10$1(eVar2, h1Var3, null);
                i0Var2.t0(objU5);
            } else {
                objU5 = new SearchScreenKt$SearchScreen$10$1(eVar2, h1Var3, null);
                i0Var2.t0(objU5);
            }
            androidx.compose.runtime.j.g(i0Var2, iVar2, (Function2) objU5);
            if (dVar.a()) {
                z8 = true;
            } else {
                if (bool != null) {
                    zBooleanValue = bool.booleanValue();
                } else {
                    zBooleanValue = ((Boolean) ((w2) fVar3.f37326j).getValue()).booleanValue();
                }
                if (zBooleanValue) {
                    z8 = true;
                } else {
                    z8 = false;
                }
            }
            if (!Intrinsics.e(f1Var.c(), c1Var)) {
                z9 = false;
            } else {
                z9 = false;
            }
            if (Intrinsics.e(f1Var.c(), c1Var)) {
                z10 = false;
            } else {
                z10 = false;
            }
            if (z9) {
                f3 = 94.0f;
            } else {
                f3 = 94.0f;
            }
            xVar3 = f37281c;
            y2VarA = androidx.compose.animation.core.e.a(f3, androidx.compose.animation.core.c.i(MlKitException.LOW_LIGHT_AUTO_EXPOSURE_COMPUTATION_FAILURE, 0, xVar3, 2), "Search back to top cart clearance", i0Var2, 432, 8);
            Boolean boolValueOf3 = Boolean.valueOf(f1Var.f36100f);
            Boolean boolValueOf4 = Boolean.valueOf(z5);
            zH2 = i0Var2.h(z5) | i0Var2.i(bVar) | i0Var2.i(f1Var) | i0Var2.g(h1VarW3);
            Object objU210 = i0Var2.U();
            if (zH2) {
                bVar2 = bVar;
                xVar4 = xVar3;
                f1Var2 = f1Var;
                searchScreenKt$SearchScreen$11$1 = new SearchScreenKt$SearchScreen$11$1(z5, bVar2, f1Var2, h1VarW3, null);
                i0Var2.t0(searchScreenKt$SearchScreen$11$1);
            } else {
                bVar2 = bVar;
                xVar4 = xVar3;
                f1Var2 = f1Var;
                searchScreenKt$SearchScreen$11$1 = new SearchScreenKt$SearchScreen$11$1(z5, bVar2, f1Var2, h1VarW3, null);
                i0Var2.t0(searchScreenKt$SearchScreen$11$1);
            }
            androidx.compose.runtime.j.h(bVar2, boolValueOf3, boolValueOf4, (Function2) searchScreenKt$SearchScreen$11$1, i0Var2);
            androidx.compose.ui.q qVarJ9 = in.swiggy.android.widget.compose.kit.e.j(n2.d(qVar2), "search_screen");
            androidx.compose.ui.g gVar8 = androidx.compose.ui.b.f6879a;
            z0 z0VarD8 = androidx.compose.foundation.layout.r.d(gVar8, false);
            int iHashCode10 = Long.hashCode(androidx.compose.runtime.t.k(i0Var2));
            androidx.compose.runtime.internal.k kVarD10 = i0Var2.D();
            androidx.compose.ui.q qVarD12 = androidx.compose.ui.j.d(i0Var2, qVarJ9);
            androidx.compose.ui.node.g.N0.getClass();
            function0B = androidx.compose.ui.node.f.b();
            i0Var2.n0();
            if (i0Var2.H()) {
                i0Var2.l(function0B);
            } else {
                i0Var2.w0();
            }
            androidx.compose.runtime.j.r(i0Var2, z0VarD8, androidx.compose.ui.node.f.d());
            androidx.compose.runtime.j.r(i0Var2, kVarD10, androidx.compose.ui.node.f.f());
            androidx.compose.runtime.j.r(i0Var2, Integer.valueOf(iHashCode10), androidx.compose.ui.node.f.c());
            androidx.compose.runtime.j.q(i0Var2, androidx.compose.ui.node.f.a());
            androidx.compose.runtime.j.r(i0Var2, qVarD12, androidx.compose.ui.node.f.e());
            h(e1Var, f1Var2.d(), i0Var2, (i16 >> 27) & 14);
            androidx.compose.ui.q qVarD13 = n2.d(r33);
            if (Intrinsics.e(f1Var2.c(), r47)) {
                i0Var2.j0(1661421904);
                f0VarB4 = f1Var2.b();
                if (f0VarB4 == null) {
                    z18 = false;
                } else {
                    z18 = false;
                }
                if (z18) {
                    i0Var2.j0(1661667858);
                    i0Var2.j0(468356887);
                    in.swiggy.android.dls.compose.theme.w wVar10 = (in.swiggy.android.dls.compose.theme.w) i0Var2.k(in.swiggy.android.dls.compose.theme.i0.b);
                    i0Var2.s(false);
                    jQ1 = wVar10.Q1();
                    i0Var2.v();
                } else {
                    i0Var2.j0(1661667858);
                    i0Var2.j0(468356887);
                    in.swiggy.android.dls.compose.theme.w wVar11 = (in.swiggy.android.dls.compose.theme.w) i0Var2.k(in.swiggy.android.dls.compose.theme.i0.b);
                    i0Var2.s(false);
                    jQ1 = wVar11.Q1();
                    i0Var2.v();
                }
                qVarD = androidx.compose.foundation.p.d(nVar2, jQ1, androidx.compose.ui.graphics.i0.b);
                i0Var2.v();
            } else {
                i0Var2.j0(-916220812);
                i0Var2.v();
                qVarD = r33;
            }
            androidx.compose.ui.q qVarThen6 = qVarD13.then(qVarD);
            zI = i0Var2.i(bVar2);
            objU6 = i0Var2.U();
            if (zI) {
                objU6 = new in.swiggy.android.compose.search.result.overlays.g(bVar2, 4);
                i0Var2.t0(objU6);
            } else {
                objU6 = new in.swiggy.android.compose.search.result.overlays.g(bVar2, 4);
                i0Var2.t0(objU6);
            }
            androidx.compose.ui.q qVarH4 = androidx.compose.ui.graphics.i0.h(qVarThen6, (Function1) objU6);
            androidx.compose.ui.e eVar4 = androidx.compose.ui.b.f6890m;
            androidx.compose.foundation.layout.d dVar6 = androidx.compose.foundation.layout.k.f3587c;
            androidx.compose.foundation.layout.a0 a0VarA3 = androidx.compose.foundation.layout.z.a(dVar6, eVar4, i0Var2, 0);
            int iHashCode11 = Long.hashCode(androidx.compose.runtime.t.k(i0Var2));
            androidx.compose.runtime.internal.k kVarD11 = i0Var2.D();
            androidx.compose.ui.q qVarD14 = androidx.compose.ui.j.d(i0Var2, qVarH4);
            function0B2 = androidx.compose.ui.node.f.b();
            i0Var2.n0();
            if (i0Var2.H()) {
                i0Var2.l(function0B2);
            } else {
                i0Var2.w0();
            }
            androidx.compose.runtime.j.r(i0Var2, a0VarA3, androidx.compose.ui.node.f.d());
            androidx.compose.runtime.j.r(i0Var2, kVarD11, androidx.compose.ui.node.f.f());
            androidx.compose.runtime.j.r(i0Var2, Integer.valueOf(iHashCode11), androidx.compose.ui.node.f.c());
            androidx.compose.runtime.j.q(i0Var2, androidx.compose.ui.node.f.a());
            androidx.compose.runtime.j.r(i0Var2, qVarD14, androidx.compose.ui.node.f.e());
            androidx.compose.ui.q qVarJ10 = in.swiggy.android.widget.compose.kit.e.j(n2.e(r33, 1.0f), "food_disc_toolbar_container");
            zI2 = i0Var2.i(fVar3);
            objU7 = i0Var2.U();
            if (zI2) {
                final int i220 = 0;
                objU7 = new Function1() { // from class: in.swiggy.android.compose.search.screen.x
                    @Override // kotlin.jvm.functions.Function1
                    public final Object invoke(Object obj3) {
                        int i2110 = i220;
                        f fVar4 = fVar3;
                        switch (i2110) {
                            case 0:
                                fVar4.f((int) (((androidx.compose.ui.unit.m) obj3).f8737a & 4294967295L));
                                return Unit.f87273a;
                            case 1:
                                androidx.compose.ui.graphics.w0 w0Var12 = (androidx.compose.ui.graphics.w0) obj3;
                                w0Var12.getClass();
                                w0Var12.G(-fVar4.a());
                                return Unit.f87273a;
                            default:
                                ((androidx.compose.ui.unit.d) obj3).getClass();
                                return new androidx.compose.ui.unit.k(((long) (-((int) fVar4.a()))) & 4294967295L);
                        }
                    }
                };
                i0Var2.t0(objU7);
            } else {
                final int i221 = 0;
                objU7 = new Function1() { // from class: in.swiggy.android.compose.search.screen.x
                    @Override // kotlin.jvm.functions.Function1
                    public final Object invoke(Object obj3) {
                        int i2110 = i221;
                        f fVar4 = fVar3;
                        switch (i2110) {
                            case 0:
                                fVar4.f((int) (((androidx.compose.ui.unit.m) obj3).f8737a & 4294967295L));
                                return Unit.f87273a;
                            case 1:
                                androidx.compose.ui.graphics.w0 w0Var12 = (androidx.compose.ui.graphics.w0) obj3;
                                w0Var12.getClass();
                                w0Var12.G(-fVar4.a());
                                return Unit.f87273a;
                            default:
                                ((androidx.compose.ui.unit.d) obj3).getClass();
                                return new androidx.compose.ui.unit.k(((long) (-((int) fVar4.a()))) & 4294967295L);
                        }
                    }
                };
                i0Var2.t0(objU7);
            }
            androidx.compose.ui.q qVarH5 = androidx.compose.ui.layout.f0.h(qVarJ10, (Function1) objU7);
            zI3 = i0Var2.i(fVar3);
            objU8 = i0Var2.U();
            if (zI3) {
                final int i222 = 1;
                objU8 = new Function1() { // from class: in.swiggy.android.compose.search.screen.x
                    @Override // kotlin.jvm.functions.Function1
                    public final Object invoke(Object obj3) {
                        int i2110 = i222;
                        f fVar4 = fVar3;
                        switch (i2110) {
                            case 0:
                                fVar4.f((int) (((androidx.compose.ui.unit.m) obj3).f8737a & 4294967295L));
                                return Unit.f87273a;
                            case 1:
                                androidx.compose.ui.graphics.w0 w0Var12 = (androidx.compose.ui.graphics.w0) obj3;
                                w0Var12.getClass();
                                w0Var12.G(-fVar4.a());
                                return Unit.f87273a;
                            default:
                                ((androidx.compose.ui.unit.d) obj3).getClass();
                                return new androidx.compose.ui.unit.k(((long) (-((int) fVar4.a()))) & 4294967295L);
                        }
                    }
                };
                i0Var2.t0(objU8);
            } else {
                final int i223 = 1;
                objU8 = new Function1() { // from class: in.swiggy.android.compose.search.screen.x
                    @Override // kotlin.jvm.functions.Function1
                    public final Object invoke(Object obj3) {
                        int i2110 = i223;
                        f fVar4 = fVar3;
                        switch (i2110) {
                            case 0:
                                fVar4.f((int) (((androidx.compose.ui.unit.m) obj3).f8737a & 4294967295L));
                                return Unit.f87273a;
                            case 1:
                                androidx.compose.ui.graphics.w0 w0Var12 = (androidx.compose.ui.graphics.w0) obj3;
                                w0Var12.getClass();
                                w0Var12.G(-fVar4.a());
                                return Unit.f87273a;
                            default:
                                ((androidx.compose.ui.unit.d) obj3).getClass();
                                return new androidx.compose.ui.unit.k(((long) (-((int) fVar4.a()))) & 4294967295L);
                        }
                    }
                };
                i0Var2.t0(objU8);
            }
            androidx.compose.ui.q qVarH6 = androidx.compose.ui.graphics.i0.h(qVarH5, (Function1) objU8);
            androidx.compose.foundation.layout.a0 a0VarA4 = androidx.compose.foundation.layout.z.a(dVar6, eVar4, i0Var2, 0);
            int iHashCode12 = Long.hashCode(androidx.compose.runtime.t.k(i0Var2));
            androidx.compose.runtime.internal.k kVarD12 = i0Var2.D();
            androidx.compose.ui.q qVarD15 = androidx.compose.ui.j.d(i0Var2, qVarH6);
            function0B3 = androidx.compose.ui.node.f.b();
            i0Var2.n0();
            if (i0Var2.H()) {
                i0Var2.l(function0B3);
            } else {
                i0Var2.w0();
            }
            androidx.compose.runtime.j.r(i0Var2, a0VarA4, androidx.compose.ui.node.f.d());
            androidx.compose.runtime.j.r(i0Var2, kVarD12, androidx.compose.ui.node.f.f());
            androidx.compose.runtime.j.r(i0Var2, Integer.valueOf(iHashCode12), androidx.compose.ui.node.f.c());
            androidx.compose.runtime.j.q(i0Var2, androidx.compose.ui.node.f.a());
            androidx.compose.runtime.j.r(i0Var2, qVarD15, androidx.compose.ui.node.f.e());
            boolean z22 = !list.isEmpty();
            in.swiggy.android.compose.search.result.overlays.o oVarB2 = nVar.b();
            objU9 = i0Var2.U();
            if (objU9 == w0Var3) {
                objU9 = new androidx.compose.foundation.text.n(19, h1Var);
                i0Var2.t0(objU9);
            }
            i3 = (i13 & 14) | 1572864;
            i4 = i13 >> 3;
            i5 = i4 & 458752;
            f1Var3 = f1Var2;
            i(f1Var3, z22, gVar, z4, rVar2, function1, (Function1) objU9, oVarB2, function3, function5, fVar2, function6, function7, function8, i0Var2, i3 | ((i14 >> 3) & 896) | ((i17 << 3) & 7168) | 24576 | i5 | ((i15 << 15) & 234881024) | ((i15 << 12) & 1879048192), ((i16 << 9) & 7168) | ((i15 >> 21) & 1022));
            i0Var = i0Var2;
            if (function10 == null) {
                c1Var2 = c1Var;
                if (Intrinsics.e(f1Var3.c(), c1Var2)) {
                    i0Var.j0(1542678126);
                    f0VarB3 = f1Var3.b();
                    if (f0VarB3 == null) {
                        i0Var.j0(578381651);
                        i0Var.v();
                        i6 = i13;
                    } else {
                        i0Var.j0(578381652);
                        i6 = i13;
                        in.swiggy.android.dish.dishviewmodels.s.f(f0VarB3, function1, null, i0Var, (i6 >> 15) & 112);
                        i0Var.v();
                    }
                }
                i0Var.v();
                i0Var.u();
                androidx.compose.ui.q qVarJ11 = in.swiggy.android.widget.compose.kit.e.j(n2.e(r33, 1.0f).then(new r1(1.0f, true)), "controller_root_fragment");
                WeakHashMap weakHashMap3 = androidx.compose.foundation.layout.y2.v;
                androidx.compose.ui.q qVarJ12 = androidx.compose.foundation.layout.c.j(qVarJ11, z2.l(com.moengage.core.internal.utils.a.q(i0Var).f3696e));
                b2 = 0;
                z0 z0VarD9 = androidx.compose.foundation.layout.r.d(gVar8, false);
                int iHashCode13 = Long.hashCode(androidx.compose.runtime.t.k(i0Var));
                androidx.compose.runtime.internal.k kVarD13 = i0Var.D();
                androidx.compose.ui.q qVarD16 = androidx.compose.ui.j.d(i0Var, qVarJ12);
                function0B4 = androidx.compose.ui.node.f.b();
                i0Var.n0();
                if (i0Var.H()) {
                    i0Var.l(function0B4);
                } else {
                    i0Var.w0();
                }
                androidx.compose.runtime.j.r(i0Var, z0VarD9, androidx.compose.ui.node.f.d());
                androidx.compose.runtime.j.r(i0Var, kVarD13, androidx.compose.ui.node.f.f());
                androidx.compose.runtime.j.r(i0Var, Integer.valueOf(iHashCode13), androidx.compose.ui.node.f.c());
                androidx.compose.runtime.j.q(i0Var, androidx.compose.ui.node.f.a());
                androidx.compose.runtime.j.r(i0Var, qVarD16, androidx.compose.ui.node.f.e());
                f0VarB2 = f1Var3.b();
                androidx.compose.ui.q qVarJ13 = in.swiggy.android.widget.compose.kit.e.j(n2.d(r33), "frame_layout_search");
                zI4 = i0Var.i(fVar3);
                objU10 = i0Var.U();
                if (zI4) {
                    w0Var = w0Var3;
                    if (objU10 == w0Var) {
                    }
                    androidx.compose.ui.q qVarF5 = n1.f(qVarJ13, (Function1) objU10);
                    if (Intrinsics.e(f1Var3.c(), c1Var2)) {
                        qVarB = androidx.compose.ui.draw.n.b(r33);
                    } else {
                        qVarB = r33;
                    }
                    androidx.compose.ui.q qVarThen7 = qVarF5.then(qVarB);
                    objU11 = i0Var.U();
                    if (objU11 == w0Var) {
                        h1Var4 = h1Var2;
                        objU11 = new androidx.compose.foundation.text.n(20, h1Var4);
                        i0Var.t0(objU11);
                    } else {
                        h1Var4 = h1Var2;
                    }
                    androidx.compose.ui.q qVarB6 = j1.b(qVarThen7, (Function1) objU11);
                    z0 z0VarD10 = androidx.compose.foundation.layout.r.d(gVar8, false);
                    int iHashCode14 = Long.hashCode(androidx.compose.runtime.t.k(i0Var));
                    androidx.compose.runtime.internal.k kVarD14 = i0Var.D();
                    androidx.compose.ui.q qVarD17 = androidx.compose.ui.j.d(i0Var, qVarB6);
                    function0B5 = androidx.compose.ui.node.f.b();
                    i0Var.n0();
                    if (i0Var.H()) {
                        i0Var.l(function0B5);
                    } else {
                        i0Var.w0();
                    }
                    androidx.compose.runtime.j.r(i0Var, z0VarD10, androidx.compose.ui.node.f.d());
                    androidx.compose.runtime.j.r(i0Var, kVarD14, androidx.compose.ui.node.f.f());
                    androidx.compose.runtime.j.r(i0Var, Integer.valueOf(iHashCode14), androidx.compose.ui.node.f.c());
                    androidx.compose.runtime.j.q(i0Var, androidx.compose.ui.node.f.a());
                    androidx.compose.runtime.j.r(i0Var, qVarD17, androidx.compose.ui.node.f.e());
                    if (function10 != null) {
                        i0Var.j0(623229296);
                        androidx.compose.runtime.j.a(v.f37435a.c(androidx.compose.ui.unit.g.a(((androidx.compose.ui.unit.g) y2VarA.getValue()).f8729a)), androidx.compose.runtime.internal.g.d(1258655343, new androidx.compose.material.c(function10, 6, b2), i0Var), i0Var, 56);
                        i0Var.v();
                        i7 = 6;
                        w0Var2 = w0Var;
                        i11 = i6;
                        wVar = wVarG;
                        i9 = i19;
                        i8 = i20;
                        i10 = 1048576;
                        obj = null;
                        f0Var2 = f0VarB2;
                        function11 = function1;
                    } else if (Intrinsics.e(f1Var3.c(), c1Var2)) {
                        i0Var.j0(623561337);
                        int i2110 = i14 << 18;
                        i7 = 6;
                        i8 = i20;
                        w0 w0Var12 = w0Var;
                        obj = null;
                        v.f(f0VarB2, f1Var3.f36102h, wVarG, list2, aVar, function1, null, z, h0Var, gVar, q0Var, t0Var, aVar2, i0Var, (i6 & 64512) | i5 | (29360128 & i2110) | (i2110 & 234881024) | (i2110 & 1879048192), (i20 & 896) | ((i14 >> 12) & 126) | 512, 64);
                        f0Var2 = f0VarB2;
                        wVar = wVarG;
                        function11 = function1;
                        i0Var = i0Var;
                        i0Var.v();
                        i9 = i19;
                        i11 = i6;
                        w0Var2 = w0Var12;
                        i10 = 1048576;
                    } else {
                        i7 = 6;
                        w0 w0Var13 = w0Var;
                        int i2111 = i6;
                        wVar = wVarG;
                        i8 = i20;
                        obj = null;
                        f0Var2 = f0VarB2;
                        function11 = function1;
                        i0Var.j0(624413992);
                        i9 = i19;
                        i10 = 1048576;
                        if (i9 == 1048576) {
                            z11 = true;
                        } else {
                            z11 = false;
                        }
                        objU12 = i0Var.U();
                        w0Var2 = w0Var13;
                        if (z11) {
                            objU12 = new in.swiggy.address.formV2.ui.common.d(11, function11);
                            i0Var.t0(objU12);
                        } else {
                            objU12 = new in.swiggy.address.formV2.ui.common.d(11, function11);
                            i0Var.t0(objU12);
                        }
                        Function0 function1112 = (Function0) objU12;
                        if (i9 == 1048576) {
                            z12 = true;
                        } else {
                            z12 = false;
                        }
                        objU13 = i0Var.U();
                        if (z12) {
                            objU13 = new in.swiggy.address.formV2.ui.common.d(12, function11);
                            i0Var.t0(objU13);
                        } else {
                            objU13 = new in.swiggy.address.formV2.ui.common.d(12, function11);
                            i0Var.t0(objU13);
                        }
                        i11 = i2111;
                        a(f1Var, list, rVar, aVar, function1112, (Function0) objU13, n2.d(r33), i0Var, i3 | (i11 & 112) | (i11 & 896) | (i4 & 7168));
                        i0Var = i0Var;
                        i0Var.v();
                    }
                    if (r0Var == 0) {
                        i0Var.j0(625040005);
                        i0Var.v();
                        f0Var2 = f0Var2;
                        i11 = i11;
                        dVar4 = dVar3;
                        y2Var2 = y2Var;
                        z13 = true;
                    } else {
                        i0Var.j0(625040006);
                        fE = e(h1Var);
                        Float f8 = f(h1Var4);
                        if (fE != null) {
                            dVar4 = dVar3;
                            y2Var2 = y2Var;
                            z13 = true;
                            i0Var.j0(-1505273378);
                        } else {
                            dVar4 = dVar3;
                            y2Var2 = y2Var;
                            z13 = true;
                            i0Var.j0(-1505273378);
                        }
                        i0Var.v();
                        i0Var.v();
                    }
                    zG = i0Var.g(h1VarW3);
                    objU14 = i0Var.U();
                    if (zG) {
                        objU14 = new androidx.compose.foundation.lazy.o(20, h1VarW3);
                        i0Var.t0(objU14);
                    } else {
                        objU14 = new androidx.compose.foundation.lazy.o(20, h1VarW3);
                        i0Var.t0(objU14);
                    }
                    Function0 function1113 = (Function0) objU14;
                    zG2 = i0Var.g(h1VarW3);
                    objU15 = i0Var.U();
                    if (zG2) {
                        objU15 = new androidx.compose.foundation.lazy.o(21, h1VarW3);
                        i0Var.t0(objU15);
                    } else {
                        objU15 = new androidx.compose.foundation.lazy.o(21, h1VarW3);
                        i0Var.t0(objU15);
                    }
                    Function0 function1114 = (Function0) objU15;
                    int i2112 = (i15 & 112) ^ 48;
                    zG3 = i0Var.g(h1VarW2) | (((i2112 > 32 || !i0Var.i(e0Var)) && (i15 & 48) != 32) ? false : z13) | i0Var.g(h1VarW3);
                    objU16 = i0Var.U();
                    if (zG3) {
                        objU16 = new androidx.compose.foundation.i(21, e0Var, h1VarW2, h1VarW3);
                        i0Var.t0(objU16);
                    } else {
                        objU16 = new androidx.compose.foundation.i(21, e0Var, h1VarW2, h1VarW3);
                        i0Var.t0(objU16);
                    }
                    Function1 function1115 = (Function1) objU16;
                    zG4 = i0Var.g(y2Var2) | i0Var.g(h1VarW2) | (((i2112 > 32 || !i0Var.i(e0Var)) && (i15 & 48) != 32) ? false : z13);
                    objU17 = i0Var.U();
                    if (zG4) {
                        objU17 = new in.swiggy.android.accounts.components.ui.header.m(27, y2Var2, e0Var, h1VarW2);
                        i0Var.t0(objU17);
                    } else {
                        objU17 = new in.swiggy.android.accounts.components.ui.header.m(27, y2Var2, e0Var, h1VarW2);
                        i0Var.t0(objU17);
                    }
                    androidx.compose.ui.g gVar9 = androidx.compose.ui.b.f6885h;
                    wVar2 = androidx.compose.foundation.layout.w.f3660a;
                    in.swiggy.android.compose.search.result.overlays.d0.a(e0Var, function1113, function1114, function1115, (Function0) objU17, androidx.compose.foundation.layout.k.o(wVar2.a(r33, gVar9), in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, dVar4.o0(e0Var.b()), 7), i0Var, i219);
                    i0Var.u();
                    if (function10 == null) {
                        i0Var.j0(-2088958782);
                        list3 = list2;
                        while (r1.hasNext()) {
                            if (((h0) obj2).a().getValue() instanceof in.swiggy.android.widget.primary.filters.compose.kit.l) {
                                obj = obj2;
                                break;
                            }
                        }
                        h0 h0Var6 = (h0) obj;
                        z14 = list3 instanceof Collection;
                        if (!z14) {
                            it = list3.iterator();
                            while (true) {
                                if (it.hasNext()) {
                                    if (((h0) it.next()).a().getValue() instanceof in.swiggy.android.widget.primary.filters.compose.kit.l) {
                                        z15 = z13;
                                        break;
                                    }
                                } else {
                                    z15 = false;
                                    break;
                                }
                            }
                        } else {
                            it = list3.iterator();
                            while (true) {
                                if (it.hasNext()) {
                                    if (((h0) it.next()).a().getValue() instanceof in.swiggy.android.widget.primary.filters.compose.kit.l) {
                                        z15 = z13;
                                        break;
                                    }
                                } else {
                                    z15 = false;
                                    break;
                                }
                            }
                        }
                        if (!z14) {
                            it2 = list3.iterator();
                            while (true) {
                                if (it2.hasNext()) {
                                    if (((h0) it2.next()).a().getValue() instanceof in.swiggy.android.widget.primary.filters.compose.kit.l) {
                                        z16 = z13;
                                        break;
                                    }
                                } else {
                                    z16 = false;
                                    break;
                                }
                            }
                        } else {
                            it2 = list3.iterator();
                            while (true) {
                                if (it2.hasNext()) {
                                    if (((h0) it2.next()).a().getValue() instanceof in.swiggy.android.widget.primary.filters.compose.kit.l) {
                                        z16 = z13;
                                        break;
                                    }
                                } else {
                                    z16 = false;
                                    break;
                                }
                            }
                        }
                        if (z16) {
                            z17 = false;
                        } else {
                            z17 = false;
                        }
                        Function1 function24 = function11;
                        w wVar12 = wVar;
                        i0 i0Var12 = i0Var;
                        in.swiggy.android.compose.search.result.f0 f0Var8 = f0Var2;
                        v.d(f0Var8, wVar12, aVar2, function24, q0Var, t0Var, h0Var6, aVar, z15, z17, i0Var12, 512 | (i8 & 896) | ((i11 >> 9) & 7168) | (i14 & 57344) | (i14 & 458752) | ((i11 << 9) & 29360128));
                        f0Var3 = f0Var8;
                        wVar3 = wVar12;
                        i0Var = i0Var12;
                    } else {
                        f0Var3 = f0Var2;
                        wVar3 = wVar;
                        i0Var.j0(-2109535342);
                    }
                    i0Var.v();
                    gVar2 = androidx.compose.ui.b.f6885h;
                    in.swiggy.android.compose.search.result.actions.c.a(dVar2, in.swiggy.android.widget.compose.kit.e.j(com.facebook.appevents.codeless.i.L(wVar2.a(r8, gVar2), 18.0f), "crouton_view"), i0Var, (i15 >> 18) & 14);
                    if (f0Var == null) {
                        i0Var.j0(-2086692094);
                    } else {
                        i0Var.j0(-2086692093);
                        boolean zB5 = f0Var.b();
                        zG5 = i0Var.g(y2Var2) | i0Var.g(h1VarW) | i0Var.g(f0Var);
                        objU18 = i0Var.U();
                        if (zG5) {
                            objU18 = new in.swiggy.android.accounts.components.ui.header.m(28, y2Var2, f0Var, h1VarW);
                            i0Var.t0(objU18);
                        } else {
                            objU18 = new in.swiggy.android.accounts.components.ui.header.m(28, y2Var2, f0Var, h1VarW);
                            i0Var.t0(objU18);
                        }
                        i0 i0Var13 = i0Var;
                        in.swiggy.android.compose.search.result.overlays.a.a(f0Var, zB5, function0, (Function0) objU18, in.swiggy.android.widget.compose.kit.e.j(wVar2.a(r8, gVar2), "toast_view"), i0Var13, (i11 >> 15) & 896);
                        i0Var = i0Var13;
                    }
                    i0Var.v();
                    if (function10 == null) {
                        i0Var.j0(-2086036753);
                        androidx.compose.runtime.j.a(v.f37435a.c(androidx.compose.ui.unit.g.a(((androidx.compose.ui.unit.g) y2VarA.getValue()).f8729a)), androidx.compose.runtime.internal.g.d(-182524578, new androidx.compose.foundation.text.contextmenu.provider.d(f0Var3, wVar3, fVar, function1, 12), i0Var), i0Var, 56);
                    } else {
                        i0Var.j0(-2109535342);
                    }
                    i0Var.v();
                    i0Var.u();
                    i0Var.u();
                    if (Intrinsics.e(f1Var.c(), c1Var2)) {
                        i0Var.j0(1672899623);
                        if (tVar.f33806a) {
                            i0Var.j0(-915866514);
                            if (str == null) {
                                i0Var.j0(1672909139);
                                i0Var.v();
                            } else {
                                i0Var.j0(1672909140);
                                in.swiggy.android.compose.search.cart.d.a(str, function9, i0Var, i7 | ((i16 >> 15) & 896));
                                i0Var.v();
                            }
                        } else {
                            i0Var.j0(1648789590);
                        }
                        i0Var.v();
                        iV0 = (int) ((androidx.compose.ui.unit.d) i0Var.k(i1.c())).v0(94.0f);
                        androidx.compose.ui.q qVarE9 = n2.e(z2.k(wVar2.a(r8, gVar2)), 1.0f);
                        androidx.compose.animation.core.x xVar9 = xVar4;
                        w1 w1VarI17 = androidx.compose.animation.core.c.i(MlKitException.LOW_LIGHT_AUTO_EXPOSURE_COMPUTATION_FAILURE, 0, xVar9, 2);
                        zE = i0Var.e(iV0);
                        objU19 = i0Var.U();
                        if (zE) {
                            objU19 = new in.swiggy.android.cappingsdk.data.dao.b(iV0, 2);
                            i0Var.t0(objU19);
                        } else {
                            objU19 = new in.swiggy.android.cappingsdk.data.dao.b(iV0, 2);
                            i0Var.t0(objU19);
                        }
                        androidx.compose.animation.f0 f0VarP9 = androidx.compose.animation.c0.p(w1VarI17, (Function1) objU19);
                        w1 w1VarI18 = androidx.compose.animation.core.c.i(MlKitException.LOW_LIGHT_AUTO_EXPOSURE_COMPUTATION_FAILURE, 0, xVar9, 2);
                        zE2 = i0Var.e(iV0);
                        objU20 = i0Var.U();
                        if (zE2) {
                            objU20 = new in.swiggy.android.cappingsdk.data.dao.b(iV0, 2);
                            i0Var.t0(objU20);
                        } else {
                            objU20 = new in.swiggy.android.cappingsdk.data.dao.b(iV0, 2);
                            i0Var.t0(objU20);
                        }
                        androidx.compose.animation.o.d(z9, qVarE9, f0VarP9, androidx.compose.animation.c0.s(w1VarI18, (Function1) objU20), null, androidx.compose.runtime.internal.g.d(-2042442599, new androidx.compose.foundation.gestures.v(xVar, 15), i0Var), i0Var, 196608, 16);
                        androidx.compose.ui.q qVarK5 = z2.k(wVar2.a(r33, gVar2));
                        i0Var.j0(1043118094);
                        in.swiggy.android.dls.compose.theme.d0 d0Var6 = (in.swiggy.android.dls.compose.theme.d0) i0Var.k(in.swiggy.android.dls.compose.theme.e0.f44707a);
                        i0Var.s(false);
                        d0Var6.getClass();
                        androidx.compose.ui.q qVarE10 = n2.e(androidx.compose.foundation.layout.k.o(qVarK5, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, 8.0f, 7), 1.0f);
                        w1 w1VarI19 = androidx.compose.animation.core.c.i(MlKitException.LOW_LIGHT_AUTO_EXPOSURE_COMPUTATION_FAILURE, 0, xVar9, 2);
                        zE3 = i0Var.e(iV0);
                        objU21 = i0Var.U();
                        if (zE3) {
                            objU21 = new in.swiggy.android.cappingsdk.data.dao.b(iV0, 2);
                            i0Var.t0(objU21);
                        } else {
                            objU21 = new in.swiggy.android.cappingsdk.data.dao.b(iV0, 2);
                            i0Var.t0(objU21);
                        }
                        androidx.compose.animation.f0 f0VarP10 = androidx.compose.animation.c0.p(w1VarI19, (Function1) objU21);
                        w1 w1VarI110 = androidx.compose.animation.core.c.i(MlKitException.LOW_LIGHT_AUTO_EXPOSURE_COMPUTATION_FAILURE, 0, xVar9, 2);
                        zE4 = i0Var.e(iV0);
                        objU22 = i0Var.U();
                        if (zE4) {
                            objU22 = new in.swiggy.android.cappingsdk.data.dao.b(iV0, 2);
                            i0Var.t0(objU22);
                        } else {
                            objU22 = new in.swiggy.android.cappingsdk.data.dao.b(iV0, 2);
                            i0Var.t0(objU22);
                        }
                        eVar2 = eVar;
                        androidx.compose.animation.o.d(z10, qVarE10, f0VarP10, androidx.compose.animation.c0.s(w1VarI110, (Function1) objU22), null, androidx.compose.runtime.internal.g.d(-1291763006, new androidx.compose.foundation.contextmenu.i(15, h1Var3, eVar2), i0Var), i0Var, 196608, 16);
                    } else {
                        eVar2 = eVar;
                        i0Var.j0(1648789590);
                    }
                    i0Var.v();
                    tVar2 = tVar;
                    if (xVar == null) {
                        xVar2 = xVar;
                        i0Var.j0(1648789590);
                    } else {
                        xVar2 = xVar;
                        i0Var.j0(1648789590);
                    }
                    i0Var.v();
                    c(wVar2.a(r8, gVar2), i0Var, 0);
                    in.swiggy.android.compose.search.result.overlays.l.b(nVar.c(), nVar.d(), function4, com.facebook.appevents.codeless.i.L(n2.d(r8), 100.0f), i0Var, ((i15 >> 6) & 896) | 3072);
                    i0Var.u();
                } else {
                    w0Var = w0Var3;
                }
                final int i32 = 2;
                objU10 = new Function1() { // from class: in.swiggy.android.compose.search.screen.x
                    @Override // kotlin.jvm.functions.Function1
                    public final Object invoke(Object obj3) {
                        int i2113 = i32;
                        f fVar4 = fVar3;
                        switch (i2113) {
                            case 0:
                                fVar4.f((int) (((androidx.compose.ui.unit.m) obj3).f8737a & 4294967295L));
                                return Unit.f87273a;
                            case 1:
                                androidx.compose.ui.graphics.w0 w0Var14 = (androidx.compose.ui.graphics.w0) obj3;
                                w0Var14.getClass();
                                w0Var14.G(-fVar4.a());
                                return Unit.f87273a;
                            default:
                                ((androidx.compose.ui.unit.d) obj3).getClass();
                                return new androidx.compose.ui.unit.k(((long) (-((int) fVar4.a()))) & 4294967295L);
                        }
                    }
                };
                i0Var.t0(objU10);
                androidx.compose.ui.q qVarF6 = n1.f(qVarJ13, (Function1) objU10);
                if (Intrinsics.e(f1Var3.c(), c1Var2)) {
                    qVarB = androidx.compose.ui.draw.n.b(r33);
                } else {
                    qVarB = r33;
                }
                androidx.compose.ui.q qVarThen8 = qVarF6.then(qVarB);
                objU11 = i0Var.U();
                if (objU11 == w0Var) {
                    h1Var4 = h1Var2;
                    objU11 = new androidx.compose.foundation.text.n(20, h1Var4);
                    i0Var.t0(objU11);
                } else {
                    h1Var4 = h1Var2;
                }
                androidx.compose.ui.q qVarB7 = j1.b(qVarThen8, (Function1) objU11);
                z0 z0VarD11 = androidx.compose.foundation.layout.r.d(gVar8, false);
                int iHashCode15 = Long.hashCode(androidx.compose.runtime.t.k(i0Var));
                androidx.compose.runtime.internal.k kVarD15 = i0Var.D();
                androidx.compose.ui.q qVarD18 = androidx.compose.ui.j.d(i0Var, qVarB7);
                function0B5 = androidx.compose.ui.node.f.b();
                i0Var.n0();
                if (i0Var.H()) {
                    i0Var.l(function0B5);
                } else {
                    i0Var.w0();
                }
                androidx.compose.runtime.j.r(i0Var, z0VarD11, androidx.compose.ui.node.f.d());
                androidx.compose.runtime.j.r(i0Var, kVarD15, androidx.compose.ui.node.f.f());
                androidx.compose.runtime.j.r(i0Var, Integer.valueOf(iHashCode15), androidx.compose.ui.node.f.c());
                androidx.compose.runtime.j.q(i0Var, androidx.compose.ui.node.f.a());
                androidx.compose.runtime.j.r(i0Var, qVarD18, androidx.compose.ui.node.f.e());
                if (function10 != null) {
                    i0Var.j0(623229296);
                    androidx.compose.runtime.j.a(v.f37435a.c(androidx.compose.ui.unit.g.a(((androidx.compose.ui.unit.g) y2VarA.getValue()).f8729a)), androidx.compose.runtime.internal.g.d(1258655343, new androidx.compose.material.c(function10, 6, b2), i0Var), i0Var, 56);
                    i0Var.v();
                    i7 = 6;
                    w0Var2 = w0Var;
                    i11 = i6;
                    wVar = wVarG;
                    i9 = i19;
                    i8 = i20;
                    i10 = 1048576;
                    obj = null;
                    f0Var2 = f0VarB2;
                    function11 = function1;
                } else if (Intrinsics.e(f1Var3.c(), c1Var2)) {
                    i0Var.j0(623561337);
                    int i2113 = i14 << 18;
                    i7 = 6;
                    i8 = i20;
                    w0 w0Var14 = w0Var;
                    obj = null;
                    v.f(f0VarB2, f1Var3.f36102h, wVarG, list2, aVar, function1, null, z, h0Var, gVar, q0Var, t0Var, aVar2, i0Var, (i6 & 64512) | i5 | (29360128 & i2113) | (i2113 & 234881024) | (i2113 & 1879048192), (i20 & 896) | ((i14 >> 12) & 126) | 512, 64);
                    f0Var2 = f0VarB2;
                    wVar = wVarG;
                    function11 = function1;
                    i0Var = i0Var;
                    i0Var.v();
                    i9 = i19;
                    i11 = i6;
                    w0Var2 = w0Var14;
                    i10 = 1048576;
                } else {
                    i7 = 6;
                    w0 w0Var15 = w0Var;
                    int i2114 = i6;
                    wVar = wVarG;
                    i8 = i20;
                    obj = null;
                    f0Var2 = f0VarB2;
                    function11 = function1;
                    i0Var.j0(624413992);
                    i9 = i19;
                    i10 = 1048576;
                    if (i9 == 1048576) {
                        z11 = true;
                    } else {
                        z11 = false;
                    }
                    objU12 = i0Var.U();
                    w0Var2 = w0Var15;
                    if (z11) {
                        objU12 = new in.swiggy.address.formV2.ui.common.d(11, function11);
                        i0Var.t0(objU12);
                    } else {
                        objU12 = new in.swiggy.address.formV2.ui.common.d(11, function11);
                        i0Var.t0(objU12);
                    }
                    Function0 function1116 = (Function0) objU12;
                    if (i9 == 1048576) {
                        z12 = true;
                    } else {
                        z12 = false;
                    }
                    objU13 = i0Var.U();
                    if (z12) {
                        objU13 = new in.swiggy.address.formV2.ui.common.d(12, function11);
                        i0Var.t0(objU13);
                    } else {
                        objU13 = new in.swiggy.address.formV2.ui.common.d(12, function11);
                        i0Var.t0(objU13);
                    }
                    i11 = i2114;
                    a(f1Var, list, rVar, aVar, function1116, (Function0) objU13, n2.d(r33), i0Var, i3 | (i11 & 112) | (i11 & 896) | (i4 & 7168));
                    i0Var = i0Var;
                    i0Var.v();
                }
                if (r0Var == 0) {
                    i0Var.j0(625040005);
                    i0Var.v();
                    f0Var2 = f0Var2;
                    i11 = i11;
                    dVar4 = dVar3;
                    y2Var2 = y2Var;
                    z13 = true;
                } else {
                    i0Var.j0(625040006);
                    fE = e(h1Var);
                    Float f9 = f(h1Var4);
                    if (fE != null) {
                        dVar4 = dVar3;
                        y2Var2 = y2Var;
                        z13 = true;
                        i0Var.j0(-1505273378);
                    } else {
                        dVar4 = dVar3;
                        y2Var2 = y2Var;
                        z13 = true;
                        i0Var.j0(-1505273378);
                    }
                    i0Var.v();
                    i0Var.v();
                }
                zG = i0Var.g(h1VarW3);
                objU14 = i0Var.U();
                if (zG) {
                    objU14 = new androidx.compose.foundation.lazy.o(20, h1VarW3);
                    i0Var.t0(objU14);
                } else {
                    objU14 = new androidx.compose.foundation.lazy.o(20, h1VarW3);
                    i0Var.t0(objU14);
                }
                Function0 function1117 = (Function0) objU14;
                zG2 = i0Var.g(h1VarW3);
                objU15 = i0Var.U();
                if (zG2) {
                    objU15 = new androidx.compose.foundation.lazy.o(21, h1VarW3);
                    i0Var.t0(objU15);
                } else {
                    objU15 = new androidx.compose.foundation.lazy.o(21, h1VarW3);
                    i0Var.t0(objU15);
                }
                Function0 function1118 = (Function0) objU15;
                int i2115 = (i15 & 112) ^ 48;
                zG3 = i0Var.g(h1VarW2) | (((i2115 > 32 || !i0Var.i(e0Var)) && (i15 & 48) != 32) ? false : z13) | i0Var.g(h1VarW3);
                objU16 = i0Var.U();
                if (zG3) {
                    objU16 = new androidx.compose.foundation.i(21, e0Var, h1VarW2, h1VarW3);
                    i0Var.t0(objU16);
                } else {
                    objU16 = new androidx.compose.foundation.i(21, e0Var, h1VarW2, h1VarW3);
                    i0Var.t0(objU16);
                }
                Function1 function1119 = (Function1) objU16;
                zG4 = i0Var.g(y2Var2) | i0Var.g(h1VarW2) | (((i2115 > 32 || !i0Var.i(e0Var)) && (i15 & 48) != 32) ? false : z13);
                objU17 = i0Var.U();
                if (zG4) {
                    objU17 = new in.swiggy.android.accounts.components.ui.header.m(27, y2Var2, e0Var, h1VarW2);
                    i0Var.t0(objU17);
                } else {
                    objU17 = new in.swiggy.android.accounts.components.ui.header.m(27, y2Var2, e0Var, h1VarW2);
                    i0Var.t0(objU17);
                }
                androidx.compose.ui.g gVar10 = androidx.compose.ui.b.f6885h;
                wVar2 = androidx.compose.foundation.layout.w.f3660a;
                in.swiggy.android.compose.search.result.overlays.d0.a(e0Var, function1117, function1118, function1119, (Function0) objU17, androidx.compose.foundation.layout.k.o(wVar2.a(r33, gVar10), in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, dVar4.o0(e0Var.b()), 7), i0Var, i219);
                i0Var.u();
                if (function10 == null) {
                    i0Var.j0(-2088958782);
                    list3 = list2;
                    while (r1.hasNext()) {
                        if (((h0) obj2).a().getValue() instanceof in.swiggy.android.widget.primary.filters.compose.kit.l) {
                            obj = obj2;
                            break;
                        }
                    }
                    h0 h0Var7 = (h0) obj;
                    z14 = list3 instanceof Collection;
                    if (!z14) {
                        it = list3.iterator();
                        while (true) {
                            if (it.hasNext()) {
                                if (((h0) it.next()).a().getValue() instanceof in.swiggy.android.widget.primary.filters.compose.kit.l) {
                                    z15 = z13;
                                    break;
                                }
                            } else {
                                z15 = false;
                                break;
                            }
                        }
                    } else {
                        it = list3.iterator();
                        while (true) {
                            if (it.hasNext()) {
                                if (((h0) it.next()).a().getValue() instanceof in.swiggy.android.widget.primary.filters.compose.kit.l) {
                                    z15 = z13;
                                    break;
                                }
                            } else {
                                z15 = false;
                                break;
                            }
                        }
                    }
                    if (!z14) {
                        it2 = list3.iterator();
                        while (true) {
                            if (it2.hasNext()) {
                                if (((h0) it2.next()).a().getValue() instanceof in.swiggy.android.widget.primary.filters.compose.kit.l) {
                                    z16 = z13;
                                    break;
                                }
                            } else {
                                z16 = false;
                                break;
                            }
                        }
                    } else {
                        it2 = list3.iterator();
                        while (true) {
                            if (it2.hasNext()) {
                                if (((h0) it2.next()).a().getValue() instanceof in.swiggy.android.widget.primary.filters.compose.kit.l) {
                                    z16 = z13;
                                    break;
                                }
                            } else {
                                z16 = false;
                                break;
                            }
                        }
                    }
                    if (z16) {
                        z17 = false;
                    } else {
                        z17 = false;
                    }
                    Function1 function25 = function11;
                    w wVar13 = wVar;
                    i0 i0Var14 = i0Var;
                    in.swiggy.android.compose.search.result.f0 f0Var9 = f0Var2;
                    v.d(f0Var9, wVar13, aVar2, function25, q0Var, t0Var, h0Var7, aVar, z15, z17, i0Var14, 512 | (i8 & 896) | ((i11 >> 9) & 7168) | (i14 & 57344) | (i14 & 458752) | ((i11 << 9) & 29360128));
                    f0Var3 = f0Var9;
                    wVar3 = wVar13;
                    i0Var = i0Var14;
                } else {
                    f0Var3 = f0Var2;
                    wVar3 = wVar;
                    i0Var.j0(-2109535342);
                }
                i0Var.v();
                gVar2 = androidx.compose.ui.b.f6885h;
                in.swiggy.android.compose.search.result.actions.c.a(dVar2, in.swiggy.android.widget.compose.kit.e.j(com.facebook.appevents.codeless.i.L(wVar2.a(r8, gVar2), 18.0f), "crouton_view"), i0Var, (i15 >> 18) & 14);
                if (f0Var == null) {
                    i0Var.j0(-2086692094);
                } else {
                    i0Var.j0(-2086692093);
                    boolean zB6 = f0Var.b();
                    zG5 = i0Var.g(y2Var2) | i0Var.g(h1VarW) | i0Var.g(f0Var);
                    objU18 = i0Var.U();
                    if (zG5) {
                        objU18 = new in.swiggy.android.accounts.components.ui.header.m(28, y2Var2, f0Var, h1VarW);
                        i0Var.t0(objU18);
                    } else {
                        objU18 = new in.swiggy.android.accounts.components.ui.header.m(28, y2Var2, f0Var, h1VarW);
                        i0Var.t0(objU18);
                    }
                    i0 i0Var15 = i0Var;
                    in.swiggy.android.compose.search.result.overlays.a.a(f0Var, zB6, function0, (Function0) objU18, in.swiggy.android.widget.compose.kit.e.j(wVar2.a(r8, gVar2), "toast_view"), i0Var15, (i11 >> 15) & 896);
                    i0Var = i0Var15;
                }
                i0Var.v();
                if (function10 == null) {
                    i0Var.j0(-2086036753);
                    androidx.compose.runtime.j.a(v.f37435a.c(androidx.compose.ui.unit.g.a(((androidx.compose.ui.unit.g) y2VarA.getValue()).f8729a)), androidx.compose.runtime.internal.g.d(-182524578, new androidx.compose.foundation.text.contextmenu.provider.d(f0Var3, wVar3, fVar, function1, 12), i0Var), i0Var, 56);
                } else {
                    i0Var.j0(-2109535342);
                }
                i0Var.v();
                i0Var.u();
                i0Var.u();
                if (Intrinsics.e(f1Var.c(), c1Var2)) {
                    i0Var.j0(1672899623);
                    if (tVar.f33806a) {
                        i0Var.j0(-915866514);
                        if (str == null) {
                            i0Var.j0(1672909139);
                            i0Var.v();
                        } else {
                            i0Var.j0(1672909140);
                            in.swiggy.android.compose.search.cart.d.a(str, function9, i0Var, i7 | ((i16 >> 15) & 896));
                            i0Var.v();
                        }
                    } else {
                        i0Var.j0(1648789590);
                    }
                    i0Var.v();
                    iV0 = (int) ((androidx.compose.ui.unit.d) i0Var.k(i1.c())).v0(94.0f);
                    androidx.compose.ui.q qVarE11 = n2.e(z2.k(wVar2.a(r8, gVar2)), 1.0f);
                    androidx.compose.animation.core.x xVar10 = xVar4;
                    w1 w1VarI111 = androidx.compose.animation.core.c.i(MlKitException.LOW_LIGHT_AUTO_EXPOSURE_COMPUTATION_FAILURE, 0, xVar10, 2);
                    zE = i0Var.e(iV0);
                    objU19 = i0Var.U();
                    if (zE) {
                        objU19 = new in.swiggy.android.cappingsdk.data.dao.b(iV0, 2);
                        i0Var.t0(objU19);
                    } else {
                        objU19 = new in.swiggy.android.cappingsdk.data.dao.b(iV0, 2);
                        i0Var.t0(objU19);
                    }
                    androidx.compose.animation.f0 f0VarP11 = androidx.compose.animation.c0.p(w1VarI111, (Function1) objU19);
                    w1 w1VarI112 = androidx.compose.animation.core.c.i(MlKitException.LOW_LIGHT_AUTO_EXPOSURE_COMPUTATION_FAILURE, 0, xVar10, 2);
                    zE2 = i0Var.e(iV0);
                    objU20 = i0Var.U();
                    if (zE2) {
                        objU20 = new in.swiggy.android.cappingsdk.data.dao.b(iV0, 2);
                        i0Var.t0(objU20);
                    } else {
                        objU20 = new in.swiggy.android.cappingsdk.data.dao.b(iV0, 2);
                        i0Var.t0(objU20);
                    }
                    androidx.compose.animation.o.d(z9, qVarE11, f0VarP11, androidx.compose.animation.c0.s(w1VarI112, (Function1) objU20), null, androidx.compose.runtime.internal.g.d(-2042442599, new androidx.compose.foundation.gestures.v(xVar, 15), i0Var), i0Var, 196608, 16);
                    androidx.compose.ui.q qVarK6 = z2.k(wVar2.a(r33, gVar2));
                    i0Var.j0(1043118094);
                    in.swiggy.android.dls.compose.theme.d0 d0Var7 = (in.swiggy.android.dls.compose.theme.d0) i0Var.k(in.swiggy.android.dls.compose.theme.e0.f44707a);
                    i0Var.s(false);
                    d0Var7.getClass();
                    androidx.compose.ui.q qVarE12 = n2.e(androidx.compose.foundation.layout.k.o(qVarK6, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, 8.0f, 7), 1.0f);
                    w1 w1VarI113 = androidx.compose.animation.core.c.i(MlKitException.LOW_LIGHT_AUTO_EXPOSURE_COMPUTATION_FAILURE, 0, xVar10, 2);
                    zE3 = i0Var.e(iV0);
                    objU21 = i0Var.U();
                    if (zE3) {
                        objU21 = new in.swiggy.android.cappingsdk.data.dao.b(iV0, 2);
                        i0Var.t0(objU21);
                    } else {
                        objU21 = new in.swiggy.android.cappingsdk.data.dao.b(iV0, 2);
                        i0Var.t0(objU21);
                    }
                    androidx.compose.animation.f0 f0VarP12 = androidx.compose.animation.c0.p(w1VarI113, (Function1) objU21);
                    w1 w1VarI114 = androidx.compose.animation.core.c.i(MlKitException.LOW_LIGHT_AUTO_EXPOSURE_COMPUTATION_FAILURE, 0, xVar10, 2);
                    zE4 = i0Var.e(iV0);
                    objU22 = i0Var.U();
                    if (zE4) {
                        objU22 = new in.swiggy.android.cappingsdk.data.dao.b(iV0, 2);
                        i0Var.t0(objU22);
                    } else {
                        objU22 = new in.swiggy.android.cappingsdk.data.dao.b(iV0, 2);
                        i0Var.t0(objU22);
                    }
                    eVar2 = eVar;
                    androidx.compose.animation.o.d(z10, qVarE12, f0VarP12, androidx.compose.animation.c0.s(w1VarI114, (Function1) objU22), null, androidx.compose.runtime.internal.g.d(-1291763006, new androidx.compose.foundation.contextmenu.i(15, h1Var3, eVar2), i0Var), i0Var, 196608, 16);
                } else {
                    eVar2 = eVar;
                    i0Var.j0(1648789590);
                }
                i0Var.v();
                tVar2 = tVar;
                if (xVar == null) {
                    xVar2 = xVar;
                    i0Var.j0(1648789590);
                } else {
                    xVar2 = xVar;
                    i0Var.j0(1648789590);
                }
                i0Var.v();
                c(wVar2.a(r8, gVar2), i0Var, 0);
                in.swiggy.android.compose.search.result.overlays.l.b(nVar.c(), nVar.d(), function4, com.facebook.appevents.codeless.i.L(n2.d(r8), 100.0f), i0Var, ((i15 >> 6) & 896) | 3072);
                i0Var.u();
            } else {
                c1Var2 = c1Var;
            }
            i6 = i13;
            i0Var.j0(563678786);
            i0Var.v();
            i0Var.u();
            androidx.compose.ui.q qVarJ14 = in.swiggy.android.widget.compose.kit.e.j(n2.e(r33, 1.0f).then(new r1(1.0f, true)), "controller_root_fragment");
            WeakHashMap weakHashMap4 = androidx.compose.foundation.layout.y2.v;
            androidx.compose.ui.q qVarJ15 = androidx.compose.foundation.layout.c.j(qVarJ14, z2.l(com.moengage.core.internal.utils.a.q(i0Var).f3696e));
            b2 = 0;
            z0 z0VarD12 = androidx.compose.foundation.layout.r.d(gVar8, false);
            int iHashCode16 = Long.hashCode(androidx.compose.runtime.t.k(i0Var));
            androidx.compose.runtime.internal.k kVarD16 = i0Var.D();
            androidx.compose.ui.q qVarD19 = androidx.compose.ui.j.d(i0Var, qVarJ15);
            function0B4 = androidx.compose.ui.node.f.b();
            i0Var.n0();
            if (i0Var.H()) {
                i0Var.l(function0B4);
            } else {
                i0Var.w0();
            }
            androidx.compose.runtime.j.r(i0Var, z0VarD12, androidx.compose.ui.node.f.d());
            androidx.compose.runtime.j.r(i0Var, kVarD16, androidx.compose.ui.node.f.f());
            androidx.compose.runtime.j.r(i0Var, Integer.valueOf(iHashCode16), androidx.compose.ui.node.f.c());
            androidx.compose.runtime.j.q(i0Var, androidx.compose.ui.node.f.a());
            androidx.compose.runtime.j.r(i0Var, qVarD19, androidx.compose.ui.node.f.e());
            f0VarB2 = f1Var3.b();
            androidx.compose.ui.q qVarJ16 = in.swiggy.android.widget.compose.kit.e.j(n2.d(r33), "frame_layout_search");
            zI4 = i0Var.i(fVar3);
            objU10 = i0Var.U();
            if (zI4) {
                w0Var = w0Var3;
                if (objU10 == w0Var) {
                }
                androidx.compose.ui.q qVarF7 = n1.f(qVarJ16, (Function1) objU10);
                if (Intrinsics.e(f1Var3.c(), c1Var2)) {
                    qVarB = androidx.compose.ui.draw.n.b(r33);
                } else {
                    qVarB = r33;
                }
                androidx.compose.ui.q qVarThen9 = qVarF7.then(qVarB);
                objU11 = i0Var.U();
                if (objU11 == w0Var) {
                    h1Var4 = h1Var2;
                    objU11 = new androidx.compose.foundation.text.n(20, h1Var4);
                    i0Var.t0(objU11);
                } else {
                    h1Var4 = h1Var2;
                }
                androidx.compose.ui.q qVarB8 = j1.b(qVarThen9, (Function1) objU11);
                z0 z0VarD13 = androidx.compose.foundation.layout.r.d(gVar8, false);
                int iHashCode17 = Long.hashCode(androidx.compose.runtime.t.k(i0Var));
                androidx.compose.runtime.internal.k kVarD17 = i0Var.D();
                androidx.compose.ui.q qVarD110 = androidx.compose.ui.j.d(i0Var, qVarB8);
                function0B5 = androidx.compose.ui.node.f.b();
                i0Var.n0();
                if (i0Var.H()) {
                    i0Var.l(function0B5);
                } else {
                    i0Var.w0();
                }
                androidx.compose.runtime.j.r(i0Var, z0VarD13, androidx.compose.ui.node.f.d());
                androidx.compose.runtime.j.r(i0Var, kVarD17, androidx.compose.ui.node.f.f());
                androidx.compose.runtime.j.r(i0Var, Integer.valueOf(iHashCode17), androidx.compose.ui.node.f.c());
                androidx.compose.runtime.j.q(i0Var, androidx.compose.ui.node.f.a());
                androidx.compose.runtime.j.r(i0Var, qVarD110, androidx.compose.ui.node.f.e());
                if (function10 != null) {
                    i0Var.j0(623229296);
                    androidx.compose.runtime.j.a(v.f37435a.c(androidx.compose.ui.unit.g.a(((androidx.compose.ui.unit.g) y2VarA.getValue()).f8729a)), androidx.compose.runtime.internal.g.d(1258655343, new androidx.compose.material.c(function10, 6, b2), i0Var), i0Var, 56);
                    i0Var.v();
                    i7 = 6;
                    w0Var2 = w0Var;
                    i11 = i6;
                    wVar = wVarG;
                    i9 = i19;
                    i8 = i20;
                    i10 = 1048576;
                    obj = null;
                    f0Var2 = f0VarB2;
                    function11 = function1;
                } else if (Intrinsics.e(f1Var3.c(), c1Var2)) {
                    i0Var.j0(623561337);
                    int i2116 = i14 << 18;
                    i7 = 6;
                    i8 = i20;
                    w0 w0Var16 = w0Var;
                    obj = null;
                    v.f(f0VarB2, f1Var3.f36102h, wVarG, list2, aVar, function1, null, z, h0Var, gVar, q0Var, t0Var, aVar2, i0Var, (i6 & 64512) | i5 | (29360128 & i2116) | (i2116 & 234881024) | (i2116 & 1879048192), (i20 & 896) | ((i14 >> 12) & 126) | 512, 64);
                    f0Var2 = f0VarB2;
                    wVar = wVarG;
                    function11 = function1;
                    i0Var = i0Var;
                    i0Var.v();
                    i9 = i19;
                    i11 = i6;
                    w0Var2 = w0Var16;
                    i10 = 1048576;
                } else {
                    i7 = 6;
                    w0 w0Var17 = w0Var;
                    int i2117 = i6;
                    wVar = wVarG;
                    i8 = i20;
                    obj = null;
                    f0Var2 = f0VarB2;
                    function11 = function1;
                    i0Var.j0(624413992);
                    i9 = i19;
                    i10 = 1048576;
                    if (i9 == 1048576) {
                        z11 = true;
                    } else {
                        z11 = false;
                    }
                    objU12 = i0Var.U();
                    w0Var2 = w0Var17;
                    if (z11) {
                        objU12 = new in.swiggy.address.formV2.ui.common.d(11, function11);
                        i0Var.t0(objU12);
                    } else {
                        objU12 = new in.swiggy.address.formV2.ui.common.d(11, function11);
                        i0Var.t0(objU12);
                    }
                    Function0 function11110 = (Function0) objU12;
                    if (i9 == 1048576) {
                        z12 = true;
                    } else {
                        z12 = false;
                    }
                    objU13 = i0Var.U();
                    if (z12) {
                        objU13 = new in.swiggy.address.formV2.ui.common.d(12, function11);
                        i0Var.t0(objU13);
                    } else {
                        objU13 = new in.swiggy.address.formV2.ui.common.d(12, function11);
                        i0Var.t0(objU13);
                    }
                    i11 = i2117;
                    a(f1Var, list, rVar, aVar, function11110, (Function0) objU13, n2.d(r33), i0Var, i3 | (i11 & 112) | (i11 & 896) | (i4 & 7168));
                    i0Var = i0Var;
                    i0Var.v();
                }
                if (r0Var == 0) {
                    i0Var.j0(625040005);
                    i0Var.v();
                    f0Var2 = f0Var2;
                    i11 = i11;
                    dVar4 = dVar3;
                    y2Var2 = y2Var;
                    z13 = true;
                } else {
                    i0Var.j0(625040006);
                    fE = e(h1Var);
                    Float f10 = f(h1Var4);
                    if (fE != null) {
                        dVar4 = dVar3;
                        y2Var2 = y2Var;
                        z13 = true;
                        i0Var.j0(-1505273378);
                    } else {
                        dVar4 = dVar3;
                        y2Var2 = y2Var;
                        z13 = true;
                        i0Var.j0(-1505273378);
                    }
                    i0Var.v();
                    i0Var.v();
                }
                zG = i0Var.g(h1VarW3);
                objU14 = i0Var.U();
                if (zG) {
                    objU14 = new androidx.compose.foundation.lazy.o(20, h1VarW3);
                    i0Var.t0(objU14);
                } else {
                    objU14 = new androidx.compose.foundation.lazy.o(20, h1VarW3);
                    i0Var.t0(objU14);
                }
                Function0 function11111 = (Function0) objU14;
                zG2 = i0Var.g(h1VarW3);
                objU15 = i0Var.U();
                if (zG2) {
                    objU15 = new androidx.compose.foundation.lazy.o(21, h1VarW3);
                    i0Var.t0(objU15);
                } else {
                    objU15 = new androidx.compose.foundation.lazy.o(21, h1VarW3);
                    i0Var.t0(objU15);
                }
                Function0 function11112 = (Function0) objU15;
                int i2118 = (i15 & 112) ^ 48;
                zG3 = i0Var.g(h1VarW2) | (((i2118 > 32 || !i0Var.i(e0Var)) && (i15 & 48) != 32) ? false : z13) | i0Var.g(h1VarW3);
                objU16 = i0Var.U();
                if (zG3) {
                    objU16 = new androidx.compose.foundation.i(21, e0Var, h1VarW2, h1VarW3);
                    i0Var.t0(objU16);
                } else {
                    objU16 = new androidx.compose.foundation.i(21, e0Var, h1VarW2, h1VarW3);
                    i0Var.t0(objU16);
                }
                Function1 function11113 = (Function1) objU16;
                zG4 = i0Var.g(y2Var2) | i0Var.g(h1VarW2) | (((i2118 > 32 || !i0Var.i(e0Var)) && (i15 & 48) != 32) ? false : z13);
                objU17 = i0Var.U();
                if (zG4) {
                    objU17 = new in.swiggy.android.accounts.components.ui.header.m(27, y2Var2, e0Var, h1VarW2);
                    i0Var.t0(objU17);
                } else {
                    objU17 = new in.swiggy.android.accounts.components.ui.header.m(27, y2Var2, e0Var, h1VarW2);
                    i0Var.t0(objU17);
                }
                androidx.compose.ui.g gVar11 = androidx.compose.ui.b.f6885h;
                wVar2 = androidx.compose.foundation.layout.w.f3660a;
                in.swiggy.android.compose.search.result.overlays.d0.a(e0Var, function11111, function11112, function11113, (Function0) objU17, androidx.compose.foundation.layout.k.o(wVar2.a(r33, gVar11), in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, dVar4.o0(e0Var.b()), 7), i0Var, i219);
                i0Var.u();
                if (function10 == null) {
                    i0Var.j0(-2088958782);
                    list3 = list2;
                    while (r1.hasNext()) {
                        if (((h0) obj2).a().getValue() instanceof in.swiggy.android.widget.primary.filters.compose.kit.l) {
                            obj = obj2;
                            break;
                        }
                    }
                    h0 h0Var8 = (h0) obj;
                    z14 = list3 instanceof Collection;
                    if (!z14) {
                        it = list3.iterator();
                        while (true) {
                            if (it.hasNext()) {
                                if (((h0) it.next()).a().getValue() instanceof in.swiggy.android.widget.primary.filters.compose.kit.l) {
                                    z15 = z13;
                                    break;
                                }
                            } else {
                                z15 = false;
                                break;
                            }
                        }
                    } else {
                        it = list3.iterator();
                        while (true) {
                            if (it.hasNext()) {
                                if (((h0) it.next()).a().getValue() instanceof in.swiggy.android.widget.primary.filters.compose.kit.l) {
                                    z15 = z13;
                                    break;
                                }
                            } else {
                                z15 = false;
                                break;
                            }
                        }
                    }
                    if (!z14) {
                        it2 = list3.iterator();
                        while (true) {
                            if (it2.hasNext()) {
                                if (((h0) it2.next()).a().getValue() instanceof in.swiggy.android.widget.primary.filters.compose.kit.l) {
                                    z16 = z13;
                                    break;
                                }
                            } else {
                                z16 = false;
                                break;
                            }
                        }
                    } else {
                        it2 = list3.iterator();
                        while (true) {
                            if (it2.hasNext()) {
                                if (((h0) it2.next()).a().getValue() instanceof in.swiggy.android.widget.primary.filters.compose.kit.l) {
                                    z16 = z13;
                                    break;
                                }
                            } else {
                                z16 = false;
                                break;
                            }
                        }
                    }
                    if (z16) {
                        z17 = false;
                    } else {
                        z17 = false;
                    }
                    Function1 function26 = function11;
                    w wVar14 = wVar;
                    i0 i0Var16 = i0Var;
                    in.swiggy.android.compose.search.result.f0 f0Var10 = f0Var2;
                    v.d(f0Var10, wVar14, aVar2, function26, q0Var, t0Var, h0Var8, aVar, z15, z17, i0Var16, 512 | (i8 & 896) | ((i11 >> 9) & 7168) | (i14 & 57344) | (i14 & 458752) | ((i11 << 9) & 29360128));
                    f0Var3 = f0Var10;
                    wVar3 = wVar14;
                    i0Var = i0Var16;
                } else {
                    f0Var3 = f0Var2;
                    wVar3 = wVar;
                    i0Var.j0(-2109535342);
                }
                i0Var.v();
                gVar2 = androidx.compose.ui.b.f6885h;
                in.swiggy.android.compose.search.result.actions.c.a(dVar2, in.swiggy.android.widget.compose.kit.e.j(com.facebook.appevents.codeless.i.L(wVar2.a(r8, gVar2), 18.0f), "crouton_view"), i0Var, (i15 >> 18) & 14);
                if (f0Var == null) {
                    i0Var.j0(-2086692094);
                } else {
                    i0Var.j0(-2086692093);
                    boolean zB7 = f0Var.b();
                    zG5 = i0Var.g(y2Var2) | i0Var.g(h1VarW) | i0Var.g(f0Var);
                    objU18 = i0Var.U();
                    if (zG5) {
                        objU18 = new in.swiggy.android.accounts.components.ui.header.m(28, y2Var2, f0Var, h1VarW);
                        i0Var.t0(objU18);
                    } else {
                        objU18 = new in.swiggy.android.accounts.components.ui.header.m(28, y2Var2, f0Var, h1VarW);
                        i0Var.t0(objU18);
                    }
                    i0 i0Var17 = i0Var;
                    in.swiggy.android.compose.search.result.overlays.a.a(f0Var, zB7, function0, (Function0) objU18, in.swiggy.android.widget.compose.kit.e.j(wVar2.a(r8, gVar2), "toast_view"), i0Var17, (i11 >> 15) & 896);
                    i0Var = i0Var17;
                }
                i0Var.v();
                if (function10 == null) {
                    i0Var.j0(-2086036753);
                    androidx.compose.runtime.j.a(v.f37435a.c(androidx.compose.ui.unit.g.a(((androidx.compose.ui.unit.g) y2VarA.getValue()).f8729a)), androidx.compose.runtime.internal.g.d(-182524578, new androidx.compose.foundation.text.contextmenu.provider.d(f0Var3, wVar3, fVar, function1, 12), i0Var), i0Var, 56);
                } else {
                    i0Var.j0(-2109535342);
                }
                i0Var.v();
                i0Var.u();
                i0Var.u();
                if (Intrinsics.e(f1Var.c(), c1Var2)) {
                    i0Var.j0(1672899623);
                    if (tVar.f33806a) {
                        i0Var.j0(-915866514);
                        if (str == null) {
                            i0Var.j0(1672909139);
                            i0Var.v();
                        } else {
                            i0Var.j0(1672909140);
                            in.swiggy.android.compose.search.cart.d.a(str, function9, i0Var, i7 | ((i16 >> 15) & 896));
                            i0Var.v();
                        }
                    } else {
                        i0Var.j0(1648789590);
                    }
                    i0Var.v();
                    iV0 = (int) ((androidx.compose.ui.unit.d) i0Var.k(i1.c())).v0(94.0f);
                    androidx.compose.ui.q qVarE13 = n2.e(z2.k(wVar2.a(r8, gVar2)), 1.0f);
                    androidx.compose.animation.core.x xVar11 = xVar4;
                    w1 w1VarI115 = androidx.compose.animation.core.c.i(MlKitException.LOW_LIGHT_AUTO_EXPOSURE_COMPUTATION_FAILURE, 0, xVar11, 2);
                    zE = i0Var.e(iV0);
                    objU19 = i0Var.U();
                    if (zE) {
                        objU19 = new in.swiggy.android.cappingsdk.data.dao.b(iV0, 2);
                        i0Var.t0(objU19);
                    } else {
                        objU19 = new in.swiggy.android.cappingsdk.data.dao.b(iV0, 2);
                        i0Var.t0(objU19);
                    }
                    androidx.compose.animation.f0 f0VarP13 = androidx.compose.animation.c0.p(w1VarI115, (Function1) objU19);
                    w1 w1VarI116 = androidx.compose.animation.core.c.i(MlKitException.LOW_LIGHT_AUTO_EXPOSURE_COMPUTATION_FAILURE, 0, xVar11, 2);
                    zE2 = i0Var.e(iV0);
                    objU20 = i0Var.U();
                    if (zE2) {
                        objU20 = new in.swiggy.android.cappingsdk.data.dao.b(iV0, 2);
                        i0Var.t0(objU20);
                    } else {
                        objU20 = new in.swiggy.android.cappingsdk.data.dao.b(iV0, 2);
                        i0Var.t0(objU20);
                    }
                    androidx.compose.animation.o.d(z9, qVarE13, f0VarP13, androidx.compose.animation.c0.s(w1VarI116, (Function1) objU20), null, androidx.compose.runtime.internal.g.d(-2042442599, new androidx.compose.foundation.gestures.v(xVar, 15), i0Var), i0Var, 196608, 16);
                    androidx.compose.ui.q qVarK7 = z2.k(wVar2.a(r33, gVar2));
                    i0Var.j0(1043118094);
                    in.swiggy.android.dls.compose.theme.d0 d0Var8 = (in.swiggy.android.dls.compose.theme.d0) i0Var.k(in.swiggy.android.dls.compose.theme.e0.f44707a);
                    i0Var.s(false);
                    d0Var8.getClass();
                    androidx.compose.ui.q qVarE14 = n2.e(androidx.compose.foundation.layout.k.o(qVarK7, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, 8.0f, 7), 1.0f);
                    w1 w1VarI117 = androidx.compose.animation.core.c.i(MlKitException.LOW_LIGHT_AUTO_EXPOSURE_COMPUTATION_FAILURE, 0, xVar11, 2);
                    zE3 = i0Var.e(iV0);
                    objU21 = i0Var.U();
                    if (zE3) {
                        objU21 = new in.swiggy.android.cappingsdk.data.dao.b(iV0, 2);
                        i0Var.t0(objU21);
                    } else {
                        objU21 = new in.swiggy.android.cappingsdk.data.dao.b(iV0, 2);
                        i0Var.t0(objU21);
                    }
                    androidx.compose.animation.f0 f0VarP14 = androidx.compose.animation.c0.p(w1VarI117, (Function1) objU21);
                    w1 w1VarI118 = androidx.compose.animation.core.c.i(MlKitException.LOW_LIGHT_AUTO_EXPOSURE_COMPUTATION_FAILURE, 0, xVar11, 2);
                    zE4 = i0Var.e(iV0);
                    objU22 = i0Var.U();
                    if (zE4) {
                        objU22 = new in.swiggy.android.cappingsdk.data.dao.b(iV0, 2);
                        i0Var.t0(objU22);
                    } else {
                        objU22 = new in.swiggy.android.cappingsdk.data.dao.b(iV0, 2);
                        i0Var.t0(objU22);
                    }
                    eVar2 = eVar;
                    androidx.compose.animation.o.d(z10, qVarE14, f0VarP14, androidx.compose.animation.c0.s(w1VarI118, (Function1) objU22), null, androidx.compose.runtime.internal.g.d(-1291763006, new androidx.compose.foundation.contextmenu.i(15, h1Var3, eVar2), i0Var), i0Var, 196608, 16);
                } else {
                    eVar2 = eVar;
                    i0Var.j0(1648789590);
                }
                i0Var.v();
                tVar2 = tVar;
                if (xVar == null) {
                    xVar2 = xVar;
                    i0Var.j0(1648789590);
                } else {
                    xVar2 = xVar;
                    i0Var.j0(1648789590);
                }
                i0Var.v();
                c(wVar2.a(r8, gVar2), i0Var, 0);
                in.swiggy.android.compose.search.result.overlays.l.b(nVar.c(), nVar.d(), function4, com.facebook.appevents.codeless.i.L(n2.d(r8), 100.0f), i0Var, ((i15 >> 6) & 896) | 3072);
                i0Var.u();
            } else {
                w0Var = w0Var3;
            }
            final int i33 = 2;
            objU10 = new Function1() { // from class: in.swiggy.android.compose.search.screen.x
                @Override // kotlin.jvm.functions.Function1
                public final Object invoke(Object obj3) {
                    int i2119 = i33;
                    f fVar4 = fVar3;
                    switch (i2119) {
                        case 0:
                            fVar4.f((int) (((androidx.compose.ui.unit.m) obj3).f8737a & 4294967295L));
                            return Unit.f87273a;
                        case 1:
                            androidx.compose.ui.graphics.w0 w0Var18 = (androidx.compose.ui.graphics.w0) obj3;
                            w0Var18.getClass();
                            w0Var18.G(-fVar4.a());
                            return Unit.f87273a;
                        default:
                            ((androidx.compose.ui.unit.d) obj3).getClass();
                            return new androidx.compose.ui.unit.k(((long) (-((int) fVar4.a()))) & 4294967295L);
                    }
                }
            };
            i0Var.t0(objU10);
            androidx.compose.ui.q qVarF8 = n1.f(qVarJ16, (Function1) objU10);
            if (Intrinsics.e(f1Var3.c(), c1Var2)) {
                qVarB = androidx.compose.ui.draw.n.b(r33);
            } else {
                qVarB = r33;
            }
            androidx.compose.ui.q qVarThen10 = qVarF8.then(qVarB);
            objU11 = i0Var.U();
            if (objU11 == w0Var) {
                h1Var4 = h1Var2;
                objU11 = new androidx.compose.foundation.text.n(20, h1Var4);
                i0Var.t0(objU11);
            } else {
                h1Var4 = h1Var2;
            }
            androidx.compose.ui.q qVarB9 = j1.b(qVarThen10, (Function1) objU11);
            z0 z0VarD14 = androidx.compose.foundation.layout.r.d(gVar8, false);
            int iHashCode18 = Long.hashCode(androidx.compose.runtime.t.k(i0Var));
            androidx.compose.runtime.internal.k kVarD18 = i0Var.D();
            androidx.compose.ui.q qVarD111 = androidx.compose.ui.j.d(i0Var, qVarB9);
            function0B5 = androidx.compose.ui.node.f.b();
            i0Var.n0();
            if (i0Var.H()) {
                i0Var.l(function0B5);
            } else {
                i0Var.w0();
            }
            androidx.compose.runtime.j.r(i0Var, z0VarD14, androidx.compose.ui.node.f.d());
            androidx.compose.runtime.j.r(i0Var, kVarD18, androidx.compose.ui.node.f.f());
            androidx.compose.runtime.j.r(i0Var, Integer.valueOf(iHashCode18), androidx.compose.ui.node.f.c());
            androidx.compose.runtime.j.q(i0Var, androidx.compose.ui.node.f.a());
            androidx.compose.runtime.j.r(i0Var, qVarD111, androidx.compose.ui.node.f.e());
            if (function10 != null) {
                i0Var.j0(623229296);
                androidx.compose.runtime.j.a(v.f37435a.c(androidx.compose.ui.unit.g.a(((androidx.compose.ui.unit.g) y2VarA.getValue()).f8729a)), androidx.compose.runtime.internal.g.d(1258655343, new androidx.compose.material.c(function10, 6, b2), i0Var), i0Var, 56);
                i0Var.v();
                i7 = 6;
                w0Var2 = w0Var;
                i11 = i6;
                wVar = wVarG;
                i9 = i19;
                i8 = i20;
                i10 = 1048576;
                obj = null;
                f0Var2 = f0VarB2;
                function11 = function1;
            } else if (Intrinsics.e(f1Var3.c(), c1Var2)) {
                i0Var.j0(623561337);
                int i2119 = i14 << 18;
                i7 = 6;
                i8 = i20;
                w0 w0Var18 = w0Var;
                obj = null;
                v.f(f0VarB2, f1Var3.f36102h, wVarG, list2, aVar, function1, null, z, h0Var, gVar, q0Var, t0Var, aVar2, i0Var, (i6 & 64512) | i5 | (29360128 & i2119) | (i2119 & 234881024) | (i2119 & 1879048192), (i20 & 896) | ((i14 >> 12) & 126) | 512, 64);
                f0Var2 = f0VarB2;
                wVar = wVarG;
                function11 = function1;
                i0Var = i0Var;
                i0Var.v();
                i9 = i19;
                i11 = i6;
                w0Var2 = w0Var18;
                i10 = 1048576;
            } else {
                i7 = 6;
                w0 w0Var19 = w0Var;
                int i21110 = i6;
                wVar = wVarG;
                i8 = i20;
                obj = null;
                f0Var2 = f0VarB2;
                function11 = function1;
                i0Var.j0(624413992);
                i9 = i19;
                i10 = 1048576;
                if (i9 == 1048576) {
                    z11 = true;
                } else {
                    z11 = false;
                }
                objU12 = i0Var.U();
                w0Var2 = w0Var19;
                if (z11) {
                    objU12 = new in.swiggy.address.formV2.ui.common.d(11, function11);
                    i0Var.t0(objU12);
                } else {
                    objU12 = new in.swiggy.address.formV2.ui.common.d(11, function11);
                    i0Var.t0(objU12);
                }
                Function0 function11114 = (Function0) objU12;
                if (i9 == 1048576) {
                    z12 = true;
                } else {
                    z12 = false;
                }
                objU13 = i0Var.U();
                if (z12) {
                    objU13 = new in.swiggy.address.formV2.ui.common.d(12, function11);
                    i0Var.t0(objU13);
                } else {
                    objU13 = new in.swiggy.address.formV2.ui.common.d(12, function11);
                    i0Var.t0(objU13);
                }
                i11 = i21110;
                a(f1Var, list, rVar, aVar, function11114, (Function0) objU13, n2.d(r33), i0Var, i3 | (i11 & 112) | (i11 & 896) | (i4 & 7168));
                i0Var = i0Var;
                i0Var.v();
            }
            if (r0Var == 0) {
                i0Var.j0(625040005);
                i0Var.v();
                f0Var2 = f0Var2;
                i11 = i11;
                dVar4 = dVar3;
                y2Var2 = y2Var;
                z13 = true;
            } else {
                i0Var.j0(625040006);
                fE = e(h1Var);
                Float f11 = f(h1Var4);
                if (fE != null) {
                    dVar4 = dVar3;
                    y2Var2 = y2Var;
                    z13 = true;
                    i0Var.j0(-1505273378);
                } else {
                    dVar4 = dVar3;
                    y2Var2 = y2Var;
                    z13 = true;
                    i0Var.j0(-1505273378);
                }
                i0Var.v();
                i0Var.v();
            }
            zG = i0Var.g(h1VarW3);
            objU14 = i0Var.U();
            if (zG) {
                objU14 = new androidx.compose.foundation.lazy.o(20, h1VarW3);
                i0Var.t0(objU14);
            } else {
                objU14 = new androidx.compose.foundation.lazy.o(20, h1VarW3);
                i0Var.t0(objU14);
            }
            Function0 function11115 = (Function0) objU14;
            zG2 = i0Var.g(h1VarW3);
            objU15 = i0Var.U();
            if (zG2) {
                objU15 = new androidx.compose.foundation.lazy.o(21, h1VarW3);
                i0Var.t0(objU15);
            } else {
                objU15 = new androidx.compose.foundation.lazy.o(21, h1VarW3);
                i0Var.t0(objU15);
            }
            Function0 function11116 = (Function0) objU15;
            int i21111 = (i15 & 112) ^ 48;
            zG3 = i0Var.g(h1VarW2) | (((i21111 > 32 || !i0Var.i(e0Var)) && (i15 & 48) != 32) ? false : z13) | i0Var.g(h1VarW3);
            objU16 = i0Var.U();
            if (zG3) {
                objU16 = new androidx.compose.foundation.i(21, e0Var, h1VarW2, h1VarW3);
                i0Var.t0(objU16);
            } else {
                objU16 = new androidx.compose.foundation.i(21, e0Var, h1VarW2, h1VarW3);
                i0Var.t0(objU16);
            }
            Function1 function11117 = (Function1) objU16;
            zG4 = i0Var.g(y2Var2) | i0Var.g(h1VarW2) | (((i21111 > 32 || !i0Var.i(e0Var)) && (i15 & 48) != 32) ? false : z13);
            objU17 = i0Var.U();
            if (zG4) {
                objU17 = new in.swiggy.android.accounts.components.ui.header.m(27, y2Var2, e0Var, h1VarW2);
                i0Var.t0(objU17);
            } else {
                objU17 = new in.swiggy.android.accounts.components.ui.header.m(27, y2Var2, e0Var, h1VarW2);
                i0Var.t0(objU17);
            }
            androidx.compose.ui.g gVar12 = androidx.compose.ui.b.f6885h;
            wVar2 = androidx.compose.foundation.layout.w.f3660a;
            in.swiggy.android.compose.search.result.overlays.d0.a(e0Var, function11115, function11116, function11117, (Function0) objU17, androidx.compose.foundation.layout.k.o(wVar2.a(r33, gVar12), in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, dVar4.o0(e0Var.b()), 7), i0Var, i219);
            i0Var.u();
            if (function10 == null) {
                i0Var.j0(-2088958782);
                list3 = list2;
                while (r1.hasNext()) {
                    if (((h0) obj2).a().getValue() instanceof in.swiggy.android.widget.primary.filters.compose.kit.l) {
                        obj = obj2;
                        break;
                    }
                }
                h0 h0Var9 = (h0) obj;
                z14 = list3 instanceof Collection;
                if (!z14) {
                    it = list3.iterator();
                    while (true) {
                        if (it.hasNext()) {
                            if (((h0) it.next()).a().getValue() instanceof in.swiggy.android.widget.primary.filters.compose.kit.l) {
                                z15 = z13;
                                break;
                            }
                        } else {
                            z15 = false;
                            break;
                        }
                    }
                } else {
                    it = list3.iterator();
                    while (true) {
                        if (it.hasNext()) {
                            if (((h0) it.next()).a().getValue() instanceof in.swiggy.android.widget.primary.filters.compose.kit.l) {
                                z15 = z13;
                                break;
                            }
                        } else {
                            z15 = false;
                            break;
                        }
                    }
                }
                if (!z14) {
                    it2 = list3.iterator();
                    while (true) {
                        if (it2.hasNext()) {
                            if (((h0) it2.next()).a().getValue() instanceof in.swiggy.android.widget.primary.filters.compose.kit.l) {
                                z16 = z13;
                                break;
                            }
                        } else {
                            z16 = false;
                            break;
                        }
                    }
                } else {
                    it2 = list3.iterator();
                    while (true) {
                        if (it2.hasNext()) {
                            if (((h0) it2.next()).a().getValue() instanceof in.swiggy.android.widget.primary.filters.compose.kit.l) {
                                z16 = z13;
                                break;
                            }
                        } else {
                            z16 = false;
                            break;
                        }
                    }
                }
                if (z16) {
                    z17 = false;
                } else {
                    z17 = false;
                }
                Function1 function27 = function11;
                w wVar15 = wVar;
                i0 i0Var18 = i0Var;
                in.swiggy.android.compose.search.result.f0 f0Var11 = f0Var2;
                v.d(f0Var11, wVar15, aVar2, function27, q0Var, t0Var, h0Var9, aVar, z15, z17, i0Var18, 512 | (i8 & 896) | ((i11 >> 9) & 7168) | (i14 & 57344) | (i14 & 458752) | ((i11 << 9) & 29360128));
                f0Var3 = f0Var11;
                wVar3 = wVar15;
                i0Var = i0Var18;
            } else {
                f0Var3 = f0Var2;
                wVar3 = wVar;
                i0Var.j0(-2109535342);
            }
            i0Var.v();
            gVar2 = androidx.compose.ui.b.f6885h;
            in.swiggy.android.compose.search.result.actions.c.a(dVar2, in.swiggy.android.widget.compose.kit.e.j(com.facebook.appevents.codeless.i.L(wVar2.a(r8, gVar2), 18.0f), "crouton_view"), i0Var, (i15 >> 18) & 14);
            if (f0Var == null) {
                i0Var.j0(-2086692094);
            } else {
                i0Var.j0(-2086692093);
                boolean zB8 = f0Var.b();
                zG5 = i0Var.g(y2Var2) | i0Var.g(h1VarW) | i0Var.g(f0Var);
                objU18 = i0Var.U();
                if (zG5) {
                    objU18 = new in.swiggy.android.accounts.components.ui.header.m(28, y2Var2, f0Var, h1VarW);
                    i0Var.t0(objU18);
                } else {
                    objU18 = new in.swiggy.android.accounts.components.ui.header.m(28, y2Var2, f0Var, h1VarW);
                    i0Var.t0(objU18);
                }
                i0 i0Var19 = i0Var;
                in.swiggy.android.compose.search.result.overlays.a.a(f0Var, zB8, function0, (Function0) objU18, in.swiggy.android.widget.compose.kit.e.j(wVar2.a(r8, gVar2), "toast_view"), i0Var19, (i11 >> 15) & 896);
                i0Var = i0Var19;
            }
            i0Var.v();
            if (function10 == null) {
                i0Var.j0(-2086036753);
                androidx.compose.runtime.j.a(v.f37435a.c(androidx.compose.ui.unit.g.a(((androidx.compose.ui.unit.g) y2VarA.getValue()).f8729a)), androidx.compose.runtime.internal.g.d(-182524578, new androidx.compose.foundation.text.contextmenu.provider.d(f0Var3, wVar3, fVar, function1, 12), i0Var), i0Var, 56);
            } else {
                i0Var.j0(-2109535342);
            }
            i0Var.v();
            i0Var.u();
            i0Var.u();
            if (Intrinsics.e(f1Var.c(), c1Var2)) {
                i0Var.j0(1672899623);
                if (tVar.f33806a) {
                    i0Var.j0(-915866514);
                    if (str == null) {
                        i0Var.j0(1672909139);
                        i0Var.v();
                    } else {
                        i0Var.j0(1672909140);
                        in.swiggy.android.compose.search.cart.d.a(str, function9, i0Var, i7 | ((i16 >> 15) & 896));
                        i0Var.v();
                    }
                } else {
                    i0Var.j0(1648789590);
                }
                i0Var.v();
                iV0 = (int) ((androidx.compose.ui.unit.d) i0Var.k(i1.c())).v0(94.0f);
                androidx.compose.ui.q qVarE15 = n2.e(z2.k(wVar2.a(r8, gVar2)), 1.0f);
                androidx.compose.animation.core.x xVar12 = xVar4;
                w1 w1VarI119 = androidx.compose.animation.core.c.i(MlKitException.LOW_LIGHT_AUTO_EXPOSURE_COMPUTATION_FAILURE, 0, xVar12, 2);
                zE = i0Var.e(iV0);
                objU19 = i0Var.U();
                if (zE) {
                    objU19 = new in.swiggy.android.cappingsdk.data.dao.b(iV0, 2);
                    i0Var.t0(objU19);
                } else {
                    objU19 = new in.swiggy.android.cappingsdk.data.dao.b(iV0, 2);
                    i0Var.t0(objU19);
                }
                androidx.compose.animation.f0 f0VarP15 = androidx.compose.animation.c0.p(w1VarI119, (Function1) objU19);
                w1 w1VarI1110 = androidx.compose.animation.core.c.i(MlKitException.LOW_LIGHT_AUTO_EXPOSURE_COMPUTATION_FAILURE, 0, xVar12, 2);
                zE2 = i0Var.e(iV0);
                objU20 = i0Var.U();
                if (zE2) {
                    objU20 = new in.swiggy.android.cappingsdk.data.dao.b(iV0, 2);
                    i0Var.t0(objU20);
                } else {
                    objU20 = new in.swiggy.android.cappingsdk.data.dao.b(iV0, 2);
                    i0Var.t0(objU20);
                }
                androidx.compose.animation.o.d(z9, qVarE15, f0VarP15, androidx.compose.animation.c0.s(w1VarI1110, (Function1) objU20), null, androidx.compose.runtime.internal.g.d(-2042442599, new androidx.compose.foundation.gestures.v(xVar, 15), i0Var), i0Var, 196608, 16);
                androidx.compose.ui.q qVarK8 = z2.k(wVar2.a(r33, gVar2));
                i0Var.j0(1043118094);
                in.swiggy.android.dls.compose.theme.d0 d0Var9 = (in.swiggy.android.dls.compose.theme.d0) i0Var.k(in.swiggy.android.dls.compose.theme.e0.f44707a);
                i0Var.s(false);
                d0Var9.getClass();
                androidx.compose.ui.q qVarE16 = n2.e(androidx.compose.foundation.layout.k.o(qVarK8, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, 8.0f, 7), 1.0f);
                w1 w1VarI1111 = androidx.compose.animation.core.c.i(MlKitException.LOW_LIGHT_AUTO_EXPOSURE_COMPUTATION_FAILURE, 0, xVar12, 2);
                zE3 = i0Var.e(iV0);
                objU21 = i0Var.U();
                if (zE3) {
                    objU21 = new in.swiggy.android.cappingsdk.data.dao.b(iV0, 2);
                    i0Var.t0(objU21);
                } else {
                    objU21 = new in.swiggy.android.cappingsdk.data.dao.b(iV0, 2);
                    i0Var.t0(objU21);
                }
                androidx.compose.animation.f0 f0VarP16 = androidx.compose.animation.c0.p(w1VarI1111, (Function1) objU21);
                w1 w1VarI1112 = androidx.compose.animation.core.c.i(MlKitException.LOW_LIGHT_AUTO_EXPOSURE_COMPUTATION_FAILURE, 0, xVar12, 2);
                zE4 = i0Var.e(iV0);
                objU22 = i0Var.U();
                if (zE4) {
                    objU22 = new in.swiggy.android.cappingsdk.data.dao.b(iV0, 2);
                    i0Var.t0(objU22);
                } else {
                    objU22 = new in.swiggy.android.cappingsdk.data.dao.b(iV0, 2);
                    i0Var.t0(objU22);
                }
                eVar2 = eVar;
                androidx.compose.animation.o.d(z10, qVarE16, f0VarP16, androidx.compose.animation.c0.s(w1VarI1112, (Function1) objU22), null, androidx.compose.runtime.internal.g.d(-1291763006, new androidx.compose.foundation.contextmenu.i(15, h1Var3, eVar2), i0Var), i0Var, 196608, 16);
            } else {
                eVar2 = eVar;
                i0Var.j0(1648789590);
            }
            i0Var.v();
            tVar2 = tVar;
            if (xVar == null) {
                xVar2 = xVar;
                i0Var.j0(1648789590);
            } else {
                xVar2 = xVar;
                i0Var.j0(1648789590);
            }
            i0Var.v();
            c(wVar2.a(r8, gVar2), i0Var, 0);
            in.swiggy.android.compose.search.result.overlays.l.b(nVar.c(), nVar.d(), function4, com.facebook.appevents.codeless.i.L(n2.d(r8), 100.0f), i0Var, ((i15 >> 6) & 896) | 3072);
            i0Var.u();
        } else {
            xVar2 = xVar;
            tVar2 = tVar;
            i0Var = i0Var2;
            i0Var.c0();
            qVar2 = qVar;
        }
        y1 y1VarW = i0Var.w();
        if (y1VarW != null) {
            final in.swiggy.android.compose.mrocart.t tVar3 = tVar2;
            final in.swiggy.android.compose.mrocart.x xVar13 = xVar2;
            final in.swiggy.android.compose.search.cart.e eVar5 = eVar2;
            final androidx.compose.ui.q qVar3 = qVar2;
            y1VarW.e(new Function2(list, rVar, list2, aVar, rVar2, function1, function0, aVar2, dVar, qVar3, z, h0Var, gVar, q0Var, t0Var, fVar, f0Var, r0Var, z2, function2, e0Var, nVar, function3, function4, function5, dVar2, fVar2, function6, function7, function8, eVar5, z3, bool, tVar3, xVar13, str, function9, function10, e1Var, map, map2, z4, i2) { // from class: in.swiggy.android.compose.search.screen.z
                public final /* synthetic */ in.swiggy.android.compose.search.result.actions.d A;
                public final /* synthetic */ in.swiggy.android.compose.search.result.veg.f B;
                public final /* synthetic */ Function0 C;
                public final /* synthetic */ Function1 D;
                public final /* synthetic */ Function0 E;
                public final /* synthetic */ in.swiggy.android.compose.search.cart.e F;
                public final /* synthetic */ boolean G;
                public final /* synthetic */ Boolean H;
                public final /* synthetic */ in.swiggy.android.compose.mrocart.t I;
                public final /* synthetic */ in.swiggy.android.compose.mrocart.x J;
                public final /* synthetic */ String K;
                public final /* synthetic */ Function0 L;
                public final /* synthetic */ Function2 M;
                public final /* synthetic */ e1 N;
                public final /* synthetic */ Map O;
                public final /* synthetic */ Map P;
                public final /* synthetic */ boolean Q;
                public final /* synthetic */ List b;

                /* JADX INFO: renamed from: c, reason: collision with root package name */
                public final /* synthetic */ in.swiggy.android.compose.search.suggestion.r f37450c;

                /* JADX INFO: renamed from: d, reason: collision with root package name */
                public final /* synthetic */ List f37451d;

                /* JADX INFO: renamed from: e, reason: collision with root package name */
                public final /* synthetic */ in.swiggy.android.widget.compose.factory.a f37452e;

                /* JADX INFO: renamed from: f, reason: collision with root package name */
                public final /* synthetic */ androidx.compose.ui.focus.r f37453f;

                /* JADX INFO: renamed from: g, reason: collision with root package name */
                public final /* synthetic */ Function1 f37454g;

                /* JADX INFO: renamed from: h, reason: collision with root package name */
                public final /* synthetic */ Function0 f37455h;

                /* JADX INFO: renamed from: i, reason: collision with root package name */
                public final /* synthetic */ in.swiggy.android.compose.search.result.filters.a f37456i;

                /* JADX INFO: renamed from: j, reason: collision with root package name */
                public final /* synthetic */ d f37457j;

                /* JADX INFO: renamed from: k, reason: collision with root package name */
                public final /* synthetic */ androidx.compose.ui.q f37458k;

                /* JADX INFO: renamed from: l, reason: collision with root package name */
                public final /* synthetic */ boolean f37459l;

                /* JADX INFO: renamed from: m, reason: collision with root package name */
                public final /* synthetic */ h0 f37460m;
                public final /* synthetic */ in.swiggy.android.compose.search.result.loading.g n;
                public final /* synthetic */ q0 o;
                public final /* synthetic */ t0 p;
                public final /* synthetic */ in.swiggy.android.compose.search.result.overlays.f q;
                public final /* synthetic */ in.swiggy.android.compose.search.result.overlays.f0 r;
                public final /* synthetic */ r0 s;
                public final /* synthetic */ boolean t;
                public final /* synthetic */ Function1 u;
                public final /* synthetic */ in.swiggy.android.compose.search.result.overlays.e0 v;
                public final /* synthetic */ in.swiggy.android.compose.search.result.overlays.n w;
                public final /* synthetic */ Function0 x;
                public final /* synthetic */ Function1 y;
                public final /* synthetic */ Function0 z;

                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj3, Object obj4) {
                    ((Integer) obj4).getClass();
                    int iT = androidx.compose.runtime.j.t(134414337);
                    a.d(this.f37449a, this.b, this.f37450c, this.f37451d, this.f37452e, this.f37453f, this.f37454g, this.f37455h, this.f37456i, this.f37457j, this.f37458k, this.f37459l, this.f37460m, this.n, this.o, this.p, this.q, this.r, this.s, this.t, this.u, this.v, this.w, this.x, this.y, this.z, this.A, this.B, this.C, this.D, this.E, this.F, this.G, this.H, this.I, this.J, this.K, this.L, this.M, this.N, this.O, this.P, this.Q, (androidx.compose.runtime.m) obj3, iT);
                    return Unit.f87273a;
                }
            });
        }
    }

    public static final Float e(h1 h1Var) {
        return (Float) h1Var.getValue();
    }

    public static final Float f(h1 h1Var) {
        return (Float) h1Var.getValue();
    }

    public static final in.swiggy.dls.componentkit.basecrouton.models.i g(h1 h1Var) {
        return (in.swiggy.dls.componentkit.basecrouton.models.i) h1Var.getValue();
    }

    public static final void h(e1 e1Var, boolean z, androidx.compose.runtime.m mVar, int i2) {
        int i3;
        i0 i0Var = (i0) mVar;
        i0Var.l0(1294583441);
        if ((i2 & 6) == 0) {
            i3 = ((i2 & 8) == 0 ? i0Var.g(e1Var) : i0Var.i(e1Var) ? 4 : 2) | i2;
        } else {
            i3 = i2;
        }
        if ((i2 & 48) == 0) {
            i3 |= i0Var.h(z) ? 32 : 16;
        }
        int i4 = 0;
        if (i0Var.Z(i3 & 1, (i3 & 19) != 18)) {
            i0Var.j0(468356887);
            in.swiggy.android.dls.compose.theme.w wVar = (in.swiggy.android.dls.compose.theme.w) i0Var.k(in.swiggy.android.dls.compose.theme.i0.b);
            i0Var.s(false);
            long jQ1 = wVar.Q1();
            e1Var.getClass();
            if (e1Var.equals(b1.f36082a) && z) {
                jQ1 = androidx.compose.ui.graphics.a0.c(0.75f, in.swiggy.android.dls.compose.theme.a.Y, 14);
            }
            androidx.compose.foundation.layout.r.a(androidx.compose.foundation.p.d(n2.f3607c, jQ1, androidx.compose.ui.graphics.i0.b), i0Var, 0);
        } else {
            i0Var.c0();
        }
        y1 y1VarW = i0Var.w();
        if (y1VarW != null) {
            y1VarW.f6839d = new a0(i2, z, e1Var, i4);
        }
    }

    /* JADX WARN: Code duplicated, block: B:138:0x0299  */
    public static final void i(f1 f1Var, boolean z, in.swiggy.android.compose.search.result.loading.g gVar, boolean z2, androidx.compose.ui.focus.r rVar, Function1 function1, Function1 function2, in.swiggy.android.compose.search.result.overlays.o oVar, Function0 function0, Function0 function3, in.swiggy.android.compose.search.result.veg.f fVar, Function0 function4, Function1 function5, Function0 function6, androidx.compose.runtime.m mVar, int i2, int i3) {
        int i4;
        i0 i0Var;
        float f2;
        androidx.compose.foundation.shape.f fVarB;
        boolean z3;
        i0 i0Var2 = (i0) mVar;
        i0Var2.l0(1735603222);
        int i5 = (i0Var2.i(f1Var) ? 4 : 2) | i2 | (i0Var2.h(z) ? 32 : 16);
        if ((i2 & 384) == 0) {
            i5 |= (i2 & 512) == 0 ? i0Var2.g(gVar) : i0Var2.i(gVar) ? 256 : 128;
        }
        int i6 = i2 & 3072;
        int i7 = Barcode.FORMAT_PDF417;
        if (i6 == 0) {
            i5 |= i0Var2.h(z2) ? 2048 : 1024;
        }
        if ((i2 & 24576) == 0) {
            i5 |= i0Var2.g(rVar) ? 16384 : 8192;
        }
        if ((i2 & 196608) == 0) {
            i5 |= i0Var2.i(function1) ? 131072 : Streams.DEFAULT_BUFFER_SIZE;
        }
        int i8 = i5 | (i0Var2.g(oVar) ? 8388608 : 4194304);
        if ((i2 & 100663296) == 0) {
            i8 |= i0Var2.i(function0) ? 67108864 : 33554432;
        }
        if ((i2 & 805306368) == 0) {
            i8 |= i0Var2.i(function3) ? 536870912 : 268435456;
        }
        if ((i3 & 6) == 0) {
            i4 = i3 | (i0Var2.g(fVar) ? 4 : 2);
        } else {
            i4 = i3;
        }
        if ((i3 & 48) == 0) {
            i4 |= i0Var2.i(function4) ? 32 : 16;
        }
        if ((i3 & 384) == 0) {
            i4 |= i0Var2.i(function5) ? 256 : 128;
        }
        if ((i3 & 3072) == 0) {
            if (!i0Var2.i(function6)) {
                i7 = 1024;
            }
            i4 |= i7;
        }
        int i9 = i4;
        if (i0Var2.Z(i8 & 1, ((i8 & 306783379) == 306783378 && (i9 & 1171) == 1170) ? false : true)) {
            e1 e1Var = f1Var.b;
            e1 e1Var2 = f1Var.b;
            in.swiggy.android.compose.search.core.z0 z0Var = f1Var.f36096a;
            Long l2 = f1Var.n;
            String str = f1Var.f36103i;
            String str2 = f1Var.f36107m;
            d1 d1Var = d1.f36088a;
            if (Intrinsics.e(e1Var, d1Var) && Intrinsics.e(str2, str)) {
                long j2 = z0Var.f36161g;
                if (l2 != null) {
                    int i10 = (l2.longValue() > j2 ? 1 : (l2.longValue() == j2 ? 0 : -1));
                }
            }
            boolean z4 = Intrinsics.e(e1Var2, b1.f36082a) && f1Var.f36097c && !z;
            boolean z5 = gVar instanceof in.swiggy.android.compose.search.result.loading.d;
            if (z4) {
                i0Var2.j0(-1754358211);
                i0Var2.j0(49132942);
                androidx.compose.runtime.z2 z2Var = in.swiggy.android.dls.compose.theme.y.f44895a;
                in.swiggy.android.dls.compose.theme.x xVar = (in.swiggy.android.dls.compose.theme.x) i0Var2.k(z2Var);
                i0Var2.s(false);
                xVar.getClass();
                i0Var2.j0(49132942);
                in.swiggy.android.dls.compose.theme.x xVar2 = (in.swiggy.android.dls.compose.theme.x) i0Var2.k(z2Var);
                i0Var2.s(false);
                xVar2.getClass();
                f2 = in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO;
                fVarB = androidx.compose.foundation.shape.g.d(in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, 24.0f, 24.0f, 3);
                i0Var2.s(false);
            } else {
                f2 = in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO;
                i0Var2.j0(-1754207644);
                i0Var2.s(false);
                fVarB = androidx.compose.foundation.shape.g.b(in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO);
            }
            float f3 = z4 ? 12.0f : f2;
            androidx.compose.ui.n nVar = androidx.compose.ui.n.b;
            androidx.compose.ui.q qVarJ = in.swiggy.android.widget.compose.kit.e.j(androidx.compose.ui.draw.n.a(n2.e(nVar, 1.0f), fVarB), "searchHeaderLayout");
            i0Var2.j0(468356887);
            androidx.compose.runtime.z2 z2Var2 = in.swiggy.android.dls.compose.theme.i0.b;
            in.swiggy.android.dls.compose.theme.w wVar = (in.swiggy.android.dls.compose.theme.w) i0Var2.k(z2Var2);
            i0Var2.s(false);
            long jQ1 = wVar.Q1();
            u0 u0Var = androidx.compose.ui.graphics.i0.b;
            androidx.compose.ui.q qVarO = androidx.compose.foundation.layout.k.o(androidx.compose.foundation.p.d(qVarJ, jQ1, u0Var), in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, f3, 7);
            z0 z0VarD = androidx.compose.foundation.layout.r.d(androidx.compose.ui.b.f6879a, false);
            int iHashCode = Long.hashCode(i0Var2.T);
            androidx.compose.runtime.internal.k kVarM = i0Var2.m();
            androidx.compose.ui.q qVarD = androidx.compose.ui.j.d(i0Var2, qVarO);
            androidx.compose.ui.node.g.N0.getClass();
            Function0 function7 = androidx.compose.ui.node.f.b;
            i0Var2.n0();
            if (i0Var2.S) {
                i0Var2.l(function7);
            } else {
                i0Var2.w0();
            }
            androidx.compose.runtime.j.r(i0Var2, z0VarD, androidx.compose.ui.node.f.f7797g);
            androidx.compose.runtime.j.r(i0Var2, kVarM, androidx.compose.ui.node.f.f7796f);
            androidx.compose.runtime.j.r(i0Var2, Integer.valueOf(iHashCode), androidx.compose.ui.node.f.f7800j);
            androidx.compose.runtime.j.q(i0Var2, androidx.compose.ui.node.f.f7801k);
            androidx.compose.runtime.j.r(i0Var2, qVarD, androidx.compose.ui.node.f.f7794d);
            androidx.compose.ui.q qVarE = n2.e(nVar, 1.0f);
            WeakHashMap weakHashMap = androidx.compose.foundation.layout.y2.v;
            androidx.compose.ui.q qVarO2 = z2.o(qVarE, com.moengage.core.internal.utils.a.q(i0Var2).f3697f);
            i0Var2.j0(468356887);
            in.swiggy.android.dls.compose.theme.w wVar2 = (in.swiggy.android.dls.compose.theme.w) i0Var2.k(z2Var2);
            i0Var2.s(false);
            androidx.compose.foundation.layout.r.a(androidx.compose.foundation.p.d(qVarO2, wVar2.Q1(), u0Var), i0Var2, 0);
            if (Intrinsics.e(e1Var2, d1Var) && Intrinsics.e(str2, str)) {
                long j3 = z0Var.f36161g;
                if (l2 != null && l2.longValue() == j3) {
                    z3 = true;
                } else {
                    z3 = false;
                }
            } else {
                z3 = false;
            }
            boolean z6 = f1Var.o;
            in.swiggy.android.compose.search.core.z0 z0Var2 = f1Var.f36096a;
            in.swiggy.android.search.query.compose.q qVar = f1Var.f36098d;
            androidx.compose.ui.q qVarE2 = n2.e(nVar, 1.0f);
            boolean z7 = (458752 & i8) == 131072;
            Object objU = i0Var2.U();
            if (z7 || objU == androidx.compose.runtime.l.f6605a) {
                objU = new in.swiggy.address.formV2.ui.common.d(10, function1);
                i0Var2.t0(objU);
            }
            int i11 = i8 >> 3;
            int i12 = i9 >> 3;
            g0.b(z0Var2, qVar, rVar, function1, (Function0) objU, function2, oVar, function0, function3, fVar, function4, function5, function6, z2, z3, z6, z5, qVarE2, i0Var2, ((i8 >> 6) & 8064) | 196608 | (3670016 & i11) | (29360128 & i11) | (i11 & 234881024) | ((i9 << 27) & 1879048192), (i12 & 896) | (i12 & 14) | 12582912 | (i12 & 112) | (i8 & 7168));
            i0Var = i0Var2;
            i0Var.s(true);
        } else {
            i0Var = i0Var2;
            i0Var.c0();
        }
        y1 y1VarW = i0Var.w();
        if (y1VarW != null) {
            y1VarW.f6839d = new in.swiggy.android.widget.lottie.compose.e(f1Var, z, gVar, z2, rVar, function1, function2, oVar, function0, function3, fVar, function4, function5, function6, i2, i3);
        }
    }

    public static final androidx.compose.ui.q j(androidx.compose.ui.q qVar, Function0 function0) {
        qVar.getClass();
        function0.getClass();
        return androidx.compose.ui.input.pointer.f0.a(qVar, function0, new b0(0, function0));
    }
}
