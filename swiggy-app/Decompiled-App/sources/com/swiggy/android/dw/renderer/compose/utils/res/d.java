package com.swiggy.android.dw.renderer.compose.utils.res;

import android.content.Context;
import android.graphics.Color;
import android.os.Trace;
import androidx.compose.runtime.i0;
import androidx.compose.runtime.j;
import androidx.compose.runtime.l;
import androidx.compose.runtime.m;
import androidx.compose.runtime.snapshots.s;
import androidx.compose.runtime.w0;
import androidx.compose.runtime.y1;
import androidx.compose.runtime.z2;
import androidx.compose.ui.graphics.a0;
import androidx.compose.ui.layout.o;
import androidx.compose.ui.layout.p;
import androidx.compose.ui.platform.AndroidCompositionLocals_androidKt;
import androidx.compose.ui.q;
import com.google.mlkit.vision.barcode.common.Barcode;
import com.newrelic.agent.android.util.Streams;
import com.swiggy.android.dw.renderer.compose.n;
import defpackage.w;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.coroutines.EmptyCoroutineContext;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.random.Random;
import kotlinx.coroutines.d0;

/* JADX INFO: loaded from: classes4.dex */
public abstract class d {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final z2 f25569a = new z2(new n(5));
    public static final z2 b = new z2(new n(5));

    /* JADX WARN: Code duplicated, block: B:105:0x01ff  */
    /* JADX WARN: Code duplicated, block: B:107:0x0207  */
    /* JADX WARN: Code duplicated, block: B:110:0x0236  */
    /* JADX WARN: Code duplicated, block: B:113:0x024f  */
    /* JADX WARN: Code duplicated, block: B:115:0x0261  */
    /* JADX WARN: Code duplicated, block: B:116:0x026d  */
    /* JADX WARN: Code duplicated, block: B:118:0x0279  */
    /* JADX WARN: Code duplicated, block: B:119:0x027b  */
    /* JADX WARN: Code duplicated, block: B:122:0x0282  */
    /* JADX WARN: Code duplicated, block: B:123:0x0284  */
    /* JADX WARN: Code duplicated, block: B:127:0x0293  */
    /* JADX WARN: Code duplicated, block: B:130:0x02a2  */
    /* JADX WARN: Code duplicated, block: B:131:0x02a9  */
    /* JADX WARN: Code duplicated, block: B:135:0x02bc  */
    /* JADX WARN: Code duplicated, block: B:138:0x02d1  */
    /* JADX WARN: Code duplicated, block: B:140:0x02ef  */
    /* JADX WARN: Code duplicated, block: B:142:0x02f3  */
    /* JADX WARN: Code duplicated, block: B:144:0x030a  */
    /* JADX WARN: Code duplicated, block: B:145:0x030c  */
    /* JADX WARN: Code duplicated, block: B:149:0x0316  */
    /* JADX WARN: Code duplicated, block: B:152:0x0328  */
    /* JADX WARN: Code duplicated, block: B:153:0x032a  */
    /* JADX WARN: Code duplicated, block: B:157:0x0334  */
    /* JADX WARN: Code duplicated, block: B:163:0x035e  */
    /* JADX WARN: Code duplicated, block: B:167:0x0380 A[Catch: all -> 0x03bb, TryCatch #1 {all -> 0x03bb, blocks: (B:165:0x036e, B:167:0x0380, B:168:0x0388, B:170:0x0390, B:171:0x0399), top: B:236:0x036e }] */
    /* JADX WARN: Code duplicated, block: B:170:0x0390 A[Catch: all -> 0x03bb, TryCatch #1 {all -> 0x03bb, blocks: (B:165:0x036e, B:167:0x0380, B:168:0x0388, B:170:0x0390, B:171:0x0399), top: B:236:0x036e }] */
    /* JADX WARN: Code duplicated, block: B:176:0x03c0  */
    /* JADX WARN: Code duplicated, block: B:178:0x03c4  */
    /* JADX WARN: Code duplicated, block: B:179:0x0424  */
    /* JADX WARN: Code duplicated, block: B:181:0x042d  */
    /* JADX WARN: Code duplicated, block: B:182:0x0444  */
    /* JADX WARN: Code duplicated, block: B:185:0x0470  */
    /* JADX WARN: Code duplicated, block: B:186:0x0473  */
    /* JADX WARN: Code duplicated, block: B:188:0x0477  */
    /* JADX WARN: Code duplicated, block: B:191:0x048a  */
    /* JADX WARN: Code duplicated, block: B:194:0x0497  */
    /* JADX WARN: Code duplicated, block: B:195:0x04a4  */
    /* JADX WARN: Code duplicated, block: B:198:0x04b1  */
    /* JADX WARN: Code duplicated, block: B:199:0x04b3  */
    /* JADX WARN: Code duplicated, block: B:202:0x04bb A[ADDED_TO_REGION] */
    /* JADX WARN: Code duplicated, block: B:203:0x04bd  */
    /* JADX WARN: Code duplicated, block: B:206:0x04d0  */
    /* JADX WARN: Code duplicated, block: B:207:0x04d2  */
    /* JADX WARN: Code duplicated, block: B:210:0x04da A[ADDED_TO_REGION] */
    /* JADX WARN: Code duplicated, block: B:211:0x04dc  */
    /* JADX WARN: Code duplicated, block: B:214:0x0520 A[ADDED_TO_REGION] */
    /* JADX WARN: Code duplicated, block: B:218:0x0527  */
    /* JADX WARN: Code duplicated, block: B:220:0x0531 A[ADDED_TO_REGION] */
    /* JADX WARN: Code duplicated, block: B:223:0x0537  */
    /* JADX WARN: Code duplicated, block: B:225:0x0557  */
    /* JADX WARN: Code duplicated, block: B:227:0x055b  */
    /* JADX WARN: Code duplicated, block: B:230:0x0566  */
    /* JADX WARN: Code duplicated, block: B:231:0x057f A[ORIG_RETURN, RETURN] */
    /* JADX WARN: Code duplicated, block: B:234:0x01b1 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:240:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:70:0x00c9  */
    /* JADX WARN: Code duplicated, block: B:71:0x00cb  */
    /* JADX WARN: Code duplicated, block: B:74:0x00d4 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:75:0x00d6  */
    /* JADX WARN: Code duplicated, block: B:76:0x00d9  */
    /* JADX WARN: Code duplicated, block: B:79:0x00fa  */
    /* JADX WARN: Code duplicated, block: B:81:0x0113  */
    /* JADX WARN: Code duplicated, block: B:83:0x0120  */
    /* JADX WARN: Code duplicated, block: B:85:0x012c  */
    /* JADX WARN: Code duplicated, block: B:87:0x0156  */
    /* JADX WARN: Code duplicated, block: B:89:0x015a  */
    /* JADX WARN: Code duplicated, block: B:90:0x016a  */
    /* JADX WARN: Code duplicated, block: B:92:0x016e  */
    /* JADX WARN: Code duplicated, block: B:93:0x0181  */
    /* JADX WARN: Code duplicated, block: B:95:0x0185  */
    /* JADX WARN: Code duplicated, block: B:98:0x01a2 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:99:0x01a4  */
    public static final void a(in.swiggy.android.widget.dynamic.widget.compose.c cVar, String str, String str2, q qVar, p pVar, in.swiggy.android.nux.fragments.b bVar, String str3, boolean z, m mVar, int i2, int i3) {
        int i4;
        q qVar2;
        boolean z2;
        final int i5;
        final int i6;
        boolean z3;
        final in.swiggy.android.nux.fragments.b bVar2;
        final String str4;
        y1 y1VarW;
        a aVar;
        boolean z4;
        Function2 function2;
        String str5;
        w0 w0Var;
        androidx.compose.ui.graphics.q qVar3;
        boolean z5;
        boolean z6;
        boolean z7;
        boolean zG;
        Object objU;
        final s sVar;
        androidx.compose.runtime.external.kotlinx.collections.immutable.implementations.immutableMap.c cVar2;
        boolean zI;
        Object objU2;
        boolean z8;
        Function1 iVar;
        final s sVar2;
        int i7;
        boolean z9;
        Object objB;
        int i8;
        boolean z10;
        boolean z11;
        Object objU3;
        Function1 function1;
        boolean z12;
        boolean z13;
        Object objU4;
        Function1 function3;
        coil3.compose.internal.g gVar;
        coil3.compose.c cVar3;
        Object objU5;
        Object objU6;
        coil3.request.c cVar4;
        Object obj;
        coil3.h hVar;
        androidx.compose.ui.graphics.q qVar4;
        int i9;
        boolean z14;
        boolean z15;
        Object objU7;
        Function1 function4;
        boolean z16;
        boolean z17;
        Object objU8;
        Function1 function5;
        coil3.compose.internal.g gVar2;
        int i10;
        int i11;
        boolean z18;
        androidx.compose.ui.graphics.painter.c bVar3;
        Object objU9;
        str.getClass();
        qVar.getClass();
        i0 i0Var = (i0) mVar;
        i0Var.l0(2016928293);
        if ((i2 & 6) == 0) {
            i4 = ((i2 & 8) == 0 ? i0Var.g(cVar) : i0Var.i(cVar) ? 4 : 2) | i2;
        } else {
            i4 = i2;
        }
        if ((i2 & 48) == 0) {
            i4 |= i0Var.g(str) ? 32 : 16;
        }
        if ((i2 & 384) == 0) {
            i4 |= i0Var.g(str2) ? 256 : 128;
        }
        if ((i2 & 3072) == 0) {
            qVar2 = qVar;
            i4 |= i0Var.g(qVar2) ? Barcode.FORMAT_PDF417 : 1024;
        } else {
            qVar2 = qVar;
        }
        if ((i2 & 24576) == 0) {
            i4 |= i0Var.g(pVar) ? 16384 : 8192;
        }
        if ((196608 & i2) == 0) {
            i4 |= i0Var.g(bVar) ? 131072 : Streams.DEFAULT_BUFFER_SIZE;
        }
        if ((1572864 & i2) == 0) {
            i4 |= i0Var.g(str3) ? 1048576 : 524288;
        }
        int i12 = i3 & 128;
        if (i12 == 0) {
            if ((12582912 & i2) == 0) {
                z2 = z;
                i4 |= i0Var.h(z2) ? 8388608 : 4194304;
            }
            i5 = 1;
            i6 = 0;
            if ((4793491 & i4) != 4793490) {
                z3 = true;
            } else {
                z3 = false;
            }
            if (i0Var.Z(i4 & 1, z3)) {
                if (i12 != 0) {
                    z4 = false;
                } else {
                    z4 = z2;
                }
                function2 = (Function2) i0Var.k(f25569a);
                str5 = (String) i0Var.k(b);
                w0Var = l.f6605a;
                qVar3 = null;
                if (cVar != null) {
                    i0Var.j0(-281299428);
                    i10 = ((i4 << 18) & 3670016) | ((i4 >> 3) & 524286);
                    i11 = cVar.f71117a;
                    str.getClass();
                    switch (i11) {
                        case 0:
                            qVar.getClass();
                            i0Var.j0(944309080);
                            z18 = false;
                            coil.compose.l.a(str, str2, qVar, null, null, pVar, null, i0Var, (i10 & 1022) | ((i10 << 9) & 3670016), 952);
                            i0Var = i0Var;
                            i0Var.s(false);
                            break;
                        default:
                            qVar2.getClass();
                            i0Var.j0(1773948323);
                            if (bVar instanceof g) {
                                i0Var.j0(-1877704710);
                                objU9 = i0Var.U();
                                if (objU9 == w0Var) {
                                    objU9 = Integer.valueOf(((Number) CollectionsKt.m0(in.swiggy.android.widget.dynamic.widget.compose.g.f71232a, Random.f87473a)).intValue());
                                    i0Var.t0(objU9);
                                }
                                bVar3 = new androidx.compose.ui.graphics.painter.b(androidx.compose.ui.graphics.i0.b(((Number) objU9).intValue()));
                                i0Var.s(false);
                            } else if (bVar instanceof h) {
                                i0Var.j0(-1877504760);
                                bVar3 = com.google.android.play.core.appupdate.b.A0(in.swiggy.android.dls.i.imagecard_placeholder_light, i0Var, 0);
                                i0Var.s(false);
                            } else if (bVar instanceof f) {
                                i0Var.j0(-1877326355);
                                bVar3 = coil.compose.b.h(((f) bVar).b, i0Var, 0);
                                i0Var.s(false);
                            } else {
                                if (bVar instanceof e) {
                                    i0Var.j0(-1877180469);
                                    i0Var.s(false);
                                    try {
                                        bVar3 = new androidx.compose.ui.graphics.painter.b(androidx.compose.ui.graphics.i0.b(Color.parseColor(((e) bVar).b)));
                                    } catch (IllegalArgumentException unused) {
                                        bVar3 = null;
                                    }
                                } else {
                                    if (bVar == null) {
                                        throw w.y(-337667708, i0Var, false);
                                    }
                                    i0Var.j0(-1876920070);
                                    i0Var.s(false);
                                }
                                bVar3 = null;
                            }
                            if (str3 != null) {
                                try {
                                    qVar3 = new androidx.compose.ui.graphics.q(androidx.compose.ui.graphics.i0.b(Color.parseColor(str3)), 5);
                                } catch (IllegalArgumentException unused2) {
                                }
                            }
                            coil.request.i iVar2 = new coil.request.i((Context) i0Var.k(AndroidCompositionLocals_androidKt.b));
                            iVar2.f13340c = str;
                            iVar2.d(true);
                            coil.compose.l.b(iVar2.b(), str2, qVar2, bVar3, bVar3, null, null, null, null, pVar, qVar3, i0Var, (i10 & 1008) | 36864, (i10 >> 9) & 14, 11232);
                            i0Var.s(false);
                            z18 = false;
                            break;
                    }
                    i0Var.s(z18);
                    y1VarW = i0Var.w();
                    if (y1VarW != null) {
                        return;
                    } else {
                        aVar = new a(cVar, str, str2, qVar, pVar, bVar, str3, z4, i2, i3, 0);
                    }
                } else {
                    bVar2 = bVar;
                    str4 = str;
                    z5 = z4;
                    i0Var.j0(-283259651);
                    i0Var.s(false);
                    if (function2 == null) {
                        i0Var.j0(-280979415);
                        i0Var.s(false);
                        sVar = null;
                    } else {
                        i0Var.j0(-280950430);
                        if ((i4 & 112) == 32) {
                            z6 = true;
                        } else {
                            z6 = false;
                        }
                        if ((i4 & 458752) == 131072) {
                            z7 = true;
                        } else {
                            z7 = false;
                        }
                        zG = z7 | z6 | i0Var.g(str5);
                        objU = i0Var.U();
                        if (zG || objU == w0Var) {
                            objU = new s();
                            i0Var.t0(objU);
                        }
                        sVar = (s) objU;
                        i0Var.s(false);
                    }
                    if (sVar != null) {
                        cVar2 = sVar.d().f6760c;
                    } else {
                        cVar2 = null;
                    }
                    zI = i0Var.i(cVar2) | i0Var.g(function2);
                    objU2 = i0Var.U();
                    if (zI || objU2 == w0Var) {
                        objU2 = new com.moengage.pushbase.internal.action.b(cVar2, function2, false, 9);
                        i0Var.t0(objU2);
                    }
                    j.k((Function0) objU2, i0Var);
                    z8 = bVar2 instanceof e;
                    iVar = coil3.compose.i.v;
                    if (z8) {
                        i0Var.j0(1237875130);
                        i0Var.s(false);
                        objB = new androidx.compose.ui.graphics.painter.b(in.swiggy.android.notificationkit.processors.b.B(((e) bVar2).b));
                    } else {
                        if (bVar2 instanceof f) {
                            i0Var.j0(-280447207);
                            String str6 = ((f) bVar2).b;
                            str6.getClass();
                            boolean zG2 = i0Var.g(sVar);
                            i8 = 458752 & i4;
                            if (i8 == 131072) {
                                z10 = true;
                            } else {
                                z10 = false;
                            }
                            z11 = zG2 | z10;
                            objU3 = i0Var.U();
                            if (z11 || objU3 == w0Var) {
                                objU3 = new Function1() { // from class: com.swiggy.android.dw.renderer.compose.utils.res.b
                                    @Override // kotlin.jvm.functions.Function1
                                    public final Object invoke(Object obj2) {
                                        int i13 = i6;
                                        in.swiggy.android.nux.fragments.b bVar4 = bVar2;
                                        s sVar3 = sVar;
                                        switch (i13) {
                                            case 0:
                                                ((coil3.compose.g) obj2).getClass();
                                                if (sVar3 != null) {
                                                    sVar3.put(((f) bVar4).b, null);
                                                }
                                                break;
                                            default:
                                                coil3.compose.e eVar = (coil3.compose.e) obj2;
                                                eVar.getClass();
                                                if (sVar3 != null) {
                                                    String str7 = ((f) bVar4).b;
                                                    String message = eVar.b.f13774c.getMessage();
                                                    if (message == null) {
                                                        message = "Placeholder load failed";
                                                    }
                                                    sVar3.put(str7, message);
                                                }
                                                break;
                                        }
                                        return Unit.f87273a;
                                    }
                                };
                                i0Var.t0(objU3);
                            }
                            function1 = (Function1) objU3;
                            boolean zG3 = i0Var.g(sVar);
                            if (i8 == 131072) {
                                z12 = true;
                            } else {
                                z12 = false;
                            }
                            z13 = z12 | zG3;
                            objU4 = i0Var.U();
                            if (z13 || objU4 == w0Var) {
                                objU4 = new Function1() { // from class: com.swiggy.android.dw.renderer.compose.utils.res.b
                                    @Override // kotlin.jvm.functions.Function1
                                    public final Object invoke(Object obj2) {
                                        int i13 = i5;
                                        in.swiggy.android.nux.fragments.b bVar4 = bVar2;
                                        s sVar3 = sVar;
                                        switch (i13) {
                                            case 0:
                                                ((coil3.compose.g) obj2).getClass();
                                                if (sVar3 != null) {
                                                    sVar3.put(((f) bVar4).b, null);
                                                }
                                                break;
                                            default:
                                                coil3.compose.e eVar = (coil3.compose.e) obj2;
                                                eVar.getClass();
                                                if (sVar3 != null) {
                                                    String str7 = ((f) bVar4).b;
                                                    String message = eVar.b.f13774c.getMessage();
                                                    if (message == null) {
                                                        message = "Placeholder load failed";
                                                    }
                                                    sVar3.put(str7, message);
                                                }
                                                break;
                                        }
                                        return Unit.f87273a;
                                    }
                                };
                                i0Var.t0(objU4);
                            }
                            function3 = (Function1) objU4;
                            androidx.compose.ui.layout.n nVar = o.b;
                            coil3.o oVarA = coil3.q.a((Context) i0Var.k(AndroidCompositionLocals_androidKt.b));
                            coil3.compose.b bVar4 = (coil3.compose.b) i0Var.k(coil3.compose.p.f13519a);
                            int i13 = coil3.compose.internal.i.b;
                            if (function1 == null || function3 != null) {
                                gVar = new coil3.compose.internal.g(function1, function3, 0);
                            } else {
                                gVar = null;
                            }
                            i0Var.j0(-1242991349);
                            Trace.beginSection("rememberAsyncImagePainter");
                            try {
                                coil3.request.f fVarB = coil3.compose.internal.i.b(str6, i0Var);
                                coil3.compose.internal.i.e(fVarB);
                                cVar3 = new coil3.compose.c(oVarA, bVar4, fVarB);
                                objU5 = i0Var.U();
                                if (objU5 == w0Var) {
                                    objU5 = new coil3.compose.i(cVar3);
                                    i0Var.t0(objU5);
                                }
                                coil3.compose.i iVar3 = (coil3.compose.i) objU5;
                                objU6 = i0Var.U();
                                if (objU6 == w0Var) {
                                    objU6 = j.l(EmptyCoroutineContext.f87364a, i0Var);
                                    i0Var.t0(objU6);
                                }
                                iVar3.f13485l = (d0) objU6;
                                iVar3.f13486m = iVar;
                                iVar3.n = gVar;
                                iVar3.o = nVar;
                                iVar3.p = 1;
                                iVar3.q = coil3.compose.internal.i.a(i0Var);
                                iVar3.o(cVar3);
                                i0Var.s(false);
                                Trace.endSection();
                                i0Var.s(false);
                                objB = iVar3;
                            } catch (Throwable th) {
                                Trace.endSection();
                                throw th;
                            }
                        } else if (bVar2 instanceof g) {
                            i0Var.j0(1237894566);
                            i0Var.s(false);
                            z9 = z5;
                            sVar2 = sVar;
                            i7 = i4;
                            objB = new androidx.compose.ui.graphics.painter.b(((a0) CollectionsKt.m0(kotlin.collections.a0.j(new a0(androidx.compose.ui.graphics.i0.c(4294173670L)), new a0(androidx.compose.ui.graphics.i0.c(4293127889L)), new a0(androidx.compose.ui.graphics.i0.c(4292865011L)), new a0(androidx.compose.ui.graphics.i0.c(4294569173L))), Random.f87473a)).f7017a);
                        } else {
                            sVar2 = sVar;
                            i7 = i4;
                            z9 = z5;
                            if (bVar2 instanceof h) {
                                i0Var.j0(1237897982);
                                objB = org.jetbrains.compose.resources.g.b((org.jetbrains.compose.resources.d) com.swiggy.android.dw.renderer_compose_beta.generated.resources.a.b.getF87262a(), i0Var);
                                i0Var.s(false);
                            } else {
                                i0Var.j0(-279795464);
                                i0Var.s(false);
                                objB = null;
                            }
                        }
                        z2 z2Var = AndroidCompositionLocals_androidKt.b;
                        cVar4 = new coil3.request.c((Context) i0Var.k(z2Var));
                        cVar4.f13776c = str4;
                        androidx.core.view.accessibility.d dVar = coil3.request.g.f13819a;
                        androidx.core.view.accessibility.d dVar2 = coil3.request.h.f13822a;
                        coil3.transition.a aVar2 = new coil3.transition.a(200);
                        obj = cVar4.p;
                        if (obj instanceof coil3.h) {
                            hVar = (coil3.h) obj;
                        } else if (obj instanceof coil3.i) {
                            kotlinx.io.a.a();
                            return;
                        } else {
                            coil3.h hVar2 = new coil3.h((coil3.i) obj);
                            cVar4.p = hVar2;
                            hVar = hVar2;
                        }
                        hVar.f13607a.put(coil3.request.h.f13822a, aVar2);
                        if (z9) {
                            cVar4.f13779f = new coil3.svg.e();
                        }
                        coil3.request.f fVarA = cVar4.a();
                        if (str3 != null) {
                            qVar4 = new androidx.compose.ui.graphics.q(in.swiggy.android.notificationkit.processors.b.B(str3), 5);
                        } else {
                            qVar4 = null;
                        }
                        boolean zG4 = i0Var.g(sVar2);
                        i9 = i7 & 112;
                        if (i9 == 32) {
                            z14 = true;
                        } else {
                            z14 = false;
                        }
                        z15 = zG4 | z14;
                        objU7 = i0Var.U();
                        if (z15 || objU7 == w0Var) {
                            final int i14 = 0;
                            objU7 = new Function1() { // from class: com.swiggy.android.dw.renderer.compose.utils.res.c
                                @Override // kotlin.jvm.functions.Function1
                                public final Object invoke(Object obj2) {
                                    int i15 = i14;
                                    String str7 = str4;
                                    s sVar3 = sVar2;
                                    switch (i15) {
                                        case 0:
                                            ((coil3.compose.g) obj2).getClass();
                                            if (sVar3 != null) {
                                                sVar3.put(str7, null);
                                            }
                                            break;
                                        default:
                                            coil3.compose.e eVar = (coil3.compose.e) obj2;
                                            eVar.getClass();
                                            if (sVar3 != null) {
                                                String message = eVar.b.f13774c.getMessage();
                                                if (message == null) {
                                                    message = "Image load failed";
                                                }
                                                sVar3.put(str7, message);
                                            }
                                            break;
                                    }
                                    return Unit.f87273a;
                                }
                            };
                            i0Var.t0(objU7);
                        }
                        function4 = (Function1) objU7;
                        boolean zG5 = i0Var.g(sVar2);
                        if (i9 == 32) {
                            z16 = true;
                        } else {
                            z16 = false;
                        }
                        z17 = zG5 | z16;
                        objU8 = i0Var.U();
                        if (z17 || objU8 == w0Var) {
                            final int i15 = 1;
                            objU8 = new Function1() { // from class: com.swiggy.android.dw.renderer.compose.utils.res.c
                                @Override // kotlin.jvm.functions.Function1
                                public final Object invoke(Object obj2) {
                                    int i16 = i15;
                                    String str7 = str4;
                                    s sVar3 = sVar2;
                                    switch (i16) {
                                        case 0:
                                            ((coil3.compose.g) obj2).getClass();
                                            if (sVar3 != null) {
                                                sVar3.put(str7, null);
                                            }
                                            break;
                                        default:
                                            coil3.compose.e eVar = (coil3.compose.e) obj2;
                                            eVar.getClass();
                                            if (sVar3 != null) {
                                                String message = eVar.b.f13774c.getMessage();
                                                if (message == null) {
                                                    message = "Image load failed";
                                                }
                                                sVar3.put(str7, message);
                                            }
                                            break;
                                    }
                                    return Unit.f87273a;
                                }
                            };
                            i0Var.t0(objU8);
                        }
                        function5 = (Function1) objU8;
                        int i16 = ((i7 >> 3) & 1008) | 36864;
                        androidx.compose.ui.g gVar3 = androidx.compose.ui.b.f6882e;
                        int i17 = ((i16 << 3) & 7168) | (i16 & 126) | 2392064;
                        int i18 = (((i7 >> 12) & 14) << 3) & 112;
                        int i19 = i17 >> 3;
                        coil3.compose.internal.a aVar3 = new coil3.compose.internal.a(coil3.q.a((Context) i0Var.k(z2Var)), (coil3.compose.b) i0Var.k(coil3.compose.p.f13519a), fVarA);
                        int i20 = coil3.compose.internal.i.b;
                        if (objB == null || objB != null || objB != null) {
                            iVar = new androidx.compose.foundation.i(14, objB, objB, objB);
                        }
                        Function1 function6 = iVar;
                        if (function4 == null || function5 != null) {
                            gVar2 = new coil3.compose.internal.g(function4, function5, 0);
                        } else {
                            gVar2 = null;
                        }
                        in.swiggy.android.instamart_widgets.di.a.a(aVar3, str2, qVar, function6, gVar2, gVar3, pVar, qVar4, i0Var, (i17 & 112) | (i19 & 896) | ((i18 << 15) & 3670016), 0);
                        z2 = z9;
                    }
                    sVar2 = sVar;
                    i7 = i4;
                    z9 = z5;
                    z2 z2Var2 = AndroidCompositionLocals_androidKt.b;
                    cVar4 = new coil3.request.c((Context) i0Var.k(z2Var2));
                    cVar4.f13776c = str4;
                    androidx.core.view.accessibility.d dVar3 = coil3.request.g.f13819a;
                    androidx.core.view.accessibility.d dVar4 = coil3.request.h.f13822a;
                    coil3.transition.a aVar4 = new coil3.transition.a(200);
                    obj = cVar4.p;
                    if (obj instanceof coil3.h) {
                        hVar = (coil3.h) obj;
                    } else if (obj instanceof coil3.i) {
                        kotlinx.io.a.a();
                        return;
                    } else {
                        coil3.h hVar3 = new coil3.h((coil3.i) obj);
                        cVar4.p = hVar3;
                        hVar = hVar3;
                    }
                    hVar.f13607a.put(coil3.request.h.f13822a, aVar4);
                    if (z9) {
                        cVar4.f13779f = new coil3.svg.e();
                    }
                    coil3.request.f fVarA2 = cVar4.a();
                    if (str3 != null) {
                        qVar4 = new androidx.compose.ui.graphics.q(in.swiggy.android.notificationkit.processors.b.B(str3), 5);
                    } else {
                        qVar4 = null;
                    }
                    boolean zG6 = i0Var.g(sVar2);
                    i9 = i7 & 112;
                    if (i9 == 32) {
                        z14 = true;
                    } else {
                        z14 = false;
                    }
                    z15 = zG6 | z14;
                    objU7 = i0Var.U();
                    if (z15) {
                        final int i110 = 0;
                        objU7 = new Function1() { // from class: com.swiggy.android.dw.renderer.compose.utils.res.c
                            @Override // kotlin.jvm.functions.Function1
                            public final Object invoke(Object obj2) {
                                int i111 = i110;
                                String str7 = str4;
                                s sVar3 = sVar2;
                                switch (i111) {
                                    case 0:
                                        ((coil3.compose.g) obj2).getClass();
                                        if (sVar3 != null) {
                                            sVar3.put(str7, null);
                                        }
                                        break;
                                    default:
                                        coil3.compose.e eVar = (coil3.compose.e) obj2;
                                        eVar.getClass();
                                        if (sVar3 != null) {
                                            String message = eVar.b.f13774c.getMessage();
                                            if (message == null) {
                                                message = "Image load failed";
                                            }
                                            sVar3.put(str7, message);
                                        }
                                        break;
                                }
                                return Unit.f87273a;
                            }
                        };
                        i0Var.t0(objU7);
                    } else {
                        final int i111 = 0;
                        objU7 = new Function1() { // from class: com.swiggy.android.dw.renderer.compose.utils.res.c
                            @Override // kotlin.jvm.functions.Function1
                            public final Object invoke(Object obj2) {
                                int i112 = i111;
                                String str7 = str4;
                                s sVar3 = sVar2;
                                switch (i112) {
                                    case 0:
                                        ((coil3.compose.g) obj2).getClass();
                                        if (sVar3 != null) {
                                            sVar3.put(str7, null);
                                        }
                                        break;
                                    default:
                                        coil3.compose.e eVar = (coil3.compose.e) obj2;
                                        eVar.getClass();
                                        if (sVar3 != null) {
                                            String message = eVar.b.f13774c.getMessage();
                                            if (message == null) {
                                                message = "Image load failed";
                                            }
                                            sVar3.put(str7, message);
                                        }
                                        break;
                                }
                                return Unit.f87273a;
                            }
                        };
                        i0Var.t0(objU7);
                    }
                    function4 = (Function1) objU7;
                    boolean zG7 = i0Var.g(sVar2);
                    if (i9 == 32) {
                        z16 = true;
                    } else {
                        z16 = false;
                    }
                    z17 = zG7 | z16;
                    objU8 = i0Var.U();
                    if (z17) {
                        final int i112 = 1;
                        objU8 = new Function1() { // from class: com.swiggy.android.dw.renderer.compose.utils.res.c
                            @Override // kotlin.jvm.functions.Function1
                            public final Object invoke(Object obj2) {
                                int i113 = i112;
                                String str7 = str4;
                                s sVar3 = sVar2;
                                switch (i113) {
                                    case 0:
                                        ((coil3.compose.g) obj2).getClass();
                                        if (sVar3 != null) {
                                            sVar3.put(str7, null);
                                        }
                                        break;
                                    default:
                                        coil3.compose.e eVar = (coil3.compose.e) obj2;
                                        eVar.getClass();
                                        if (sVar3 != null) {
                                            String message = eVar.b.f13774c.getMessage();
                                            if (message == null) {
                                                message = "Image load failed";
                                            }
                                            sVar3.put(str7, message);
                                        }
                                        break;
                                }
                                return Unit.f87273a;
                            }
                        };
                        i0Var.t0(objU8);
                    } else {
                        final int i113 = 1;
                        objU8 = new Function1() { // from class: com.swiggy.android.dw.renderer.compose.utils.res.c
                            @Override // kotlin.jvm.functions.Function1
                            public final Object invoke(Object obj2) {
                                int i114 = i113;
                                String str7 = str4;
                                s sVar3 = sVar2;
                                switch (i114) {
                                    case 0:
                                        ((coil3.compose.g) obj2).getClass();
                                        if (sVar3 != null) {
                                            sVar3.put(str7, null);
                                        }
                                        break;
                                    default:
                                        coil3.compose.e eVar = (coil3.compose.e) obj2;
                                        eVar.getClass();
                                        if (sVar3 != null) {
                                            String message = eVar.b.f13774c.getMessage();
                                            if (message == null) {
                                                message = "Image load failed";
                                            }
                                            sVar3.put(str7, message);
                                        }
                                        break;
                                }
                                return Unit.f87273a;
                            }
                        };
                        i0Var.t0(objU8);
                    }
                    function5 = (Function1) objU8;
                    int i114 = ((i7 >> 3) & 1008) | 36864;
                    androidx.compose.ui.g gVar4 = androidx.compose.ui.b.f6882e;
                    int i115 = ((i114 << 3) & 7168) | (i114 & 126) | 2392064;
                    int i116 = (((i7 >> 12) & 14) << 3) & 112;
                    int i117 = i115 >> 3;
                    coil3.compose.internal.a aVar5 = new coil3.compose.internal.a(coil3.q.a((Context) i0Var.k(z2Var2)), (coil3.compose.b) i0Var.k(coil3.compose.p.f13519a), fVarA2);
                    int i21 = coil3.compose.internal.i.b;
                    if (objB == null) {
                        iVar = new androidx.compose.foundation.i(14, objB, objB, objB);
                    } else {
                        iVar = new androidx.compose.foundation.i(14, objB, objB, objB);
                    }
                    Function1 function7 = iVar;
                    if (function4 == null) {
                        gVar2 = new coil3.compose.internal.g(function4, function5, 0);
                    } else {
                        gVar2 = new coil3.compose.internal.g(function4, function5, 0);
                    }
                    in.swiggy.android.instamart_widgets.di.a.a(aVar5, str2, qVar, function7, gVar2, gVar4, pVar, qVar4, i0Var, (i115 & 112) | (i117 & 896) | ((i116 << 15) & 3670016), 0);
                    z2 = z9;
                }
                y1VarW.f6839d = aVar;
            }
            bVar2 = bVar;
            str4 = str;
            i0Var.c0();
            y1VarW = i0Var.w();
            if (y1VarW != null) {
                aVar = new a(cVar, str4, str2, qVar, pVar, bVar2, str3, z2, i2, i3, 1);
                y1VarW.f6839d = aVar;
            }
        }
        i4 |= 12582912;
        z2 = z;
        i5 = 1;
        i6 = 0;
        if ((4793491 & i4) != 4793490) {
            z3 = true;
        } else {
            z3 = false;
        }
        if (i0Var.Z(i4 & 1, z3)) {
            if (i12 != 0) {
                z4 = false;
            } else {
                z4 = z2;
            }
            function2 = (Function2) i0Var.k(f25569a);
            str5 = (String) i0Var.k(b);
            w0Var = l.f6605a;
            qVar3 = null;
            if (cVar != null) {
                i0Var.j0(-281299428);
                i10 = ((i4 << 18) & 3670016) | ((i4 >> 3) & 524286);
                i11 = cVar.f71117a;
                str.getClass();
                switch (i11) {
                    case 0:
                        qVar.getClass();
                        i0Var.j0(944309080);
                        z18 = false;
                        coil.compose.l.a(str, str2, qVar, null, null, pVar, null, i0Var, (i10 & 1022) | ((i10 << 9) & 3670016), 952);
                        i0Var = i0Var;
                        i0Var.s(false);
                        break;
                    default:
                        qVar2.getClass();
                        i0Var.j0(1773948323);
                        if (bVar instanceof g) {
                            i0Var.j0(-1877704710);
                            objU9 = i0Var.U();
                            if (objU9 == w0Var) {
                                objU9 = Integer.valueOf(((Number) CollectionsKt.m0(in.swiggy.android.widget.dynamic.widget.compose.g.f71232a, Random.f87473a)).intValue());
                                i0Var.t0(objU9);
                            }
                            bVar3 = new androidx.compose.ui.graphics.painter.b(androidx.compose.ui.graphics.i0.b(((Number) objU9).intValue()));
                            i0Var.s(false);
                        } else if (bVar instanceof h) {
                            i0Var.j0(-1877504760);
                            bVar3 = com.google.android.play.core.appupdate.b.A0(in.swiggy.android.dls.i.imagecard_placeholder_light, i0Var, 0);
                            i0Var.s(false);
                        } else if (bVar instanceof f) {
                            i0Var.j0(-1877326355);
                            bVar3 = coil.compose.b.h(((f) bVar).b, i0Var, 0);
                            i0Var.s(false);
                        } else {
                            if (bVar instanceof e) {
                                i0Var.j0(-1877180469);
                                i0Var.s(false);
                                bVar3 = new androidx.compose.ui.graphics.painter.b(androidx.compose.ui.graphics.i0.b(Color.parseColor(((e) bVar).b)));
                            } else {
                                if (bVar == null) {
                                    throw w.y(-337667708, i0Var, false);
                                }
                                i0Var.j0(-1876920070);
                                i0Var.s(false);
                            }
                            bVar3 = null;
                        }
                        if (str3 != null) {
                            qVar3 = new androidx.compose.ui.graphics.q(androidx.compose.ui.graphics.i0.b(Color.parseColor(str3)), 5);
                        }
                        coil.request.i iVar4 = new coil.request.i((Context) i0Var.k(AndroidCompositionLocals_androidKt.b));
                        iVar4.f13340c = str;
                        iVar4.d(true);
                        coil.compose.l.b(iVar4.b(), str2, qVar2, bVar3, bVar3, null, null, null, null, pVar, qVar3, i0Var, (i10 & 1008) | 36864, (i10 >> 9) & 14, 11232);
                        i0Var.s(false);
                        z18 = false;
                        break;
                }
                i0Var.s(z18);
                y1VarW = i0Var.w();
                if (y1VarW != null) {
                    return;
                } else {
                    aVar = new a(cVar, str, str2, qVar, pVar, bVar, str3, z4, i2, i3, 0);
                }
            } else {
                bVar2 = bVar;
                str4 = str;
                z5 = z4;
                i0Var.j0(-283259651);
                i0Var.s(false);
                if (function2 == null) {
                    i0Var.j0(-280979415);
                    i0Var.s(false);
                    sVar = null;
                } else {
                    i0Var.j0(-280950430);
                    if ((i4 & 112) == 32) {
                        z6 = true;
                    } else {
                        z6 = false;
                    }
                    if ((i4 & 458752) == 131072) {
                        z7 = true;
                    } else {
                        z7 = false;
                    }
                    zG = z7 | z6 | i0Var.g(str5);
                    objU = i0Var.U();
                    if (zG) {
                        objU = new s();
                        i0Var.t0(objU);
                    } else {
                        objU = new s();
                        i0Var.t0(objU);
                    }
                    sVar = (s) objU;
                    i0Var.s(false);
                }
                if (sVar != null) {
                    cVar2 = sVar.d().f6760c;
                } else {
                    cVar2 = null;
                }
                zI = i0Var.i(cVar2) | i0Var.g(function2);
                objU2 = i0Var.U();
                if (zI) {
                    objU2 = new com.moengage.pushbase.internal.action.b(cVar2, function2, false, 9);
                    i0Var.t0(objU2);
                } else {
                    objU2 = new com.moengage.pushbase.internal.action.b(cVar2, function2, false, 9);
                    i0Var.t0(objU2);
                }
                j.k((Function0) objU2, i0Var);
                z8 = bVar2 instanceof e;
                iVar = coil3.compose.i.v;
                if (z8) {
                    i0Var.j0(1237875130);
                    i0Var.s(false);
                    objB = new androidx.compose.ui.graphics.painter.b(in.swiggy.android.notificationkit.processors.b.B(((e) bVar2).b));
                } else {
                    if (bVar2 instanceof f) {
                        i0Var.j0(-280447207);
                        String str7 = ((f) bVar2).b;
                        str7.getClass();
                        boolean zG8 = i0Var.g(sVar);
                        i8 = 458752 & i4;
                        if (i8 == 131072) {
                            z10 = true;
                        } else {
                            z10 = false;
                        }
                        z11 = zG8 | z10;
                        objU3 = i0Var.U();
                        if (z11) {
                            objU3 = new Function1() { // from class: com.swiggy.android.dw.renderer.compose.utils.res.b
                                @Override // kotlin.jvm.functions.Function1
                                public final Object invoke(Object obj2) {
                                    int i118 = i6;
                                    in.swiggy.android.nux.fragments.b bVar5 = bVar2;
                                    s sVar3 = sVar;
                                    switch (i118) {
                                        case 0:
                                            ((coil3.compose.g) obj2).getClass();
                                            if (sVar3 != null) {
                                                sVar3.put(((f) bVar5).b, null);
                                            }
                                            break;
                                        default:
                                            coil3.compose.e eVar = (coil3.compose.e) obj2;
                                            eVar.getClass();
                                            if (sVar3 != null) {
                                                String str8 = ((f) bVar5).b;
                                                String message = eVar.b.f13774c.getMessage();
                                                if (message == null) {
                                                    message = "Placeholder load failed";
                                                }
                                                sVar3.put(str8, message);
                                            }
                                            break;
                                    }
                                    return Unit.f87273a;
                                }
                            };
                            i0Var.t0(objU3);
                        } else {
                            objU3 = new Function1() { // from class: com.swiggy.android.dw.renderer.compose.utils.res.b
                                @Override // kotlin.jvm.functions.Function1
                                public final Object invoke(Object obj2) {
                                    int i118 = i6;
                                    in.swiggy.android.nux.fragments.b bVar5 = bVar2;
                                    s sVar3 = sVar;
                                    switch (i118) {
                                        case 0:
                                            ((coil3.compose.g) obj2).getClass();
                                            if (sVar3 != null) {
                                                sVar3.put(((f) bVar5).b, null);
                                            }
                                            break;
                                        default:
                                            coil3.compose.e eVar = (coil3.compose.e) obj2;
                                            eVar.getClass();
                                            if (sVar3 != null) {
                                                String str8 = ((f) bVar5).b;
                                                String message = eVar.b.f13774c.getMessage();
                                                if (message == null) {
                                                    message = "Placeholder load failed";
                                                }
                                                sVar3.put(str8, message);
                                            }
                                            break;
                                    }
                                    return Unit.f87273a;
                                }
                            };
                            i0Var.t0(objU3);
                        }
                        function1 = (Function1) objU3;
                        boolean zG9 = i0Var.g(sVar);
                        if (i8 == 131072) {
                            z12 = true;
                        } else {
                            z12 = false;
                        }
                        z13 = z12 | zG9;
                        objU4 = i0Var.U();
                        if (z13) {
                            objU4 = new Function1() { // from class: com.swiggy.android.dw.renderer.compose.utils.res.b
                                @Override // kotlin.jvm.functions.Function1
                                public final Object invoke(Object obj2) {
                                    int i118 = i5;
                                    in.swiggy.android.nux.fragments.b bVar5 = bVar2;
                                    s sVar3 = sVar;
                                    switch (i118) {
                                        case 0:
                                            ((coil3.compose.g) obj2).getClass();
                                            if (sVar3 != null) {
                                                sVar3.put(((f) bVar5).b, null);
                                            }
                                            break;
                                        default:
                                            coil3.compose.e eVar = (coil3.compose.e) obj2;
                                            eVar.getClass();
                                            if (sVar3 != null) {
                                                String str8 = ((f) bVar5).b;
                                                String message = eVar.b.f13774c.getMessage();
                                                if (message == null) {
                                                    message = "Placeholder load failed";
                                                }
                                                sVar3.put(str8, message);
                                            }
                                            break;
                                    }
                                    return Unit.f87273a;
                                }
                            };
                            i0Var.t0(objU4);
                        } else {
                            objU4 = new Function1() { // from class: com.swiggy.android.dw.renderer.compose.utils.res.b
                                @Override // kotlin.jvm.functions.Function1
                                public final Object invoke(Object obj2) {
                                    int i118 = i5;
                                    in.swiggy.android.nux.fragments.b bVar5 = bVar2;
                                    s sVar3 = sVar;
                                    switch (i118) {
                                        case 0:
                                            ((coil3.compose.g) obj2).getClass();
                                            if (sVar3 != null) {
                                                sVar3.put(((f) bVar5).b, null);
                                            }
                                            break;
                                        default:
                                            coil3.compose.e eVar = (coil3.compose.e) obj2;
                                            eVar.getClass();
                                            if (sVar3 != null) {
                                                String str8 = ((f) bVar5).b;
                                                String message = eVar.b.f13774c.getMessage();
                                                if (message == null) {
                                                    message = "Placeholder load failed";
                                                }
                                                sVar3.put(str8, message);
                                            }
                                            break;
                                    }
                                    return Unit.f87273a;
                                }
                            };
                            i0Var.t0(objU4);
                        }
                        function3 = (Function1) objU4;
                        androidx.compose.ui.layout.n nVar2 = o.b;
                        coil3.o oVarA2 = coil3.q.a((Context) i0Var.k(AndroidCompositionLocals_androidKt.b));
                        coil3.compose.b bVar5 = (coil3.compose.b) i0Var.k(coil3.compose.p.f13519a);
                        int i118 = coil3.compose.internal.i.b;
                        if (function1 == null) {
                            gVar = new coil3.compose.internal.g(function1, function3, 0);
                        } else {
                            gVar = new coil3.compose.internal.g(function1, function3, 0);
                        }
                        i0Var.j0(-1242991349);
                        Trace.beginSection("rememberAsyncImagePainter");
                        coil3.request.f fVarB2 = coil3.compose.internal.i.b(str7, i0Var);
                        coil3.compose.internal.i.e(fVarB2);
                        cVar3 = new coil3.compose.c(oVarA2, bVar5, fVarB2);
                        objU5 = i0Var.U();
                        if (objU5 == w0Var) {
                            objU5 = new coil3.compose.i(cVar3);
                            i0Var.t0(objU5);
                        }
                        coil3.compose.i iVar5 = (coil3.compose.i) objU5;
                        objU6 = i0Var.U();
                        if (objU6 == w0Var) {
                            objU6 = j.l(EmptyCoroutineContext.f87364a, i0Var);
                            i0Var.t0(objU6);
                        }
                        iVar5.f13485l = (d0) objU6;
                        iVar5.f13486m = iVar;
                        iVar5.n = gVar;
                        iVar5.o = nVar2;
                        iVar5.p = 1;
                        iVar5.q = coil3.compose.internal.i.a(i0Var);
                        iVar5.o(cVar3);
                        i0Var.s(false);
                        Trace.endSection();
                        i0Var.s(false);
                        objB = iVar5;
                    } else if (bVar2 instanceof g) {
                        i0Var.j0(1237894566);
                        i0Var.s(false);
                        z9 = z5;
                        sVar2 = sVar;
                        i7 = i4;
                        objB = new androidx.compose.ui.graphics.painter.b(((a0) CollectionsKt.m0(kotlin.collections.a0.j(new a0(androidx.compose.ui.graphics.i0.c(4294173670L)), new a0(androidx.compose.ui.graphics.i0.c(4293127889L)), new a0(androidx.compose.ui.graphics.i0.c(4292865011L)), new a0(androidx.compose.ui.graphics.i0.c(4294569173L))), Random.f87473a)).f7017a);
                    } else {
                        sVar2 = sVar;
                        i7 = i4;
                        z9 = z5;
                        if (bVar2 instanceof h) {
                            i0Var.j0(1237897982);
                            objB = org.jetbrains.compose.resources.g.b((org.jetbrains.compose.resources.d) com.swiggy.android.dw.renderer_compose_beta.generated.resources.a.b.getF87262a(), i0Var);
                            i0Var.s(false);
                        } else {
                            i0Var.j0(-279795464);
                            i0Var.s(false);
                            objB = null;
                        }
                    }
                    z2 z2Var3 = AndroidCompositionLocals_androidKt.b;
                    cVar4 = new coil3.request.c((Context) i0Var.k(z2Var3));
                    cVar4.f13776c = str4;
                    androidx.core.view.accessibility.d dVar5 = coil3.request.g.f13819a;
                    androidx.core.view.accessibility.d dVar6 = coil3.request.h.f13822a;
                    coil3.transition.a aVar6 = new coil3.transition.a(200);
                    obj = cVar4.p;
                    if (obj instanceof coil3.h) {
                        hVar = (coil3.h) obj;
                    } else if (obj instanceof coil3.i) {
                        kotlinx.io.a.a();
                        return;
                    } else {
                        coil3.h hVar4 = new coil3.h((coil3.i) obj);
                        cVar4.p = hVar4;
                        hVar = hVar4;
                    }
                    hVar.f13607a.put(coil3.request.h.f13822a, aVar6);
                    if (z9) {
                        cVar4.f13779f = new coil3.svg.e();
                    }
                    coil3.request.f fVarA3 = cVar4.a();
                    if (str3 != null) {
                        qVar4 = new androidx.compose.ui.graphics.q(in.swiggy.android.notificationkit.processors.b.B(str3), 5);
                    } else {
                        qVar4 = null;
                    }
                    boolean zG10 = i0Var.g(sVar2);
                    i9 = i7 & 112;
                    if (i9 == 32) {
                        z14 = true;
                    } else {
                        z14 = false;
                    }
                    z15 = zG10 | z14;
                    objU7 = i0Var.U();
                    if (z15) {
                        final int i119 = 0;
                        objU7 = new Function1() { // from class: com.swiggy.android.dw.renderer.compose.utils.res.c
                            @Override // kotlin.jvm.functions.Function1
                            public final Object invoke(Object obj2) {
                                int i1110 = i119;
                                String str8 = str4;
                                s sVar3 = sVar2;
                                switch (i1110) {
                                    case 0:
                                        ((coil3.compose.g) obj2).getClass();
                                        if (sVar3 != null) {
                                            sVar3.put(str8, null);
                                        }
                                        break;
                                    default:
                                        coil3.compose.e eVar = (coil3.compose.e) obj2;
                                        eVar.getClass();
                                        if (sVar3 != null) {
                                            String message = eVar.b.f13774c.getMessage();
                                            if (message == null) {
                                                message = "Image load failed";
                                            }
                                            sVar3.put(str8, message);
                                        }
                                        break;
                                }
                                return Unit.f87273a;
                            }
                        };
                        i0Var.t0(objU7);
                    } else {
                        final int i1110 = 0;
                        objU7 = new Function1() { // from class: com.swiggy.android.dw.renderer.compose.utils.res.c
                            @Override // kotlin.jvm.functions.Function1
                            public final Object invoke(Object obj2) {
                                int i1111 = i1110;
                                String str8 = str4;
                                s sVar3 = sVar2;
                                switch (i1111) {
                                    case 0:
                                        ((coil3.compose.g) obj2).getClass();
                                        if (sVar3 != null) {
                                            sVar3.put(str8, null);
                                        }
                                        break;
                                    default:
                                        coil3.compose.e eVar = (coil3.compose.e) obj2;
                                        eVar.getClass();
                                        if (sVar3 != null) {
                                            String message = eVar.b.f13774c.getMessage();
                                            if (message == null) {
                                                message = "Image load failed";
                                            }
                                            sVar3.put(str8, message);
                                        }
                                        break;
                                }
                                return Unit.f87273a;
                            }
                        };
                        i0Var.t0(objU7);
                    }
                    function4 = (Function1) objU7;
                    boolean zG11 = i0Var.g(sVar2);
                    if (i9 == 32) {
                        z16 = true;
                    } else {
                        z16 = false;
                    }
                    z17 = zG11 | z16;
                    objU8 = i0Var.U();
                    if (z17) {
                        final int i1111 = 1;
                        objU8 = new Function1() { // from class: com.swiggy.android.dw.renderer.compose.utils.res.c
                            @Override // kotlin.jvm.functions.Function1
                            public final Object invoke(Object obj2) {
                                int i1112 = i1111;
                                String str8 = str4;
                                s sVar3 = sVar2;
                                switch (i1112) {
                                    case 0:
                                        ((coil3.compose.g) obj2).getClass();
                                        if (sVar3 != null) {
                                            sVar3.put(str8, null);
                                        }
                                        break;
                                    default:
                                        coil3.compose.e eVar = (coil3.compose.e) obj2;
                                        eVar.getClass();
                                        if (sVar3 != null) {
                                            String message = eVar.b.f13774c.getMessage();
                                            if (message == null) {
                                                message = "Image load failed";
                                            }
                                            sVar3.put(str8, message);
                                        }
                                        break;
                                }
                                return Unit.f87273a;
                            }
                        };
                        i0Var.t0(objU8);
                    } else {
                        final int i1112 = 1;
                        objU8 = new Function1() { // from class: com.swiggy.android.dw.renderer.compose.utils.res.c
                            @Override // kotlin.jvm.functions.Function1
                            public final Object invoke(Object obj2) {
                                int i1113 = i1112;
                                String str8 = str4;
                                s sVar3 = sVar2;
                                switch (i1113) {
                                    case 0:
                                        ((coil3.compose.g) obj2).getClass();
                                        if (sVar3 != null) {
                                            sVar3.put(str8, null);
                                        }
                                        break;
                                    default:
                                        coil3.compose.e eVar = (coil3.compose.e) obj2;
                                        eVar.getClass();
                                        if (sVar3 != null) {
                                            String message = eVar.b.f13774c.getMessage();
                                            if (message == null) {
                                                message = "Image load failed";
                                            }
                                            sVar3.put(str8, message);
                                        }
                                        break;
                                }
                                return Unit.f87273a;
                            }
                        };
                        i0Var.t0(objU8);
                    }
                    function5 = (Function1) objU8;
                    int i1113 = ((i7 >> 3) & 1008) | 36864;
                    androidx.compose.ui.g gVar5 = androidx.compose.ui.b.f6882e;
                    int i1114 = ((i1113 << 3) & 7168) | (i1113 & 126) | 2392064;
                    int i1115 = (((i7 >> 12) & 14) << 3) & 112;
                    int i1116 = i1114 >> 3;
                    coil3.compose.internal.a aVar7 = new coil3.compose.internal.a(coil3.q.a((Context) i0Var.k(z2Var3)), (coil3.compose.b) i0Var.k(coil3.compose.p.f13519a), fVarA3);
                    int i22 = coil3.compose.internal.i.b;
                    if (objB == null) {
                        iVar = new androidx.compose.foundation.i(14, objB, objB, objB);
                    } else {
                        iVar = new androidx.compose.foundation.i(14, objB, objB, objB);
                    }
                    Function1 function8 = iVar;
                    if (function4 == null) {
                        gVar2 = new coil3.compose.internal.g(function4, function5, 0);
                    } else {
                        gVar2 = new coil3.compose.internal.g(function4, function5, 0);
                    }
                    in.swiggy.android.instamart_widgets.di.a.a(aVar7, str2, qVar, function8, gVar2, gVar5, pVar, qVar4, i0Var, (i1114 & 112) | (i1116 & 896) | ((i1115 << 15) & 3670016), 0);
                    z2 = z9;
                }
                sVar2 = sVar;
                i7 = i4;
                z9 = z5;
                z2 z2Var4 = AndroidCompositionLocals_androidKt.b;
                cVar4 = new coil3.request.c((Context) i0Var.k(z2Var4));
                cVar4.f13776c = str4;
                androidx.core.view.accessibility.d dVar7 = coil3.request.g.f13819a;
                androidx.core.view.accessibility.d dVar8 = coil3.request.h.f13822a;
                coil3.transition.a aVar8 = new coil3.transition.a(200);
                obj = cVar4.p;
                if (obj instanceof coil3.h) {
                    hVar = (coil3.h) obj;
                } else if (obj instanceof coil3.i) {
                    kotlinx.io.a.a();
                    return;
                } else {
                    coil3.h hVar5 = new coil3.h((coil3.i) obj);
                    cVar4.p = hVar5;
                    hVar = hVar5;
                }
                hVar.f13607a.put(coil3.request.h.f13822a, aVar8);
                if (z9) {
                    cVar4.f13779f = new coil3.svg.e();
                }
                coil3.request.f fVarA4 = cVar4.a();
                if (str3 != null) {
                    qVar4 = new androidx.compose.ui.graphics.q(in.swiggy.android.notificationkit.processors.b.B(str3), 5);
                } else {
                    qVar4 = null;
                }
                boolean zG12 = i0Var.g(sVar2);
                i9 = i7 & 112;
                if (i9 == 32) {
                    z14 = true;
                } else {
                    z14 = false;
                }
                z15 = zG12 | z14;
                objU7 = i0Var.U();
                if (z15) {
                    final int i1117 = 0;
                    objU7 = new Function1() { // from class: com.swiggy.android.dw.renderer.compose.utils.res.c
                        @Override // kotlin.jvm.functions.Function1
                        public final Object invoke(Object obj2) {
                            int i1118 = i1117;
                            String str8 = str4;
                            s sVar3 = sVar2;
                            switch (i1118) {
                                case 0:
                                    ((coil3.compose.g) obj2).getClass();
                                    if (sVar3 != null) {
                                        sVar3.put(str8, null);
                                    }
                                    break;
                                default:
                                    coil3.compose.e eVar = (coil3.compose.e) obj2;
                                    eVar.getClass();
                                    if (sVar3 != null) {
                                        String message = eVar.b.f13774c.getMessage();
                                        if (message == null) {
                                            message = "Image load failed";
                                        }
                                        sVar3.put(str8, message);
                                    }
                                    break;
                            }
                            return Unit.f87273a;
                        }
                    };
                    i0Var.t0(objU7);
                } else {
                    final int i1118 = 0;
                    objU7 = new Function1() { // from class: com.swiggy.android.dw.renderer.compose.utils.res.c
                        @Override // kotlin.jvm.functions.Function1
                        public final Object invoke(Object obj2) {
                            int i1119 = i1118;
                            String str8 = str4;
                            s sVar3 = sVar2;
                            switch (i1119) {
                                case 0:
                                    ((coil3.compose.g) obj2).getClass();
                                    if (sVar3 != null) {
                                        sVar3.put(str8, null);
                                    }
                                    break;
                                default:
                                    coil3.compose.e eVar = (coil3.compose.e) obj2;
                                    eVar.getClass();
                                    if (sVar3 != null) {
                                        String message = eVar.b.f13774c.getMessage();
                                        if (message == null) {
                                            message = "Image load failed";
                                        }
                                        sVar3.put(str8, message);
                                    }
                                    break;
                            }
                            return Unit.f87273a;
                        }
                    };
                    i0Var.t0(objU7);
                }
                function4 = (Function1) objU7;
                boolean zG13 = i0Var.g(sVar2);
                if (i9 == 32) {
                    z16 = true;
                } else {
                    z16 = false;
                }
                z17 = zG13 | z16;
                objU8 = i0Var.U();
                if (z17) {
                    final int i1119 = 1;
                    objU8 = new Function1() { // from class: com.swiggy.android.dw.renderer.compose.utils.res.c
                        @Override // kotlin.jvm.functions.Function1
                        public final Object invoke(Object obj2) {
                            int i11110 = i1119;
                            String str8 = str4;
                            s sVar3 = sVar2;
                            switch (i11110) {
                                case 0:
                                    ((coil3.compose.g) obj2).getClass();
                                    if (sVar3 != null) {
                                        sVar3.put(str8, null);
                                    }
                                    break;
                                default:
                                    coil3.compose.e eVar = (coil3.compose.e) obj2;
                                    eVar.getClass();
                                    if (sVar3 != null) {
                                        String message = eVar.b.f13774c.getMessage();
                                        if (message == null) {
                                            message = "Image load failed";
                                        }
                                        sVar3.put(str8, message);
                                    }
                                    break;
                            }
                            return Unit.f87273a;
                        }
                    };
                    i0Var.t0(objU8);
                } else {
                    final int i11110 = 1;
                    objU8 = new Function1() { // from class: com.swiggy.android.dw.renderer.compose.utils.res.c
                        @Override // kotlin.jvm.functions.Function1
                        public final Object invoke(Object obj2) {
                            int i11111 = i11110;
                            String str8 = str4;
                            s sVar3 = sVar2;
                            switch (i11111) {
                                case 0:
                                    ((coil3.compose.g) obj2).getClass();
                                    if (sVar3 != null) {
                                        sVar3.put(str8, null);
                                    }
                                    break;
                                default:
                                    coil3.compose.e eVar = (coil3.compose.e) obj2;
                                    eVar.getClass();
                                    if (sVar3 != null) {
                                        String message = eVar.b.f13774c.getMessage();
                                        if (message == null) {
                                            message = "Image load failed";
                                        }
                                        sVar3.put(str8, message);
                                    }
                                    break;
                            }
                            return Unit.f87273a;
                        }
                    };
                    i0Var.t0(objU8);
                }
                function5 = (Function1) objU8;
                int i11111 = ((i7 >> 3) & 1008) | 36864;
                androidx.compose.ui.g gVar6 = androidx.compose.ui.b.f6882e;
                int i11112 = ((i11111 << 3) & 7168) | (i11111 & 126) | 2392064;
                int i11113 = (((i7 >> 12) & 14) << 3) & 112;
                int i11114 = i11112 >> 3;
                coil3.compose.internal.a aVar9 = new coil3.compose.internal.a(coil3.q.a((Context) i0Var.k(z2Var4)), (coil3.compose.b) i0Var.k(coil3.compose.p.f13519a), fVarA4);
                int i23 = coil3.compose.internal.i.b;
                if (objB == null) {
                    iVar = new androidx.compose.foundation.i(14, objB, objB, objB);
                } else {
                    iVar = new androidx.compose.foundation.i(14, objB, objB, objB);
                }
                Function1 function9 = iVar;
                if (function4 == null) {
                    gVar2 = new coil3.compose.internal.g(function4, function5, 0);
                } else {
                    gVar2 = new coil3.compose.internal.g(function4, function5, 0);
                }
                in.swiggy.android.instamart_widgets.di.a.a(aVar9, str2, qVar, function9, gVar2, gVar6, pVar, qVar4, i0Var, (i11112 & 112) | (i11114 & 896) | ((i11113 << 15) & 3670016), 0);
                z2 = z9;
            }
            y1VarW.f6839d = aVar;
        }
        bVar2 = bVar;
        str4 = str;
        i0Var.c0();
        y1VarW = i0Var.w();
        if (y1VarW != null) {
            aVar = new a(cVar, str4, str2, qVar, pVar, bVar2, str3, z2, i2, i3, 1);
            y1VarW.f6839d = aVar;
        }
    }
}
