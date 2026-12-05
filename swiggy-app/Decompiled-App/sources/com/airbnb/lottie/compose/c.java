package com.airbnb.lottie.compose;

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Matrix;
import android.graphics.Rect;
import androidx.compose.foundation.f2;
import androidx.compose.foundation.t1;
import androidx.compose.runtime.h1;
import androidx.compose.runtime.i0;
import androidx.compose.runtime.w0;
import androidx.compose.runtime.w2;
import androidx.compose.runtime.y1;
import androidx.compose.ui.graphics.y;
import androidx.compose.ui.layout.x1;
import androidx.compose.ui.platform.AndroidCompositionLocals_androidKt;
import androidx.core.view.d2;
import com.airbnb.lottie.AsyncUpdates;
import com.airbnb.lottie.LottieFeatureFlag;
import com.airbnb.lottie.RenderMode;
import com.airbnb.lottie.d0;
import com.airbnb.lottie.x;
import com.google.mlkit.vision.barcode.common.Barcode;
import com.newrelic.agent.android.util.Streams;
import java.util.HashMap;
import java.util.Iterator;
import java.util.Map;
import java.util.concurrent.Semaphore;
import java.util.concurrent.ThreadPoolExecutor;
import kotlin.Unit;
import kotlin.coroutines.intrinsics.CoroutineSingletons;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.o0;
import org.npci.upi.security.pinactivitycomponent.CLConstants;

/* JADX INFO: loaded from: classes3.dex */
public abstract class c {
    public static final void a(final com.airbnb.lottie.j jVar, final float f2, final androidx.compose.ui.q qVar, androidx.compose.runtime.m mVar, final int i2) {
        i0 i0Var = (i0) mVar;
        i0Var.l0(1170781710);
        final RenderMode renderMode = RenderMode.AUTOMATIC;
        androidx.compose.ui.g gVar = androidx.compose.ui.b.f6882e;
        final AsyncUpdates asyncUpdates = AsyncUpdates.AUTOMATIC;
        i0Var.k0(185155711);
        boolean zD = i0Var.d(f2);
        Object objU = i0Var.U();
        if (zD || objU == androidx.compose.runtime.l.f6605a) {
            objU = new Function0<Float>() { // from class: com.airbnb.lottie.compose.LottieAnimationKt$LottieAnimation$4$1
                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                {
                    super(0);
                }

                @Override // kotlin.jvm.functions.Function0
                public final Object invoke() {
                    return Float.valueOf(f2);
                }
            };
            i0Var.t0(objU);
        }
        i0Var.s(false);
        c(jVar, (Function0) objU, qVar, false, false, true, false, renderMode, false, null, gVar, androidx.compose.ui.layout.o.b, true, false, null, asyncUpdates, false, i0Var, (i2 & 896) | 1073741832, 0, 24576);
        y1 y1VarW = i0Var.w();
        if (y1VarW != null) {
            y1VarW.f6839d = new Function2<androidx.compose.runtime.m, Integer, Unit>(f2, qVar, renderMode, asyncUpdates, i2) { // from class: com.airbnb.lottie.compose.LottieAnimationKt$LottieAnimation$5

                /* JADX INFO: renamed from: c, reason: collision with root package name */
                public final /* synthetic */ float f14206c;

                /* JADX INFO: renamed from: d, reason: collision with root package name */
                public final /* synthetic */ androidx.compose.ui.q f14207d;

                /* JADX INFO: renamed from: e, reason: collision with root package name */
                public final /* synthetic */ int f14208e;

                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                {
                    super(2);
                    this.f14208e = i2;
                }

                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    ((Number) obj2).intValue();
                    int iT = androidx.compose.runtime.j.t(this.f14208e | 1);
                    c.a(this.b, this.f14206c, this.f14207d, (androidx.compose.runtime.m) obj, iT);
                    return Unit.f87273a;
                }
            };
        }
    }

    public static final void b(final com.airbnb.lottie.j jVar, androidx.compose.ui.q qVar, boolean z, k kVar, int i2, boolean z2, androidx.compose.ui.layout.p pVar, boolean z3, androidx.compose.runtime.m mVar, final int i3, final int i4, final int i5) {
        i0 i0Var = (i0) mVar;
        i0Var.l0(1331239405);
        androidx.compose.ui.q qVar2 = (i5 & 2) != 0 ? androidx.compose.ui.n.b : qVar;
        boolean z4 = (i5 & 4) != 0 ? true : z;
        final k kVar2 = (i5 & 16) != 0 ? null : kVar;
        int i6 = (i5 & 64) != 0 ? 1 : i2;
        boolean z5 = (i5 & 256) != 0 ? false : z2;
        final RenderMode renderMode = RenderMode.AUTOMATIC;
        androidx.compose.ui.g gVar = androidx.compose.ui.b.f6882e;
        androidx.compose.ui.layout.p pVar2 = (65536 & i5) != 0 ? androidx.compose.ui.layout.o.b : pVar;
        boolean z6 = (131072 & i5) != 0 ? true : z3;
        final AsyncUpdates asyncUpdates = AsyncUpdates.AUTOMATIC;
        final boolean z7 = z4;
        final int i7 = i6;
        final f fVarA = b.a(jVar, z7, true, false, kVar2, 1.0f, i7, i0Var, 896);
        i0Var.k0(185157769);
        boolean zG = i0Var.g(fVarA);
        Object objU = i0Var.U();
        if (zG || objU == androidx.compose.runtime.l.f6605a) {
            objU = new Function0<Float>() { // from class: com.airbnb.lottie.compose.LottieAnimationKt$LottieAnimation$6$1
                {
                    super(0);
                }

                @Override // kotlin.jvm.functions.Function0
                public final Object invoke() {
                    return Float.valueOf(((Number) fVarA.getValue()).floatValue());
                }
            };
            i0Var.t0(objU);
        }
        i0Var.s(false);
        int i8 = i3 >> 12;
        int i9 = i4 >> 15;
        c(jVar, (Function0) objU, qVar2, false, z5, true, false, renderMode, false, null, gVar, pVar2, z6, false, null, asyncUpdates, false, i0Var, ((i3 << 3) & 896) | 1073741832 | (i8 & 7168) | (57344 & i8) | (i8 & 458752), 32768 | (i9 & 112) | (i9 & 896), 0);
        final androidx.compose.ui.layout.p pVar3 = pVar2;
        final boolean z8 = z6;
        y1 y1VarW = i0Var.w();
        if (y1VarW != null) {
            final androidx.compose.ui.q qVar3 = qVar2;
            final boolean z9 = z5;
            y1VarW.f6839d = new Function2<androidx.compose.runtime.m, Integer, Unit>(qVar3, z7, kVar2, i7, z9, renderMode, pVar3, z8, asyncUpdates, i3, i4, i5) { // from class: com.airbnb.lottie.compose.LottieAnimationKt$LottieAnimation$7

                /* JADX INFO: renamed from: c, reason: collision with root package name */
                public final /* synthetic */ androidx.compose.ui.q f14209c;

                /* JADX INFO: renamed from: d, reason: collision with root package name */
                public final /* synthetic */ boolean f14210d;

                /* JADX INFO: renamed from: e, reason: collision with root package name */
                public final /* synthetic */ k f14211e;

                /* JADX INFO: renamed from: f, reason: collision with root package name */
                public final /* synthetic */ int f14212f;

                /* JADX INFO: renamed from: g, reason: collision with root package name */
                public final /* synthetic */ boolean f14213g;

                /* JADX INFO: renamed from: h, reason: collision with root package name */
                public final /* synthetic */ androidx.compose.ui.layout.p f14214h;

                /* JADX INFO: renamed from: i, reason: collision with root package name */
                public final /* synthetic */ boolean f14215i;

                /* JADX INFO: renamed from: j, reason: collision with root package name */
                public final /* synthetic */ int f14216j;

                /* JADX INFO: renamed from: k, reason: collision with root package name */
                public final /* synthetic */ int f14217k;

                /* JADX INFO: renamed from: l, reason: collision with root package name */
                public final /* synthetic */ int f14218l;

                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                {
                    super(2);
                    this.f14214h = pVar3;
                    this.f14215i = z8;
                    this.f14216j = i3;
                    this.f14217k = i4;
                    this.f14218l = i5;
                }

                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    ((Number) obj2).intValue();
                    c.b(this.b, this.f14209c, this.f14210d, this.f14211e, this.f14212f, this.f14213g, this.f14214h, this.f14215i, (androidx.compose.runtime.m) obj, androidx.compose.runtime.j.t(this.f14216j | 1), androidx.compose.runtime.j.t(this.f14217k), this.f14218l);
                    return Unit.f87273a;
                }
            };
        }
    }

    public static final void c(final com.airbnb.lottie.j jVar, final Function0 function0, androidx.compose.ui.q qVar, boolean z, boolean z2, boolean z3, boolean z4, RenderMode renderMode, boolean z5, t tVar, androidx.compose.ui.c cVar, androidx.compose.ui.layout.p pVar, boolean z6, boolean z7, Map map, AsyncUpdates asyncUpdates, boolean z8, androidx.compose.runtime.m mVar, final int i2, final int i3, final int i4) {
        function0.getClass();
        i0 i0Var = (i0) mVar;
        i0Var.l0(382909894);
        final androidx.compose.ui.q qVar2 = (i4 & 4) != 0 ? androidx.compose.ui.n.b : qVar;
        final boolean z9 = (i4 & 8) != 0 ? false : z;
        final boolean z10 = (i4 & 16) != 0 ? false : z2;
        final boolean z11 = (i4 & 32) != 0 ? true : z3;
        boolean z12 = (i4 & 64) != 0 ? false : z4;
        RenderMode renderMode2 = (i4 & 128) != 0 ? RenderMode.AUTOMATIC : renderMode;
        final boolean z13 = (i4 & 256) != 0 ? false : z5;
        t tVar2 = (i4 & 512) != 0 ? null : tVar;
        androidx.compose.ui.c cVar2 = (i4 & 1024) != 0 ? androidx.compose.ui.b.f6882e : cVar;
        androidx.compose.ui.layout.p pVar2 = (i4 & Barcode.FORMAT_PDF417) != 0 ? androidx.compose.ui.layout.o.b : pVar;
        final boolean z14 = (i4 & 4096) != 0 ? true : z6;
        final boolean z15 = (i4 & 8192) != 0 ? false : z7;
        final Map map2 = (i4 & 16384) != 0 ? null : map;
        AsyncUpdates asyncUpdates2 = (32768 & i4) != 0 ? AsyncUpdates.AUTOMATIC : asyncUpdates;
        boolean z16 = (i4 & Streams.DEFAULT_BUFFER_SIZE) != 0 ? false : z8;
        i0Var.k0(185152185);
        Object objU = i0Var.U();
        w0 w0Var = androidx.compose.runtime.l.f6605a;
        if (objU == w0Var) {
            objU = new x();
            i0Var.t0(objU);
        }
        final x xVar = (x) objU;
        i0Var.s(false);
        i0Var.k0(185152232);
        Object objU2 = i0Var.U();
        if (objU2 == w0Var) {
            objU2 = new Matrix();
            i0Var.t0(objU2);
        }
        final Matrix matrix = (Matrix) objU2;
        i0Var.s(false);
        i0Var.k0(185152312);
        boolean zG = i0Var.g(jVar);
        Object objU3 = i0Var.U();
        if (zG || objU3 == w0Var) {
            objU3 = androidx.compose.runtime.t.p(null);
            i0Var.t0(objU3);
        }
        final h1 h1Var = (h1) objU3;
        i0Var.s(false);
        i0Var.k0(185152364);
        if (jVar == null || jVar.b() == in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO) {
            final boolean z17 = z13;
            final AsyncUpdates asyncUpdates3 = asyncUpdates2;
            final boolean z18 = z12;
            final RenderMode renderMode3 = renderMode2;
            final androidx.compose.ui.c cVar3 = cVar2;
            final boolean z19 = z10;
            final boolean z20 = z15;
            final t tVar3 = tVar2;
            final androidx.compose.ui.layout.p pVar3 = pVar2;
            final boolean z21 = z14;
            final boolean z22 = z16;
            androidx.compose.foundation.layout.r.a(qVar2, i0Var, (i2 >> 6) & 14);
            i0Var.s(false);
            y1 y1VarW = i0Var.w();
            if (y1VarW != null) {
                y1VarW.f6839d = new Function2<androidx.compose.runtime.m, Integer, Unit>() { // from class: com.airbnb.lottie.compose.LottieAnimationKt$LottieAnimation$1
                    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                    {
                        super(2);
                    }

                    @Override // kotlin.jvm.functions.Function2
                    public final Object invoke(Object obj, Object obj2) {
                        ((Number) obj2).intValue();
                        int iT = androidx.compose.runtime.j.t(i2 | 1);
                        int iT2 = androidx.compose.runtime.j.t(i3);
                        int i5 = i4;
                        c.c(jVar, function0, qVar2, z9, z19, z11, z18, renderMode3, z17, tVar3, cVar3, pVar3, z21, z20, map2, asyncUpdates3, z22, (androidx.compose.runtime.m) obj, iT, iT2, i5);
                        return Unit.f87273a;
                    }
                };
                return;
            }
            return;
        }
        i0Var.s(false);
        final androidx.compose.ui.c cVar4 = cVar2;
        final t tVar4 = tVar2;
        final Rect rect = jVar.f14299k;
        final Context context = (Context) i0Var.k(AndroidCompositionLocals_androidKt.b);
        int iWidth = rect.width();
        int iHeight = rect.height();
        qVar2.getClass();
        androidx.compose.ui.q qVarThen = qVar2.then(new g(iWidth, iHeight));
        final androidx.compose.ui.layout.p pVar4 = pVar2;
        final androidx.compose.ui.q qVar3 = qVar2;
        final boolean z23 = z9;
        final Map map3 = map2;
        final boolean z24 = z11;
        final boolean z25 = z12;
        final RenderMode renderMode4 = renderMode2;
        final AsyncUpdates asyncUpdates4 = asyncUpdates2;
        final boolean z26 = z16;
        Function1<androidx.compose.ui.graphics.drawscope.d, Unit> function1 = new Function1<androidx.compose.ui.graphics.drawscope.d, Unit>() { // from class: com.airbnb.lottie.compose.LottieAnimationKt$LottieAnimation$2
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(1);
            }

            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                int i5;
                androidx.compose.ui.graphics.drawscope.d dVar = (androidx.compose.ui.graphics.drawscope.d) obj;
                dVar.getClass();
                y yVarK = dVar.x0().k();
                Rect rect2 = rect;
                long jD = com.bumptech.glide.e.d(rect2.width(), rect2.height());
                long jB = com.facebook.appevents.cloudbridge.c.b(kotlin.math.c.b(androidx.compose.ui.geometry.e.d(dVar.h())), kotlin.math.c.b(androidx.compose.ui.geometry.e.b(dVar.h())));
                long jA = pVar4.a(jD, dVar.h());
                float fD = androidx.compose.ui.geometry.e.d(jD);
                int i6 = x1.f7733a;
                int i7 = (int) (jA >> 32);
                int i8 = (int) (jA & 4294967295L);
                long jA2 = cVar4.a(com.facebook.appevents.cloudbridge.c.b((int) (Float.intBitsToFloat(i7) * fD), (int) (Float.intBitsToFloat(i8) * androidx.compose.ui.geometry.e.b(jD))), jB, dVar.getLayoutDirection());
                Matrix matrix2 = matrix;
                matrix2.reset();
                matrix2.preTranslate((int) (jA2 >> 32), (int) (jA2 & 4294967295L));
                matrix2.preScale(Float.intBitsToFloat(i7), Float.intBitsToFloat(i8));
                LottieFeatureFlag lottieFeatureFlag = LottieFeatureFlag.MergePathsApi19;
                x xVar2 = xVar;
                xVar2.h(lottieFeatureFlag, z25);
                xVar2.f14597e = z26;
                xVar2.y = renderMode4;
                xVar2.e();
                xVar2.O = asyncUpdates4;
                xVar2.r(jVar);
                Map map4 = xVar2.f14603k;
                Map map5 = map3;
                if (map5 != map4) {
                    xVar2.f14603k = map5;
                    xVar2.invalidateSelf();
                }
                h1 h1Var2 = h1Var;
                t tVar5 = (t) h1Var2.getValue();
                t tVar6 = tVar4;
                if (tVar6 != tVar5) {
                    t tVar7 = (t) h1Var2.getValue();
                    if (tVar7 != null) {
                        for (u uVar : tVar7.f14261a) {
                            xVar2.a(uVar.b, uVar.f14270a, null);
                        }
                        for (u uVar2 : tVar7.b) {
                            xVar2.a(uVar2.b, uVar2.f14270a, null);
                        }
                        for (u uVar3 : tVar7.f14262c) {
                            xVar2.a(uVar3.b, uVar3.f14270a, null);
                        }
                        for (u uVar4 : tVar7.f14263d) {
                            xVar2.a(uVar4.b, uVar4.f14270a, null);
                        }
                        for (u uVar5 : tVar7.f14264e) {
                            xVar2.a(uVar5.b, uVar5.f14270a, null);
                        }
                        for (u uVar6 : tVar7.f14265f) {
                            xVar2.a(uVar6.b, uVar6.f14270a, null);
                        }
                        for (u uVar7 : tVar7.f14266g) {
                            xVar2.a(uVar7.b, uVar7.f14270a, null);
                        }
                        for (u uVar8 : tVar7.f14267h) {
                            xVar2.a(uVar8.b, uVar8.f14270a, null);
                        }
                        for (u uVar9 : tVar7.f14268i) {
                            xVar2.a(uVar9.b, uVar9.f14270a, null);
                        }
                        for (u uVar10 : tVar7.f14269j) {
                            xVar2.a(uVar10.b, uVar10.f14270a, null);
                        }
                    }
                    if (tVar6 != null) {
                        Iterator it = tVar6.f14261a.iterator();
                        while (true) {
                            i5 = 2;
                            if (!it.hasNext()) {
                                break;
                            }
                            u uVar11 = (u) it.next();
                            xVar2.a(uVar11.b, uVar11.f14270a, new com.airbnb.lottie.g(uVar11.f14271c, i5));
                        }
                        for (u uVar12 : tVar6.b) {
                            xVar2.a(uVar12.b, uVar12.f14270a, new com.airbnb.lottie.g(uVar12.f14271c, i5));
                        }
                        for (u uVar13 : tVar6.f14262c) {
                            xVar2.a(uVar13.b, uVar13.f14270a, new com.airbnb.lottie.g(uVar13.f14271c, i5));
                        }
                        for (u uVar14 : tVar6.f14263d) {
                            xVar2.a(uVar14.b, uVar14.f14270a, new com.airbnb.lottie.g(uVar14.f14271c, i5));
                        }
                        for (u uVar15 : tVar6.f14264e) {
                            xVar2.a(uVar15.b, uVar15.f14270a, new com.airbnb.lottie.g(uVar15.f14271c, i5));
                        }
                        for (u uVar16 : tVar6.f14265f) {
                            xVar2.a(uVar16.b, uVar16.f14270a, new com.airbnb.lottie.g(uVar16.f14271c, i5));
                        }
                        for (u uVar17 : tVar6.f14266g) {
                            xVar2.a(uVar17.b, uVar17.f14270a, new com.airbnb.lottie.g(uVar17.f14271c, i5));
                        }
                        for (u uVar18 : tVar6.f14267h) {
                            xVar2.a(uVar18.b, uVar18.f14270a, new com.airbnb.lottie.g(uVar18.f14271c, i5));
                        }
                        for (u uVar19 : tVar6.f14268i) {
                            xVar2.a(uVar19.b, uVar19.f14270a, new com.airbnb.lottie.g(uVar19.f14271c, i5));
                        }
                        for (u uVar20 : tVar6.f14269j) {
                            xVar2.a(uVar20.b, uVar20.f14270a, new com.airbnb.lottie.g(uVar20.f14271c, i5));
                        }
                    }
                    h1Var2.setValue(tVar6);
                }
                boolean z27 = xVar2.u;
                boolean z28 = z23;
                if (z27 != z28) {
                    xVar2.u = z28;
                    com.airbnb.lottie.model.layer.d dVar2 = xVar2.r;
                    if (dVar2 != null) {
                        dVar2.q(z28);
                    }
                }
                xVar2.v = z10;
                xVar2.w = z24;
                xVar2.p = z13;
                boolean z29 = xVar2.q;
                boolean z30 = z14;
                if (z30 != z29) {
                    xVar2.q = z30;
                    com.airbnb.lottie.model.layer.d dVar3 = xVar2.r;
                    if (dVar3 != null) {
                        dVar3.L = z30;
                    }
                    xVar2.invalidateSelf();
                }
                boolean z31 = xVar2.x;
                boolean z32 = z15;
                if (z32 != z31) {
                    xVar2.x = z32;
                    xVar2.invalidateSelf();
                }
                Iterator it2 = x.V.iterator();
                com.airbnb.lottie.model.h hVarD = null;
                while (it2.hasNext()) {
                    hVarD = xVar2.f14594a.d((String) it2.next());
                    if (hVarD != null) {
                        break;
                    }
                }
                if (xVar2.b(context) || hVarD == null) {
                    xVar2.A(((Number) function0.invoke()).floatValue());
                } else {
                    xVar2.A(hVarD.b);
                }
                xVar2.setBounds(0, 0, rect2.width(), rect2.height());
                Canvas canvasA = androidx.compose.ui.graphics.d.a(yVarK);
                com.airbnb.lottie.u uVar21 = xVar2.S;
                ThreadPoolExecutor threadPoolExecutor = x.W;
                com.airbnb.lottie.utils.f fVar = xVar2.b;
                Semaphore semaphore = xVar2.P;
                com.airbnb.lottie.model.layer.d dVar4 = xVar2.r;
                com.airbnb.lottie.j jVar2 = xVar2.f14594a;
                if (dVar4 != null && jVar2 != null) {
                    AsyncUpdates asyncUpdates5 = xVar2.O;
                    if (asyncUpdates5 == null) {
                        asyncUpdates5 = com.airbnb.lottie.d.f14273a;
                    }
                    boolean z33 = asyncUpdates5 == AsyncUpdates.ENABLED;
                    if (z33) {
                        try {
                            semaphore.acquire();
                            if (xVar2.B()) {
                                xVar2.A(fVar.d());
                            }
                        } catch (InterruptedException unused) {
                            if (z33) {
                                semaphore.release();
                                if (dVar4.K != fVar.d()) {
                                }
                            }
                            return Unit.f87273a;
                        } catch (Throwable th) {
                            if (z33) {
                                semaphore.release();
                                if (dVar4.K != fVar.d()) {
                                    threadPoolExecutor.execute(uVar21);
                                }
                            }
                            throw th;
                        }
                    }
                    boolean z34 = xVar2.f14597e;
                    int i9 = xVar2.s;
                    boolean z35 = xVar2.z;
                    if (z34) {
                        try {
                            if (z35) {
                                canvasA.save();
                                canvasA.concat(matrix2);
                                xVar2.p(canvasA, dVar4);
                                canvasA.restore();
                            } else {
                                dVar4.d(canvasA, matrix2, i9, null);
                            }
                        } catch (Throwable unused2) {
                            com.airbnb.lottie.utils.d.f14540a.getClass();
                            AsyncUpdates asyncUpdates6 = com.airbnb.lottie.d.f14273a;
                        }
                    } else if (z35) {
                        canvasA.save();
                        canvasA.concat(matrix2);
                        xVar2.p(canvasA, dVar4);
                        canvasA.restore();
                    } else {
                        dVar4.d(canvasA, matrix2, i9, null);
                    }
                    xVar2.N = false;
                    if (z33) {
                        semaphore.release();
                        if (dVar4.K != fVar.d()) {
                            threadPoolExecutor.execute(uVar21);
                        }
                    }
                }
                return Unit.f87273a;
            }
        };
        final boolean z27 = z13;
        final boolean z28 = z10;
        final boolean z29 = z14;
        final boolean z30 = z15;
        f2.c(qVarThen, function1, i0Var, 0);
        y1 y1VarW2 = i0Var.w();
        if (y1VarW2 != null) {
            y1VarW2.f6839d = new Function2<androidx.compose.runtime.m, Integer, Unit>() { // from class: com.airbnb.lottie.compose.LottieAnimationKt$LottieAnimation$3
                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                {
                    super(2);
                }

                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    ((Number) obj2).intValue();
                    int iT = androidx.compose.runtime.j.t(i2 | 1);
                    int iT2 = androidx.compose.runtime.j.t(i3);
                    int i5 = i4;
                    c.c(jVar, function0, qVar3, z23, z28, z24, z25, renderMode4, z27, tVar4, cVar4, pVar4, z29, z30, map3, asyncUpdates4, z26, (androidx.compose.runtime.m) obj, iT, iT2, i5);
                    return Unit.f87273a;
                }
            };
        }
    }

    /* JADX WARN: Code duplicated, block: B:29:0x0062  */
    public static Object d(f fVar, com.airbnb.lottie.j jVar, int i2, boolean z, float f2, k kVar, float f3, LottieCancellationBehavior lottieCancellationBehavior, kotlin.coroutines.d dVar, int i3) {
        float f4;
        int iH = fVar.h();
        int iIntValue = (i3 & 4) != 0 ? ((Number) ((w2) fVar.f14239c).getValue()).intValue() : i2;
        boolean zBooleanValue = (i3 & 8) != 0 ? ((Boolean) ((w2) fVar.f14240d).getValue()).booleanValue() : z;
        float fJ = (i3 & 16) != 0 ? fVar.j() : f2;
        k kVarD = (i3 & 32) != 0 ? fVar.d() : kVar;
        if ((i3 & 64) != 0) {
            float fB = in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO;
            if (fJ < in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO && jVar == null) {
                fB = 1.0f;
            } else if (jVar != null) {
                if (fJ < in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO) {
                    if (kVarD != null) {
                        fB = kVarD.a(jVar);
                    } else {
                        fB = 1.0f;
                    }
                } else if (kVarD != null) {
                    fB = kVarD.b(jVar);
                }
            }
            f4 = fB;
        } else {
            f4 = f3;
        }
        Object objB = t1.b(fVar.o, new LottieAnimatableImpl$animate$2(fVar, iH, iIntValue, zBooleanValue, fJ, kVarD, jVar, f4, false, false, (i3 & 256) != 0 ? LottieCancellationBehavior.Immediately : lottieCancellationBehavior, null), dVar);
        return objB == CoroutineSingletons.COROUTINE_SUSPENDED ? objB : Unit.f87273a;
    }

    /* JADX WARN: Code duplicated, block: B:37:0x00e2  */
    /* JADX WARN: Code duplicated, block: B:38:0x00e5  */
    /* JADX WARN: Code duplicated, block: B:41:0x0101  */
    /* JADX WARN: Code duplicated, block: B:44:0x0106 A[RETURN] */
    /* JADX WARN: Code duplicated, block: B:7:0x0015  */
    public static final Object e(Context context, s sVar, String str, String str2, String str3, String str4, ContinuationImpl continuationImpl) throws Throwable {
        RememberLottieCompositionKt$lottieComposition$1 rememberLottieCompositionKt$lottieComposition$1;
        String str5;
        String str6;
        String str7;
        Context context2;
        Object objD;
        Context context3;
        com.airbnb.lottie.j jVar;
        String str8;
        String str9;
        Object objD2;
        if (continuationImpl instanceof RememberLottieCompositionKt$lottieComposition$1) {
            rememberLottieCompositionKt$lottieComposition$1 = (RememberLottieCompositionKt$lottieComposition$1) continuationImpl;
            int i2 = rememberLottieCompositionKt$lottieComposition$1.f14228f;
            if ((i2 & Integer.MIN_VALUE) != 0) {
                rememberLottieCompositionKt$lottieComposition$1.f14228f = i2 - Integer.MIN_VALUE;
            } else {
                rememberLottieCompositionKt$lottieComposition$1 = new RememberLottieCompositionKt$lottieComposition$1(continuationImpl);
            }
        } else {
            rememberLottieCompositionKt$lottieComposition$1 = new RememberLottieCompositionKt$lottieComposition$1(continuationImpl);
        }
        Object objS = rememberLottieCompositionKt$lottieComposition$1.f14227e;
        CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
        int i3 = rememberLottieCompositionKt$lottieComposition$1.f14228f;
        if (i3 == 0) {
            kotlin.l.b(objS);
            d0 d0VarF = f(context, sVar, str4, false);
            if (d0VarF == null) {
                d2.h(sVar, "Unable to create parsing task for ", CLConstants.DOT_SALT_DELIMETER);
                return null;
            }
            rememberLottieCompositionKt$lottieComposition$1.f14224a = context;
            str5 = str;
            rememberLottieCompositionKt$lottieComposition$1.b = str5;
            str6 = str2;
            rememberLottieCompositionKt$lottieComposition$1.f14225c = str6;
            str7 = str3;
            rememberLottieCompositionKt$lottieComposition$1.f14226d = str7;
            rememberLottieCompositionKt$lottieComposition$1.f14228f = 1;
            kotlinx.coroutines.m mVar = new kotlinx.coroutines.m(1, kotlin.coroutines.intrinsics.a.c(rememberLottieCompositionKt$lottieComposition$1));
            mVar.t();
            d0VarF.b(new v(mVar, 0));
            d0VarF.a(new v(mVar, 1));
            objS = mVar.s();
            if (objS != coroutineSingletons) {
                context2 = context;
            }
            return coroutineSingletons;
        }
        if (i3 == 1) {
            String str10 = (String) rememberLottieCompositionKt$lottieComposition$1.f14226d;
            String str11 = rememberLottieCompositionKt$lottieComposition$1.f14225c;
            String str12 = rememberLottieCompositionKt$lottieComposition$1.b;
            Context context4 = (Context) rememberLottieCompositionKt$lottieComposition$1.f14224a;
            kotlin.l.b(objS);
            str7 = str10;
            str6 = str11;
            str5 = str12;
            context2 = context4;
        } else {
            if (i3 != 2) {
                if (i3 != 3) {
                    defpackage.e.f("call to 'resume' before 'invoke' with coroutine");
                    return null;
                }
                com.airbnb.lottie.j jVar2 = (com.airbnb.lottie.j) rememberLottieCompositionKt$lottieComposition$1.f14224a;
                kotlin.l.b(objS);
                return jVar2;
            }
            jVar = (com.airbnb.lottie.j) rememberLottieCompositionKt$lottieComposition$1.f14226d;
            str9 = rememberLottieCompositionKt$lottieComposition$1.f14225c;
            str8 = rememberLottieCompositionKt$lottieComposition$1.b;
            context3 = (Context) rememberLottieCompositionKt$lottieComposition$1.f14224a;
            kotlin.l.b(objS);
        }
        rememberLottieCompositionKt$lottieComposition$1.f14224a = jVar;
        rememberLottieCompositionKt$lottieComposition$1.b = null;
        rememberLottieCompositionKt$lottieComposition$1.f14225c = null;
        rememberLottieCompositionKt$lottieComposition$1.f14226d = null;
        rememberLottieCompositionKt$lottieComposition$1.f14228f = 3;
        if (jVar.f14294f.isEmpty()) {
            objD2 = Unit.f87273a;
        } else {
            kotlinx.coroutines.scheduling.e eVar = o0.f88175a;
            Context context5 = context3;
            objD2 = kotlinx.coroutines.n.D(kotlinx.coroutines.scheduling.d.f88225a, new RememberLottieCompositionKt$loadFontsFromAssets$2(jVar, context5, str8, str9, null), rememberLottieCompositionKt$lottieComposition$1);
            if (objD2 != coroutineSingletons) {
                objD2 = Unit.f87273a;
            }
        }
        if (objD2 != coroutineSingletons) {
            return coroutineSingletons;
        }
        return jVar;
        com.airbnb.lottie.j jVar3 = (com.airbnb.lottie.j) objS;
        rememberLottieCompositionKt$lottieComposition$1.f14224a = context2;
        rememberLottieCompositionKt$lottieComposition$1.b = str6;
        rememberLottieCompositionKt$lottieComposition$1.f14225c = str7;
        rememberLottieCompositionKt$lottieComposition$1.f14226d = jVar3;
        rememberLottieCompositionKt$lottieComposition$1.f14228f = 2;
        if (jVar3.f14292d.isEmpty()) {
            objD = Unit.f87273a;
        } else {
            kotlinx.coroutines.scheduling.e eVar2 = o0.f88175a;
            objD = kotlinx.coroutines.n.D(kotlinx.coroutines.scheduling.d.f88225a, new RememberLottieCompositionKt$loadImagesFromAssets$2(jVar3, context2, str5, null), rememberLottieCompositionKt$lottieComposition$1);
            if (objD != coroutineSingletons) {
                objD = Unit.f87273a;
            }
        }
        if (objD != coroutineSingletons) {
            context3 = context2;
            jVar = jVar3;
            str8 = str6;
            str9 = str7;
            rememberLottieCompositionKt$lottieComposition$1.f14224a = jVar;
            rememberLottieCompositionKt$lottieComposition$1.b = null;
            rememberLottieCompositionKt$lottieComposition$1.f14225c = null;
            rememberLottieCompositionKt$lottieComposition$1.f14226d = null;
            rememberLottieCompositionKt$lottieComposition$1.f14228f = 3;
            if (jVar.f14294f.isEmpty()) {
                objD2 = Unit.f87273a;
            } else {
                kotlinx.coroutines.scheduling.e eVar3 = o0.f88175a;
                Context context6 = context3;
                objD2 = kotlinx.coroutines.n.D(kotlinx.coroutines.scheduling.d.f88225a, new RememberLottieCompositionKt$loadFontsFromAssets$2(jVar, context6, str8, str9, null), rememberLottieCompositionKt$lottieComposition$1);
                if (objD2 != coroutineSingletons) {
                    objD2 = Unit.f87273a;
                }
            }
            if (objD2 != coroutineSingletons) {
                return jVar;
            }
        }
        return coroutineSingletons;
    }

    public static final d0 f(Context context, s sVar, String str, boolean z) {
        if (sVar instanceof q) {
            return Intrinsics.e(str, "__LottieInternalDefaultCacheKey__") ? com.airbnb.lottie.n.h(context, ((q) sVar).f14259a) : com.airbnb.lottie.n.i(context, ((q) sVar).f14259a, str);
        }
        if (sVar instanceof r) {
            if (Intrinsics.e(str, "__LottieInternalDefaultCacheKey__")) {
                return com.airbnb.lottie.n.k(context, ((r) sVar).f14260a);
            }
            return com.airbnb.lottie.n.a(str, new com.airbnb.lottie.k(0, context, ((r) sVar).f14260a, str), null);
        }
        if (sVar instanceof o) {
            if (z) {
                return null;
            }
            defpackage.e.c();
            return null;
        }
        if (sVar instanceof m) {
            if (Intrinsics.e(str, "__LottieInternalDefaultCacheKey__")) {
                return com.airbnb.lottie.n.c(context, ((m) sVar).f14258a);
            }
            String str2 = ((m) sVar).f14258a;
            HashMap map = com.airbnb.lottie.n.f14451a;
            return com.airbnb.lottie.n.a(str, new com.airbnb.lottie.k(1, context.getApplicationContext(), str2, str), null);
        }
        if (sVar instanceof p) {
            if (Intrinsics.e(str, "__LottieInternalDefaultCacheKey__")) {
                defpackage.e.c();
                return null;
            }
            defpackage.e.c();
            return null;
        }
        if (!(sVar instanceof n)) {
            androidx.work.impl.model.p.j();
            return null;
        }
        context.getContentResolver();
        defpackage.e.c();
        return null;
    }

    public static final l g(s sVar, String str, androidx.compose.runtime.m mVar, int i2, int i3) {
        sVar.getClass();
        i0 i0Var = (i0) mVar;
        i0Var.k0(-1248473602);
        String str2 = (i3 & 2) != 0 ? null : str;
        RememberLottieCompositionKt$rememberLottieComposition$1 rememberLottieCompositionKt$rememberLottieComposition$1 = new RememberLottieCompositionKt$rememberLottieComposition$1(3, null);
        Context context = (Context) i0Var.k(AndroidCompositionLocals_androidKt.b);
        i0Var.k0(1388713953);
        int i4 = (i2 & 14) ^ 6;
        boolean z = (i4 > 4 && i0Var.g(sVar)) || (i2 & 6) == 4;
        Object objU = i0Var.U();
        w0 w0Var = androidx.compose.runtime.l.f6605a;
        if (z || objU == w0Var) {
            objU = androidx.compose.runtime.t.p(new l());
            i0Var.t0(objU);
        }
        h1 h1Var = (h1) objU;
        i0Var.s(false);
        i0Var.k0(1388714244);
        boolean z2 = ((i4 > 4 && i0Var.g(sVar)) || (i2 & 6) == 4) | ((((57344 & i2) ^ 24576) > 16384 && i0Var.g("__LottieInternalDefaultCacheKey__")) || (i2 & 24576) == 16384);
        Object objU2 = i0Var.U();
        if (z2 || objU2 == w0Var) {
            objU2 = f(context, sVar, "__LottieInternalDefaultCacheKey__", true);
            i0Var.t0(objU2);
        }
        i0Var.s(false);
        androidx.compose.runtime.j.i(sVar, "__LottieInternalDefaultCacheKey__", new RememberLottieCompositionKt$rememberLottieComposition$3(rememberLottieCompositionKt$rememberLottieComposition$1, context, sVar, str2, h1Var, null), i0Var);
        l lVar = (l) h1Var.getValue();
        i0Var.s(false);
        return lVar;
    }

    public static Object h(f fVar, com.airbnb.lottie.j jVar, float f2, kotlin.coroutines.d dVar, int i2) {
        if ((i2 & 1) != 0) {
            jVar = fVar.f();
        }
        Object objB = t1.b(fVar.o, new LottieAnimatableImpl$snapTo$2(fVar, jVar, f2, (i2 & 4) != 0 ? fVar.h() : 1, !(f2 == fVar.i()), null), dVar);
        return objB == CoroutineSingletons.COROUTINE_SUSPENDED ? objB : Unit.f87273a;
    }
}
