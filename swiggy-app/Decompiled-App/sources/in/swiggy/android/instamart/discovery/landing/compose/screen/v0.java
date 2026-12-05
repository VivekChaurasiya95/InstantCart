package in.swiggy.android.instamart.discovery.landing.compose.screen;

import android.content.Context;
import android.content.res.TypedArray;
import android.view.ContextThemeWrapper;
import androidx.compose.foundation.layout.n2;
import androidx.compose.foundation.layout.z2;
import androidx.compose.material.q5;
import androidx.compose.runtime.y2;
import androidx.compose.ui.platform.AndroidCompositionLocals_androidKt;
import com.google.mlkit.vision.barcode.common.Barcode;
import com.newrelic.agent.android.util.Streams;
import in.swiggy.android.compose.screen.host.je;
import in.swiggy.android.dls.textview.TextColor;
import in.swiggy.android.dls.textview.TextStyleV2;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;

/* JADX INFO: loaded from: classes6.dex */
public abstract class v0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final androidx.compose.ui.text.font.m f53901a;
    public static final androidx.compose.ui.text.font.m b;

    static {
        int i2 = in.swiggy.android.commonsui.ui.i.swiggy_icon_font;
        androidx.compose.ui.text.font.t tVar = androidx.compose.ui.text.font.t.f8453g;
        f53901a = com.facebook.appevents.cloudbridge.c.a(com.facebook.appevents.internal.e.b(i2, tVar, 12));
        b = com.facebook.appevents.cloudbridge.c.a(com.facebook.appevents.internal.e.b(in.swiggy.android.dls.j.gilroy_regular, tVar, 12));
    }

    public static final void a(in.swiggy.android.instamart.discovery.landing.compose.screen.pageconfig.a aVar, Function0 function0, Function0 function1, Function1 function2, Function1 function3, long j2, androidx.compose.runtime.m mVar, int i2) {
        int i3;
        Function1 function4;
        androidx.compose.runtime.i0 i0Var;
        androidx.compose.runtime.i0 i0Var2 = (androidx.compose.runtime.i0) mVar;
        i0Var2.l0(1334973944);
        if ((i2 & 6) == 0) {
            i3 = (i0Var2.i(aVar) ? 4 : 2) | i2;
        } else {
            i3 = i2;
        }
        int i4 = 16;
        if ((i2 & 48) == 0) {
            i3 |= i0Var2.i(function0) ? 32 : 16;
        }
        if ((i2 & 384) == 0) {
            i3 |= i0Var2.i(function1) ? 256 : 128;
        }
        if ((i2 & 3072) == 0) {
            function4 = function2;
            i3 |= i0Var2.i(function4) ? Barcode.FORMAT_PDF417 : 1024;
        } else {
            function4 = function2;
        }
        if ((i2 & 24576) == 0) {
            i3 |= i0Var2.i(function3) ? 16384 : 8192;
        }
        if ((196608 & i2) == 0) {
            i3 |= i0Var2.f(j2) ? 131072 : Streams.DEFAULT_BUFFER_SIZE;
        }
        int i5 = 0;
        if (i0Var2.Z(i3 & 1, (74899 & i3) != 74898)) {
            androidx.compose.ui.q qVarE = n2.e(androidx.compose.ui.n.b, 1.0f);
            boolean z = (i3 & 112) == 32;
            Object objU = i0Var2.U();
            if (z || objU == androidx.compose.runtime.l.f6605a) {
                objU = new j0(function0, i5);
                i0Var2.t0(objU);
            }
            androidx.compose.ui.q qVarH = androidx.compose.ui.graphics.i0.h(qVarE, (Function1) objU);
            i0Var2.j0(468356887);
            in.swiggy.android.dls.compose.theme.w wVar = (in.swiggy.android.dls.compose.theme.w) i0Var2.k(in.swiggy.android.dls.compose.theme.i0.b);
            i0Var2.s(false);
            androidx.compose.ui.q qVarO = androidx.compose.foundation.layout.k.o(n2.g(androidx.compose.ui.draw.h.a(z2.m(androidx.compose.foundation.p.d(qVarH, wVar.Q1(), androidx.compose.ui.graphics.i0.b)), new androidx.compose.foundation.text.c(j2, i4)), 56.0f), in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, 16.0f, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, 11);
            androidx.compose.foundation.layout.i2 i2VarA = androidx.compose.foundation.layout.g2.a(androidx.compose.foundation.layout.k.f3586a, androidx.compose.ui.b.f6888k, i0Var2, 48);
            int iHashCode = Long.hashCode(i0Var2.T);
            androidx.compose.runtime.internal.k kVarM = i0Var2.m();
            androidx.compose.ui.q qVarD = androidx.compose.ui.j.d(i0Var2, qVarO);
            androidx.compose.ui.node.g.N0.getClass();
            Function0 function5 = androidx.compose.ui.node.f.b;
            i0Var2.n0();
            if (i0Var2.S) {
                i0Var2.l(function5);
            } else {
                i0Var2.w0();
            }
            androidx.compose.runtime.j.r(i0Var2, i2VarA, androidx.compose.ui.node.f.f7797g);
            androidx.compose.runtime.j.r(i0Var2, kVarM, androidx.compose.ui.node.f.f7796f);
            androidx.compose.runtime.j.r(i0Var2, Integer.valueOf(iHashCode), androidx.compose.ui.node.f.f7800j);
            androidx.compose.runtime.j.q(i0Var2, androidx.compose.ui.node.f.f7801k);
            androidx.compose.runtime.j.r(i0Var2, qVarD, androidx.compose.ui.node.f.f7794d);
            int i6 = i3 >> 6;
            m(function1, i0Var2, i6 & 14);
            int i7 = i3 & 14;
            c(aVar, androidx.compose.foundation.layout.k.o(new androidx.compose.foundation.layout.r1(1.0f, true), 16.0f, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, 24.0f, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, 10), TextColor.TEXT_COLOR_HIGHEST_EMPHASIS, null, true, false, i0Var2, i7 | 24960, 40);
            f(aVar, function4, function3, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, i0Var2, i7 | 3072 | (i6 & 112) | (i6 & 896), 16);
            i0Var = i0Var2;
            i0Var.s(true);
        } else {
            i0Var = i0Var2;
            i0Var.c0();
        }
        androidx.compose.runtime.y1 y1VarW = i0Var.w();
        if (y1VarW != null) {
            y1VarW.f6839d = new k0(aVar, function0, function1, function2, function3, j2, i2);
        }
    }

    /* JADX WARN: Code duplicated, block: B:31:0x0054  */
    /* JADX WARN: Code duplicated, block: B:33:0x0059  */
    /* JADX WARN: Code duplicated, block: B:35:0x005d  */
    /* JADX WARN: Code duplicated, block: B:37:0x0065  */
    /* JADX WARN: Code duplicated, block: B:38:0x0068  */
    /* JADX WARN: Code duplicated, block: B:42:0x006f  */
    /* JADX WARN: Code duplicated, block: B:44:0x0075  */
    /* JADX WARN: Code duplicated, block: B:45:0x0078  */
    /* JADX WARN: Code duplicated, block: B:49:0x0083  */
    /* JADX WARN: Code duplicated, block: B:50:0x0085  */
    /* JADX WARN: Code duplicated, block: B:53:0x008e  */
    /* JADX WARN: Code duplicated, block: B:55:0x0092  */
    /* JADX WARN: Code duplicated, block: B:58:0x0096  */
    /* JADX WARN: Code duplicated, block: B:59:0x0098  */
    /* JADX WARN: Code duplicated, block: B:62:0x00a7  */
    /* JADX WARN: Code duplicated, block: B:65:0x00e1  */
    /* JADX WARN: Code duplicated, block: B:66:0x00e5  */
    /* JADX WARN: Code duplicated, block: B:69:0x010d  */
    /* JADX WARN: Code duplicated, block: B:70:0x0117  */
    /* JADX WARN: Code duplicated, block: B:72:0x0133  */
    /* JADX WARN: Code duplicated, block: B:75:0x013e  */
    /* JADX WARN: Code duplicated, block: B:77:? A[RETURN, SYNTHETIC] */
    public static final void b(final int i2, final Function0 function0, androidx.compose.ui.q qVar, androidx.compose.ui.graphics.a0 a0Var, final float f2, androidx.compose.runtime.m mVar, final int i3, final int i4) {
        int i5;
        Function0 function1;
        androidx.compose.ui.q qVar2;
        int i6;
        androidx.compose.ui.graphics.a0 a0Var2;
        int i7;
        boolean z;
        final androidx.compose.ui.q qVar3;
        final androidx.compose.ui.graphics.a0 a0Var3;
        androidx.compose.runtime.y1 y1VarW;
        androidx.compose.ui.n nVar;
        androidx.compose.ui.graphics.a0 a0Var4;
        Object objU;
        Function0 function2;
        androidx.compose.ui.graphics.q qVar4;
        int i8;
        androidx.compose.runtime.i0 i0Var = (androidx.compose.runtime.i0) mVar;
        i0Var.l0(-1647844826);
        if ((i3 & 6) == 0) {
            i5 = (i0Var.e(i2) ? 4 : 2) | i3;
        } else {
            i5 = i3;
        }
        if ((i3 & 48) == 0) {
            function1 = function0;
            i5 |= i0Var.i(function1) ? 32 : 16;
        } else {
            function1 = function0;
        }
        int i9 = i4 & 4;
        if (i9 == 0) {
            if ((i3 & 384) == 0) {
                qVar2 = qVar;
                i5 |= i0Var.g(qVar2) ? 256 : 128;
            }
            i6 = i4 & 8;
            if (i6 != 0) {
                if ((i3 & 3072) == 0) {
                    a0Var2 = a0Var;
                    if (i0Var.g(a0Var2)) {
                        i7 = Barcode.FORMAT_PDF417;
                    } else {
                        i7 = 1024;
                    }
                    i5 |= i7;
                }
                if ((i3 & 24576) == 0) {
                    if (i0Var.d(f2)) {
                        i8 = 16384;
                    } else {
                        i8 = 8192;
                    }
                    i5 |= i8;
                }
                if ((i5 & 9363) != 9362) {
                    z = true;
                } else {
                    z = false;
                }
                if (i0Var.Z(i5 & 1, z)) {
                    nVar = androidx.compose.ui.n.b;
                    if (i9 != 0) {
                        qVar2 = nVar;
                    }
                    if (i6 != 0) {
                        a0Var4 = null;
                    } else {
                        a0Var4 = a0Var2;
                    }
                    androidx.compose.ui.q qVarO = n2.o(qVar2, 36.0f);
                    objU = i0Var.U();
                    if (objU == androidx.compose.runtime.l.f6605a) {
                        objU = androidx.camera.camera2.internal.l.e(i0Var);
                    }
                    androidx.compose.ui.q qVarI = androidx.compose.foundation.p.i(qVarO, (androidx.compose.foundation.interaction.l) objU, null, false, null, null, function1, 28);
                    androidx.compose.ui.layout.z0 z0VarD = androidx.compose.foundation.layout.r.d(androidx.compose.ui.b.f6882e, false);
                    int iHashCode = Long.hashCode(i0Var.T);
                    androidx.compose.runtime.internal.k kVarM = i0Var.m();
                    androidx.compose.ui.q qVarD = androidx.compose.ui.j.d(i0Var, qVarI);
                    androidx.compose.ui.node.g.N0.getClass();
                    function2 = androidx.compose.ui.node.f.b;
                    i0Var.n0();
                    if (i0Var.S) {
                        i0Var.l(function2);
                    } else {
                        i0Var.w0();
                    }
                    androidx.compose.runtime.j.r(i0Var, z0VarD, androidx.compose.ui.node.f.f7797g);
                    androidx.compose.runtime.j.r(i0Var, kVarM, androidx.compose.ui.node.f.f7796f);
                    androidx.compose.runtime.j.r(i0Var, Integer.valueOf(iHashCode), androidx.compose.ui.node.f.f7800j);
                    androidx.compose.runtime.j.q(i0Var, androidx.compose.ui.node.f.f7801k);
                    androidx.compose.runtime.j.r(i0Var, qVarD, androidx.compose.ui.node.f.f7794d);
                    androidx.compose.ui.graphics.painter.c cVarA0 = com.google.android.play.core.appupdate.b.A0(i2, i0Var, i5 & 14);
                    if (a0Var4 != null) {
                        qVar4 = new androidx.compose.ui.graphics.q(a0Var4.f7017a, 5);
                    } else {
                        qVar4 = null;
                    }
                    androidx.compose.foundation.p.a(cVarA0, null, n2.o(nVar, f2), null, null, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, qVar4, i0Var, 56, 56);
                    i0Var.s(true);
                    androidx.compose.ui.q qVar5 = qVar2;
                    a0Var3 = a0Var4;
                    qVar3 = qVar5;
                } else {
                    i0Var.c0();
                    qVar3 = qVar2;
                    a0Var3 = a0Var2;
                }
                y1VarW = i0Var.w();
                if (y1VarW != null) {
                    y1VarW.f6839d = new Function2() { // from class: in.swiggy.android.instamart.discovery.landing.compose.screen.s0
                        @Override // kotlin.jvm.functions.Function2
                        public final Object invoke(Object obj, Object obj2) {
                            ((Integer) obj2).getClass();
                            v0.b(i2, function0, qVar3, a0Var3, f2, (androidx.compose.runtime.m) obj, androidx.compose.runtime.j.t(i3 | 1), i4);
                            return Unit.f87273a;
                        }
                    };
                }
            }
            i5 |= 3072;
            a0Var2 = a0Var;
            if ((i3 & 24576) == 0) {
                if (i0Var.d(f2)) {
                    i8 = 16384;
                } else {
                    i8 = 8192;
                }
                i5 |= i8;
            }
            if ((i5 & 9363) != 9362) {
                z = true;
            } else {
                z = false;
            }
            if (i0Var.Z(i5 & 1, z)) {
                nVar = androidx.compose.ui.n.b;
                if (i9 != 0) {
                    qVar2 = nVar;
                }
                if (i6 != 0) {
                    a0Var4 = null;
                } else {
                    a0Var4 = a0Var2;
                }
                androidx.compose.ui.q qVarO2 = n2.o(qVar2, 36.0f);
                objU = i0Var.U();
                if (objU == androidx.compose.runtime.l.f6605a) {
                    objU = androidx.camera.camera2.internal.l.e(i0Var);
                }
                androidx.compose.ui.q qVarI2 = androidx.compose.foundation.p.i(qVarO2, (androidx.compose.foundation.interaction.l) objU, null, false, null, null, function1, 28);
                androidx.compose.ui.layout.z0 z0VarD2 = androidx.compose.foundation.layout.r.d(androidx.compose.ui.b.f6882e, false);
                int iHashCode2 = Long.hashCode(i0Var.T);
                androidx.compose.runtime.internal.k kVarM2 = i0Var.m();
                androidx.compose.ui.q qVarD2 = androidx.compose.ui.j.d(i0Var, qVarI2);
                androidx.compose.ui.node.g.N0.getClass();
                function2 = androidx.compose.ui.node.f.b;
                i0Var.n0();
                if (i0Var.S) {
                    i0Var.l(function2);
                } else {
                    i0Var.w0();
                }
                androidx.compose.runtime.j.r(i0Var, z0VarD2, androidx.compose.ui.node.f.f7797g);
                androidx.compose.runtime.j.r(i0Var, kVarM2, androidx.compose.ui.node.f.f7796f);
                androidx.compose.runtime.j.r(i0Var, Integer.valueOf(iHashCode2), androidx.compose.ui.node.f.f7800j);
                androidx.compose.runtime.j.q(i0Var, androidx.compose.ui.node.f.f7801k);
                androidx.compose.runtime.j.r(i0Var, qVarD2, androidx.compose.ui.node.f.f7794d);
                androidx.compose.ui.graphics.painter.c cVarA1 = com.google.android.play.core.appupdate.b.A0(i2, i0Var, i5 & 14);
                if (a0Var4 != null) {
                    qVar4 = new androidx.compose.ui.graphics.q(a0Var4.f7017a, 5);
                } else {
                    qVar4 = null;
                }
                androidx.compose.foundation.p.a(cVarA1, null, n2.o(nVar, f2), null, null, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, qVar4, i0Var, 56, 56);
                i0Var.s(true);
                androidx.compose.ui.q qVar6 = qVar2;
                a0Var3 = a0Var4;
                qVar3 = qVar6;
            } else {
                i0Var.c0();
                qVar3 = qVar2;
                a0Var3 = a0Var2;
            }
            y1VarW = i0Var.w();
            if (y1VarW != null) {
                y1VarW.f6839d = new Function2() { // from class: in.swiggy.android.instamart.discovery.landing.compose.screen.s0
                    @Override // kotlin.jvm.functions.Function2
                    public final Object invoke(Object obj, Object obj2) {
                        ((Integer) obj2).getClass();
                        v0.b(i2, function0, qVar3, a0Var3, f2, (androidx.compose.runtime.m) obj, androidx.compose.runtime.j.t(i3 | 1), i4);
                        return Unit.f87273a;
                    }
                };
            }
        }
        i5 |= 384;
        qVar2 = qVar;
        i6 = i4 & 8;
        if (i6 != 0) {
            if ((i3 & 3072) == 0) {
                a0Var2 = a0Var;
                if (i0Var.g(a0Var2)) {
                    i7 = Barcode.FORMAT_PDF417;
                } else {
                    i7 = 1024;
                }
                i5 |= i7;
            }
            if ((i3 & 24576) == 0) {
                if (i0Var.d(f2)) {
                    i8 = 16384;
                } else {
                    i8 = 8192;
                }
                i5 |= i8;
            }
            if ((i5 & 9363) != 9362) {
                z = true;
            } else {
                z = false;
            }
            if (i0Var.Z(i5 & 1, z)) {
                nVar = androidx.compose.ui.n.b;
                if (i9 != 0) {
                    qVar2 = nVar;
                }
                if (i6 != 0) {
                    a0Var4 = null;
                } else {
                    a0Var4 = a0Var2;
                }
                androidx.compose.ui.q qVarO3 = n2.o(qVar2, 36.0f);
                objU = i0Var.U();
                if (objU == androidx.compose.runtime.l.f6605a) {
                    objU = androidx.camera.camera2.internal.l.e(i0Var);
                }
                androidx.compose.ui.q qVarI3 = androidx.compose.foundation.p.i(qVarO3, (androidx.compose.foundation.interaction.l) objU, null, false, null, null, function1, 28);
                androidx.compose.ui.layout.z0 z0VarD3 = androidx.compose.foundation.layout.r.d(androidx.compose.ui.b.f6882e, false);
                int iHashCode3 = Long.hashCode(i0Var.T);
                androidx.compose.runtime.internal.k kVarM3 = i0Var.m();
                androidx.compose.ui.q qVarD3 = androidx.compose.ui.j.d(i0Var, qVarI3);
                androidx.compose.ui.node.g.N0.getClass();
                function2 = androidx.compose.ui.node.f.b;
                i0Var.n0();
                if (i0Var.S) {
                    i0Var.l(function2);
                } else {
                    i0Var.w0();
                }
                androidx.compose.runtime.j.r(i0Var, z0VarD3, androidx.compose.ui.node.f.f7797g);
                androidx.compose.runtime.j.r(i0Var, kVarM3, androidx.compose.ui.node.f.f7796f);
                androidx.compose.runtime.j.r(i0Var, Integer.valueOf(iHashCode3), androidx.compose.ui.node.f.f7800j);
                androidx.compose.runtime.j.q(i0Var, androidx.compose.ui.node.f.f7801k);
                androidx.compose.runtime.j.r(i0Var, qVarD3, androidx.compose.ui.node.f.f7794d);
                androidx.compose.ui.graphics.painter.c cVarA2 = com.google.android.play.core.appupdate.b.A0(i2, i0Var, i5 & 14);
                if (a0Var4 != null) {
                    qVar4 = new androidx.compose.ui.graphics.q(a0Var4.f7017a, 5);
                } else {
                    qVar4 = null;
                }
                androidx.compose.foundation.p.a(cVarA2, null, n2.o(nVar, f2), null, null, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, qVar4, i0Var, 56, 56);
                i0Var.s(true);
                androidx.compose.ui.q qVar7 = qVar2;
                a0Var3 = a0Var4;
                qVar3 = qVar7;
            } else {
                i0Var.c0();
                qVar3 = qVar2;
                a0Var3 = a0Var2;
            }
            y1VarW = i0Var.w();
            if (y1VarW != null) {
                y1VarW.f6839d = new Function2() { // from class: in.swiggy.android.instamart.discovery.landing.compose.screen.s0
                    @Override // kotlin.jvm.functions.Function2
                    public final Object invoke(Object obj, Object obj2) {
                        ((Integer) obj2).getClass();
                        v0.b(i2, function0, qVar3, a0Var3, f2, (androidx.compose.runtime.m) obj, androidx.compose.runtime.j.t(i3 | 1), i4);
                        return Unit.f87273a;
                    }
                };
            }
        }
        i5 |= 3072;
        a0Var2 = a0Var;
        if ((i3 & 24576) == 0) {
            if (i0Var.d(f2)) {
                i8 = 16384;
            } else {
                i8 = 8192;
            }
            i5 |= i8;
        }
        if ((i5 & 9363) != 9362) {
            z = true;
        } else {
            z = false;
        }
        if (i0Var.Z(i5 & 1, z)) {
            nVar = androidx.compose.ui.n.b;
            if (i9 != 0) {
                qVar2 = nVar;
            }
            if (i6 != 0) {
                a0Var4 = null;
            } else {
                a0Var4 = a0Var2;
            }
            androidx.compose.ui.q qVarO4 = n2.o(qVar2, 36.0f);
            objU = i0Var.U();
            if (objU == androidx.compose.runtime.l.f6605a) {
                objU = androidx.camera.camera2.internal.l.e(i0Var);
            }
            androidx.compose.ui.q qVarI4 = androidx.compose.foundation.p.i(qVarO4, (androidx.compose.foundation.interaction.l) objU, null, false, null, null, function1, 28);
            androidx.compose.ui.layout.z0 z0VarD4 = androidx.compose.foundation.layout.r.d(androidx.compose.ui.b.f6882e, false);
            int iHashCode4 = Long.hashCode(i0Var.T);
            androidx.compose.runtime.internal.k kVarM4 = i0Var.m();
            androidx.compose.ui.q qVarD4 = androidx.compose.ui.j.d(i0Var, qVarI4);
            androidx.compose.ui.node.g.N0.getClass();
            function2 = androidx.compose.ui.node.f.b;
            i0Var.n0();
            if (i0Var.S) {
                i0Var.l(function2);
            } else {
                i0Var.w0();
            }
            androidx.compose.runtime.j.r(i0Var, z0VarD4, androidx.compose.ui.node.f.f7797g);
            androidx.compose.runtime.j.r(i0Var, kVarM4, androidx.compose.ui.node.f.f7796f);
            androidx.compose.runtime.j.r(i0Var, Integer.valueOf(iHashCode4), androidx.compose.ui.node.f.f7800j);
            androidx.compose.runtime.j.q(i0Var, androidx.compose.ui.node.f.f7801k);
            androidx.compose.runtime.j.r(i0Var, qVarD4, androidx.compose.ui.node.f.f7794d);
            androidx.compose.ui.graphics.painter.c cVarA3 = com.google.android.play.core.appupdate.b.A0(i2, i0Var, i5 & 14);
            if (a0Var4 != null) {
                qVar4 = new androidx.compose.ui.graphics.q(a0Var4.f7017a, 5);
            } else {
                qVar4 = null;
            }
            androidx.compose.foundation.p.a(cVarA3, null, n2.o(nVar, f2), null, null, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, qVar4, i0Var, 56, 56);
            i0Var.s(true);
            androidx.compose.ui.q qVar8 = qVar2;
            a0Var3 = a0Var4;
            qVar3 = qVar8;
        } else {
            i0Var.c0();
            qVar3 = qVar2;
            a0Var3 = a0Var2;
        }
        y1VarW = i0Var.w();
        if (y1VarW != null) {
            y1VarW.f6839d = new Function2() { // from class: in.swiggy.android.instamart.discovery.landing.compose.screen.s0
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    ((Integer) obj2).getClass();
                    v0.b(i2, function0, qVar3, a0Var3, f2, (androidx.compose.runtime.m) obj, androidx.compose.runtime.j.t(i3 | 1), i4);
                    return Unit.f87273a;
                }
            };
        }
    }

    /* JADX WARN: Code duplicated, block: B:50:0x0084  */
    /* JADX WARN: Code duplicated, block: B:52:0x0088  */
    /* JADX WARN: Code duplicated, block: B:54:0x008b  */
    /* JADX WARN: Code duplicated, block: B:56:0x0093  */
    /* JADX WARN: Code duplicated, block: B:57:0x0096  */
    /* JADX WARN: Code duplicated, block: B:61:0x00a4  */
    /* JADX WARN: Code duplicated, block: B:62:0x00a6  */
    /* JADX WARN: Code duplicated, block: B:65:0x00af A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:66:0x00b1  */
    /* JADX WARN: Code duplicated, block: B:67:0x00b5  */
    /* JADX WARN: Code duplicated, block: B:69:0x00b9  */
    /* JADX WARN: Code duplicated, block: B:71:0x00bc  */
    /* JADX WARN: Code duplicated, block: B:72:0x00be  */
    /* JADX WARN: Code duplicated, block: B:75:0x00e7  */
    /* JADX WARN: Code duplicated, block: B:76:0x00eb  */
    /* JADX WARN: Code duplicated, block: B:79:0x012f  */
    /* JADX WARN: Code duplicated, block: B:81:0x0137  */
    /* JADX WARN: Code duplicated, block: B:82:0x0144  */
    /* JADX WARN: Code duplicated, block: B:84:0x015f  */
    /* JADX WARN: Code duplicated, block: B:86:0x016d  */
    /* JADX WARN: Code duplicated, block: B:89:0x0179  */
    /* JADX WARN: Code duplicated, block: B:91:? A[RETURN, SYNTHETIC] */
    public static final void c(in.swiggy.android.instamart.discovery.landing.compose.screen.pageconfig.a aVar, androidx.compose.ui.q qVar, TextColor textColor, TextStyleV2 textStyleV2, boolean z, boolean z2, androidx.compose.runtime.m mVar, int i2, int i3) {
        int i4;
        boolean z3;
        int i5;
        boolean z4;
        int i6;
        boolean z5;
        TextStyleV2 textStyleV3;
        boolean z6;
        androidx.compose.runtime.y1 y1VarW;
        TextStyleV2 textStyleV4;
        boolean z7;
        boolean z8;
        Function0 function0;
        String str;
        int i7;
        int i8;
        androidx.compose.runtime.i0 i0Var = (androidx.compose.runtime.i0) mVar;
        i0Var.l0(654171363);
        if ((i2 & 6) == 0) {
            i4 = (i0Var.i(aVar) ? 4 : 2) | i2;
        } else {
            i4 = i2;
        }
        if ((i2 & 48) == 0) {
            i4 |= i0Var.g(qVar) ? 32 : 16;
        }
        if ((i2 & 384) == 0) {
            i4 |= i0Var.e(textColor.ordinal()) ? 256 : 128;
        }
        int i9 = i3 & 8;
        if (i9 != 0) {
            i4 |= 3072;
        } else if ((i2 & 3072) == 0) {
            i4 |= i0Var.e(textStyleV2 == null ? -1 : textStyleV2.ordinal()) ? Barcode.FORMAT_PDF417 : 1024;
        }
        int i10 = i3 & 16;
        if (i10 == 0) {
            if ((i2 & 24576) == 0) {
                z3 = z;
                i4 |= i0Var.h(z3) ? 16384 : 8192;
            }
            i5 = i3 & 32;
            if (i5 != 0) {
                if ((196608 & i2) == 0) {
                    z4 = z2;
                    if (i0Var.h(z4)) {
                        i6 = 131072;
                    } else {
                        i6 = Streams.DEFAULT_BUFFER_SIZE;
                    }
                    i4 |= i6;
                }
                if ((74899 & i4) != 74898) {
                    z5 = true;
                } else {
                    z5 = false;
                }
                if (i0Var.Z(i4 & 1, z5)) {
                    if (i9 != 0) {
                        textStyleV4 = TextStyleV2.SUBHEADING1_NEUTRAL_BOLD;
                    } else {
                        textStyleV4 = textStyleV2;
                    }
                    if (i10 != 0) {
                        z3 = false;
                    }
                    if (i5 != 0) {
                        z7 = false;
                    } else {
                        z7 = z4;
                    }
                    int i11 = i4 >> 3;
                    androidx.compose.foundation.layout.a0 a0VarA = androidx.compose.foundation.layout.z.a(androidx.compose.foundation.layout.k.f3587c, androidx.compose.ui.b.f6890m, i0Var, 0);
                    z8 = z7;
                    int iHashCode = Long.hashCode(i0Var.T);
                    androidx.compose.runtime.internal.k kVarM = i0Var.m();
                    androidx.compose.ui.q qVarD = androidx.compose.ui.j.d(i0Var, qVar);
                    androidx.compose.ui.node.g.N0.getClass();
                    function0 = androidx.compose.ui.node.f.b;
                    i0Var.n0();
                    if (i0Var.S) {
                        i0Var.l(function0);
                    } else {
                        i0Var.w0();
                    }
                    androidx.compose.runtime.j.r(i0Var, a0VarA, androidx.compose.ui.node.f.f7797g);
                    androidx.compose.runtime.j.r(i0Var, kVarM, androidx.compose.ui.node.f.f7796f);
                    androidx.compose.runtime.j.r(i0Var, Integer.valueOf(iHashCode), androidx.compose.ui.node.f.f7800j);
                    androidx.compose.runtime.j.q(i0Var, androidx.compose.ui.node.f.f7801k);
                    androidx.compose.runtime.j.r(i0Var, qVarD, androidx.compose.ui.node.f.f7794d);
                    String str2 = aVar.f53848a;
                    str = aVar.b;
                    int i12 = ((i4 >> 6) & 112) | 3072;
                    i7 = i4 & 896;
                    i8 = i11 & 57344;
                    i(str2, textStyleV4, textColor, 2, z8, i0Var, i12 | i7 | i8);
                    TextStyleV2 textStyleV5 = textStyleV4;
                    if (str.length() > 0) {
                        i0Var.j0(1498229268);
                        if (z3) {
                            i0Var.j0(1498252828);
                            n(str, i0Var, 0);
                            i0Var.s(false);
                        } else {
                            i0Var.j0(1498342356);
                            i(aVar.b, TextStyleV2.BODY3_NEUTRAL_REGULAR, textColor, 1, z8, i0Var, i7 | 3120 | i8);
                            i0Var.s(false);
                        }
                    } else {
                        i0Var.j0(1481704873);
                    }
                    i0Var.s(false);
                    i0Var.s(true);
                    z6 = z8;
                    textStyleV3 = textStyleV5;
                } else {
                    i0Var.c0();
                    textStyleV3 = textStyleV2;
                    z6 = z4;
                }
                y1VarW = i0Var.w();
                if (y1VarW != null) {
                    y1VarW.f6839d = new t0(aVar, qVar, textColor, textStyleV3, z3, z6, i2, i3);
                }
            }
            i4 |= 196608;
            z4 = z2;
            if ((74899 & i4) != 74898) {
                z5 = true;
            } else {
                z5 = false;
            }
            if (i0Var.Z(i4 & 1, z5)) {
                if (i9 != 0) {
                    textStyleV4 = TextStyleV2.SUBHEADING1_NEUTRAL_BOLD;
                } else {
                    textStyleV4 = textStyleV2;
                }
                if (i10 != 0) {
                    z3 = false;
                }
                if (i5 != 0) {
                    z7 = false;
                } else {
                    z7 = z4;
                }
                int i13 = i4 >> 3;
                androidx.compose.foundation.layout.a0 a0VarA2 = androidx.compose.foundation.layout.z.a(androidx.compose.foundation.layout.k.f3587c, androidx.compose.ui.b.f6890m, i0Var, 0);
                z8 = z7;
                int iHashCode2 = Long.hashCode(i0Var.T);
                androidx.compose.runtime.internal.k kVarM2 = i0Var.m();
                androidx.compose.ui.q qVarD2 = androidx.compose.ui.j.d(i0Var, qVar);
                androidx.compose.ui.node.g.N0.getClass();
                function0 = androidx.compose.ui.node.f.b;
                i0Var.n0();
                if (i0Var.S) {
                    i0Var.l(function0);
                } else {
                    i0Var.w0();
                }
                androidx.compose.runtime.j.r(i0Var, a0VarA2, androidx.compose.ui.node.f.f7797g);
                androidx.compose.runtime.j.r(i0Var, kVarM2, androidx.compose.ui.node.f.f7796f);
                androidx.compose.runtime.j.r(i0Var, Integer.valueOf(iHashCode2), androidx.compose.ui.node.f.f7800j);
                androidx.compose.runtime.j.q(i0Var, androidx.compose.ui.node.f.f7801k);
                androidx.compose.runtime.j.r(i0Var, qVarD2, androidx.compose.ui.node.f.f7794d);
                String str3 = aVar.f53848a;
                str = aVar.b;
                int i14 = ((i4 >> 6) & 112) | 3072;
                i7 = i4 & 896;
                i8 = i13 & 57344;
                i(str3, textStyleV4, textColor, 2, z8, i0Var, i14 | i7 | i8);
                TextStyleV2 textStyleV6 = textStyleV4;
                if (str.length() > 0) {
                    i0Var.j0(1498229268);
                    if (z3) {
                        i0Var.j0(1498252828);
                        n(str, i0Var, 0);
                        i0Var.s(false);
                    } else {
                        i0Var.j0(1498342356);
                        i(aVar.b, TextStyleV2.BODY3_NEUTRAL_REGULAR, textColor, 1, z8, i0Var, i7 | 3120 | i8);
                        i0Var.s(false);
                    }
                } else {
                    i0Var.j0(1481704873);
                }
                i0Var.s(false);
                i0Var.s(true);
                z6 = z8;
                textStyleV3 = textStyleV6;
            } else {
                i0Var.c0();
                textStyleV3 = textStyleV2;
                z6 = z4;
            }
            y1VarW = i0Var.w();
            if (y1VarW != null) {
                y1VarW.f6839d = new t0(aVar, qVar, textColor, textStyleV3, z3, z6, i2, i3);
            }
        }
        i4 |= 24576;
        z3 = z;
        i5 = i3 & 32;
        if (i5 != 0) {
            if ((196608 & i2) == 0) {
                z4 = z2;
                if (i0Var.h(z4)) {
                    i6 = 131072;
                } else {
                    i6 = Streams.DEFAULT_BUFFER_SIZE;
                }
                i4 |= i6;
            }
            if ((74899 & i4) != 74898) {
                z5 = true;
            } else {
                z5 = false;
            }
            if (i0Var.Z(i4 & 1, z5)) {
                if (i9 != 0) {
                    textStyleV4 = TextStyleV2.SUBHEADING1_NEUTRAL_BOLD;
                } else {
                    textStyleV4 = textStyleV2;
                }
                if (i10 != 0) {
                    z3 = false;
                }
                if (i5 != 0) {
                    z7 = false;
                } else {
                    z7 = z4;
                }
                int i15 = i4 >> 3;
                androidx.compose.foundation.layout.a0 a0VarA3 = androidx.compose.foundation.layout.z.a(androidx.compose.foundation.layout.k.f3587c, androidx.compose.ui.b.f6890m, i0Var, 0);
                z8 = z7;
                int iHashCode3 = Long.hashCode(i0Var.T);
                androidx.compose.runtime.internal.k kVarM3 = i0Var.m();
                androidx.compose.ui.q qVarD3 = androidx.compose.ui.j.d(i0Var, qVar);
                androidx.compose.ui.node.g.N0.getClass();
                function0 = androidx.compose.ui.node.f.b;
                i0Var.n0();
                if (i0Var.S) {
                    i0Var.l(function0);
                } else {
                    i0Var.w0();
                }
                androidx.compose.runtime.j.r(i0Var, a0VarA3, androidx.compose.ui.node.f.f7797g);
                androidx.compose.runtime.j.r(i0Var, kVarM3, androidx.compose.ui.node.f.f7796f);
                androidx.compose.runtime.j.r(i0Var, Integer.valueOf(iHashCode3), androidx.compose.ui.node.f.f7800j);
                androidx.compose.runtime.j.q(i0Var, androidx.compose.ui.node.f.f7801k);
                androidx.compose.runtime.j.r(i0Var, qVarD3, androidx.compose.ui.node.f.f7794d);
                String str4 = aVar.f53848a;
                str = aVar.b;
                int i16 = ((i4 >> 6) & 112) | 3072;
                i7 = i4 & 896;
                i8 = i15 & 57344;
                i(str4, textStyleV4, textColor, 2, z8, i0Var, i16 | i7 | i8);
                TextStyleV2 textStyleV7 = textStyleV4;
                if (str.length() > 0) {
                    i0Var.j0(1498229268);
                    if (z3) {
                        i0Var.j0(1498252828);
                        n(str, i0Var, 0);
                        i0Var.s(false);
                    } else {
                        i0Var.j0(1498342356);
                        i(aVar.b, TextStyleV2.BODY3_NEUTRAL_REGULAR, textColor, 1, z8, i0Var, i7 | 3120 | i8);
                        i0Var.s(false);
                    }
                } else {
                    i0Var.j0(1481704873);
                }
                i0Var.s(false);
                i0Var.s(true);
                z6 = z8;
                textStyleV3 = textStyleV7;
            } else {
                i0Var.c0();
                textStyleV3 = textStyleV2;
                z6 = z4;
            }
            y1VarW = i0Var.w();
            if (y1VarW != null) {
                y1VarW.f6839d = new t0(aVar, qVar, textColor, textStyleV3, z3, z6, i2, i3);
            }
        }
        i4 |= 196608;
        z4 = z2;
        if ((74899 & i4) != 74898) {
            z5 = true;
        } else {
            z5 = false;
        }
        if (i0Var.Z(i4 & 1, z5)) {
            if (i9 != 0) {
                textStyleV4 = TextStyleV2.SUBHEADING1_NEUTRAL_BOLD;
            } else {
                textStyleV4 = textStyleV2;
            }
            if (i10 != 0) {
                z3 = false;
            }
            if (i5 != 0) {
                z7 = false;
            } else {
                z7 = z4;
            }
            int i17 = i4 >> 3;
            androidx.compose.foundation.layout.a0 a0VarA4 = androidx.compose.foundation.layout.z.a(androidx.compose.foundation.layout.k.f3587c, androidx.compose.ui.b.f6890m, i0Var, 0);
            z8 = z7;
            int iHashCode4 = Long.hashCode(i0Var.T);
            androidx.compose.runtime.internal.k kVarM4 = i0Var.m();
            androidx.compose.ui.q qVarD4 = androidx.compose.ui.j.d(i0Var, qVar);
            androidx.compose.ui.node.g.N0.getClass();
            function0 = androidx.compose.ui.node.f.b;
            i0Var.n0();
            if (i0Var.S) {
                i0Var.l(function0);
            } else {
                i0Var.w0();
            }
            androidx.compose.runtime.j.r(i0Var, a0VarA4, androidx.compose.ui.node.f.f7797g);
            androidx.compose.runtime.j.r(i0Var, kVarM4, androidx.compose.ui.node.f.f7796f);
            androidx.compose.runtime.j.r(i0Var, Integer.valueOf(iHashCode4), androidx.compose.ui.node.f.f7800j);
            androidx.compose.runtime.j.q(i0Var, androidx.compose.ui.node.f.f7801k);
            androidx.compose.runtime.j.r(i0Var, qVarD4, androidx.compose.ui.node.f.f7794d);
            String str5 = aVar.f53848a;
            str = aVar.b;
            int i18 = ((i4 >> 6) & 112) | 3072;
            i7 = i4 & 896;
            i8 = i17 & 57344;
            i(str5, textStyleV4, textColor, 2, z8, i0Var, i18 | i7 | i8);
            TextStyleV2 textStyleV8 = textStyleV4;
            if (str.length() > 0) {
                i0Var.j0(1498229268);
                if (z3) {
                    i0Var.j0(1498252828);
                    n(str, i0Var, 0);
                    i0Var.s(false);
                } else {
                    i0Var.j0(1498342356);
                    i(aVar.b, TextStyleV2.BODY3_NEUTRAL_REGULAR, textColor, 1, z8, i0Var, i7 | 3120 | i8);
                    i0Var.s(false);
                }
            } else {
                i0Var.j0(1481704873);
            }
            i0Var.s(false);
            i0Var.s(true);
            z6 = z8;
            textStyleV3 = textStyleV8;
        } else {
            i0Var.c0();
            textStyleV3 = textStyleV2;
            z6 = z4;
        }
        y1VarW = i0Var.w();
        if (y1VarW != null) {
            y1VarW.f6839d = new t0(aVar, qVar, textColor, textStyleV3, z3, z6, i2, i3);
        }
    }

    /* JADX WARN: Code duplicated, block: B:100:0x0189  */
    /* JADX WARN: Code duplicated, block: B:103:0x0194  */
    /* JADX WARN: Code duplicated, block: B:105:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:47:0x008a  */
    /* JADX WARN: Code duplicated, block: B:49:0x008e  */
    /* JADX WARN: Code duplicated, block: B:51:0x0091  */
    /* JADX WARN: Code duplicated, block: B:53:0x0099  */
    /* JADX WARN: Code duplicated, block: B:54:0x009c  */
    /* JADX WARN: Code duplicated, block: B:58:0x00a5  */
    /* JADX WARN: Code duplicated, block: B:60:0x00a9  */
    /* JADX WARN: Code duplicated, block: B:62:0x00ac  */
    /* JADX WARN: Code duplicated, block: B:64:0x00b4  */
    /* JADX WARN: Code duplicated, block: B:65:0x00b7  */
    /* JADX WARN: Code duplicated, block: B:69:0x00c4  */
    /* JADX WARN: Code duplicated, block: B:70:0x00c6  */
    /* JADX WARN: Code duplicated, block: B:73:0x00cf A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:74:0x00d1  */
    /* JADX WARN: Code duplicated, block: B:75:0x00d4  */
    /* JADX WARN: Code duplicated, block: B:78:0x00d9  */
    /* JADX WARN: Code duplicated, block: B:80:0x00df  */
    /* JADX WARN: Code duplicated, block: B:81:0x00e9  */
    /* JADX WARN: Code duplicated, block: B:83:0x00f2  */
    /* JADX WARN: Code duplicated, block: B:85:0x00f7  */
    /* JADX WARN: Code duplicated, block: B:87:0x00fd  */
    /* JADX WARN: Code duplicated, block: B:89:0x010e  */
    /* JADX WARN: Code duplicated, block: B:92:0x0125  */
    /* JADX WARN: Code duplicated, block: B:94:0x0128  */
    /* JADX WARN: Code duplicated, block: B:95:0x015c  */
    /* JADX WARN: Code duplicated, block: B:97:0x0165  */
    public static final void d(in.swiggy.android.instamart.discovery.landing.compose.screen.pageconfig.a aVar, Function0 function0, Function1 function1, Function1 function2, androidx.compose.ui.q qVar, Function0 function3, Function0 function4, androidx.compose.runtime.m mVar, int i2, int i3) {
        int i4;
        Function0 function5;
        Function1 function6;
        Function1 function7;
        androidx.compose.ui.q qVar2;
        int i5;
        Function0 function8;
        int i6;
        int i7;
        Function0 function9;
        int i8;
        boolean z;
        androidx.compose.ui.q qVar3;
        Function0 function10;
        Function0 function11;
        androidx.compose.runtime.y1 y1VarW;
        androidx.compose.ui.q qVar4;
        androidx.compose.runtime.w0 w0Var;
        int i9;
        long jN;
        int i10;
        Object objU;
        Object objU2;
        aVar.getClass();
        function0.getClass();
        function1.getClass();
        function2.getClass();
        androidx.compose.runtime.i0 i0Var = (androidx.compose.runtime.i0) mVar;
        i0Var.l0(-1617416935);
        if ((i2 & 6) == 0) {
            i4 = (i0Var.i(aVar) ? 4 : 2) | i2;
        } else {
            i4 = i2;
        }
        if ((i2 & 48) == 0) {
            function5 = function0;
            i4 |= i0Var.i(function5) ? 32 : 16;
        } else {
            function5 = function0;
        }
        if ((i2 & 384) == 0) {
            function6 = function1;
            i4 |= i0Var.i(function6) ? 256 : 128;
        } else {
            function6 = function1;
        }
        if ((i2 & 3072) == 0) {
            function7 = function2;
            i4 |= i0Var.i(function7) ? Barcode.FORMAT_PDF417 : 1024;
        } else {
            function7 = function2;
        }
        int i11 = i3 & 16;
        if (i11 == 0) {
            if ((i2 & 24576) == 0) {
                qVar2 = qVar;
                i4 |= i0Var.g(qVar2) ? 16384 : 8192;
            }
            i5 = i3 & 32;
            if (i5 != 0) {
                if ((196608 & i2) == 0) {
                    function8 = function3;
                    if (i0Var.i(function8)) {
                        i6 = 131072;
                    } else {
                        i6 = Streams.DEFAULT_BUFFER_SIZE;
                    }
                    i4 |= i6;
                }
                i7 = i3 & 64;
                if (i7 != 0) {
                    if ((1572864 & i2) == 0) {
                        function9 = function4;
                        if (i0Var.i(function9)) {
                            i8 = 1048576;
                        } else {
                            i8 = 524288;
                        }
                        i4 |= i8;
                    }
                    if ((599187 & i4) != 599186) {
                        z = true;
                    } else {
                        z = false;
                    }
                    if (i0Var.Z(i4 & 1, z)) {
                        if (i11 != 0) {
                            qVar4 = androidx.compose.ui.n.b;
                        } else {
                            qVar4 = qVar2;
                        }
                        w0Var = androidx.compose.runtime.l.f6605a;
                        if (i5 != 0) {
                            objU2 = i0Var.U();
                            if (objU2 == w0Var) {
                                i9 = 2;
                                objU2 = new in.swiggy.android.instamart.config.s(2);
                                i0Var.t0(objU2);
                            } else {
                                i9 = 2;
                            }
                            function8 = (Function0) objU2;
                        } else {
                            i9 = 2;
                            function8 = function8;
                        }
                        if (i7 != 0) {
                            objU = i0Var.U();
                            if (objU == w0Var) {
                                objU = new in.swiggy.android.instamart.config.s(i9);
                                i0Var.t0(objU);
                            }
                            function9 = (Function0) objU;
                        } else {
                            function9 = function9;
                        }
                        jN = in.swiggy.android.widget.griddishfirst.view.di.a.n(i0Var, in.swiggy.android.commonsui.ui.f.blackGrape10);
                        i10 = u0.f53898a[aVar.f53854h.ordinal()];
                        if (i10 != 1) {
                            i0Var.j0(440502461);
                            j(aVar, function0, function1, function2, jN, qVar4, i0Var, (i4 & 8190) | ((i4 << 3) & 458752));
                            i0Var.s(false);
                        } else {
                            if (i10 == 2) {
                                throw defpackage.w.y(440500594, i0Var, false);
                            }
                            i0Var.j0(440511748);
                            int i12 = i4 >> 12;
                            int i13 = (i4 & 14) | (i12 & 112) | (i12 & 896);
                            int i14 = i4 << 6;
                            androidx.compose.ui.q qVar5 = qVar4;
                            h(aVar, function8, function9, function5, function6, function7, jN, qVar5, i0Var, (i14 & 7168) | i13 | (57344 & i14) | (i14 & 458752) | ((i4 << 9) & 29360128));
                            qVar4 = qVar5;
                            i0Var = i0Var;
                            i0Var.s(false);
                        }
                        qVar3 = qVar4;
                    } else {
                        i0Var.c0();
                        qVar3 = qVar2;
                    }
                    androidx.compose.runtime.i0 i0Var2 = i0Var;
                    function10 = function8;
                    function11 = function9;
                    y1VarW = i0Var2.w();
                    if (y1VarW != null) {
                        y1VarW.f6839d = new n0(aVar, function0, function1, function2, qVar3, function10, function11, i2, i3);
                    }
                }
                i4 |= 1572864;
                function9 = function4;
                if ((599187 & i4) != 599186) {
                    z = true;
                } else {
                    z = false;
                }
                if (i0Var.Z(i4 & 1, z)) {
                    if (i11 != 0) {
                        qVar4 = androidx.compose.ui.n.b;
                    } else {
                        qVar4 = qVar2;
                    }
                    w0Var = androidx.compose.runtime.l.f6605a;
                    if (i5 != 0) {
                        objU2 = i0Var.U();
                        if (objU2 == w0Var) {
                            i9 = 2;
                            objU2 = new in.swiggy.android.instamart.config.s(2);
                            i0Var.t0(objU2);
                        } else {
                            i9 = 2;
                        }
                        function8 = (Function0) objU2;
                    } else {
                        i9 = 2;
                        function8 = function8;
                    }
                    if (i7 != 0) {
                        objU = i0Var.U();
                        if (objU == w0Var) {
                            objU = new in.swiggy.android.instamart.config.s(i9);
                            i0Var.t0(objU);
                        }
                        function9 = (Function0) objU;
                    } else {
                        function9 = function9;
                    }
                    jN = in.swiggy.android.widget.griddishfirst.view.di.a.n(i0Var, in.swiggy.android.commonsui.ui.f.blackGrape10);
                    i10 = u0.f53898a[aVar.f53854h.ordinal()];
                    if (i10 != 1) {
                        i0Var.j0(440502461);
                        j(aVar, function0, function1, function2, jN, qVar4, i0Var, (i4 & 8190) | ((i4 << 3) & 458752));
                        i0Var.s(false);
                    } else {
                        if (i10 == 2) {
                            throw defpackage.w.y(440500594, i0Var, false);
                        }
                        i0Var.j0(440511748);
                        int i15 = i4 >> 12;
                        int i16 = (i4 & 14) | (i15 & 112) | (i15 & 896);
                        int i17 = i4 << 6;
                        androidx.compose.ui.q qVar6 = qVar4;
                        h(aVar, function8, function9, function5, function6, function7, jN, qVar6, i0Var, (i17 & 7168) | i16 | (57344 & i17) | (i17 & 458752) | ((i4 << 9) & 29360128));
                        qVar4 = qVar6;
                        i0Var = i0Var;
                        i0Var.s(false);
                    }
                    qVar3 = qVar4;
                } else {
                    i0Var.c0();
                    qVar3 = qVar2;
                }
                androidx.compose.runtime.i0 i0Var3 = i0Var;
                function10 = function8;
                function11 = function9;
                y1VarW = i0Var3.w();
                if (y1VarW != null) {
                    y1VarW.f6839d = new n0(aVar, function0, function1, function2, qVar3, function10, function11, i2, i3);
                }
            }
            i4 |= 196608;
            function8 = function3;
            i7 = i3 & 64;
            if (i7 != 0) {
                if ((1572864 & i2) == 0) {
                    function9 = function4;
                    if (i0Var.i(function9)) {
                        i8 = 1048576;
                    } else {
                        i8 = 524288;
                    }
                    i4 |= i8;
                }
                if ((599187 & i4) != 599186) {
                    z = true;
                } else {
                    z = false;
                }
                if (i0Var.Z(i4 & 1, z)) {
                    if (i11 != 0) {
                        qVar4 = androidx.compose.ui.n.b;
                    } else {
                        qVar4 = qVar2;
                    }
                    w0Var = androidx.compose.runtime.l.f6605a;
                    if (i5 != 0) {
                        objU2 = i0Var.U();
                        if (objU2 == w0Var) {
                            i9 = 2;
                            objU2 = new in.swiggy.android.instamart.config.s(2);
                            i0Var.t0(objU2);
                        } else {
                            i9 = 2;
                        }
                        function8 = (Function0) objU2;
                    } else {
                        i9 = 2;
                        function8 = function8;
                    }
                    if (i7 != 0) {
                        objU = i0Var.U();
                        if (objU == w0Var) {
                            objU = new in.swiggy.android.instamart.config.s(i9);
                            i0Var.t0(objU);
                        }
                        function9 = (Function0) objU;
                    } else {
                        function9 = function9;
                    }
                    jN = in.swiggy.android.widget.griddishfirst.view.di.a.n(i0Var, in.swiggy.android.commonsui.ui.f.blackGrape10);
                    i10 = u0.f53898a[aVar.f53854h.ordinal()];
                    if (i10 != 1) {
                        i0Var.j0(440502461);
                        j(aVar, function0, function1, function2, jN, qVar4, i0Var, (i4 & 8190) | ((i4 << 3) & 458752));
                        i0Var.s(false);
                    } else {
                        if (i10 == 2) {
                            throw defpackage.w.y(440500594, i0Var, false);
                        }
                        i0Var.j0(440511748);
                        int i18 = i4 >> 12;
                        int i19 = (i4 & 14) | (i18 & 112) | (i18 & 896);
                        int i110 = i4 << 6;
                        androidx.compose.ui.q qVar7 = qVar4;
                        h(aVar, function8, function9, function5, function6, function7, jN, qVar7, i0Var, (i110 & 7168) | i19 | (57344 & i110) | (i110 & 458752) | ((i4 << 9) & 29360128));
                        qVar4 = qVar7;
                        i0Var = i0Var;
                        i0Var.s(false);
                    }
                    qVar3 = qVar4;
                } else {
                    i0Var.c0();
                    qVar3 = qVar2;
                }
                androidx.compose.runtime.i0 i0Var4 = i0Var;
                function10 = function8;
                function11 = function9;
                y1VarW = i0Var4.w();
                if (y1VarW != null) {
                    y1VarW.f6839d = new n0(aVar, function0, function1, function2, qVar3, function10, function11, i2, i3);
                }
            }
            i4 |= 1572864;
            function9 = function4;
            if ((599187 & i4) != 599186) {
                z = true;
            } else {
                z = false;
            }
            if (i0Var.Z(i4 & 1, z)) {
                if (i11 != 0) {
                    qVar4 = androidx.compose.ui.n.b;
                } else {
                    qVar4 = qVar2;
                }
                w0Var = androidx.compose.runtime.l.f6605a;
                if (i5 != 0) {
                    objU2 = i0Var.U();
                    if (objU2 == w0Var) {
                        i9 = 2;
                        objU2 = new in.swiggy.android.instamart.config.s(2);
                        i0Var.t0(objU2);
                    } else {
                        i9 = 2;
                    }
                    function8 = (Function0) objU2;
                } else {
                    i9 = 2;
                    function8 = function8;
                }
                if (i7 != 0) {
                    objU = i0Var.U();
                    if (objU == w0Var) {
                        objU = new in.swiggy.android.instamart.config.s(i9);
                        i0Var.t0(objU);
                    }
                    function9 = (Function0) objU;
                } else {
                    function9 = function9;
                }
                jN = in.swiggy.android.widget.griddishfirst.view.di.a.n(i0Var, in.swiggy.android.commonsui.ui.f.blackGrape10);
                i10 = u0.f53898a[aVar.f53854h.ordinal()];
                if (i10 != 1) {
                    i0Var.j0(440502461);
                    j(aVar, function0, function1, function2, jN, qVar4, i0Var, (i4 & 8190) | ((i4 << 3) & 458752));
                    i0Var.s(false);
                } else {
                    if (i10 == 2) {
                        throw defpackage.w.y(440500594, i0Var, false);
                    }
                    i0Var.j0(440511748);
                    int i111 = i4 >> 12;
                    int i112 = (i4 & 14) | (i111 & 112) | (i111 & 896);
                    int i113 = i4 << 6;
                    androidx.compose.ui.q qVar8 = qVar4;
                    h(aVar, function8, function9, function5, function6, function7, jN, qVar8, i0Var, (i113 & 7168) | i112 | (57344 & i113) | (i113 & 458752) | ((i4 << 9) & 29360128));
                    qVar4 = qVar8;
                    i0Var = i0Var;
                    i0Var.s(false);
                }
                qVar3 = qVar4;
            } else {
                i0Var.c0();
                qVar3 = qVar2;
            }
            androidx.compose.runtime.i0 i0Var5 = i0Var;
            function10 = function8;
            function11 = function9;
            y1VarW = i0Var5.w();
            if (y1VarW != null) {
                y1VarW.f6839d = new n0(aVar, function0, function1, function2, qVar3, function10, function11, i2, i3);
            }
        }
        i4 |= 24576;
        qVar2 = qVar;
        i5 = i3 & 32;
        if (i5 != 0) {
            if ((196608 & i2) == 0) {
                function8 = function3;
                if (i0Var.i(function8)) {
                    i6 = 131072;
                } else {
                    i6 = Streams.DEFAULT_BUFFER_SIZE;
                }
                i4 |= i6;
            }
            i7 = i3 & 64;
            if (i7 != 0) {
                if ((1572864 & i2) == 0) {
                    function9 = function4;
                    if (i0Var.i(function9)) {
                        i8 = 1048576;
                    } else {
                        i8 = 524288;
                    }
                    i4 |= i8;
                }
                if ((599187 & i4) != 599186) {
                    z = true;
                } else {
                    z = false;
                }
                if (i0Var.Z(i4 & 1, z)) {
                    if (i11 != 0) {
                        qVar4 = androidx.compose.ui.n.b;
                    } else {
                        qVar4 = qVar2;
                    }
                    w0Var = androidx.compose.runtime.l.f6605a;
                    if (i5 != 0) {
                        objU2 = i0Var.U();
                        if (objU2 == w0Var) {
                            i9 = 2;
                            objU2 = new in.swiggy.android.instamart.config.s(2);
                            i0Var.t0(objU2);
                        } else {
                            i9 = 2;
                        }
                        function8 = (Function0) objU2;
                    } else {
                        i9 = 2;
                        function8 = function8;
                    }
                    if (i7 != 0) {
                        objU = i0Var.U();
                        if (objU == w0Var) {
                            objU = new in.swiggy.android.instamart.config.s(i9);
                            i0Var.t0(objU);
                        }
                        function9 = (Function0) objU;
                    } else {
                        function9 = function9;
                    }
                    jN = in.swiggy.android.widget.griddishfirst.view.di.a.n(i0Var, in.swiggy.android.commonsui.ui.f.blackGrape10);
                    i10 = u0.f53898a[aVar.f53854h.ordinal()];
                    if (i10 != 1) {
                        i0Var.j0(440502461);
                        j(aVar, function0, function1, function2, jN, qVar4, i0Var, (i4 & 8190) | ((i4 << 3) & 458752));
                        i0Var.s(false);
                    } else {
                        if (i10 == 2) {
                            throw defpackage.w.y(440500594, i0Var, false);
                        }
                        i0Var.j0(440511748);
                        int i114 = i4 >> 12;
                        int i115 = (i4 & 14) | (i114 & 112) | (i114 & 896);
                        int i116 = i4 << 6;
                        androidx.compose.ui.q qVar9 = qVar4;
                        h(aVar, function8, function9, function5, function6, function7, jN, qVar9, i0Var, (i116 & 7168) | i115 | (57344 & i116) | (i116 & 458752) | ((i4 << 9) & 29360128));
                        qVar4 = qVar9;
                        i0Var = i0Var;
                        i0Var.s(false);
                    }
                    qVar3 = qVar4;
                } else {
                    i0Var.c0();
                    qVar3 = qVar2;
                }
                androidx.compose.runtime.i0 i0Var6 = i0Var;
                function10 = function8;
                function11 = function9;
                y1VarW = i0Var6.w();
                if (y1VarW != null) {
                    y1VarW.f6839d = new n0(aVar, function0, function1, function2, qVar3, function10, function11, i2, i3);
                }
            }
            i4 |= 1572864;
            function9 = function4;
            if ((599187 & i4) != 599186) {
                z = true;
            } else {
                z = false;
            }
            if (i0Var.Z(i4 & 1, z)) {
                if (i11 != 0) {
                    qVar4 = androidx.compose.ui.n.b;
                } else {
                    qVar4 = qVar2;
                }
                w0Var = androidx.compose.runtime.l.f6605a;
                if (i5 != 0) {
                    objU2 = i0Var.U();
                    if (objU2 == w0Var) {
                        i9 = 2;
                        objU2 = new in.swiggy.android.instamart.config.s(2);
                        i0Var.t0(objU2);
                    } else {
                        i9 = 2;
                    }
                    function8 = (Function0) objU2;
                } else {
                    i9 = 2;
                    function8 = function8;
                }
                if (i7 != 0) {
                    objU = i0Var.U();
                    if (objU == w0Var) {
                        objU = new in.swiggy.android.instamart.config.s(i9);
                        i0Var.t0(objU);
                    }
                    function9 = (Function0) objU;
                } else {
                    function9 = function9;
                }
                jN = in.swiggy.android.widget.griddishfirst.view.di.a.n(i0Var, in.swiggy.android.commonsui.ui.f.blackGrape10);
                i10 = u0.f53898a[aVar.f53854h.ordinal()];
                if (i10 != 1) {
                    i0Var.j0(440502461);
                    j(aVar, function0, function1, function2, jN, qVar4, i0Var, (i4 & 8190) | ((i4 << 3) & 458752));
                    i0Var.s(false);
                } else {
                    if (i10 == 2) {
                        throw defpackage.w.y(440500594, i0Var, false);
                    }
                    i0Var.j0(440511748);
                    int i117 = i4 >> 12;
                    int i118 = (i4 & 14) | (i117 & 112) | (i117 & 896);
                    int i119 = i4 << 6;
                    androidx.compose.ui.q qVar10 = qVar4;
                    h(aVar, function8, function9, function5, function6, function7, jN, qVar10, i0Var, (i119 & 7168) | i118 | (57344 & i119) | (i119 & 458752) | ((i4 << 9) & 29360128));
                    qVar4 = qVar10;
                    i0Var = i0Var;
                    i0Var.s(false);
                }
                qVar3 = qVar4;
            } else {
                i0Var.c0();
                qVar3 = qVar2;
            }
            androidx.compose.runtime.i0 i0Var7 = i0Var;
            function10 = function8;
            function11 = function9;
            y1VarW = i0Var7.w();
            if (y1VarW != null) {
                y1VarW.f6839d = new n0(aVar, function0, function1, function2, qVar3, function10, function11, i2, i3);
            }
        }
        i4 |= 196608;
        function8 = function3;
        i7 = i3 & 64;
        if (i7 != 0) {
            if ((1572864 & i2) == 0) {
                function9 = function4;
                if (i0Var.i(function9)) {
                    i8 = 1048576;
                } else {
                    i8 = 524288;
                }
                i4 |= i8;
            }
            if ((599187 & i4) != 599186) {
                z = true;
            } else {
                z = false;
            }
            if (i0Var.Z(i4 & 1, z)) {
                if (i11 != 0) {
                    qVar4 = androidx.compose.ui.n.b;
                } else {
                    qVar4 = qVar2;
                }
                w0Var = androidx.compose.runtime.l.f6605a;
                if (i5 != 0) {
                    objU2 = i0Var.U();
                    if (objU2 == w0Var) {
                        i9 = 2;
                        objU2 = new in.swiggy.android.instamart.config.s(2);
                        i0Var.t0(objU2);
                    } else {
                        i9 = 2;
                    }
                    function8 = (Function0) objU2;
                } else {
                    i9 = 2;
                    function8 = function8;
                }
                if (i7 != 0) {
                    objU = i0Var.U();
                    if (objU == w0Var) {
                        objU = new in.swiggy.android.instamart.config.s(i9);
                        i0Var.t0(objU);
                    }
                    function9 = (Function0) objU;
                } else {
                    function9 = function9;
                }
                jN = in.swiggy.android.widget.griddishfirst.view.di.a.n(i0Var, in.swiggy.android.commonsui.ui.f.blackGrape10);
                i10 = u0.f53898a[aVar.f53854h.ordinal()];
                if (i10 != 1) {
                    i0Var.j0(440502461);
                    j(aVar, function0, function1, function2, jN, qVar4, i0Var, (i4 & 8190) | ((i4 << 3) & 458752));
                    i0Var.s(false);
                } else {
                    if (i10 == 2) {
                        throw defpackage.w.y(440500594, i0Var, false);
                    }
                    i0Var.j0(440511748);
                    int i1110 = i4 >> 12;
                    int i1111 = (i4 & 14) | (i1110 & 112) | (i1110 & 896);
                    int i1112 = i4 << 6;
                    androidx.compose.ui.q qVar11 = qVar4;
                    h(aVar, function8, function9, function5, function6, function7, jN, qVar11, i0Var, (i1112 & 7168) | i1111 | (57344 & i1112) | (i1112 & 458752) | ((i4 << 9) & 29360128));
                    qVar4 = qVar11;
                    i0Var = i0Var;
                    i0Var.s(false);
                }
                qVar3 = qVar4;
            } else {
                i0Var.c0();
                qVar3 = qVar2;
            }
            androidx.compose.runtime.i0 i0Var8 = i0Var;
            function10 = function8;
            function11 = function9;
            y1VarW = i0Var8.w();
            if (y1VarW != null) {
                y1VarW.f6839d = new n0(aVar, function0, function1, function2, qVar3, function10, function11, i2, i3);
            }
        }
        i4 |= 1572864;
        function9 = function4;
        if ((599187 & i4) != 599186) {
            z = true;
        } else {
            z = false;
        }
        if (i0Var.Z(i4 & 1, z)) {
            if (i11 != 0) {
                qVar4 = androidx.compose.ui.n.b;
            } else {
                qVar4 = qVar2;
            }
            w0Var = androidx.compose.runtime.l.f6605a;
            if (i5 != 0) {
                objU2 = i0Var.U();
                if (objU2 == w0Var) {
                    i9 = 2;
                    objU2 = new in.swiggy.android.instamart.config.s(2);
                    i0Var.t0(objU2);
                } else {
                    i9 = 2;
                }
                function8 = (Function0) objU2;
            } else {
                i9 = 2;
                function8 = function8;
            }
            if (i7 != 0) {
                objU = i0Var.U();
                if (objU == w0Var) {
                    objU = new in.swiggy.android.instamart.config.s(i9);
                    i0Var.t0(objU);
                }
                function9 = (Function0) objU;
            } else {
                function9 = function9;
            }
            jN = in.swiggy.android.widget.griddishfirst.view.di.a.n(i0Var, in.swiggy.android.commonsui.ui.f.blackGrape10);
            i10 = u0.f53898a[aVar.f53854h.ordinal()];
            if (i10 != 1) {
                i0Var.j0(440502461);
                j(aVar, function0, function1, function2, jN, qVar4, i0Var, (i4 & 8190) | ((i4 << 3) & 458752));
                i0Var.s(false);
            } else {
                if (i10 == 2) {
                    throw defpackage.w.y(440500594, i0Var, false);
                }
                i0Var.j0(440511748);
                int i1113 = i4 >> 12;
                int i1114 = (i4 & 14) | (i1113 & 112) | (i1113 & 896);
                int i1115 = i4 << 6;
                androidx.compose.ui.q qVar12 = qVar4;
                h(aVar, function8, function9, function5, function6, function7, jN, qVar12, i0Var, (i1115 & 7168) | i1114 | (57344 & i1115) | (i1115 & 458752) | ((i4 << 9) & 29360128));
                qVar4 = qVar12;
                i0Var = i0Var;
                i0Var.s(false);
            }
            qVar3 = qVar4;
        } else {
            i0Var.c0();
            qVar3 = qVar2;
        }
        androidx.compose.runtime.i0 i0Var9 = i0Var;
        function10 = function8;
        function11 = function9;
        y1VarW = i0Var9.w();
        if (y1VarW != null) {
            y1VarW.f6839d = new n0(aVar, function0, function1, function2, qVar3, function10, function11, i2, i3);
        }
    }

    public static final void e(String str, TextStyleV2 textStyleV2, TextColor textColor, int i2, androidx.compose.runtime.m mVar, int i3) {
        int i4;
        androidx.compose.runtime.i0 i0Var = (androidx.compose.runtime.i0) mVar;
        i0Var.l0(-1769193522);
        if ((i3 & 6) == 0) {
            i4 = (i0Var.g(str) ? 4 : 2) | i3;
        } else {
            i4 = i3;
        }
        if ((i3 & 48) == 0) {
            i4 |= i0Var.e(textStyleV2.ordinal()) ? 32 : 16;
        }
        if ((i3 & 384) == 0) {
            i4 |= i0Var.e(textColor.ordinal()) ? 256 : 128;
        }
        if ((i3 & 3072) == 0) {
            i4 |= i0Var.e(i2) ? Barcode.FORMAT_PDF417 : 1024;
        }
        if (i0Var.Z(i4 & 1, (i4 & 1171) != 1170)) {
            androidx.compose.runtime.z2 z2Var = AndroidCompositionLocals_androidKt.b;
            Context context = (Context) i0Var.k(z2Var);
            boolean zG = i0Var.g(context);
            Object objU = i0Var.U();
            if (zG || objU == androidx.compose.runtime.l.f6605a) {
                objU = new ContextThemeWrapper(context, in.swiggy.android.dls.q.Theme_Swiggy_Instamart_Light);
                i0Var.t0(objU);
            }
            androidx.compose.runtime.j.a(z2Var.a((ContextThemeWrapper) objU), androidx.compose.runtime.internal.g.d(1215202446, new je(str, textStyleV2, textColor, i2, 11), i0Var), i0Var, 56);
        } else {
            i0Var.c0();
        }
        androidx.compose.runtime.y1 y1VarW = i0Var.w();
        if (y1VarW != null) {
            y1VarW.f6839d = new androidx.compose.foundation.lazy.layout.y0(str, textStyleV2, textColor, i2, i3, 13);
        }
    }

    /* JADX WARN: Code duplicated, block: B:45:0x007b  */
    /* JADX WARN: Code duplicated, block: B:46:0x007d  */
    /* JADX WARN: Code duplicated, block: B:49:0x0086 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:50:0x0088  */
    /* JADX WARN: Code duplicated, block: B:51:0x008d  */
    /* JADX WARN: Code duplicated, block: B:54:0x009a  */
    /* JADX WARN: Code duplicated, block: B:56:0x00a6  */
    /* JADX WARN: Code duplicated, block: B:57:0x00a8  */
    /* JADX WARN: Code duplicated, block: B:61:0x00b6  */
    /* JADX WARN: Code duplicated, block: B:64:0x00eb  */
    /* JADX WARN: Code duplicated, block: B:67:0x00f8  */
    /* JADX WARN: Code duplicated, block: B:69:0x0106  */
    /* JADX WARN: Code duplicated, block: B:70:0x0108  */
    /* JADX WARN: Code duplicated, block: B:74:0x0116  */
    /* JADX WARN: Code duplicated, block: B:77:0x0124  */
    /* JADX WARN: Code duplicated, block: B:78:0x0127  */
    /* JADX WARN: Code duplicated, block: B:81:0x0143  */
    /* JADX WARN: Code duplicated, block: B:83:0x014a  */
    /* JADX WARN: Code duplicated, block: B:86:0x0154  */
    /* JADX WARN: Code duplicated, block: B:88:? A[RETURN, SYNTHETIC] */
    public static final void f(final in.swiggy.android.instamart.discovery.landing.compose.screen.pageconfig.a aVar, final Function1 function1, final Function1 function2, final float f2, float f3, androidx.compose.runtime.m mVar, final int i2, final int i3) {
        int i4;
        float f4;
        float f5;
        boolean z;
        final float f6;
        androidx.compose.runtime.y1 y1VarW;
        float f7;
        String str;
        androidx.compose.ui.n nVar;
        androidx.compose.runtime.w0 w0Var;
        int i5;
        androidx.compose.runtime.w0 w0Var2;
        boolean z2;
        boolean z3;
        boolean zI;
        Object objU;
        float f8;
        boolean z4;
        boolean zG;
        Object objU2;
        androidx.compose.runtime.i0 i0Var = (androidx.compose.runtime.i0) mVar;
        i0Var.l0(-1749272662);
        if ((i2 & 6) == 0) {
            i4 = (i0Var.i(aVar) ? 4 : 2) | i2;
        } else {
            i4 = i2;
        }
        if ((i2 & 48) == 0) {
            i4 |= i0Var.i(function1) ? 32 : 16;
        }
        if ((i2 & 384) == 0) {
            i4 |= i0Var.i(function2) ? 256 : 128;
        }
        if ((i2 & 3072) == 0) {
            f4 = f2;
            i4 |= i0Var.d(f4) ? Barcode.FORMAT_PDF417 : 1024;
        } else {
            f4 = f2;
        }
        int i6 = i3 & 16;
        if (i6 == 0) {
            if ((i2 & 24576) == 0) {
                f5 = f3;
                i4 |= i0Var.d(f5) ? 16384 : 8192;
            }
            if ((i4 & 9363) != 9362) {
                z = true;
            } else {
                z = false;
            }
            if (i0Var.Z(i4 & 1, z)) {
                if (i6 != 0) {
                    f7 = 16.0f;
                } else {
                    f7 = f5;
                }
                str = aVar.f53849c;
                nVar = androidx.compose.ui.n.b;
                w0Var = androidx.compose.runtime.l.f6605a;
                if (str != null) {
                    i0Var.j0(-1743339882);
                    int i7 = in.swiggy.android.viewutils.e.ic_search_instamart;
                    if ((i4 & 112) == 32) {
                        z4 = true;
                    } else {
                        z4 = false;
                    }
                    zG = z4 | i0Var.g(str);
                    objU2 = i0Var.U();
                    if (zG || objU2 == w0Var) {
                        objU2 = new h0(function1, str, 1);
                        i0Var.t0(objU2);
                    }
                    androidx.compose.ui.q qVarO = androidx.compose.foundation.layout.k.o(nVar, f4, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, 14);
                    w0Var2 = w0Var;
                    z2 = false;
                    i5 = -1758670312;
                    b(i7, (Function0) objU2, qVarO, null, 36.0f, i0Var, 24576, 8);
                } else {
                    i5 = -1758670312;
                    w0Var2 = w0Var;
                    z2 = false;
                    i0Var.j0(-1758670312);
                }
                i0Var.s(z2);
                if (aVar.f53850d != null) {
                    i0Var.j0(-1743047304);
                    int i8 = in.swiggy.android.viewutils.e.ic_share_instamart;
                    if ((i4 & 896) == 256) {
                        z3 = true;
                    } else {
                        z3 = z2;
                    }
                    zI = i0Var.i(aVar) | z3;
                    objU = i0Var.U();
                    if (zI || objU == w0Var2) {
                        objU = new i0(function2, aVar, 1);
                        i0Var.t0(objU);
                    }
                    Function0 function0 = (Function0) objU;
                    if (str != null) {
                        f8 = f7;
                    } else {
                        f8 = f2;
                    }
                    b(i8, function0, androidx.compose.foundation.layout.k.o(nVar, f8, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, 14), null, 36.0f, i0Var, 24576, 8);
                } else {
                    i0Var.j0(i5);
                }
                i0Var.s(z2);
                f6 = f7;
            } else {
                i0Var.c0();
                f6 = f5;
            }
            y1VarW = i0Var.w();
            if (y1VarW != null) {
                y1VarW.f6839d = new Function2() { // from class: in.swiggy.android.instamart.discovery.landing.compose.screen.l0
                    @Override // kotlin.jvm.functions.Function2
                    public final Object invoke(Object obj, Object obj2) {
                        ((Integer) obj2).getClass();
                        v0.f(aVar, function1, function2, f2, f6, (androidx.compose.runtime.m) obj, androidx.compose.runtime.j.t(i2 | 1), i3);
                        return Unit.f87273a;
                    }
                };
            }
        }
        i4 |= 24576;
        f5 = f3;
        if ((i4 & 9363) != 9362) {
            z = true;
        } else {
            z = false;
        }
        if (i0Var.Z(i4 & 1, z)) {
            if (i6 != 0) {
                f7 = 16.0f;
            } else {
                f7 = f5;
            }
            str = aVar.f53849c;
            nVar = androidx.compose.ui.n.b;
            w0Var = androidx.compose.runtime.l.f6605a;
            if (str != null) {
                i0Var.j0(-1743339882);
                int i9 = in.swiggy.android.viewutils.e.ic_search_instamart;
                if ((i4 & 112) == 32) {
                    z4 = true;
                } else {
                    z4 = false;
                }
                zG = z4 | i0Var.g(str);
                objU2 = i0Var.U();
                if (zG) {
                    objU2 = new h0(function1, str, 1);
                    i0Var.t0(objU2);
                } else {
                    objU2 = new h0(function1, str, 1);
                    i0Var.t0(objU2);
                }
                androidx.compose.ui.q qVarO2 = androidx.compose.foundation.layout.k.o(nVar, f4, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, 14);
                w0Var2 = w0Var;
                z2 = false;
                i5 = -1758670312;
                b(i9, (Function0) objU2, qVarO2, null, 36.0f, i0Var, 24576, 8);
            } else {
                i5 = -1758670312;
                w0Var2 = w0Var;
                z2 = false;
                i0Var.j0(-1758670312);
            }
            i0Var.s(z2);
            if (aVar.f53850d != null) {
                i0Var.j0(-1743047304);
                int i10 = in.swiggy.android.viewutils.e.ic_share_instamart;
                if ((i4 & 896) == 256) {
                    z3 = true;
                } else {
                    z3 = z2;
                }
                zI = i0Var.i(aVar) | z3;
                objU = i0Var.U();
                if (zI) {
                    objU = new i0(function2, aVar, 1);
                    i0Var.t0(objU);
                } else {
                    objU = new i0(function2, aVar, 1);
                    i0Var.t0(objU);
                }
                Function0 function3 = (Function0) objU;
                if (str != null) {
                    f8 = f7;
                } else {
                    f8 = f2;
                }
                b(i10, function3, androidx.compose.foundation.layout.k.o(nVar, f8, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, 14), null, 36.0f, i0Var, 24576, 8);
            } else {
                i0Var.j0(i5);
            }
            i0Var.s(z2);
            f6 = f7;
        } else {
            i0Var.c0();
            f6 = f5;
        }
        y1VarW = i0Var.w();
        if (y1VarW != null) {
            y1VarW.f6839d = new Function2() { // from class: in.swiggy.android.instamart.discovery.landing.compose.screen.l0
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    ((Integer) obj2).getClass();
                    v0.f(aVar, function1, function2, f2, f6, (androidx.compose.runtime.m) obj, androidx.compose.runtime.j.t(i2 | 1), i3);
                    return Unit.f87273a;
                }
            };
        }
    }

    public static final void g(in.swiggy.android.instamart.discovery.landing.compose.screen.pageconfig.a aVar, Function0 function0, Function1 function1, Function1 function2, androidx.compose.runtime.m mVar, int i2) {
        in.swiggy.android.instamart.discovery.landing.compose.screen.pageconfig.a aVar2;
        int i3;
        Function0 function3;
        androidx.compose.runtime.i0 i0Var = (androidx.compose.runtime.i0) mVar;
        i0Var.l0(-1285957415);
        if ((i2 & 6) == 0) {
            aVar2 = aVar;
            i3 = (i0Var.i(aVar2) ? 4 : 2) | i2;
        } else {
            aVar2 = aVar;
            i3 = i2;
        }
        if ((i2 & 48) == 0) {
            function3 = function0;
            i3 |= i0Var.i(function3) ? 32 : 16;
        } else {
            function3 = function0;
        }
        if ((i2 & 384) == 0) {
            i3 |= i0Var.i(function1) ? 256 : 128;
        }
        if ((i2 & 3072) == 0) {
            i3 |= i0Var.i(function2) ? Barcode.FORMAT_PDF417 : 1024;
        }
        int i4 = i3;
        if (i0Var.Z(i4 & 1, (i4 & 1171) != 1170)) {
            androidx.compose.ui.q qVarO = androidx.compose.foundation.layout.k.o(n2.g(z2.m(n2.e(androidx.compose.ui.n.b, 1.0f)), 56.0f), 6.0f, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, 16.0f, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, 10);
            androidx.compose.foundation.layout.i2 i2VarA = androidx.compose.foundation.layout.g2.a(androidx.compose.foundation.layout.k.f3586a, androidx.compose.ui.b.f6888k, i0Var, 48);
            int iHashCode = Long.hashCode(i0Var.T);
            androidx.compose.runtime.internal.k kVarM = i0Var.m();
            androidx.compose.ui.q qVarD = androidx.compose.ui.j.d(i0Var, qVarO);
            androidx.compose.ui.node.g.N0.getClass();
            Function0 function4 = androidx.compose.ui.node.f.b;
            i0Var.n0();
            if (i0Var.S) {
                i0Var.l(function4);
            } else {
                i0Var.w0();
            }
            androidx.compose.runtime.j.r(i0Var, i2VarA, androidx.compose.ui.node.f.f7797g);
            androidx.compose.runtime.j.r(i0Var, kVarM, androidx.compose.ui.node.f.f7796f);
            androidx.compose.runtime.j.r(i0Var, Integer.valueOf(iHashCode), androidx.compose.ui.node.f.f7800j);
            androidx.compose.runtime.j.q(i0Var, androidx.compose.ui.node.f.f7801k);
            androidx.compose.runtime.j.r(i0Var, qVarD, androidx.compose.ui.node.f.f7794d);
            b(in.swiggy.android.commonsui.ui.h.ic_back_button_with_light_bg, function3, null, null, 36.0f, i0Var, (i4 & 112) | 24576, 12);
            androidx.compose.foundation.layout.n1.a(i0Var, new androidx.compose.foundation.layout.r1(1.0f, true));
            int i5 = i4 >> 3;
            f(aVar2, function1, function2, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, 12.0f, i0Var, (i4 & 14) | 27648 | (i5 & 112) | (i5 & 896), 0);
            i0Var.s(true);
        } else {
            i0Var.c0();
        }
        androidx.compose.runtime.y1 y1VarW = i0Var.w();
        if (y1VarW != null) {
            y1VarW.f6839d = new androidx.compose.runtime.internal.d(i2, 26, aVar, function0, function1, function2);
        }
    }

    public static final void h(final in.swiggy.android.instamart.discovery.landing.compose.screen.pageconfig.a aVar, final Function0 function0, final Function0 function1, final Function0 function2, final Function1 function3, final Function1 function4, final long j2, final androidx.compose.ui.q qVar, androidx.compose.runtime.m mVar, final int i2) {
        int i3;
        Object objH;
        androidx.compose.runtime.i0 i0Var = (androidx.compose.runtime.i0) mVar;
        i0Var.l0(-181109815);
        if ((i2 & 6) == 0) {
            i3 = (i0Var.i(aVar) ? 4 : 2) | i2;
        } else {
            i3 = i2;
        }
        if ((i2 & 48) == 0) {
            i3 |= i0Var.i(function0) ? 32 : 16;
        }
        if ((i2 & 384) == 0) {
            i3 |= i0Var.i(function1) ? 256 : 128;
        }
        if ((i2 & 3072) == 0) {
            i3 |= i0Var.i(function2) ? Barcode.FORMAT_PDF417 : 1024;
        }
        if ((i2 & 24576) == 0) {
            i3 |= i0Var.i(function3) ? 16384 : 8192;
        }
        if ((196608 & i2) == 0) {
            i3 |= i0Var.i(function4) ? 131072 : Streams.DEFAULT_BUFFER_SIZE;
        }
        if ((1572864 & i2) == 0) {
            i3 |= i0Var.f(j2) ? 1048576 : 524288;
        }
        if ((12582912 & i2) == 0) {
            i3 |= i0Var.g(qVar) ? 8388608 : 4194304;
        }
        int i4 = 1;
        if (i0Var.Z(i3 & 1, (4793491 & i3) != 4793490)) {
            boolean z = ((i3 & 112) == 32) | ((i3 & 896) == 256);
            Object objU = i0Var.U();
            androidx.compose.runtime.w0 w0Var = androidx.compose.runtime.l.f6605a;
            if (z || objU == w0Var) {
                objU = androidx.compose.runtime.t.h(new b2(i4, function0, function1));
                i0Var.t0(objU);
            }
            final y2 y2Var = (y2) objU;
            boolean zG = i0Var.g(y2Var);
            Object objU2 = i0Var.U();
            if (zG || objU2 == w0Var) {
                final int i5 = 0;
                objH = androidx.compose.runtime.t.h(new Function0() { // from class: in.swiggy.android.instamart.discovery.landing.compose.screen.q0
                    @Override // kotlin.jvm.functions.Function0
                    public final Object invoke() {
                        int i6 = i5;
                        y2 y2Var2 = y2Var;
                        switch (i6) {
                            case 0:
                                return Boolean.valueOf(((Number) y2Var2.getValue()).floatValue() >= 0.35f);
                            default:
                                return Float.valueOf(((Number) y2Var2.getValue()).floatValue());
                        }
                    }
                });
                i0Var.t0(objH);
            } else {
                objH = objU2;
            }
            y2 y2Var2 = (y2) objH;
            androidx.compose.ui.q qVarE = n2.e(qVar, 1.0f);
            int i6 = i3;
            androidx.compose.ui.layout.z0 z0VarD = androidx.compose.foundation.layout.r.d(androidx.compose.ui.b.f6879a, false);
            int iHashCode = Long.hashCode(i0Var.T);
            androidx.compose.runtime.internal.k kVarM = i0Var.m();
            androidx.compose.ui.q qVarD = androidx.compose.ui.j.d(i0Var, qVarE);
            androidx.compose.ui.node.g.N0.getClass();
            Function0 function5 = androidx.compose.ui.node.f.b;
            i0Var.n0();
            if (i0Var.S) {
                i0Var.l(function5);
            } else {
                i0Var.w0();
            }
            androidx.compose.runtime.j.r(i0Var, z0VarD, androidx.compose.ui.node.f.f7797g);
            androidx.compose.runtime.j.r(i0Var, kVarM, androidx.compose.ui.node.f.f7796f);
            androidx.compose.runtime.j.r(i0Var, Integer.valueOf(iHashCode), androidx.compose.ui.node.f.f7800j);
            androidx.compose.runtime.j.q(i0Var, androidx.compose.ui.node.f.f7801k);
            androidx.compose.runtime.j.r(i0Var, qVarD, androidx.compose.ui.node.f.f7794d);
            if (((Boolean) y2Var2.getValue()).booleanValue()) {
                i0Var.j0(1466296938);
                boolean zG2 = i0Var.g(y2Var);
                Object objU3 = i0Var.U();
                if (zG2 || objU3 == w0Var) {
                    final int i7 = 1;
                    objU3 = new Function0() { // from class: in.swiggy.android.instamart.discovery.landing.compose.screen.q0
                        @Override // kotlin.jvm.functions.Function0
                        public final Object invoke() {
                            int i8 = i7;
                            y2 y2Var3 = y2Var;
                            switch (i8) {
                                case 0:
                                    return Boolean.valueOf(((Number) y2Var3.getValue()).floatValue() >= 0.35f);
                                default:
                                    return Float.valueOf(((Number) y2Var3.getValue()).floatValue());
                            }
                        }
                    };
                    i0Var.t0(objU3);
                }
                int i8 = i6 >> 3;
                a(aVar, (Function0) objU3, function2, function3, function4, j2, i0Var, (i6 & 14) | (i8 & 896) | (i8 & 7168) | (57344 & i8) | (i8 & 458752));
                i0Var = i0Var;
                i0Var.s(false);
            } else {
                i0Var.j0(1466605977);
                int i9 = i6 >> 6;
                g(aVar, function2, function3, function4, i0Var, (i6 & 14) | (i9 & 112) | (i9 & 896) | (i9 & 7168));
                i0Var.s(false);
            }
            i0Var.s(true);
        } else {
            i0Var.c0();
        }
        androidx.compose.runtime.y1 y1VarW = i0Var.w();
        if (y1VarW != null) {
            y1VarW.f6839d = new Function2() { // from class: in.swiggy.android.instamart.discovery.landing.compose.screen.r0
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    ((Integer) obj2).getClass();
                    v0.h(aVar, function0, function1, function2, function3, function4, j2, qVar, (androidx.compose.runtime.m) obj, androidx.compose.runtime.j.t(i2 | 1));
                    return Unit.f87273a;
                }
            };
        }
    }

    public static final void i(String str, TextStyleV2 textStyleV2, TextColor textColor, int i2, boolean z, androidx.compose.runtime.m mVar, int i3) {
        int i4;
        androidx.compose.runtime.i0 i0Var = (androidx.compose.runtime.i0) mVar;
        i0Var.l0(828763025);
        if ((i3 & 6) == 0) {
            i4 = (i0Var.g(str) ? 4 : 2) | i3;
        } else {
            i4 = i3;
        }
        if ((i3 & 48) == 0) {
            i4 |= i0Var.e(textStyleV2.ordinal()) ? 32 : 16;
        }
        if ((i3 & 384) == 0) {
            i4 |= i0Var.e(textColor.ordinal()) ? 256 : 128;
        }
        if ((i3 & 3072) == 0) {
            i4 |= i0Var.e(i2) ? Barcode.FORMAT_PDF417 : 1024;
        }
        if ((i3 & 24576) == 0) {
            i4 |= i0Var.h(z) ? 16384 : 8192;
        }
        if (!i0Var.Z(i4 & 1, (i4 & 9363) != 9362)) {
            i0Var.c0();
        } else if (z) {
            i0Var.j0(-2087531746);
            e(str, textStyleV2, textColor, i2, i0Var, i4 & 8190);
            i0Var.s(false);
        } else {
            i0Var.j0(-2087347265);
            com.facebook.internal.x.g(str, textStyleV2, textColor, null, i2, null, 2, false, null, false, null, null, null, i0Var, (i4 & 14) | 1572864 | (i4 & 112) | (i4 & 896) | ((i4 << 3) & 57344), 0, 8104);
            i0Var = i0Var;
            i0Var.s(false);
        }
        androidx.compose.runtime.y1 y1VarW = i0Var.w();
        if (y1VarW != null) {
            y1VarW.f6839d = new androidx.compose.foundation.layout.x(str, textStyleV2, textColor, i2, z, i3);
        }
    }

    public static final void j(in.swiggy.android.instamart.discovery.landing.compose.screen.pageconfig.a aVar, Function0 function0, Function1 function1, Function1 function2, long j2, androidx.compose.ui.q qVar, androidx.compose.runtime.m mVar, int i2) {
        in.swiggy.android.instamart.discovery.landing.compose.screen.pageconfig.a aVar2;
        int i3;
        Function1 function3;
        androidx.compose.runtime.i0 i0Var = (androidx.compose.runtime.i0) mVar;
        i0Var.l0(1233824266);
        if ((i2 & 6) == 0) {
            aVar2 = aVar;
            i3 = (i0Var.i(aVar2) ? 4 : 2) | i2;
        } else {
            aVar2 = aVar;
            i3 = i2;
        }
        if ((i2 & 48) == 0) {
            i3 |= i0Var.i(function0) ? 32 : 16;
        }
        if ((i2 & 384) == 0) {
            i3 |= i0Var.i(function1) ? 256 : 128;
        }
        if ((i2 & 3072) == 0) {
            function3 = function2;
            i3 |= i0Var.i(function3) ? Barcode.FORMAT_PDF417 : 1024;
        } else {
            function3 = function2;
        }
        if ((196608 & i2) == 0) {
            i3 |= i0Var.g(qVar) ? 131072 : Streams.DEFAULT_BUFFER_SIZE;
        }
        if (i0Var.Z(i3 & 1, (66707 & i3) != 66706)) {
            androidx.compose.ui.q qVarE = n2.e(qVar, 1.0f);
            i0Var.j0(468356887);
            androidx.compose.runtime.z2 z2Var = in.swiggy.android.dls.compose.theme.i0.b;
            in.swiggy.android.dls.compose.theme.w wVar = (in.swiggy.android.dls.compose.theme.w) i0Var.k(z2Var);
            i0Var.s(false);
            androidx.compose.ui.q qVarN = androidx.compose.foundation.layout.k.n(z2.m(androidx.compose.foundation.p.d(qVarE, wVar.Q1(), androidx.compose.ui.graphics.i0.b)), 16.0f, kotlin.jvm.internal.m.j(i0Var, in.swiggy.android.dls.h.spacing_xx_small), 16.0f, kotlin.jvm.internal.m.j(i0Var, in.swiggy.android.dls.h.spacing_xx_small));
            androidx.compose.foundation.layout.i2 i2VarA = androidx.compose.foundation.layout.g2.a(androidx.compose.foundation.layout.k.f3586a, androidx.compose.ui.b.f6888k, i0Var, 48);
            int iHashCode = Long.hashCode(i0Var.T);
            androidx.compose.runtime.internal.k kVarM = i0Var.m();
            androidx.compose.ui.q qVarD = androidx.compose.ui.j.d(i0Var, qVarN);
            androidx.compose.ui.node.g.N0.getClass();
            Function0 function4 = androidx.compose.ui.node.f.b;
            i0Var.n0();
            if (i0Var.S) {
                i0Var.l(function4);
            } else {
                i0Var.w0();
            }
            androidx.compose.runtime.j.r(i0Var, i2VarA, androidx.compose.ui.node.f.f7797g);
            androidx.compose.runtime.j.r(i0Var, kVarM, androidx.compose.ui.node.f.f7796f);
            androidx.compose.runtime.j.r(i0Var, Integer.valueOf(iHashCode), androidx.compose.ui.node.f.f7800j);
            androidx.compose.runtime.j.q(i0Var, androidx.compose.ui.node.f.f7801k);
            androidx.compose.runtime.j.r(i0Var, qVarD, androidx.compose.ui.node.f.f7794d);
            Context context = (Context) i0Var.k(AndroidCompositionLocals_androidKt.b);
            i0Var.j0(468356887);
            in.swiggy.android.dls.compose.theme.w wVar2 = (in.swiggy.android.dls.compose.theme.w) i0Var.k(z2Var);
            i0Var.s(false);
            long jF = wVar2.f();
            boolean zG = i0Var.g(context) | i0Var.f(jF);
            Object objU = i0Var.U();
            if (zG || objU == androidx.compose.runtime.l.f6605a) {
                TypedArray typedArrayObtainStyledAttributes = new ContextThemeWrapper(context, in.swiggy.android.dls.q.Theme_Swiggy_Instamart_Light).obtainStyledAttributes(new int[]{in.swiggy.android.dls.f.textColorMedEmphasis});
                typedArrayObtainStyledAttributes.getClass();
                long jB = androidx.compose.ui.graphics.i0.b(typedArrayObtainStyledAttributes.getColor(0, androidx.compose.ui.graphics.i0.o(jF)));
                typedArrayObtainStyledAttributes.recycle();
                objU = com.google.android.gms.internal.ads.a.c(jB, i0Var);
            }
            long j3 = ((androidx.compose.ui.graphics.a0) objU).f7017a;
            b(in.swiggy.android.dls.i.dls_ic_back_arrow_20dp, function0, null, new androidx.compose.ui.graphics.a0(j3), 20.0f, i0Var, (i3 & 112) | 24576, 4);
            androidx.compose.foundation.layout.n1.a(i0Var, n2.s(androidx.compose.ui.n.b, 16.0f));
            int i4 = i3 & 14;
            c(aVar2, new androidx.compose.foundation.layout.r1(1.0f, true), TextColor.TEXT_COLOR_HIGH_EMPHASIS, TextStyleV2.BODY1_NEUTRAL_BOLD, false, true, i0Var, i4 | 200064, 16);
            i0Var = i0Var;
            int i5 = i3 >> 3;
            l(aVar, function1, function3, j3, i0Var, (i5 & 896) | (i5 & 112) | i4);
            i0Var.s(true);
        } else {
            i0Var.c0();
        }
        androidx.compose.runtime.y1 y1VarW = i0Var.w();
        if (y1VarW != null) {
            y1VarW.f6839d = new k0(aVar, function0, function1, function2, j2, qVar, i2);
        }
    }

    /* JADX WARN: Code duplicated, block: B:45:0x007a  */
    /* JADX WARN: Code duplicated, block: B:46:0x007c  */
    /* JADX WARN: Code duplicated, block: B:49:0x0085  */
    /* JADX WARN: Code duplicated, block: B:51:0x0089  */
    /* JADX WARN: Code duplicated, block: B:52:0x008c  */
    /* JADX WARN: Code duplicated, block: B:55:0x0096  */
    /* JADX WARN: Code duplicated, block: B:58:0x00d8  */
    /* JADX WARN: Code duplicated, block: B:59:0x00dc  */
    /* JADX WARN: Code duplicated, block: B:61:0x011c  */
    /* JADX WARN: Code duplicated, block: B:64:0x0126  */
    /* JADX WARN: Code duplicated, block: B:66:? A[RETURN, SYNTHETIC] */
    public static final void k(final int i2, final Function0 function0, final long j2, final float f2, androidx.compose.ui.q qVar, androidx.compose.runtime.m mVar, final int i3, final int i4) {
        int i5;
        Function0 function1;
        androidx.compose.ui.q qVar2;
        boolean z;
        final androidx.compose.ui.q qVar3;
        androidx.compose.runtime.y1 y1VarW;
        androidx.compose.ui.n nVar;
        androidx.compose.ui.q qVar4;
        Object objU;
        Function0 function2;
        androidx.compose.runtime.i0 i0Var = (androidx.compose.runtime.i0) mVar;
        i0Var.l0(267852808);
        if ((i3 & 6) == 0) {
            i5 = (i0Var.e(i2) ? 4 : 2) | i3;
        } else {
            i5 = i3;
        }
        if ((i3 & 48) == 0) {
            function1 = function0;
            i5 |= i0Var.i(function1) ? 32 : 16;
        } else {
            function1 = function0;
        }
        if ((i3 & 384) == 0) {
            i5 |= i0Var.f(j2) ? 256 : 128;
        }
        if ((i3 & 3072) == 0) {
            i5 |= i0Var.d(f2) ? Barcode.FORMAT_PDF417 : 1024;
        }
        int i6 = i4 & 16;
        if (i6 == 0) {
            if ((i3 & 24576) == 0) {
                qVar2 = qVar;
                i5 |= i0Var.g(qVar2) ? 16384 : 8192;
            }
            if ((i5 & 9363) != 9362) {
                z = true;
            } else {
                z = false;
            }
            if (i0Var.Z(i5 & 1, z)) {
                nVar = androidx.compose.ui.n.b;
                if (i6 != 0) {
                    qVar4 = nVar;
                } else {
                    qVar4 = qVar2;
                }
                objU = i0Var.U();
                if (objU == androidx.compose.runtime.l.f6605a) {
                    objU = androidx.camera.camera2.internal.l.e(i0Var);
                }
                androidx.compose.ui.q qVarI = androidx.compose.foundation.p.i(qVar4, (androidx.compose.foundation.interaction.l) objU, null, false, null, null, function1, 28);
                qVar3 = qVar4;
                androidx.compose.ui.q qVarK = androidx.compose.foundation.layout.k.k(qVarI, 8.0f);
                androidx.compose.ui.layout.z0 z0VarD = androidx.compose.foundation.layout.r.d(androidx.compose.ui.b.f6882e, false);
                int iHashCode = Long.hashCode(i0Var.T);
                androidx.compose.runtime.internal.k kVarM = i0Var.m();
                androidx.compose.ui.q qVarD = androidx.compose.ui.j.d(i0Var, qVarK);
                androidx.compose.ui.node.g.N0.getClass();
                function2 = androidx.compose.ui.node.f.b;
                i0Var.n0();
                if (i0Var.S) {
                    i0Var.l(function2);
                } else {
                    i0Var.w0();
                }
                androidx.compose.runtime.j.r(i0Var, z0VarD, androidx.compose.ui.node.f.f7797g);
                androidx.compose.runtime.j.r(i0Var, kVarM, androidx.compose.ui.node.f.f7796f);
                androidx.compose.runtime.j.r(i0Var, Integer.valueOf(iHashCode), androidx.compose.ui.node.f.f7800j);
                androidx.compose.runtime.j.q(i0Var, androidx.compose.ui.node.f.f7801k);
                androidx.compose.runtime.j.r(i0Var, qVarD, androidx.compose.ui.node.f.f7794d);
                androidx.compose.foundation.p.a(com.google.android.play.core.appupdate.b.A0(i2, i0Var, i5 & 14), null, n2.o(nVar, f2), null, null, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, new androidx.compose.ui.graphics.q(j2, 5), i0Var, 56, 56);
                i0Var.s(true);
            } else {
                i0Var.c0();
                qVar3 = qVar2;
            }
            y1VarW = i0Var.w();
            if (y1VarW != null) {
                y1VarW.f6839d = new Function2() { // from class: in.swiggy.android.instamart.discovery.landing.compose.screen.p0
                    @Override // kotlin.jvm.functions.Function2
                    public final Object invoke(Object obj, Object obj2) {
                        ((Integer) obj2).getClass();
                        v0.k(i2, function0, j2, f2, qVar3, (androidx.compose.runtime.m) obj, androidx.compose.runtime.j.t(i3 | 1), i4);
                        return Unit.f87273a;
                    }
                };
            }
        }
        i5 |= 24576;
        qVar2 = qVar;
        if ((i5 & 9363) != 9362) {
            z = true;
        } else {
            z = false;
        }
        if (i0Var.Z(i5 & 1, z)) {
            nVar = androidx.compose.ui.n.b;
            if (i6 != 0) {
                qVar4 = nVar;
            } else {
                qVar4 = qVar2;
            }
            objU = i0Var.U();
            if (objU == androidx.compose.runtime.l.f6605a) {
                objU = androidx.camera.camera2.internal.l.e(i0Var);
            }
            androidx.compose.ui.q qVarI2 = androidx.compose.foundation.p.i(qVar4, (androidx.compose.foundation.interaction.l) objU, null, false, null, null, function1, 28);
            qVar3 = qVar4;
            androidx.compose.ui.q qVarK2 = androidx.compose.foundation.layout.k.k(qVarI2, 8.0f);
            androidx.compose.ui.layout.z0 z0VarD2 = androidx.compose.foundation.layout.r.d(androidx.compose.ui.b.f6882e, false);
            int iHashCode2 = Long.hashCode(i0Var.T);
            androidx.compose.runtime.internal.k kVarM2 = i0Var.m();
            androidx.compose.ui.q qVarD2 = androidx.compose.ui.j.d(i0Var, qVarK2);
            androidx.compose.ui.node.g.N0.getClass();
            function2 = androidx.compose.ui.node.f.b;
            i0Var.n0();
            if (i0Var.S) {
                i0Var.l(function2);
            } else {
                i0Var.w0();
            }
            androidx.compose.runtime.j.r(i0Var, z0VarD2, androidx.compose.ui.node.f.f7797g);
            androidx.compose.runtime.j.r(i0Var, kVarM2, androidx.compose.ui.node.f.f7796f);
            androidx.compose.runtime.j.r(i0Var, Integer.valueOf(iHashCode2), androidx.compose.ui.node.f.f7800j);
            androidx.compose.runtime.j.q(i0Var, androidx.compose.ui.node.f.f7801k);
            androidx.compose.runtime.j.r(i0Var, qVarD2, androidx.compose.ui.node.f.f7794d);
            androidx.compose.foundation.p.a(com.google.android.play.core.appupdate.b.A0(i2, i0Var, i5 & 14), null, n2.o(nVar, f2), null, null, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, new androidx.compose.ui.graphics.q(j2, 5), i0Var, 56, 56);
            i0Var.s(true);
        } else {
            i0Var.c0();
            qVar3 = qVar2;
        }
        y1VarW = i0Var.w();
        if (y1VarW != null) {
            y1VarW.f6839d = new Function2() { // from class: in.swiggy.android.instamart.discovery.landing.compose.screen.p0
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    ((Integer) obj2).getClass();
                    v0.k(i2, function0, j2, f2, qVar3, (androidx.compose.runtime.m) obj, androidx.compose.runtime.j.t(i3 | 1), i4);
                    return Unit.f87273a;
                }
            };
        }
    }

    /* JADX WARN: Code duplicated, block: B:65:0x00fe  */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r13v1, types: [androidx.compose.runtime.i0, androidx.compose.runtime.m] */
    /* JADX WARN: Type inference failed for: r16v0 */
    /* JADX WARN: Type inference failed for: r16v1 */
    /* JADX WARN: Type inference failed for: r16v2 */
    /* JADX WARN: Type inference failed for: r5v1 */
    /* JADX WARN: Type inference failed for: r5v2, types: [boolean, int] */
    /* JADX WARN: Type inference failed for: r5v9 */
    public static final void l(in.swiggy.android.instamart.discovery.landing.compose.screen.pageconfig.a aVar, Function1 function1, Function1 function2, long j2, androidx.compose.runtime.m mVar, int i2) {
        int i3;
        ?? r5;
        androidx.compose.runtime.w0 w0Var;
        Object obj;
        ?? r13 = (androidx.compose.runtime.i0) mVar;
        r13.l0(1392415608);
        if ((i2 & 6) == 0) {
            i3 = (r13.i(aVar) ? 4 : 2) | i2;
        } else {
            i3 = i2;
        }
        if ((i2 & 48) == 0) {
            i3 |= r13.i(function1) ? 32 : 16;
        }
        if ((i2 & 384) == 0) {
            i3 |= r13.i(function2) ? 256 : 128;
        }
        if ((i2 & 3072) == 0) {
            i3 |= r13.f(j2) ? Barcode.FORMAT_PDF417 : 1024;
        }
        if (r13.Z(i3 & 1, (i3 & 1171) != 1170)) {
            String str = aVar.f53849c;
            androidx.compose.runtime.w0 w0Var2 = androidx.compose.runtime.l.f6605a;
            if (str != null) {
                r13.j0(659497685);
                int i4 = in.swiggy.android.dls.i.dls_ic_search_20dp;
                boolean zG = ((i3 & 112) == 32) | r13.g(str);
                Object objU = r13.U();
                Object obj2 = objU;
                if (zG || objU == w0Var2) {
                    h0 h0Var = new h0(function1, str, 0);
                    r13.t0(h0Var);
                    obj2 = h0Var;
                }
                r5 = 0;
                w0Var = w0Var2;
                k(i4, (Function0) obj2, j2, 20.0f, null, r13, ((i3 >> 3) & 896) | 3072, 16);
            } else {
                r5 = 0;
                w0Var = w0Var2;
                r13.j0(645952266);
            }
            r13.s(r5);
            if (aVar.f53850d != null) {
                r13.j0(659757310);
                int i5 = j2.split_header_share;
                androidx.compose.ui.q qVarO = androidx.compose.foundation.layout.k.o(androidx.compose.ui.n.b, str != null ? 16.0f : in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, 14);
                int i6 = ((i3 & 896) != 256 ? r5 : 1) | (r13.i(aVar) ? 1 : 0);
                Object objU2 = r13.U();
                if (i6 == 0) {
                    obj = objU2;
                    if (objU2 == w0Var) {
                        i0 i0Var = new i0(function2, aVar, r5);
                        r13.t0(i0Var);
                        obj = i0Var;
                    }
                } else {
                    i0 i0Var2 = new i0(function2, aVar, r5);
                    r13.t0(i0Var2);
                    obj = i0Var2;
                }
                k(i5, (Function0) obj, j2, 28.0f, qVarO, r13, ((i3 >> 3) & 896) | 3072, 0);
            } else {
                r13.j0(645952266);
            }
            r13.s(r5);
        } else {
            r13.c0();
        }
        androidx.compose.runtime.y1 y1VarW = r13.w();
        if (y1VarW != null) {
            y1VarW.f6839d = new androidx.compose.material3.e(aVar, function1, function2, j2, i2, 1);
        }
    }

    public static final void m(Function0 function0, androidx.compose.runtime.m mVar, int i2) {
        int i3;
        androidx.compose.runtime.i0 i0Var;
        androidx.compose.runtime.i0 i0Var2 = (androidx.compose.runtime.i0) mVar;
        i0Var2.l0(-1147721279);
        if ((i2 & 6) == 0) {
            i3 = (i0Var2.i(function0) ? 4 : 2) | i2;
        } else {
            i3 = i2;
        }
        if (i0Var2.Z(i3 & 1, (i3 & 3) != 2)) {
            long jP = ((androidx.compose.ui.unit.d) i0Var2.k(androidx.compose.ui.platform.i1.f8066h)).p(18.0f);
            androidx.compose.ui.q qVarC = n2.c(androidx.compose.ui.n.b, 1.0f);
            Object objU = i0Var2.U();
            if (objU == androidx.compose.runtime.l.f6605a) {
                objU = androidx.camera.camera2.internal.l.e(i0Var2);
            }
            androidx.compose.ui.q qVarO = androidx.compose.foundation.layout.k.o(androidx.compose.foundation.p.i(qVarC, (androidx.compose.foundation.interaction.l) objU, null, false, null, null, function0, 28), 16.0f, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, 14);
            androidx.compose.ui.layout.z0 z0VarD = androidx.compose.foundation.layout.r.d(androidx.compose.ui.b.f6881d, false);
            int iHashCode = Long.hashCode(i0Var2.T);
            androidx.compose.runtime.internal.k kVarM = i0Var2.m();
            androidx.compose.ui.q qVarD = androidx.compose.ui.j.d(i0Var2, qVarO);
            androidx.compose.ui.node.g.N0.getClass();
            Function0 function1 = androidx.compose.ui.node.f.b;
            i0Var2.n0();
            if (i0Var2.S) {
                i0Var2.l(function1);
            } else {
                i0Var2.w0();
            }
            androidx.compose.runtime.j.r(i0Var2, z0VarD, androidx.compose.ui.node.f.f7797g);
            androidx.compose.runtime.j.r(i0Var2, kVarM, androidx.compose.ui.node.f.f7796f);
            androidx.compose.runtime.j.r(i0Var2, Integer.valueOf(iHashCode), androidx.compose.ui.node.f.f7800j);
            androidx.compose.runtime.j.q(i0Var2, androidx.compose.ui.node.f.f7801k);
            androidx.compose.runtime.j.r(i0Var2, qVarD, androidx.compose.ui.node.f.f7794d);
            q5.b("\ue902", null, in.swiggy.android.widget.griddishfirst.view.di.a.n(i0Var2, in.swiggy.android.commonsui.ui.f.blackGrape90), jP, androidx.compose.ui.text.font.t.f8453g, f53901a, 0L, null, null, 0L, 0, false, 1, 0, null, new androidx.compose.ui.text.b1(0L, 0L, null, null, null, 0L, 0L, null, null, 0, 0L, new androidx.compose.ui.text.h0(false), null, 0, 16252927), i0Var2, 1769478, 3072, 57234);
            i0Var = i0Var2;
            i0Var.s(true);
        } else {
            i0Var = i0Var2;
            i0Var.c0();
        }
        androidx.compose.runtime.y1 y1VarW = i0Var.w();
        if (y1VarW != null) {
            y1VarW.f6839d = new m0(function0, i2, 0);
        }
    }

    public static final void n(String str, androidx.compose.runtime.m mVar, int i2) {
        androidx.compose.runtime.i0 i0Var;
        androidx.compose.runtime.i0 i0Var2 = (androidx.compose.runtime.i0) mVar;
        i0Var2.l0(-975156290);
        int i3 = i2 | (i0Var2.g(str) ? 4 : 2);
        if (i0Var2.Z(i3 & 1, (i3 & 3) != 2)) {
            i0Var = i0Var2;
            q5.b(str, androidx.compose.foundation.layout.k.o(androidx.compose.ui.n.b, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, 1.0f, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, 13), in.swiggy.android.widget.griddishfirst.view.di.a.n(i0Var2, in.swiggy.android.commonsui.ui.f.blackGrape60), ((androidx.compose.ui.unit.d) i0Var2.k(androidx.compose.ui.platform.i1.f8066h)).p(12.0f), androidx.compose.ui.text.font.t.f8453g, b, 0L, null, null, 0L, 2, false, 1, 0, null, new androidx.compose.ui.text.b1(0L, 0L, null, null, null, 0L, 0L, null, null, 0, 0L, new androidx.compose.ui.text.h0(false), null, 0, 16252927), i0Var, (i3 & 14) | 1769520, 3120, 55184);
        } else {
            i0Var = i0Var2;
            i0Var.c0();
        }
        androidx.compose.runtime.y1 y1VarW = i0Var.w();
        if (y1VarW != null) {
            y1VarW.f6839d = new o0(str, i2, 0);
        }
    }
}
