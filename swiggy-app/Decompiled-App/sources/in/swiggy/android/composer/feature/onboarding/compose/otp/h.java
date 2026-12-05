package in.swiggy.android.composer.feature.onboarding.compose.otp;

import android.view.View;
import androidx.compose.foundation.layout.g2;
import androidx.compose.foundation.layout.i2;
import androidx.compose.foundation.layout.k;
import androidx.compose.foundation.layout.n2;
import androidx.compose.foundation.layout.v2;
import androidx.compose.foundation.layout.z;
import androidx.compose.foundation.p;
import androidx.compose.runtime.i0;
import androidx.compose.runtime.l;
import androidx.compose.runtime.m;
import androidx.compose.runtime.y1;
import androidx.compose.runtime.y2;
import androidx.compose.runtime.z2;
import androidx.compose.ui.graphics.a0;
import androidx.compose.ui.graphics.m0;
import androidx.compose.ui.j;
import androidx.compose.ui.n;
import androidx.compose.ui.platform.AndroidCompositionLocals_androidKt;
import androidx.compose.ui.q;
import androidx.compose.ui.text.b1;
import com.newrelic.agent.android.util.Streams;
import in.swiggy.android.dls.compose.theme.w;
import in.swiggy.android.dls.i;
import in.swiggy.android.dls.icon.IconColor;
import java.util.List;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;

/* JADX INFO: loaded from: classes5.dex */
public abstract class h {
    /* JADX WARN: Code duplicated, block: B:19:0x0040 A[PHI: r6
  0x0040: PHI (r6v23 int) = (r6v0 int), (r6v5 int), (r6v6 int) binds: [B:18:0x003e, B:28:0x0057, B:27:0x0054] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Code duplicated, block: B:20:0x0042  */
    /* JADX WARN: Code duplicated, block: B:22:0x0046 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:23:0x0048  */
    /* JADX WARN: Code duplicated, block: B:24:0x004a  */
    /* JADX WARN: Code duplicated, block: B:27:0x0054  */
    /* JADX WARN: Code duplicated, block: B:28:0x0057  */
    /* JADX WARN: Code duplicated, block: B:31:0x005e  */
    /* JADX WARN: Code duplicated, block: B:32:0x0064  */
    /* JADX WARN: Code duplicated, block: B:34:0x006c  */
    /* JADX WARN: Code duplicated, block: B:35:0x006f  */
    /* JADX WARN: Code duplicated, block: B:39:0x007c  */
    /* JADX WARN: Code duplicated, block: B:40:0x007e  */
    /* JADX WARN: Code duplicated, block: B:43:0x0087  */
    /* JADX WARN: Code duplicated, block: B:52:0x00a8  */
    /* JADX WARN: Code duplicated, block: B:54:0x00ac  */
    /* JADX WARN: Code duplicated, block: B:57:0x00b1  */
    /* JADX WARN: Code duplicated, block: B:60:0x00bd  */
    /* JADX WARN: Code duplicated, block: B:61:0x00c0  */
    /* JADX WARN: Code duplicated, block: B:63:0x00c4  */
    /* JADX WARN: Code duplicated, block: B:64:0x00cb  */
    /* JADX WARN: Code duplicated, block: B:67:0x0126  */
    /* JADX WARN: Code duplicated, block: B:68:0x012a  */
    /* JADX WARN: Code duplicated, block: B:71:0x017b  */
    /* JADX WARN: Code duplicated, block: B:72:0x017f  */
    /* JADX WARN: Code duplicated, block: B:75:0x0190  */
    /* JADX WARN: Code duplicated, block: B:76:0x01c5  */
    /* JADX WARN: Code duplicated, block: B:78:0x01da  */
    /* JADX WARN: Code duplicated, block: B:79:0x01dd  */
    /* JADX WARN: Code duplicated, block: B:85:0x0281  */
    /* JADX WARN: Code duplicated, block: B:87:0x0298  */
    /* JADX WARN: Code duplicated, block: B:90:0x02a7  */
    /* JADX WARN: Code duplicated, block: B:92:? A[RETURN, SYNTHETIC] */
    public static final void a(final String str, final long j2, final List list, final boolean z, in.swiggy.android.dls.icon.compose.b bVar, IconColor iconColor, a0 a0Var, m mVar, final int i2, final int i3) {
        in.swiggy.android.dls.icon.compose.b bVar2;
        int i4;
        int i5;
        int i6;
        int iOrdinal;
        int i7;
        a0 a0Var2;
        int i8;
        int i9;
        boolean z2;
        final in.swiggy.android.dls.icon.compose.b bVar3;
        i0 i0Var;
        final a0 a0Var3;
        final IconColor iconColor2;
        y1 y1VarW;
        IconColor iconColor3;
        int i10;
        in.swiggy.android.dls.icon.compose.b bVar4;
        IconColor iconColor4;
        boolean zD;
        View view;
        n nVar;
        Function0 function0;
        in.swiggy.android.dls.icon.compose.b bVar5;
        androidx.compose.ui.f fVar;
        int i11;
        a0 a0Var4;
        a0 a0Var5;
        long j3;
        in.swiggy.android.dls.icon.compose.b bVar6;
        IconColor iconColor5;
        i0 i0Var2;
        i0 i0Var3;
        boolean zH;
        Object objU;
        i0 i0Var4 = (i0) mVar;
        i0Var4.l0(-1254583622);
        int i12 = i2 | (i0Var4.g(str) ? 4 : 2) | (i0Var4.f(j2) ? 32 : 16);
        if ((i3 & 16) == 0) {
            bVar2 = bVar;
            int i13 = i0Var4.g(bVar2) ? 16384 : 8192;
            i4 = i12 | i13;
            i5 = i3 & 32;
            i6 = 196608;
            if (i5 == 0) {
                i4 |= i6;
            } else if ((i2 & 196608) == 0) {
                if (iconColor == null) {
                    iOrdinal = -1;
                } else {
                    iOrdinal = iconColor.ordinal();
                }
                if (i0Var4.e(iOrdinal)) {
                    i6 = 131072;
                } else {
                    i6 = Streams.DEFAULT_BUFFER_SIZE;
                }
                i4 |= i6;
            }
            i7 = i3 & 64;
            if (i7 != 0) {
                i9 = i4 | 1572864;
                a0Var2 = a0Var;
            } else {
                a0Var2 = a0Var;
                if (i0Var4.g(a0Var2)) {
                    i8 = 1048576;
                } else {
                    i8 = 524288;
                }
                i9 = i4 | i8;
            }
            if ((599187 & i9) != 599186) {
                z2 = true;
            } else {
                z2 = false;
            }
            if (i0Var4.Z(i9 & 1, z2)) {
                i0Var4.e0();
                if ((i2 & 1) != 0 || i0Var4.F()) {
                    if ((i3 & 16) != 0) {
                        bVar2 = in.swiggy.android.orderdetails.utils.b.b;
                        if (bVar2 == null) {
                            bVar2 = new in.swiggy.android.dls.icon.compose.b(i.dls_generic_tick_16dp);
                            in.swiggy.android.orderdetails.utils.b.b = bVar2;
                        }
                        i9 &= -57345;
                    }
                    if (i5 != 0) {
                        iconColor3 = IconColor.COLOR_POSITIVE;
                    } else {
                        iconColor3 = iconColor;
                    }
                    if (i7 != 0) {
                        in.swiggy.android.dls.icon.compose.b bVar7 = bVar2;
                        i10 = i9;
                        bVar4 = bVar7;
                        iconColor4 = iconColor3;
                        a0Var2 = null;
                    } else {
                        in.swiggy.android.dls.icon.compose.b bVar8 = bVar2;
                        i10 = i9;
                        bVar4 = bVar8;
                        iconColor4 = iconColor3;
                    }
                } else {
                    i0Var4.c0();
                    if ((i3 & 16) != 0) {
                        i9 &= -57345;
                    }
                    in.swiggy.android.dls.icon.compose.b bVar9 = bVar2;
                    i10 = i9;
                    bVar4 = bVar9;
                    iconColor4 = iconColor;
                }
                i0Var4.t();
                zD = a0.d(j2, com.google.android.gms.dynamite.f.b0(i0Var4).F0());
                view = (View) i0Var4.k(AndroidCompositionLocals_androidKt.f7936f);
                m0 m0VarZ = com.moengage.pushbase.a.z(list, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, 14);
                androidx.compose.foundation.shape.f fVarB = androidx.compose.foundation.shape.g.b(40.0f);
                nVar = n.b;
                q qVarC = p.c(nVar, m0VarZ, fVarB, 4);
                androidx.compose.foundation.layout.a0 a0VarA = z.a(k.f3587c, androidx.compose.ui.b.f6890m, i0Var4, 0);
                int iHashCode = Long.hashCode(i0Var4.T);
                androidx.compose.runtime.internal.k kVarM = i0Var4.m();
                q qVarD = j.d(i0Var4, qVarC);
                androidx.compose.ui.node.g.N0.getClass();
                function0 = androidx.compose.ui.node.f.b;
                i0Var4.n0();
                bVar5 = bVar4;
                if (i0Var4.S) {
                    i0Var4.l(function0);
                } else {
                    i0Var4.w0();
                }
                Function2 function2 = androidx.compose.ui.node.f.f7797g;
                androidx.compose.runtime.j.r(i0Var4, a0VarA, function2);
                Function2 function3 = androidx.compose.ui.node.f.f7796f;
                androidx.compose.runtime.j.r(i0Var4, kVarM, function3);
                Integer numValueOf = Integer.valueOf(iHashCode);
                Function2 function4 = androidx.compose.ui.node.f.f7800j;
                androidx.compose.runtime.j.r(i0Var4, numValueOf, function4);
                Function1 function1 = androidx.compose.ui.node.f.f7801k;
                androidx.compose.runtime.j.q(i0Var4, function1);
                Function2 function5 = androidx.compose.ui.node.f.f7794d;
                androidx.compose.runtime.j.r(i0Var4, qVarD, function5);
                q qVarL = k.l(nVar, 12.0f, 8.0f);
                fVar = androidx.compose.ui.b.f6888k;
                i11 = i10;
                i2 i2VarA = g2.a(k.f3586a, fVar, i0Var4, 48);
                int iHashCode2 = Long.hashCode(i0Var4.T);
                androidx.compose.runtime.internal.k kVarM2 = i0Var4.m();
                q qVarD2 = j.d(i0Var4, qVarL);
                i0Var4.n0();
                a0Var4 = a0Var2;
                if (i0Var4.S) {
                    i0Var4.l(function0);
                } else {
                    i0Var4.w0();
                }
                androidx.compose.runtime.j.r(i0Var4, i2VarA, function2);
                androidx.compose.runtime.j.r(i0Var4, kVarM2, function3);
                androidx.activity.a.u(iHashCode2, i0Var4, function4, i0Var4, function1);
                androidx.compose.runtime.j.r(i0Var4, qVarD2, function5);
                if (z) {
                    i0Var4.j0(-1705414923);
                    a0Var5 = a0Var4;
                    in.swiggy.android.composer.common.g.a(null, 16.0f, 3.0f, com.google.android.gms.dynamite.f.b0(i0Var4).k(), com.google.android.gms.dynamite.f.b0(i0Var4).g0(), 1, i0Var4, 432, 1);
                    i0Var4.s(false);
                    bVar6 = bVar5;
                    i0Var2 = i0Var4;
                    iconColor5 = iconColor4;
                } else {
                    a0Var5 = a0Var4;
                    i0Var4.j0(-1705044659);
                    q qVarO = n2.o(nVar, 16.0f);
                    if (a0Var5 != null) {
                        j3 = a0Var5.f7017a;
                    } else {
                        j3 = a0.f7014j;
                    }
                    IconColor iconColor6 = iconColor4;
                    in.swiggy.android.widget.grid.rxcards.view.di.b.a(bVar5, null, p.d(qVarO, j3, androidx.compose.foundation.shape.g.b(16.0f)).then(new v2(fVar)), iconColor6, false, i0Var4, 48 | ((i11 >> 12) & 14) | ((i11 >> 6) & 7168), 16);
                    bVar6 = bVar5;
                    iconColor5 = iconColor6;
                    i0Var2 = i0Var4;
                    i0Var2.s(false);
                }
                i0Var3 = i0Var2;
                a0 a0Var6 = a0Var5;
                in.swiggy.android.commons.utils.c.p(str, k.o(nVar, 6.0f, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, 14), 0L, 0L, null, 0L, null, 0L, 2, false, 2, 0, null, b1.b(com.google.android.gms.dynamite.f.q0(i0Var2).r, j2, 0L, null, null, 0L, 0, 0L, null, null, 16777214), false, i0Var3, 48, 3120, 186364);
                i0Var3.s(true);
                i0Var3.s(true);
                Boolean boolValueOf = Boolean.valueOf((boolean) r19);
                zH = i0Var3.h(zD) | i0Var3.i(view);
                objU = i0Var3.U();
                if (zH || objU == l.f6605a) {
                    objU = new OtpVerificationLoaderViewKt$LoaderAndIconView$2$1(zD, view, null);
                    i0Var3.t0(objU);
                }
                androidx.compose.runtime.j.g(i0Var3, boolValueOf, (Function2) objU);
                i0Var = i0Var3;
                bVar3 = bVar6;
                iconColor2 = iconColor5;
                a0Var3 = a0Var6;
            } else {
                i0Var4.c0();
                bVar3 = bVar2;
                i0Var = i0Var4;
                a0Var3 = a0Var2;
                iconColor2 = iconColor;
            }
            y1VarW = i0Var.w();
            if (y1VarW != null) {
                y1VarW.f6839d = new Function2() { // from class: in.swiggy.android.composer.feature.onboarding.compose.otp.g
                    @Override // kotlin.jvm.functions.Function2
                    public final Object invoke(Object obj, Object obj2) {
                        ((Integer) obj2).getClass();
                        h.a(str, j2, list, z, bVar3, iconColor2, a0Var3, (m) obj, androidx.compose.runtime.j.t(i2 | 1), i3);
                        return Unit.f87273a;
                    }
                };
            }
        }
        bVar2 = bVar;
        i4 = i12 | i13;
        i5 = i3 & 32;
        i6 = 196608;
        if (i5 == 0) {
            i4 |= i6;
        } else if ((i2 & 196608) == 0) {
            if (iconColor == null) {
                iOrdinal = -1;
            } else {
                iOrdinal = iconColor.ordinal();
            }
            if (i0Var4.e(iOrdinal)) {
                i6 = 131072;
            } else {
                i6 = Streams.DEFAULT_BUFFER_SIZE;
            }
            i4 |= i6;
        }
        i7 = i3 & 64;
        if (i7 != 0) {
            i9 = i4 | 1572864;
            a0Var2 = a0Var;
        } else {
            a0Var2 = a0Var;
            if (i0Var4.g(a0Var2)) {
                i8 = 1048576;
            } else {
                i8 = 524288;
            }
            i9 = i4 | i8;
        }
        if ((599187 & i9) != 599186) {
            z2 = true;
        } else {
            z2 = false;
        }
        if (i0Var4.Z(i9 & 1, z2)) {
            i0Var4.e0();
            if ((i2 & 1) != 0) {
                if ((i3 & 16) != 0) {
                    bVar2 = in.swiggy.android.orderdetails.utils.b.b;
                    if (bVar2 == null) {
                        bVar2 = new in.swiggy.android.dls.icon.compose.b(i.dls_generic_tick_16dp);
                        in.swiggy.android.orderdetails.utils.b.b = bVar2;
                    }
                    i9 &= -57345;
                }
                if (i5 != 0) {
                    iconColor3 = IconColor.COLOR_POSITIVE;
                } else {
                    iconColor3 = iconColor;
                }
                if (i7 != 0) {
                    in.swiggy.android.dls.icon.compose.b bVar10 = bVar2;
                    i10 = i9;
                    bVar4 = bVar10;
                    iconColor4 = iconColor3;
                    a0Var2 = null;
                } else {
                    in.swiggy.android.dls.icon.compose.b bVar11 = bVar2;
                    i10 = i9;
                    bVar4 = bVar11;
                    iconColor4 = iconColor3;
                }
            } else {
                if ((i3 & 16) != 0) {
                    bVar2 = in.swiggy.android.orderdetails.utils.b.b;
                    if (bVar2 == null) {
                        bVar2 = new in.swiggy.android.dls.icon.compose.b(i.dls_generic_tick_16dp);
                        in.swiggy.android.orderdetails.utils.b.b = bVar2;
                    }
                    i9 &= -57345;
                }
                if (i5 != 0) {
                    iconColor3 = IconColor.COLOR_POSITIVE;
                } else {
                    iconColor3 = iconColor;
                }
                if (i7 != 0) {
                    in.swiggy.android.dls.icon.compose.b bVar12 = bVar2;
                    i10 = i9;
                    bVar4 = bVar12;
                    iconColor4 = iconColor3;
                    a0Var2 = null;
                } else {
                    in.swiggy.android.dls.icon.compose.b bVar13 = bVar2;
                    i10 = i9;
                    bVar4 = bVar13;
                    iconColor4 = iconColor3;
                }
            }
            i0Var4.t();
            zD = a0.d(j2, com.google.android.gms.dynamite.f.b0(i0Var4).F0());
            view = (View) i0Var4.k(AndroidCompositionLocals_androidKt.f7936f);
            m0 m0VarZ2 = com.moengage.pushbase.a.z(list, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, 14);
            androidx.compose.foundation.shape.f fVarB2 = androidx.compose.foundation.shape.g.b(40.0f);
            nVar = n.b;
            q qVarC2 = p.c(nVar, m0VarZ2, fVarB2, 4);
            androidx.compose.foundation.layout.a0 a0VarA2 = z.a(k.f3587c, androidx.compose.ui.b.f6890m, i0Var4, 0);
            int iHashCode3 = Long.hashCode(i0Var4.T);
            androidx.compose.runtime.internal.k kVarM3 = i0Var4.m();
            q qVarD3 = j.d(i0Var4, qVarC2);
            androidx.compose.ui.node.g.N0.getClass();
            function0 = androidx.compose.ui.node.f.b;
            i0Var4.n0();
            bVar5 = bVar4;
            if (i0Var4.S) {
                i0Var4.l(function0);
            } else {
                i0Var4.w0();
            }
            Function2 function6 = androidx.compose.ui.node.f.f7797g;
            androidx.compose.runtime.j.r(i0Var4, a0VarA2, function6);
            Function2 function7 = androidx.compose.ui.node.f.f7796f;
            androidx.compose.runtime.j.r(i0Var4, kVarM3, function7);
            Integer numValueOf2 = Integer.valueOf(iHashCode3);
            Function2 function8 = androidx.compose.ui.node.f.f7800j;
            androidx.compose.runtime.j.r(i0Var4, numValueOf2, function8);
            Function1 function9 = androidx.compose.ui.node.f.f7801k;
            androidx.compose.runtime.j.q(i0Var4, function9);
            Function2 function10 = androidx.compose.ui.node.f.f7794d;
            androidx.compose.runtime.j.r(i0Var4, qVarD3, function10);
            q qVarL2 = k.l(nVar, 12.0f, 8.0f);
            fVar = androidx.compose.ui.b.f6888k;
            i11 = i10;
            i2 i2VarA2 = g2.a(k.f3586a, fVar, i0Var4, 48);
            int iHashCode4 = Long.hashCode(i0Var4.T);
            androidx.compose.runtime.internal.k kVarM4 = i0Var4.m();
            q qVarD4 = j.d(i0Var4, qVarL2);
            i0Var4.n0();
            a0Var4 = a0Var2;
            if (i0Var4.S) {
                i0Var4.l(function0);
            } else {
                i0Var4.w0();
            }
            androidx.compose.runtime.j.r(i0Var4, i2VarA2, function6);
            androidx.compose.runtime.j.r(i0Var4, kVarM4, function7);
            androidx.activity.a.u(iHashCode4, i0Var4, function8, i0Var4, function9);
            androidx.compose.runtime.j.r(i0Var4, qVarD4, function10);
            if (z) {
                i0Var4.j0(-1705414923);
                a0Var5 = a0Var4;
                in.swiggy.android.composer.common.g.a(null, 16.0f, 3.0f, com.google.android.gms.dynamite.f.b0(i0Var4).k(), com.google.android.gms.dynamite.f.b0(i0Var4).g0(), 1, i0Var4, 432, 1);
                i0Var4.s(false);
                bVar6 = bVar5;
                i0Var2 = i0Var4;
                iconColor5 = iconColor4;
            } else {
                a0Var5 = a0Var4;
                i0Var4.j0(-1705044659);
                q qVarO2 = n2.o(nVar, 16.0f);
                if (a0Var5 != null) {
                    j3 = a0Var5.f7017a;
                } else {
                    j3 = a0.f7014j;
                }
                IconColor iconColor7 = iconColor4;
                in.swiggy.android.widget.grid.rxcards.view.di.b.a(bVar5, null, p.d(qVarO2, j3, androidx.compose.foundation.shape.g.b(16.0f)).then(new v2(fVar)), iconColor7, false, i0Var4, 48 | ((i11 >> 12) & 14) | ((i11 >> 6) & 7168), 16);
                bVar6 = bVar5;
                iconColor5 = iconColor7;
                i0Var2 = i0Var4;
                i0Var2.s(false);
            }
            i0Var3 = i0Var2;
            a0 a0Var7 = a0Var5;
            in.swiggy.android.commons.utils.c.p(str, k.o(nVar, 6.0f, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, 14), 0L, 0L, null, 0L, null, 0L, 2, false, 2, 0, null, b1.b(com.google.android.gms.dynamite.f.q0(i0Var2).r, j2, 0L, null, null, 0L, 0, 0L, null, null, 16777214), false, i0Var3, 48, 3120, 186364);
            i0Var3.s(true);
            i0Var3.s(true);
            Boolean boolValueOf2 = Boolean.valueOf((boolean) r19);
            zH = i0Var3.h(zD) | i0Var3.i(view);
            objU = i0Var3.U();
            if (zH) {
                objU = new OtpVerificationLoaderViewKt$LoaderAndIconView$2$1(zD, view, null);
                i0Var3.t0(objU);
            } else {
                objU = new OtpVerificationLoaderViewKt$LoaderAndIconView$2$1(zD, view, null);
                i0Var3.t0(objU);
            }
            androidx.compose.runtime.j.g(i0Var3, boolValueOf2, (Function2) objU);
            i0Var = i0Var3;
            bVar3 = bVar6;
            iconColor2 = iconColor5;
            a0Var3 = a0Var7;
        } else {
            i0Var4.c0();
            bVar3 = bVar2;
            i0Var = i0Var4;
            a0Var3 = a0Var2;
            iconColor2 = iconColor;
        }
        y1VarW = i0Var.w();
        if (y1VarW != null) {
            y1VarW.f6839d = new Function2() { // from class: in.swiggy.android.composer.feature.onboarding.compose.otp.g
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    ((Integer) obj2).getClass();
                    h.a(str, j2, list, z, bVar3, iconColor2, a0Var3, (m) obj, androidx.compose.runtime.j.t(i2 | 1), i3);
                    return Unit.f87273a;
                }
            };
        }
    }

    public static final void b(y2 y2Var, m mVar, int i2) {
        y2Var.getClass();
        i0 i0Var = (i0) mVar;
        i0Var.l0(-229823215);
        int i3 = (i0Var.g(y2Var) ? 4 : 2) | i2;
        if (i0Var.Z(i3 & 1, (i3 & 3) != 2)) {
            in.swiggy.android.composer.feature.onboarding.compose.data.f fVar = (in.swiggy.android.composer.feature.onboarding.compose.data.f) y2Var.getValue();
            if (fVar == null) {
                i0Var.j0(-485343883);
            } else {
                i0Var.j0(-485343882);
                if (fVar instanceof in.swiggy.android.composer.feature.onboarding.compose.data.c) {
                    i0Var.j0(-1619481108);
                    String str = ((in.swiggy.android.composer.feature.onboarding.compose.data.c) fVar).f38019a;
                    if (str == null) {
                        str = "";
                    }
                    i0Var.j0(468356887);
                    w wVar = (w) i0Var.k(in.swiggy.android.dls.compose.theme.i0.b);
                    i0Var.s(false);
                    long jF0 = wVar.F0();
                    List listJ = kotlin.collections.a0.j(new a0(in.swiggy.android.composer.common.f.b), new a0(in.swiggy.android.composer.common.f.f37663c));
                    in.swiggy.android.dls.icon.compose.b bVar = in.swiggy.android.widgetlist.menufooter.di.a.f79553e;
                    if (bVar == null) {
                        bVar = new in.swiggy.android.dls.icon.compose.b(i.dls_generic_info_filled_16dp);
                        in.swiggy.android.widgetlist.menufooter.di.a.f79553e = bVar;
                    }
                    a(str, jF0, listJ, false, bVar, IconColor.COLOR_NEGATIVE, null, i0Var, 200064, 64);
                    i0Var.s(false);
                } else if (fVar instanceof in.swiggy.android.composer.feature.onboarding.compose.data.d) {
                    i0Var.j0(-1619003894);
                    String str2 = ((in.swiggy.android.composer.feature.onboarding.compose.data.d) fVar).f38020a;
                    if (str2 == null) {
                        str2 = "";
                    }
                    i0Var.j0(468356887);
                    w wVar2 = (w) i0Var.k(in.swiggy.android.dls.compose.theme.i0.b);
                    i0Var.s(false);
                    a(str2, wVar2.k(), kotlin.collections.a0.j(new a0(in.swiggy.android.composer.common.f.f37662a), new a0(in.swiggy.android.composer.common.f.f37663c)), true, null, null, null, i0Var, 3456, 112);
                    i0Var.s(false);
                } else {
                    if (!(fVar instanceof in.swiggy.android.composer.feature.onboarding.compose.data.e)) {
                        throw defpackage.w.y(86304975, i0Var, false);
                    }
                    i0Var.j0(-1618641752);
                    String str3 = ((in.swiggy.android.composer.feature.onboarding.compose.data.e) fVar).f38021a;
                    if (str3 == null) {
                        str3 = "";
                    }
                    i0Var.j0(468356887);
                    z2 z2Var = in.swiggy.android.dls.compose.theme.i0.b;
                    w wVar3 = (w) i0Var.k(z2Var);
                    i0Var.s(false);
                    long jK = wVar3.k();
                    List listJ2 = kotlin.collections.a0.j(new a0(in.swiggy.android.composer.common.f.f37662a), new a0(in.swiggy.android.composer.common.f.f37663c));
                    in.swiggy.android.dls.icon.compose.b bVar2 = in.swiggy.android.orderdetails.utils.b.f61197a;
                    if (bVar2 == null) {
                        bVar2 = new in.swiggy.android.dls.icon.compose.b(i.dls_generic_tick_12dp);
                        in.swiggy.android.orderdetails.utils.b.f61197a = bVar2;
                    }
                    IconColor iconColor = IconColor.TEXT_COLOR_HIGH_EMPHASIS_INVERSE;
                    i0Var.j0(468356887);
                    w wVar4 = (w) i0Var.k(z2Var);
                    i0Var.s(false);
                    a(str3, jK, listJ2, false, bVar2, iconColor, new a0(wVar4.k()), i0Var, 200064, 0);
                    i0Var.s(false);
                }
            }
            i0Var.s(false);
        } else {
            i0Var.c0();
        }
        y1 y1VarW = i0Var.w();
        if (y1VarW != null) {
            y1VarW.f6839d = new f(y2Var, i2);
        }
    }
}
