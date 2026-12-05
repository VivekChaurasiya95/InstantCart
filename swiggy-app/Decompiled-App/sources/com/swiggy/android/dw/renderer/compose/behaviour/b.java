package com.swiggy.android.dw.renderer.compose.behaviour;

import androidx.compose.foundation.layout.n1;
import androidx.compose.foundation.layout.n2;
import androidx.compose.foundation.p;
import androidx.compose.runtime.h1;
import androidx.compose.runtime.i0;
import androidx.compose.runtime.j;
import androidx.compose.runtime.m;
import androidx.compose.runtime.t;
import androidx.compose.runtime.w0;
import androidx.compose.ui.draw.n;
import androidx.compose.ui.graphics.m0;
import androidx.compose.ui.layout.j1;
import androidx.compose.ui.platform.i1;
import androidx.compose.ui.q;
import androidx.navigation.p0;
import com.google.android.gms.ads.y;
import com.newrelic.agent.android.util.SafeJsonPrimitive;
import com.swiggy.android.dw.renderer.compose.h;
import com.swiggy.android.dw.renderer.compose.i;
import com.swiggy.android.dw.renderer.compose.l;
import com.swiggy.android.dw.renderer.compose.o;
import com.swiggy.android.dw.schema.model.v2.m1;
import com.swiggy.android.dw.schema.properties.b0;
import com.swiggy.android.dw.schema.properties.c8;
import com.swiggy.android.dw.schema.properties.e0;
import com.swiggy.android.dw.schema.properties.s1;
import com.swiggy.android.dw.schema.properties.u;
import com.swiggy.android.dw.schema.properties.v0;
import com.swiggy.android.dw.schema.properties.x;
import com.swiggy.android.dw.schema.properties.x7;
import com.swiggy.android.dw.schema.properties.z7;
import java.util.ArrayList;
import java.util.List;
import java.util.Map;
import kotlin.collections.a0;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes4.dex */
public abstract class b {
    /* JADX WARN: Code duplicated, block: B:17:0x005a A[RETURN] */
    /* JADX WARN: Code duplicated, block: B:18:0x005b  */
    /* JADX WARN: Code duplicated, block: B:21:0x0068  */
    /* JADX WARN: Code duplicated, block: B:22:0x006c  */
    /* JADX WARN: Code duplicated, block: B:24:0x0074  */
    /* JADX WARN: Code duplicated, block: B:7:0x0015  */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:18:0x005b -> B:19:0x0060). Please report as a decompilation issue!!! */
    /*  JADX ERROR: JadxOverflowException in pass: RegionMakerVisitor
        jadx.core.utils.exceptions.JadxOverflowException: Regions count limit reached at block B:22:0x006c
        	at jadx.core.utils.ErrorsCounter.addError(ErrorsCounter.java:59)
        	at jadx.core.utils.ErrorsCounter.error(ErrorsCounter.java:31)
        	at jadx.core.dex.attributes.nodes.NotificationAttrNode.addError(NotificationAttrNode.java:19)
        */
    public static final java.lang.Object a(androidx.compose.foundation.lazy.o r18, long r19, long r21, kotlin.coroutines.jvm.internal.ContinuationImpl r23) {
        /*
            r0 = r23
            boolean r1 = r0 instanceof com.swiggy.android.dw.renderer.compose.behaviour.AnchorEmitterKt$awaitSettledAnchor$1
            if (r1 == 0) goto L15
            r1 = r0
            com.swiggy.android.dw.renderer.compose.behaviour.AnchorEmitterKt$awaitSettledAnchor$1 r1 = (com.swiggy.android.dw.renderer.compose.behaviour.AnchorEmitterKt$awaitSettledAnchor$1) r1
            int r2 = r1.f25475g
            r3 = -2147483648(0xffffffff80000000, float:-0.0)
            r4 = r2 & r3
            if (r4 == 0) goto L15
            int r2 = r2 - r3
            r1.f25475g = r2
            goto L1a
        L15:
            com.swiggy.android.dw.renderer.compose.behaviour.AnchorEmitterKt$awaitSettledAnchor$1 r1 = new com.swiggy.android.dw.renderer.compose.behaviour.AnchorEmitterKt$awaitSettledAnchor$1
            r1.<init>(r0)
        L1a:
            java.lang.Object r0 = r1.f25474f
            kotlin.coroutines.intrinsics.CoroutineSingletons r2 = kotlin.coroutines.intrinsics.CoroutineSingletons.COROUTINE_SUSPENDED
            int r3 = r1.f25475g
            r4 = 0
            r6 = 0
            r7 = 1
            if (r3 == 0) goto L3d
            if (r3 != r7) goto L37
            long r8 = r1.f25473e
            long r10 = r1.f25472d
            long r12 = r1.f25471c
            androidx.compose.ui.geometry.c r3 = r1.b
            kotlin.jvm.functions.Function0 r14 = r1.f25470a
            kotlin.l.b(r0)
            r0 = r14
            goto L60
        L37:
            java.lang.String r0 = "call to 'resume' before 'invoke' with coroutine"
            defpackage.e.f(r0)
            return r6
        L3d:
            kotlin.l.b(r0)
            r0 = r18
            r8 = r19
            r10 = r21
            r12 = r4
            r3 = r6
        L48:
            r1.f25470a = r0
            r1.b = r3
            r1.f25471c = r8
            r1.f25472d = r10
            r1.f25473e = r12
            r1.f25475g = r7
            java.lang.Object r14 = kotlinx.coroutines.n.l(r8, r1)
            if (r14 != r2) goto L5b
            return r2
        L5b:
            r16 = r12
            r12 = r8
            r8 = r16
        L60:
            java.lang.Object r14 = r0.invoke()
            com.swiggy.android.dw.renderer.compose.behaviour.a r14 = (com.swiggy.android.dw.renderer.compose.behaviour.a) r14
            if (r14 != 0) goto L6c
            r3 = r6
            r8 = r12
            r12 = r4
            goto L48
        L6c:
            androidx.compose.ui.geometry.c r15 = r14.b
            boolean r3 = r15.equals(r3)
            if (r3 != 0) goto L81
            int r3 = (r8 > r10 ? 1 : (r8 == r10 ? 0 : -1))
            if (r3 < 0) goto L79
            goto L81
        L79:
            long r8 = r8 + r12
            r16 = r12
            r12 = r8
            r8 = r16
            r3 = r15
            goto L48
        L81:
            androidx.compose.ui.layout.c0 r0 = r14.f25480a
            return r0
        */
        throw new UnsupportedOperationException("Method not decompiled: com.swiggy.android.dw.renderer.compose.behaviour.b.a(androidx.compose.foundation.lazy.o, long, long, kotlin.coroutines.jvm.internal.ContinuationImpl):java.lang.Object");
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v31, types: [androidx.compose.ui.graphics.z0, androidx.compose.ui.q, java.lang.Object] */
    /* JADX WARN: Type inference failed for: r14v1 */
    /* JADX WARN: Type inference failed for: r14v2, types: [androidx.compose.ui.layout.c0] */
    /* JADX WARN: Type inference failed for: r14v3 */
    /* JADX WARN: Type inference failed for: r14v4 */
    /* JADX WARN: Type inference failed for: r14v5 */
    /* JADX WARN: Type inference failed for: r14v9 */
    /* JADX WARN: Type inference failed for: r28v0 */
    /* JADX WARN: Type inference failed for: r28v1, types: [java.lang.Float] */
    /* JADX WARN: Type inference failed for: r28v2 */
    /* JADX WARN: Type inference failed for: r29v0 */
    /* JADX WARN: Type inference failed for: r29v1, types: [java.lang.Float] */
    /* JADX WARN: Type inference failed for: r29v2 */
    /* JADX WARN: Type inference failed for: r30v0 */
    /* JADX WARN: Type inference failed for: r30v1, types: [java.lang.Float] */
    /* JADX WARN: Type inference failed for: r30v2 */
    /* JADX WARN: Type inference failed for: r31v0 */
    /* JADX WARN: Type inference failed for: r31v1, types: [java.lang.Float] */
    /* JADX WARN: Type inference failed for: r31v2 */
    /* JADX WARN: Type inference failed for: r32v0 */
    /* JADX WARN: Type inference failed for: r32v1, types: [java.lang.Float] */
    /* JADX WARN: Type inference failed for: r32v2 */
    public static final q b(h hVar, q qVar, m1 m1Var, m mVar, int i2) {
        char c2;
        x7 x7Var;
        int i3;
        ?? r14;
        int i4;
        boolean z;
        int i5;
        Object viewBehaviourKt$getViewModifier$2$1;
        l lVar;
        h1 h1Var;
        ?? r15;
        c cVar;
        c cVar2;
        c cVar3;
        hVar.getClass();
        qVar.getClass();
        m1Var.getClass();
        i0 i0Var = (i0) mVar;
        com.swiggy.android.dw.renderer.compose.a aVar = (com.swiggy.android.dw.renderer.compose.a) i0Var.k(com.swiggy.android.dw.renderer.compose.c.b);
        Object objU = i0Var.U();
        w0 w0Var = androidx.compose.runtime.l.f6605a;
        if (objU == w0Var) {
            objU = androidx.camera.camera2.internal.l.e(i0Var);
        }
        androidx.compose.foundation.interaction.l lVar2 = (androidx.compose.foundation.interaction.l) objU;
        aVar.getClass();
        i0Var.j0(-828480250);
        i0Var.s(false);
        androidx.compose.foundation.shape.f fVarC = androidx.compose.foundation.shape.g.c(m1Var.b().f26060k.f26134a, m1Var.b().f26060k.b, m1Var.b().f26060k.f26135c, m1Var.b().f26060k.f26136d);
        i0Var.j0(-832663142);
        i0Var.s(false);
        q qVarThen = qVar.then(new e(m1Var.b().f26059j.f26155a, m1Var.b().f26059j.b, m1Var.b().f26059j.f26156c, m1Var.b().f26059j.f26157d));
        com.swiggy.android.dw.schema.model.v2.properties.h hVar2 = m1Var.b().o;
        if (hVar2 == null) {
            i0Var = i0Var;
            lVar2 = lVar2;
            c2 = SafeJsonPrimitive.NULL_CHAR;
            x7Var = null;
        } else if (hVar2 instanceof com.swiggy.android.dw.schema.model.v2.properties.g) {
            com.swiggy.android.dw.schema.model.v2.properties.g gVar = (com.swiggy.android.dw.schema.model.v2.properties.g) hVar2;
            qVarThen = p.f(qVarThen, gVar.b, in.swiggy.android.notificationkit.processors.b.B(gVar.f26089c), fVarC);
            i0Var = i0Var;
            lVar2 = lVar2;
            c2 = SafeJsonPrimitive.NULL_CHAR;
            x7Var = null;
        } else {
            if (!(hVar2 instanceof com.swiggy.android.dw.schema.model.v2.properties.d)) {
                androidx.work.impl.model.p.j();
                return null;
            }
            com.swiggy.android.dw.schema.model.v2.properties.d dVar = (com.swiggy.android.dw.schema.model.v2.properties.d) hVar2;
            switch ((((((dVar.f26087d % 360) + 360) % 360) + 22) / 45) % 8) {
                case 0:
                    c2 = SafeJsonPrimitive.NULL_CHAR;
                    x7Var = null;
                    cVar3 = new c((((long) Float.floatToRawIntBits(in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO)) << 32) | (((long) Float.floatToRawIntBits(in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO)) & 4294967295L), (((long) Float.floatToRawIntBits(Float.POSITIVE_INFINITY)) << 32) | (((long) Float.floatToRawIntBits(in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO)) & 4294967295L));
                    break;
                case 1:
                    c2 = SafeJsonPrimitive.NULL_CHAR;
                    x7Var = null;
                    cVar3 = new c((((long) Float.floatToRawIntBits(in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO)) << 32) | (((long) Float.floatToRawIntBits(in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO)) & 4294967295L), (((long) Float.floatToRawIntBits(Float.POSITIVE_INFINITY)) << 32) | (((long) Float.floatToRawIntBits(Float.POSITIVE_INFINITY)) & 4294967295L));
                    break;
                case 2:
                    c2 = SafeJsonPrimitive.NULL_CHAR;
                    x7Var = null;
                    cVar3 = new c((((long) Float.floatToRawIntBits(in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO)) << 32) | (((long) Float.floatToRawIntBits(in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO)) & 4294967295L), (((long) Float.floatToRawIntBits(in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO)) << 32) | (((long) Float.floatToRawIntBits(Float.POSITIVE_INFINITY)) & 4294967295L));
                    break;
                case 3:
                    c2 = SafeJsonPrimitive.NULL_CHAR;
                    x7Var = null;
                    cVar3 = new c((((long) Float.floatToRawIntBits(Float.POSITIVE_INFINITY)) << 32) | (((long) Float.floatToRawIntBits(in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO)) & 4294967295L), (((long) Float.floatToRawIntBits(in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO)) << 32) | (((long) Float.floatToRawIntBits(Float.POSITIVE_INFINITY)) & 4294967295L));
                    break;
                case 4:
                    c2 = SafeJsonPrimitive.NULL_CHAR;
                    x7Var = null;
                    cVar3 = new c((((long) Float.floatToRawIntBits(Float.POSITIVE_INFINITY)) << 32) | (((long) Float.floatToRawIntBits(in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO)) & 4294967295L), (((long) Float.floatToRawIntBits(in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO)) << 32) | (((long) Float.floatToRawIntBits(in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO)) & 4294967295L));
                    break;
                case 5:
                    c2 = SafeJsonPrimitive.NULL_CHAR;
                    x7Var = null;
                    cVar3 = new c((((long) Float.floatToRawIntBits(Float.POSITIVE_INFINITY)) << 32) | (((long) Float.floatToRawIntBits(Float.POSITIVE_INFINITY)) & 4294967295L), (((long) Float.floatToRawIntBits(in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO)) << 32) | (((long) Float.floatToRawIntBits(in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO)) & 4294967295L));
                    break;
                case 6:
                    c2 = SafeJsonPrimitive.NULL_CHAR;
                    x7Var = null;
                    cVar3 = new c((((long) Float.floatToRawIntBits(in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO)) << 32) | (((long) Float.floatToRawIntBits(Float.POSITIVE_INFINITY)) & 4294967295L), (((long) Float.floatToRawIntBits(in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO)) << 32) | (((long) Float.floatToRawIntBits(in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO)) & 4294967295L));
                    break;
                default:
                    int iFloatToRawIntBits = Float.floatToRawIntBits(in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO);
                    c2 = SafeJsonPrimitive.NULL_CHAR;
                    x7Var = null;
                    cVar3 = new c((((long) iFloatToRawIntBits) << 32) | (((long) Float.floatToRawIntBits(Float.POSITIVE_INFINITY)) & 4294967295L), (((long) Float.floatToRawIntBits(in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO)) & 4294967295L) | (((long) Float.floatToRawIntBits(Float.POSITIVE_INFINITY)) << 32));
                    break;
            }
            qVarThen = p.g(qVarThen, dVar.b, new m0(0, cVar3.f25481a, cVar3.b, null, in.swiggy.android.notificationkit.processors.b.C(dVar.f26086c)), fVarC);
        }
        c8 c8Var = m1Var.b().f26053d;
        z7 z7Var = z7.INSTANCE;
        if (Intrinsics.e(c8Var, z7Var)) {
            qVarThen = n2.c(qVarThen, 1.0f);
        }
        if (Intrinsics.e(m1Var.b().f26052c, z7Var)) {
            qVarThen = n2.e(qVarThen, 1.0f);
        }
        c8 c8Var2 = m1Var.b().f26052c;
        x7 x7Var2 = c8Var2 instanceof x7 ? (x7) c8Var2 : x7Var;
        ?? ValueOf = x7Var2 != null ? Float.valueOf(x7Var2.b) : x7Var;
        c8 c8Var3 = m1Var.b().f26053d;
        x7 x7Var3 = c8Var3 instanceof x7 ? (x7) c8Var3 : x7Var;
        ?? ValueOf2 = x7Var3 != null ? Float.valueOf(x7Var3.b) : x7Var;
        float f2 = m1Var.b().f26054e;
        ?? ValueOf3 = (f2 <= in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO || ValueOf != 0) ? x7Var : Float.valueOf(f2);
        float f3 = m1Var.b().f26055f;
        ?? ValueOf4 = (f3 <= in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO || ValueOf2 != 0) ? x7Var : Float.valueOf(f3);
        float f4 = m1Var.b().f26056g;
        ?? ValueOf5 = f4 > in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO ? Float.valueOf(f4) : x7Var;
        if (ValueOf != 0 || ValueOf2 != 0 || ValueOf3 != 0 || ValueOf4 != 0 || ValueOf5 != 0) {
            qVarThen = qVarThen.then(new f(ValueOf, ValueOf2, ValueOf3, ValueOf4, ValueOf5));
        }
        q qVar2 = qVarThen;
        int i6 = m1Var.b().f26061l;
        s1.Companion.getClass();
        int i7 = 1;
        if (i6 == 1) {
            i3 = 1;
        } else {
            i3 = 4;
            if (i6 != 2) {
                if (i6 == 3) {
                    i3 = 9;
                } else {
                    i3 = i6 == 4 ? 16 : 0;
                }
            }
        }
        ?? r0 = x7Var;
        q qVarJ = y.j(n.a(n1.g(n.e(qVar2, i3, fVarC, false, 0L, 0L, 28), m1Var.b().f26051a, m1Var.b().b), fVarC), m1Var.b().f26062m);
        b0 b0Var = m1Var.b().n;
        if (b0Var != null) {
            if (b0Var instanceof u) {
                u uVar = (u) b0Var;
                List listJ = a0.j(new androidx.compose.ui.graphics.a0(in.swiggy.android.notificationkit.processors.b.B(uVar.b)), new androidx.compose.ui.graphics.a0(in.swiggy.android.notificationkit.processors.b.B(uVar.f26266c)));
                switch (uVar.f26267d) {
                    case 1:
                        cVar2 = new c(0L, (((long) Float.floatToRawIntBits(Float.POSITIVE_INFINITY)) & 4294967295L) | (((long) Float.floatToRawIntBits(in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO)) << c2));
                        break;
                    case 2:
                        cVar2 = new c((((long) Float.floatToRawIntBits(Float.POSITIVE_INFINITY)) & 4294967295L) | (((long) Float.floatToRawIntBits(in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO)) << c2), 0L);
                        break;
                    case 3:
                    default:
                        cVar2 = new c(0L, (((long) Float.floatToRawIntBits(Float.POSITIVE_INFINITY)) << c2) | (((long) Float.floatToRawIntBits(in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO)) & 4294967295L));
                        break;
                    case 4:
                        cVar2 = new c((((long) Float.floatToRawIntBits(Float.POSITIVE_INFINITY)) << c2) | (((long) Float.floatToRawIntBits(in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO)) & 4294967295L), 0L);
                        break;
                    case 5:
                        cVar2 = new c(0L, 9187343241974906880L);
                        break;
                    case 6:
                        cVar2 = new c((((long) Float.floatToRawIntBits(Float.POSITIVE_INFINITY)) << c2) | (((long) Float.floatToRawIntBits(in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO)) & 4294967295L), (((long) Float.floatToRawIntBits(Float.POSITIVE_INFINITY)) & 4294967295L) | (((long) Float.floatToRawIntBits(in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO)) << c2));
                        break;
                    case 7:
                        cVar2 = new c((((long) Float.floatToRawIntBits(in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO)) << c2) | (((long) Float.floatToRawIntBits(Float.POSITIVE_INFINITY)) & 4294967295L), (((long) Float.floatToRawIntBits(Float.POSITIVE_INFINITY)) << c2) | (((long) Float.floatToRawIntBits(in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO)) & 4294967295L));
                        break;
                    case 8:
                        cVar2 = new c(9187343241974906880L, 0L);
                        break;
                }
                qVarJ = p.c(qVarJ, new m0(0, cVar2.f25481a, cVar2.b, null, listJ), r0, 6);
            } else if (b0Var instanceof com.swiggy.android.dw.schema.properties.a0) {
                qVarJ = p.d(qVarJ, in.swiggy.android.notificationkit.processors.b.B(((com.swiggy.android.dw.schema.properties.a0) b0Var).b), androidx.compose.ui.graphics.i0.b);
            } else {
                if (!(b0Var instanceof x)) {
                    androidx.work.impl.model.p.j();
                    return r0;
                }
                x xVar = (x) b0Var;
                ArrayList arrayListC = in.swiggy.android.notificationkit.processors.b.C(xVar.b);
                int i8 = ((xVar.f26285c % 360) + 360) % 360;
                if ((i8 >= 0 && i8 < 23) || (338 <= i8 && i8 < 360)) {
                    cVar = new c((((long) Float.floatToRawIntBits(in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO)) << c2) | (((long) Float.floatToRawIntBits(in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO)) & 4294967295L), (((long) Float.floatToRawIntBits(Float.POSITIVE_INFINITY)) << c2) | (((long) Float.floatToRawIntBits(in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO)) & 4294967295L));
                } else if (23 <= i8 && i8 < 68) {
                    cVar = new c((((long) Float.floatToRawIntBits(in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO)) << c2) | (((long) Float.floatToRawIntBits(in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO)) & 4294967295L), (((long) Float.floatToRawIntBits(Float.POSITIVE_INFINITY)) & 4294967295L) | (((long) Float.floatToRawIntBits(Float.POSITIVE_INFINITY)) << c2));
                } else if (68 <= i8 && i8 < 113) {
                    cVar = new c((((long) Float.floatToRawIntBits(in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO)) << c2) | (((long) Float.floatToRawIntBits(in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO)) & 4294967295L), (((long) Float.floatToRawIntBits(Float.POSITIVE_INFINITY)) & 4294967295L) | (((long) Float.floatToRawIntBits(in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO)) << c2));
                } else if (113 <= i8 && i8 < 158) {
                    cVar = new c((((long) Float.floatToRawIntBits(Float.POSITIVE_INFINITY)) << c2) | (((long) Float.floatToRawIntBits(in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO)) & 4294967295L), (((long) Float.floatToRawIntBits(Float.POSITIVE_INFINITY)) & 4294967295L) | (((long) Float.floatToRawIntBits(in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO)) << c2));
                } else if (158 <= i8 && i8 < 203) {
                    cVar = new c((((long) Float.floatToRawIntBits(Float.POSITIVE_INFINITY)) << c2) | (((long) Float.floatToRawIntBits(in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO)) & 4294967295L), (((long) Float.floatToRawIntBits(in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO)) << c2) | (((long) Float.floatToRawIntBits(in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO)) & 4294967295L));
                } else if (203 <= i8 && i8 < 248) {
                    cVar = new c((((long) Float.floatToRawIntBits(Float.POSITIVE_INFINITY)) & 4294967295L) | (((long) Float.floatToRawIntBits(Float.POSITIVE_INFINITY)) << c2), (((long) Float.floatToRawIntBits(in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO)) << c2) | (((long) Float.floatToRawIntBits(in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO)) & 4294967295L));
                } else if (248 > i8 || i8 >= 293) {
                    cVar = new c((((long) Float.floatToRawIntBits(in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO)) << c2) | (((long) Float.floatToRawIntBits(Float.POSITIVE_INFINITY)) & 4294967295L), (((long) Float.floatToRawIntBits(Float.POSITIVE_INFINITY)) << c2) | (((long) Float.floatToRawIntBits(in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO)) & 4294967295L));
                } else {
                    cVar = new c((((long) Float.floatToRawIntBits(Float.POSITIVE_INFINITY)) & 4294967295L) | (((long) Float.floatToRawIntBits(in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO)) << c2), (((long) Float.floatToRawIntBits(in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO)) << c2) | (((long) Float.floatToRawIntBits(in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO)) & 4294967295L));
                }
                qVarJ = p.c(qVarJ, new m0(0, cVar.f25481a, cVar.b, null, arrayListC), r0, 6);
            }
        }
        q qVarB = qVarJ;
        v0 v0Var = m1Var.b().p;
        Map map = m1Var.b().s;
        if (v0Var != null) {
            qVarB = p.i(qVarB, lVar2, null, false, null, null, new androidx.compose.foundation.gestures.h(13, hVar, v0Var, map), 28);
        }
        i0 i0Var2 = i0Var;
        Function1 function1 = (Function1) i0Var2.k(o.f25522a);
        List list = m1Var.b().r;
        e0.Companion.getClass();
        if (list.contains(new e0(1003))) {
            i0Var2.j0(-826547090);
            i5 = 8;
            l lVar3 = (l) t.c(hVar.f25509g, i.f25514a, null, i0Var2, 48, 2).getValue();
            boolean zG = i0Var2.g(m1Var.a());
            Object objU2 = i0Var2.U();
            if (zG || objU2 == w0Var) {
                objU2 = t.p(r0);
                i0Var2.t0(objU2);
            }
            h1 h1Var2 = (h1) objU2;
            boolean zI = i0Var2.i(lVar3) | i0Var2.i(m1Var) | i0Var2.g(h1Var2) | i0Var2.i(hVar);
            Object objU3 = i0Var2.U();
            if (zI || objU3 == w0Var) {
                lVar = lVar3;
                h1Var = h1Var2;
                r15 = r0;
                i4 = -832663142;
                z = false;
                viewBehaviourKt$getViewModifier$2$1 = new ViewBehaviourKt$getViewModifier$2$1(lVar, m1Var, hVar, h1Var, null);
                i0Var2.t0(viewBehaviourKt$getViewModifier$2$1);
            } else {
                r15 = r0;
                viewBehaviourKt$getViewModifier$2$1 = objU3;
                z = false;
                lVar = lVar3;
                h1Var = h1Var2;
                i4 = -832663142;
            }
            j.h(hVar, m1Var, lVar, (Function2) viewBehaviourKt$getViewModifier$2$1, i0Var2);
            boolean zG2 = i0Var2.g(h1Var);
            Object objU4 = i0Var2.U();
            if (zG2 || objU4 == w0Var) {
                objU4 = new androidx.compose.foundation.text.n(5, h1Var);
                i0Var2.t0(objU4);
            }
            qVarB = j1.b(qVarB, (Function1) objU4);
            r14 = r15;
        } else {
            r14 = r0;
            i7 = 1;
            i4 = -832663142;
            z = false;
            i5 = 8;
            i0Var2.j0(-832663142);
        }
        i0Var2.s(z);
        if (function1 != null) {
            i0Var2.j0(-825650725);
            List list2 = (List) i0Var2.k(o.b);
            float fL0 = ((androidx.compose.ui.unit.d) i0Var2.k(i1.f8066h)).l0();
            boolean zBooleanValue = ((Boolean) i0Var2.k(o.f25523c)).booleanValue();
            Object objU5 = i0Var2.U();
            Object obj = objU5;
            if (objU5 == w0Var) {
                d dVar2 = new d();
                dVar2.f25482a = r14;
                i0Var2.t0(dVar2);
                obj = dVar2;
            }
            d dVar3 = (d) obj;
            boolean zG3 = i0Var2.g(function1) | i0Var2.i(list2) | i0Var2.h(zBooleanValue) | i0Var2.d(fL0);
            Object objU6 = i0Var2.U();
            if (zG3 || objU6 == w0Var) {
                objU6 = new g(function1, list2, zBooleanValue, fL0);
                i0Var2.t0(objU6);
            }
            Function1 function2 = (Function1) objU6;
            boolean zI2 = i0Var2.i(dVar3) | i0Var2.g(function2);
            Object objU7 = i0Var2.U();
            if (zI2 || objU7 == w0Var) {
                objU7 = new com.moengage.pushbase.internal.action.b(dVar3, function2, z, i5);
                i0Var2.t0(objU7);
            }
            j.k((Function0) objU7, i0Var2);
            boolean zI3 = i0Var2.i(dVar3) | i0Var2.g(function2);
            Object objU8 = i0Var2.U();
            if (zI3 || objU8 == w0Var) {
                objU8 = new p0(i7, dVar3, function2);
                i0Var2.t0(objU8);
            }
            qVarB = j1.b(qVarB, (Function1) objU8);
        } else {
            i0Var2.j0(i4);
        }
        i0Var2.s(z);
        return qVarB.then(new e(m1Var.b().f26058i.f26155a, m1Var.b().f26058i.b, m1Var.b().f26058i.f26156c, m1Var.b().f26058i.f26157d));
    }
}
