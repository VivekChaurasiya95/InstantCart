package coil.compose;

import android.content.Context;
import androidx.compose.foundation.layout.u;
import androidx.compose.foundation.layout.w;
import androidx.compose.foundation.layout.z2;
import androidx.compose.runtime.i0;
import androidx.compose.runtime.l2;
import androidx.compose.runtime.v1;
import androidx.compose.runtime.w2;
import androidx.compose.runtime.y1;
import androidx.compose.ui.graphics.b0;
import androidx.compose.ui.platform.AndroidCompositionLocals_androidKt;
import androidx.compose.ui.platform.i1;
import androidx.compose.ui.platform.r2;
import androidx.compose.ui.semantics.y;
import androidx.compose.ui.unit.LayoutDirection;
import com.newrelic.agent.android.util.Streams;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.flow.q0;

/* JADX INFO: loaded from: classes3.dex */
public abstract class b {
    public static final void a(final Object obj, final String str, final coil.g gVar, androidx.compose.ui.q qVar, final Function1 function1, final Function1 function2, final androidx.compose.ui.c cVar, final androidx.compose.ui.layout.p pVar, final b0 b0Var, androidx.compose.runtime.m mVar, final int i2, final int i3) {
        final androidx.compose.ui.q qVar2;
        androidx.compose.ui.q qVarThen;
        i0 i0Var = (i0) mVar;
        i0Var.l0(-1423043153);
        coil.request.k kVarJ = j(s.a(obj, i0Var), pVar, i0Var);
        int i4 = i2 >> 9;
        int i5 = i4 & 57344;
        j jVarD = l.d(kVarJ, gVar, function1, function2, pVar, i0Var);
        coil.size.g gVar2 = kVarJ.y;
        if (gVar2 instanceof n) {
            qVar2 = qVar;
            qVarThen = qVar2.then((androidx.compose.ui.q) gVar2);
        } else {
            qVar2 = qVar;
            qVarThen = qVar2;
        }
        c(qVarThen, jVarD, str, cVar, pVar, 1.0f, b0Var, i0Var, ((i2 << 3) & 896) | (i4 & 7168) | i5 | (458752 & i4) | (3670016 & i4));
        y1 y1VarW = i0Var.w();
        if (y1VarW == null) {
            return;
        }
        y1VarW.f6839d = new Function2<androidx.compose.runtime.m, Integer, Unit>() { // from class: coil.compose.AsyncImageKt$AsyncImage$2
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(2);
            }

            @Override // kotlin.jvm.functions.Function2
            public final Object invoke(Object obj2, Object obj3) {
                ((Number) obj3).intValue();
                b.a(obj, str, gVar, qVar2, function1, function2, cVar, pVar, b0Var, (androidx.compose.runtime.m) obj2, i2 | 1, i3);
                return Unit.f87273a;
            }
        };
    }

    public static final void b(final Object obj, final String str, final coil.g gVar, final androidx.compose.ui.q qVar, final androidx.compose.ui.graphics.painter.c cVar, final androidx.compose.ui.graphics.painter.c cVar2, final androidx.compose.ui.graphics.painter.c cVar3, final Function1 function1, final Function1 function2, final androidx.compose.ui.c cVar4, final androidx.compose.ui.layout.p pVar, final b0 b0Var, androidx.compose.runtime.m mVar, final int i2, final int i3) {
        Function1 utilsKt$transformOf$1;
        i0 i0Var = (i0) mVar;
        i0Var.l0(-1423045674);
        int i4 = s.b;
        if (cVar == null && cVar2 == null && cVar3 == null) {
            Function1 function3 = j.u;
            utilsKt$transformOf$1 = AsyncImagePainter$Companion$DefaultTransform$1.b;
        } else {
            utilsKt$transformOf$1 = new UtilsKt$transformOf$1(cVar, cVar3, cVar2);
        }
        int i5 = i3 << 18;
        a(obj, str, gVar, qVar, utilsKt$transformOf$1, (function1 == null && function2 == null) ? null : new UtilsKt$onStateOf$1(function1, function2), cVar4, pVar, b0Var, i0Var, (i2 & 112) | 520 | (i2 & 7168) | (3670016 & i5) | (29360128 & i5) | (234881024 & i5) | (i5 & 1879048192), (i3 >> 12) & 14);
        y1 y1VarW = i0Var.w();
        if (y1VarW == null) {
            return;
        }
        y1VarW.f6839d = new Function2<androidx.compose.runtime.m, Integer, Unit>() { // from class: coil.compose.AsyncImageKt$AsyncImage$1
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(2);
            }

            @Override // kotlin.jvm.functions.Function2
            public final Object invoke(Object obj2, Object obj3) {
                ((Number) obj3).intValue();
                int i6 = i2 | 1;
                int i7 = i3;
                b.b(obj, str, gVar, qVar, cVar, cVar2, cVar3, function1, function2, cVar4, pVar, b0Var, (androidx.compose.runtime.m) obj2, i6, i7);
                return Unit.f87273a;
            }
        };
    }

    public static final void c(final androidx.compose.ui.q qVar, final androidx.compose.ui.graphics.painter.c cVar, final String str, final androidx.compose.ui.c cVar2, final androidx.compose.ui.layout.p pVar, final float f2, final b0 b0Var, androidx.compose.runtime.m mVar, final int i2) {
        i0 i0Var = (i0) mVar;
        i0Var.l0(-341425049);
        androidx.compose.ui.q qVarThen = androidx.compose.ui.draw.n.b(str != null ? androidx.compose.ui.semantics.r.b(qVar, false, new Function1<androidx.compose.ui.semantics.b0, Unit>() { // from class: coil.compose.AsyncImageKt$contentDescription$1
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(1);
            }

            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                androidx.compose.ui.semantics.b0 b0Var2 = (androidx.compose.ui.semantics.b0) obj;
                y.h(b0Var2, str);
                y.l(b0Var2, 5);
                return Unit.f87273a;
            }
        }) : qVar).then(new o(cVar, cVar2, pVar, f2, b0Var));
        i0Var.k0(1376091099);
        androidx.compose.ui.unit.d dVar = (androidx.compose.ui.unit.d) i0Var.k(i1.f8066h);
        LayoutDirection layoutDirection = (LayoutDirection) i0Var.k(i1.n);
        r2 r2Var = (r2) i0Var.k(i1.t);
        if (qVarThen != androidx.compose.ui.n.b) {
            qVarThen = androidx.compose.ui.j.d(i0Var, new androidx.compose.ui.k(i0Var.m()).then(qVarThen));
        }
        androidx.compose.ui.node.g.N0.getClass();
        final Function0 function0 = androidx.compose.ui.node.f.b;
        i0Var.k0(1546164872);
        i0Var.n0();
        if (i0Var.S) {
            i0Var.l(new Function0<androidx.compose.ui.node.g>() { // from class: coil.compose.AsyncImageKt$Content$$inlined$Layout$1
                {
                    super(0);
                }

                @Override // kotlin.jvm.functions.Function0
                public final Object invoke() {
                    return function0.invoke();
                }
            });
        } else {
            i0Var.w0();
        }
        i0Var.y = false;
        androidx.compose.runtime.j.r(i0Var, a.f13084a, androidx.compose.ui.node.f.f7797g);
        androidx.compose.runtime.j.r(i0Var, dVar, androidx.compose.ui.node.f.f7795e);
        androidx.compose.runtime.j.r(i0Var, layoutDirection, androidx.compose.ui.node.f.f7798h);
        androidx.compose.runtime.j.r(i0Var, r2Var, androidx.compose.ui.node.f.f7799i);
        androidx.compose.runtime.j.r(i0Var, qVarThen, androidx.compose.ui.node.f.f7794d);
        i0Var.r();
        i0Var.s(true);
        i0Var.s(false);
        i0Var.s(false);
        y1 y1VarW = i0Var.w();
        if (y1VarW == null) {
            return;
        }
        y1VarW.f6839d = new Function2<androidx.compose.runtime.m, Integer, Unit>() { // from class: coil.compose.AsyncImageKt$Content$2
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(2);
            }

            @Override // kotlin.jvm.functions.Function2
            public final Object invoke(Object obj, Object obj2) {
                ((Number) obj2).intValue();
                b.c(qVar, cVar, str, cVar2, pVar, f2, b0Var, (androidx.compose.runtime.m) obj, i2 | 1);
                return Unit.f87273a;
            }
        };
    }

    public static final void d(final Object obj, final String str, final coil.g gVar, final androidx.compose.ui.q qVar, final kotlin.jvm.functions.d dVar, final kotlin.jvm.functions.d dVar2, final Function1 function1, final androidx.compose.ui.layout.p pVar, androidx.compose.runtime.m mVar, final int i2, final int i3) {
        i0 i0Var = (i0) mVar;
        i0Var.l0(-247982840);
        int i4 = s.b;
        int i5 = i3 << 18;
        e(obj, str, gVar, qVar, function1 == null ? null : new UtilsKt$onStateOf$1(function1, null), pVar, (dVar == null && dVar2 == null) ? m.f13099a : new androidx.compose.runtime.internal.f(new kotlin.jvm.functions.c() { // from class: coil.compose.SubcomposeAsyncImageKt$contentOf$1
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(3);
            }

            /* JADX WARN: Code duplicated, block: B:15:0x0032  */
            /* JADX WARN: Code duplicated, block: B:17:0x0044  */
            /* JADX WARN: Code duplicated, block: B:19:0x0051  */
            /* JADX WARN: Code duplicated, block: B:21:0x0061  */
            /* JADX WARN: Code duplicated, block: B:23:0x0065  */
            /* JADX WARN: Code duplicated, block: B:24:0x0072  */
            /* JADX WARN: Code duplicated, block: B:26:0x0076  */
            /* JADX WARN: Code duplicated, block: B:28:0x0083  */
            /* JADX WARN: Code duplicated, block: B:30:0x0093  */
            /* JADX WARN: Code duplicated, block: B:32:0x0097  */
            /* JADX WARN: Code duplicated, block: B:33:0x00a4  */
            /* JADX WARN: Code duplicated, block: B:35:0x00b2  */
            @Override // kotlin.jvm.functions.c
            public final Object invoke(Object obj2, Object obj3, Object obj4) {
                g gVar2;
                boolean z;
                i0 i0Var2;
                kotlin.jvm.functions.d dVar3;
                i0 i0Var3;
                kotlin.jvm.functions.d dVar4;
                r rVar = (r) obj2;
                androidx.compose.runtime.m mVar2 = (androidx.compose.runtime.m) obj3;
                int iIntValue = ((Number) obj4).intValue();
                if ((iIntValue & 14) == 0) {
                    iIntValue |= ((i0) mVar2).g(rVar) ? 4 : 2;
                }
                if (((iIntValue & 91) ^ 18) == 0) {
                    i0 i0Var4 = (i0) mVar2;
                    if (i0Var4.I()) {
                        i0Var4.c0();
                    } else {
                        gVar2 = (g) ((w2) rVar.b.r).getValue();
                        z = true;
                        if (gVar2 instanceof e) {
                            i0Var3 = (i0) mVar2;
                            i0Var3.k0(-418307549);
                            dVar4 = dVar;
                            if (dVar4 != null) {
                                dVar4.invoke(rVar, gVar2, i0Var3, Integer.valueOf((iIntValue & 14) | 64));
                                z = false;
                            }
                            i0Var3.s(false);
                        } else if (gVar2 instanceof f) {
                            i0 i0Var5 = (i0) mVar2;
                            i0Var5.k0(-418307455);
                            i0Var5.s(false);
                        } else if (gVar2 instanceof d) {
                            i0Var2 = (i0) mVar2;
                            i0Var2.k0(-418307363);
                            dVar3 = dVar2;
                            if (dVar3 != null) {
                                dVar3.invoke(rVar, gVar2, i0Var2, Integer.valueOf((iIntValue & 14) | 64));
                                z = false;
                            }
                            i0Var2.s(false);
                        } else if (gVar2 instanceof c) {
                            i0 i0Var6 = (i0) mVar2;
                            i0Var6.k0(-418307275);
                            i0Var6.s(false);
                        } else {
                            i0 i0Var7 = (i0) mVar2;
                            i0Var7.k0(-418307215);
                            i0Var7.s(false);
                        }
                        if (z) {
                            b.f(rVar, null, null, null, null, null, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, mVar2, iIntValue & 14);
                        }
                    }
                } else {
                    gVar2 = (g) ((w2) rVar.b.r).getValue();
                    z = true;
                    if (gVar2 instanceof e) {
                        i0Var3 = (i0) mVar2;
                        i0Var3.k0(-418307549);
                        dVar4 = dVar;
                        if (dVar4 != null) {
                            dVar4.invoke(rVar, gVar2, i0Var3, Integer.valueOf((iIntValue & 14) | 64));
                            z = false;
                        }
                        i0Var3.s(false);
                    } else if (gVar2 instanceof f) {
                        i0 i0Var8 = (i0) mVar2;
                        i0Var8.k0(-418307455);
                        i0Var8.s(false);
                    } else if (gVar2 instanceof d) {
                        i0Var2 = (i0) mVar2;
                        i0Var2.k0(-418307363);
                        dVar3 = dVar2;
                        if (dVar3 != null) {
                            dVar3.invoke(rVar, gVar2, i0Var2, Integer.valueOf((iIntValue & 14) | 64));
                            z = false;
                        }
                        i0Var2.s(false);
                    } else if (gVar2 instanceof c) {
                        i0 i0Var9 = (i0) mVar2;
                        i0Var9.k0(-418307275);
                        i0Var9.s(false);
                    } else {
                        i0 i0Var10 = (i0) mVar2;
                        i0Var10.k0(-418307215);
                        i0Var10.s(false);
                    }
                    if (z) {
                        b.f(rVar, null, null, null, null, null, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, mVar2, iIntValue & 14);
                    }
                }
                return Unit.f87273a;
            }
        }, true, -985540635), i0Var, (i2 & 7168) | 568 | (3670016 & i5) | (29360128 & i5) | (234881024 & i5) | (i5 & 1879048192), (i3 >> 12) & 14);
        y1 y1VarW = i0Var.w();
        if (y1VarW == null) {
            return;
        }
        y1VarW.f6839d = new Function2<androidx.compose.runtime.m, Integer, Unit>() { // from class: coil.compose.SubcomposeAsyncImageKt$SubcomposeAsyncImage$1
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(2);
            }

            @Override // kotlin.jvm.functions.Function2
            public final Object invoke(Object obj2, Object obj3) {
                ((Number) obj3).intValue();
                b.d(obj, str, gVar, qVar, dVar, dVar2, function1, pVar, (androidx.compose.runtime.m) obj2, i2 | 1, i3);
                return Unit.f87273a;
            }
        };
    }

    /* JADX WARN: Type inference failed for: r0v6, types: [coil.compose.SubcomposeAsyncImageKt$SubcomposeAsyncImage$3, kotlin.jvm.internal.Lambda] */
    public static final void e(final Object obj, final String str, final coil.g gVar, final androidx.compose.ui.q qVar, final Function1 function1, final androidx.compose.ui.layout.p pVar, final androidx.compose.runtime.internal.f fVar, androidx.compose.runtime.m mVar, final int i2, final int i3) {
        androidx.compose.ui.g gVar2 = androidx.compose.ui.b.f6882e;
        i0 i0Var = (i0) mVar;
        i0Var.l0(-247980060);
        Function1 function2 = j.u;
        coil.request.k kVarJ = j(s.a(obj, i0Var), pVar, i0Var);
        int i4 = i2 >> 9;
        final j jVarD = l.d(kVarJ, gVar, AsyncImagePainter$Companion$DefaultTransform$1.b, function1, pVar, i0Var);
        final coil.size.g gVar3 = kVarJ.y;
        if (gVar3 instanceof n) {
            i0Var.k0(-247978567);
            z2.a(qVar, gVar2, true, androidx.compose.runtime.internal.g.b(i0Var, -819889657, new kotlin.jvm.functions.c() { // from class: coil.compose.SubcomposeAsyncImageKt$SubcomposeAsyncImage$3
                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                {
                    super(3);
                }

                /* JADX WARN: Code duplicated, block: B:15:0x002f  */
                @Override // kotlin.jvm.functions.c
                public final Object invoke(Object obj2, Object obj3, Object obj4) {
                    androidx.compose.foundation.layout.y yVar = (androidx.compose.foundation.layout.y) obj2;
                    androidx.compose.runtime.m mVar2 = (androidx.compose.runtime.m) obj3;
                    int iIntValue = ((Number) obj4).intValue();
                    if ((iIntValue & 14) == 0) {
                        iIntValue |= ((i0) mVar2).g(yVar) ? 4 : 2;
                    }
                    if (((iIntValue & 91) ^ 18) == 0) {
                        i0 i0Var2 = (i0) mVar2;
                        if (i0Var2.I()) {
                            i0Var2.c0();
                        } else {
                            n nVar = (n) gVar3;
                            long j2 = yVar.b;
                            q0 q0Var = nVar.b;
                            androidx.compose.ui.unit.b bVar = new androidx.compose.ui.unit.b(j2);
                            q0Var.getClass();
                            q0Var.l(null, bVar);
                            fVar.invoke(new r(yVar, jVarD, str, pVar), mVar2, Integer.valueOf(i3 & 112));
                        }
                    } else {
                        n nVar2 = (n) gVar3;
                        long j3 = yVar.b;
                        q0 q0Var2 = nVar2.b;
                        androidx.compose.ui.unit.b bVar2 = new androidx.compose.ui.unit.b(j3);
                        q0Var2.getClass();
                        q0Var2.l(null, bVar2);
                        fVar.invoke(new r(yVar, jVarD, str, pVar), mVar2, Integer.valueOf(i3 & 112));
                    }
                    return Unit.f87273a;
                }
            }), i0Var, (i4 & 14) | 3456 | ((i2 >> 15) & 112), 0);
            i0Var.s(false);
        } else {
            i0Var.k0(-247979203);
            i0Var.k0(-1990474327);
            u uVarE = androidx.compose.foundation.layout.r.e(gVar2, true, i0Var, (((((i4 & 14) | 384) | ((i2 >> 15) & 112)) >> 3) & 14) | 48);
            i0Var.k0(1376089394);
            androidx.compose.ui.unit.d dVar = (androidx.compose.ui.unit.d) i0Var.k(i1.f8066h);
            LayoutDirection layoutDirection = (LayoutDirection) i0Var.k(i1.n);
            r2 r2Var = (r2) i0Var.k(i1.t);
            androidx.compose.ui.node.g.N0.getClass();
            Function0 function0 = androidx.compose.ui.node.f.b;
            androidx.compose.runtime.internal.f fVarD = androidx.compose.ui.layout.i0.d(qVar);
            i0Var.n0();
            if (i0Var.S) {
                i0Var.l(function0);
            } else {
                i0Var.w0();
            }
            i0Var.y = false;
            androidx.compose.runtime.j.r(i0Var, uVarE, androidx.compose.ui.node.f.f7797g);
            androidx.compose.runtime.j.r(i0Var, dVar, androidx.compose.ui.node.f.f7795e);
            androidx.compose.runtime.j.r(i0Var, layoutDirection, androidx.compose.ui.node.f.f7798h);
            androidx.compose.runtime.j.r(i0Var, r2Var, androidx.compose.ui.node.f.f7799i);
            i0Var.r();
            fVarD.invoke(new l2(i0Var), i0Var, 0);
            i0Var.k0(2058660585);
            i0Var.k0(-1253629305);
            fVar.invoke(new r(w.f3660a, jVarD, str, pVar), i0Var, Integer.valueOf(i3 & 112));
            i0Var.s(false);
            i0Var.s(false);
            i0Var.s(true);
            i0Var.s(false);
            i0Var.s(false);
            i0Var.s(false);
        }
        y1 y1VarW = i0Var.w();
        if (y1VarW == null) {
            return;
        }
        y1VarW.f6839d = new Function2<androidx.compose.runtime.m, Integer, Unit>() { // from class: coil.compose.SubcomposeAsyncImageKt$SubcomposeAsyncImage$4

            /* JADX INFO: renamed from: f, reason: collision with root package name */
            public final /* synthetic */ Function1 f13067f = AsyncImagePainter$Companion$DefaultTransform$1.b;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(2);
            }

            @Override // kotlin.jvm.functions.Function2
            public final Object invoke(Object obj2, Object obj3) {
                ((Number) obj3).intValue();
                b.e(obj, str, gVar, qVar, function1, pVar, fVar, (androidx.compose.runtime.m) obj2, i2 | 1, i3);
                return Unit.f87273a;
            }
        };
    }

    public static final void f(final r rVar, androidx.compose.ui.q qVar, androidx.compose.ui.graphics.painter.c cVar, String str, androidx.compose.ui.c cVar2, androidx.compose.ui.layout.p pVar, float f2, androidx.compose.runtime.m mVar, final int i2) {
        int i3;
        androidx.compose.ui.graphics.painter.c cVar3;
        int i4;
        String str2;
        androidx.compose.ui.c cVar4;
        androidx.compose.ui.layout.p pVar2;
        float f3;
        androidx.compose.ui.q qVar2;
        i0 i0Var;
        final androidx.compose.ui.q qVar3;
        final androidx.compose.ui.graphics.painter.c cVar5;
        final String str3;
        final androidx.compose.ui.c cVar6;
        final androidx.compose.ui.layout.p pVar3;
        final float f4;
        i0 i0Var2 = (i0) mVar;
        i0Var2.l0(-2089463611);
        if ((i2 & 14) == 0) {
            i3 = (i0Var2.g(rVar) ? 4 : 2) | i2;
        } else {
            i3 = i2;
        }
        int i5 = i3 | 176;
        if ((i2 & 7168) == 0) {
            i5 = i3 | 1200;
        }
        if ((57344 & i2) == 0) {
            i5 |= 8192;
        }
        if ((458752 & i2) == 0) {
            i5 |= Streams.DEFAULT_BUFFER_SIZE;
        }
        if ((3670016 & i2) == 0) {
            i5 |= 524288;
        }
        if ((29360128 & i2) == 0) {
            i5 |= i0Var2.g(null) ? 8388608 : 4194304;
        }
        if (((23967451 & i5) ^ 4793490) == 0 && i0Var2.I()) {
            i0Var2.c0();
            qVar3 = qVar;
            cVar5 = cVar;
            str3 = str;
            cVar6 = cVar2;
            pVar3 = pVar;
            f4 = f2;
            i0Var = i0Var2;
        } else {
            i0Var2.e0();
            if ((i2 & 1) == 0 || i0Var2.F()) {
                j jVar = rVar.b;
                String str4 = rVar.f13113c;
                rVar.getClass();
                androidx.compose.ui.g gVar = androidx.compose.ui.b.f6882e;
                androidx.compose.ui.layout.p pVar4 = rVar.f13114d;
                rVar.getClass();
                rVar.getClass();
                cVar3 = jVar;
                i4 = i5 & (-33554305);
                str2 = str4;
                cVar4 = gVar;
                pVar2 = pVar4;
                f3 = 1.0f;
                qVar2 = androidx.compose.ui.n.b;
            } else {
                i0Var2.c0();
                i4 = i5 & (-33554305);
                qVar2 = qVar;
                cVar3 = cVar;
                str2 = str;
                cVar4 = cVar2;
                pVar2 = pVar;
                f3 = f2;
            }
            i0Var2.t();
            i0Var = i0Var2;
            c(qVar2, cVar3, str2, cVar4, pVar2, f3, null, i0Var, ((i4 >> 3) & 14) | 64);
            qVar3 = qVar2;
            cVar5 = cVar3;
            str3 = str2;
            cVar6 = cVar4;
            pVar3 = pVar2;
            f4 = f3;
        }
        y1 y1VarW = i0Var.w();
        if (y1VarW == null) {
            return;
        }
        y1VarW.f6839d = new Function2<androidx.compose.runtime.m, Integer, Unit>() { // from class: coil.compose.SubcomposeAsyncImageKt$SubcomposeAsyncImageContent$1
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(2);
            }

            @Override // kotlin.jvm.functions.Function2
            public final Object invoke(Object obj, Object obj2) {
                ((Number) obj2).intValue();
                b.f(rVar, qVar3, cVar5, str3, cVar6, pVar3, f4, (androidx.compose.runtime.m) obj, i2 | 1);
                return Unit.f87273a;
            }
        };
    }

    public static final coil.g g(v1 v1Var, androidx.compose.runtime.m mVar) {
        i0 i0Var = (i0) mVar;
        coil.g gVar = (coil.g) i0Var.k(v1Var);
        return gVar == null ? coil.a.a((Context) i0Var.k(AndroidCompositionLocals_androidKt.b)) : gVar;
    }

    public static final j h(Object obj, androidx.compose.runtime.m mVar, int i2) {
        i0 i0Var = (i0) mVar;
        i0Var.k0(294034054);
        Function1 function1 = j.u;
        j jVarD = l.d(obj, g(q.f13111a, i0Var), AsyncImagePainter$Companion$DefaultTransform$1.b, null, androidx.compose.ui.layout.o.b, i0Var);
        i0Var.s(false);
        return jVarD;
    }

    public static final j i(Object obj, androidx.compose.ui.graphics.painter.c cVar, androidx.compose.runtime.m mVar) {
        Function1 utilsKt$transformOf$1;
        i0 i0Var = (i0) mVar;
        i0Var.k0(294031808);
        coil.g gVarG = g(q.f13111a, i0Var);
        i0Var.k0(294033699);
        int i2 = s.b;
        if (cVar == null) {
            Function1 function1 = j.u;
            utilsKt$transformOf$1 = AsyncImagePainter$Companion$DefaultTransform$1.b;
        } else {
            utilsKt$transformOf$1 = new UtilsKt$transformOf$1(cVar, null, null);
        }
        j jVarD = l.d(obj, gVarG, utilsKt$transformOf$1, null, androidx.compose.ui.layout.o.b, i0Var);
        i0Var.s(false);
        i0Var.s(false);
        return jVarD;
    }

    public static final coil.request.k j(coil.request.k kVar, androidx.compose.ui.layout.p pVar, androidx.compose.runtime.m mVar) {
        coil.size.g dVar;
        i0 i0Var = (i0) mVar;
        i0Var.k0(-1553384610);
        if (kVar.E.f13329a == null) {
            if (Intrinsics.e(pVar, androidx.compose.ui.layout.o.f7683f)) {
                dVar = new coil.size.d(coil.size.f.f13399c);
            } else {
                i0Var.k0(-3687241);
                Object objU = i0Var.U();
                if (objU == androidx.compose.runtime.l.f6605a) {
                    objU = new n();
                    i0Var.t0(objU);
                }
                i0Var.s(false);
                dVar = (coil.size.g) objU;
            }
            coil.request.i iVarA = coil.request.k.a(kVar);
            iVarA.v = dVar;
            iVarA.h();
            kVar = iVarA.b();
        }
        i0Var.s(false);
        return kVar;
    }
}
